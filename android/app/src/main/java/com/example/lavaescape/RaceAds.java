package com.example.lavaescape;

import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.huawei.hms.ads.AdListener;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BannerAdSize;
import com.huawei.hms.ads.HwAds;
import com.huawei.hms.ads.InterstitialAd;
import com.huawei.hms.ads.banner.BannerView;

@CapacitorPlugin(name = "RaceAds")
public class RaceAds extends Plugin {
    private final Handler ui = new Handler(Looper.getMainLooper());
    private BannerView banner;
    private InterstitialAd next;
    private boolean active, destroyed, showing;
    private FrameLayout slot;

    private AdParam request() {
        return new AdParam.Builder().setNonPersonalizedAd(1).build();
    }

    @Override public void load() {
        try {
            HwAds.init(getContext());
            slot = getActivity().findViewById(R.id.ad_slot);
            banner = new BannerView(getActivity());
            banner.setAdId("f1h7zo7r52");
            banner.setBannerAdSize(BannerAdSize.BANNER_SIZE_320_50);
            slot.addView(banner, new FrameLayout.LayoutParams(-2, -2, Gravity.CENTER));
            banner.setAdListener(new AdListener() {
                @Override public void onAdLoaded() {
                    if (!destroyed) slot.setVisibility(View.VISIBLE);
                }
                @Override public void onAdFailed(int code) {
                    if (destroyed) return;
                    slot.setVisibility(View.GONE);
                    ui.postDelayed(RaceAds.this::loadBanner, 60000);
                }
            });
        } catch (RuntimeException unavailable) { banner = null; }
    }

    private void loadBanner() {
        if (active && !destroyed && banner != null && !banner.isLoading()
                && slot.getVisibility() != View.VISIBLE) {
            try { banner.loadAd(request()); } catch (RuntimeException ignored) {}
        }
    }

    private void preload() {
        if (!active || destroyed || next != null || showing) return;
        try {
            InterstitialAd ad = new InterstitialAd(getActivity());
            next = ad;
            ad.setAdId("c0e8739fuh");
            ad.setAdListener(new AdListener() {
                @Override public void onAdClosed() {
                    if (next != ad || destroyed) return;
                    showing = false;
                    next = null;
                    preload();
                }
                @Override public void onAdFailed(int code) {
                    if (next != ad || destroyed) return;
                    showing = false;
                    next = null;
                    ui.postDelayed(RaceAds.this::preload, 45000);
                }
            });
            ad.loadAd(request());
        } catch (RuntimeException unavailable) { next = null; }
    }

    @PluginMethod public void roundEnded(PluginCall call) {
        ui.post(() -> {
            try {
                if (active && !destroyed && !showing && getActivity().hasWindowFocus()
                        && next != null && next.isLoaded()) {
                    showing = true;
                    next.show(getActivity());
                }
            } catch (RuntimeException unavailable) {
                showing = false;
                next = null;
                preload();
            } finally { call.resolve(); }
        });
    }

    @Override protected void handleOnResume() {
        active = true;
        if (banner != null) banner.resume();
        loadBanner();
        preload();
    }
    @Override protected void handleOnPause() {
        active = false;
        if (banner != null) banner.pause();
    }
    @Override protected void handleOnDestroy() {
        destroyed = true;
        ui.removeCallbacksAndMessages(null);
        if (banner != null) banner.destroy();
        next = null;
    }
}
