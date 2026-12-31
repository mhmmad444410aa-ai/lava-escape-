<img src="www/icons/192.png" width="112" alt="Lava Escape orange racer">

# Lava Escape V2

Race through volcanic roads, collect coins and unlock vehicles. The game includes a garage, daily missions, upgrades and boss races.

## Browser

Run `python3 -m http.server 8000` from this folder and open http://localhost:8000/. The root page opens the same game that Capacitor packages from `www/`. The font and game libraries are bundled under `www/lib/`.

## Android

Use Node.js 18 or newer and Android Studio. The native Android project is included.

```sh
npm ci
npx cap sync android
npx cap open android
```

Sync applies the launcher artwork automatically. Run `npm run icons` to refresh it separately. The source image is in `artwork/icon.png` and the 512 px store image is in `www/icons/512.png`.

The supplied app ID is `com.example.lavaescape`. Confirm the intended application ID and signing configuration before publishing a release. Keep signing credentials outside Git.
