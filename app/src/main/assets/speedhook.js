/*
Experimental speed hook for Santa web game.
The game physics code has not been inspected, so this does not guarantee control
of canvas/game-engine gifts. It exposes a control function and adjusts matching
DOM/CSS animations only if gifts are DOM elements.
*/
(function(){
 let factor=0.05;
 const isGift=e=>/gift|present|package|santa|box/i.test(((e.id||'')+' '+(e.className||'')).toString());
 window.setSantaGiftSpeed=function(percent){
   factor=Math.max(0.01,Math.min(1,Number(percent)/100));
   apply();
 };
 function apply(){
  document.querySelectorAll('*').forEach(e=>{
   if(!isGift(e))return;
   const a=getComputedStyle(e).animationDuration;
   if(a && a!=='0s'){
     const n=parseFloat(a),unit=a.includes('ms')?'ms':'s';
     if(!e.dataset.santaOriginalDuration)e.dataset.santaOriginalDuration=n;
     e.style.animationDuration=(Number(e.dataset.santaOriginalDuration)/factor)+unit;
   }
  });
 }
 apply();new MutationObserver(apply).observe(document.documentElement,{subtree:true,childList:true,attributes:true});
})();
