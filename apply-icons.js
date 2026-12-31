const fs=require('fs');
const root='android/app/src/main/res';
if(fs.existsSync(root)){
 for(const [density,size] of Object.entries({mdpi:48,hdpi:72,xhdpi:96,xxhdpi:144,xxxhdpi:192})){
  const dir=root+'/mipmap-'+density;
  fs.mkdirSync(dir,{recursive:true});
  for(const name of ['ic_launcher','ic_launcher_round']){
   fs.copyFileSync('www/icons/'+size+'.png',dir+'/'+name+'.png');
  }
  fs.copyFileSync('www/icons/'+size+'.png',dir+'/lava_art.png');
 }
 const dir=root+'/mipmap-anydpi-v26';
 fs.mkdirSync(dir,{recursive:true});
 for(const name of ['ic_launcher','ic_launcher_round']){
  fs.writeFileSync(dir+'/'+name+'.xml','<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android"><background android:drawable="@android:color/black"/><foreground><inset android:drawable="@mipmap/lava_art" android:inset="15%"/></foreground></adaptive-icon>');
 }
}
