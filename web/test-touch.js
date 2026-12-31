const fs = require('fs');
const assert = require('node:assert/strict');
const {chromium} = require('playwright');
const raw = fs.readFileSync(__dirname + '/aero-lagoona-touch.user.css', 'utf8');
// Chromium doesn't implement Firefox's @-moz-document wrapper. The fixture
// tests only the inner CSS after substituting Stylus' declared variables.
const css = ':root{--aero-touch-library:36vw;--aero-touch-size:20px;--aero-touch-control:52px;--aero-touch-neon:#A6E64E;}'+ raw.split('@-moz-document domain("open.spotify.com") {')[1].trim().slice(0,-1);
const html = (legacy=false) => `<!doctype html><meta name="viewport" content="width=device-width,initial-scale=1"><style>
body{margin:0}#main{height:100dvh}.fixture{height:100%;display:grid;grid-template-columns:320px 1fr 280px;grid-template-rows:60px 1fr 65px;grid-template-areas:"global-nav global-nav global-nav" "left-sidebar main-view right-sidebar" "now-playing-bar now-playing-bar now-playing-bar";gap:8px}header{grid-area:global-nav}.library{grid-area:left-sidebar;width:300px}.content{grid-area:main-view}.details{grid-area:right-sidebar;min-height:280px;width:270px}.player{grid-area:now-playing-bar}button{width:30px;height:30px} .box{background:#777;min-width:0} .long{height:1500px}
</style><div id="main"><div class="fixture ${legacy?'Root__top-container':''}">
<header id="global-nav-bar" class="box">Header</header>
<section ${legacy?'class="box library Root__nav-bar"':'id="Desktop_LeftSidebar_Id" class="box library"'}><button aria-label="expand">+</button><div role="row"><span data-encore-id="text">Library item</span></div></section>
<main ${legacy?'class="box content Root__main-view"':'id="main-view" class="box content"'}>Main content</main>
<aside ${legacy?'class="box details Root__right-sidebar"':'id="Desktop_RightSidebar_Id" class="box details"'}><button aria-label="close">X</button><div class="long">Details</div></aside>
<footer class="box player Root__now-playing-bar" data-testid="now-playing-bar"><div data-testid="player-controls"><button data-testid="control-button-playpause">▶</button></div></footer></div></div>`;
(async()=>{
const browser=await chromium.launch({...(process.env.CHROMIUM_PATH ? {executablePath:process.env.CHROMIUM_PATH} : {}),headless:true,args:['--no-sandbox']});
try {
 const page=await browser.newPage({viewport:{width:980,height:1600},hasTouch:true,isMobile:true});
 for(const legacy of [false,true]){
  await page.setContent(html(legacy));
  await page.addStyleTag({content:css});
  const data=await page.evaluate(()=>{
   const b=s=>document.querySelector(s).getBoundingClientRect().toJSON();
   const grid=document.querySelector('.fixture');
   return {touch:matchMedia('(orientation: portrait) and (any-pointer: coarse)').matches,areas:getComputedStyle(grid).gridTemplateAreas,library:b('.library'),main:b('.content'),right:b('.details'),player:b('.player'),play:b('[data-testid="control-button-playpause"]'),label:getComputedStyle(document.querySelector('[data-encore-id="text"]')).fontSize,detailsScroll:getComputedStyle(document.querySelector('.details')).overflowY,frame:getComputedStyle(document.querySelector('.content')).boxShadow};
  });
  assert(data.touch);
  assert(data.areas.includes('"left-sidebar main-view"'),data.areas);
  assert(data.right.y>=data.main.bottom);
  assert(data.main.width>data.library.width);
  assert(data.play.width>=62);
  assert.equal(data.label,'20px');
  assert.equal(data.detailsScroll,'auto');
  assert(data.player.bottom<=1601,JSON.stringify(data));
  console.log(legacy?'Legacy fixture':'New grid fixture','PASS',data.areas,Math.round(data.main.width),Math.round(data.right.width),Math.round(data.play.width));
 }
 // Desktop pointer must not be affected at all.
 const desktop=await browser.newPage({viewport:{width:980,height:1600},hasTouch:false,isMobile:false});
 await desktop.setContent(html()); await desktop.addStyleTag({content:css});
 assert.equal(await desktop.locator('.fixture').evaluate(el=>getComputedStyle(el).gridTemplateColumns),'320px 364px 280px');
 console.log('Desktop fixture retains original layout PASS');
}finally{await browser.close();}
})().catch(e=>{console.error(e);process.exit(1);});
