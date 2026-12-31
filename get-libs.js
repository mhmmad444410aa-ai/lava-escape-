// ينزّل المكتبات جوّا المشروع حتى تشتغل اللعبة بدون نت
const fs=require('fs');
(async()=>{let h=fs.readFileSync('www/index.html','utf8');fs.mkdirSync('www/lib',{recursive:true});
for(const [,u] of [...h.matchAll(/<script src="(https:[^"]+)"/g)]){const n=u.split('/').pop();const r=await fetch(u);if(!r.ok)throw new Error(u);
fs.writeFileSync('www/lib/'+n,Buffer.from(await r.arrayBuffer()));h=h.replace(u,'lib/'+n);console.log('OK',n)}
fs.writeFileSync('www/index.html',h)})();
