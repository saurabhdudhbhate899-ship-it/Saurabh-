package ge.velu.santaspeed;
import android.app.*; import android.os.*; import android.webkit.*; import android.view.*; import android.widget.*;
public class MainActivity extends Activity {
 WebView web; SeekBar speed; TextView label; int percent=5;
 public void onCreate(Bundle b){super.onCreate(b);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);
  LinearLayout panel=new LinearLayout(this);panel.setOrientation(LinearLayout.VERTICAL);panel.setPadding(16,8,16,8);
  label=new TextView(this);label.setText("Gift drop speed: 5% (ultra slow)");
  speed=new SeekBar(this);speed.setMax(100);speed.setProgress(5);
  Button apply=new Button(this);apply.setText("Apply speed");
  panel.addView(label);panel.addView(speed);panel.addView(apply);root.addView(panel,new LinearLayout.LayoutParams(-1,-2));
  web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);
  root.addView(web,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);
  speed.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar s,int p,boolean u){percent=Math.max(1,p);label.setText("Gift drop speed: "+percent+"%");}public void onStartTrackingTouch(SeekBar s){}public void onStopTrackingTouch(SeekBar s){}});
  apply.setOnClickListener(v->{web.evaluateJavascript("window.setSantaGiftSpeed && window.setSantaGiftSpeed("+percent+")",null);Toast.makeText(this,"Speed setting sent (if game hook is supported)",Toast.LENGTH_SHORT).show();});
  web.setWebViewClient(new WebViewClient(){public void onPageFinished(WebView v,String u){v.evaluateJavascript("(function(){var s=document.createElement('script');s.src='file:///android_asset/speedhook.js';document.documentElement.appendChild(s);})();",null);}});
  web.loadUrl("https://velu.ge/santa");
 }
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
