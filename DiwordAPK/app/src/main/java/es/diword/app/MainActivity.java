
package es.diword.app;
import android.app.*;import android.content.*;import android.net.Uri;import android.os.*;import android.webkit.*;
public class MainActivity extends Activity{
 WebView web; ValueCallback<Uri[]> cb;
 public void onCreate(Bundle b){super.onCreate(b);web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);
 web.setWebChromeClient(new WebChromeClient(){public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){cb=c;Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("text/plain");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(Intent.createChooser(i,"Elige un .txt"),1);return true;}});
 web.loadUrl("file:///android_asset/diword.html");setContentView(web);}
 protected void onActivityResult(int r,int code,Intent d){super.onActivityResult(r,code,d);if(cb!=null){Uri[] u=(code==RESULT_OK&&d!=null&&d.getData()!=null)?new Uri[]{d.getData()}:null;cb.onReceiveValue(u);cb=null;}}
}
