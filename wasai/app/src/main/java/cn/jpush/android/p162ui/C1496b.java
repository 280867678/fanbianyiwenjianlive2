package cn.jpush.android.p162ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.webkit.WebSettings;
import android.webkit.WebView;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.p140ac.C1314b;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1331g;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p151k.C1388a;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.webview.bridge.C1518a;
import cn.jpush.android.webview.bridge.C1521d;
import cn.jpush.android.webview.bridge.HostJsScope;
import com.p416ut.device.AidConstants;
import com.tencent.open.SocialConstants;
import java.io.File;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: cn.jpush.android.ui.b */
/* loaded from: classes.dex */
public class C1496b extends ProxyActivityAction {

    /* renamed from: a */
    public static C1521d f7175a;

    /* renamed from: b */
    private String f7176b;

    /* renamed from: c */
    private WebView f7177c;

    /* renamed from: d */
    private C1356d f7178d = null;

    /* renamed from: a */
    private C1356d m17740a(Activity activity, Intent intent) {
        C1356d a = C1526c.m17594a(activity.getApplicationContext(), activity.getIntent());
        if (a != null) {
            return a;
        }
        Logger.m18397dd("PopWinActivityImpl", "parse entity form plugin plateform");
        String str = null;
        if (intent.getData() != null) {
            str = intent.getData().toString();
        }
        if (TextUtils.isEmpty(str) && intent.getExtras() != null) {
            str = intent.getExtras().getString("JMessageExtra");
        }
        return C1314b.m18704a(activity, str, "");
    }

    /* renamed from: a */
    private void m17742a() {
        try {
            C1331g.m18593a(this.f7177c, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{f7175a, "JPushWeb"});
        } catch (Throwable th) {
            th.printStackTrace();
            Logger.m18396e("PopWinActivityImpl", "addJavascriptInterface failed:" + th.toString());
        }
    }

    /* renamed from: a */
    private void m17741a(Activity activity) {
        if (activity.getIntent() != null) {
            try {
                this.f7178d = m17740a(activity, activity.getIntent());
                if (this.f7178d != null) {
                    this.f7176b = this.f7178d.f6711c;
                    m17739b(activity);
                    m17738c(activity);
                    C1388a.m18306a(activity);
                } else {
                    Logger.m18387ww("PopWinActivityImpl", "Warning，null message entity! Close PopWinActivity!");
                    activity.finish();
                }
                return;
            } catch (Throwable th) {
                Logger.m18394ee("PopWinActivityImpl", "Extra data is not serializable!");
                th.printStackTrace();
            }
        } else {
            Logger.m18387ww("PopWinActivityImpl", "PopWinActivity get NULL intent!");
        }
        activity.finish();
    }

    /* renamed from: b */
    private void m17739b(Activity activity) {
        int identifier = activity.getResources().getIdentifier("jpush_popwin_layout", "layout", activity.getPackageName());
        if (identifier == 0) {
            Logger.m18394ee("PopWinActivityImpl", "Please add layout resource jpush_popwin_layout.xml to res/layout !");
            activity.finish();
            return;
        }
        activity.setContentView(identifier);
        int identifier2 = activity.getResources().getIdentifier("wvPopwin", "id", activity.getPackageName());
        if (identifier2 == 0) {
            Logger.m18394ee("PopWinActivityImpl", "Please use default code in jpush_popwin_layout.xml!");
            activity.finish();
            return;
        }
        this.f7177c = (WebView) activity.findViewById(identifier2);
        WebView webView = this.f7177c;
        if (webView == null) {
            Logger.m18394ee("PopWinActivityImpl", "Can not get webView in layout file!");
            activity.finish();
            return;
        }
        webView.setScrollbarFadingEnabled(true);
        this.f7177c.setScrollBarStyle(NTLMConstants.FLAG_UNIDENTIFIED_8);
        WebSettings settings = this.f7177c.getSettings();
        settings.setAllowFileAccess(true);
        settings.setDomStorageEnabled(true);
        C1320a.m18667a(settings);
        C1320a.m18666a(this.f7177c);
        settings.setSavePassword(false);
        this.f7177c.setBackgroundColor(0);
        f7175a = new C1521d(activity, this.f7178d);
        if (Build.VERSION.SDK_INT >= 17) {
            Logger.m18397dd("PopWinActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
            m17742a();
        }
        this.f7177c.setWebChromeClient(new C1518a("JPushWeb", HostJsScope.class, null, null));
        this.f7177c.setWebViewClient(new C1493a(this.f7178d, activity));
        HostJsScope.setWebViewHelper(f7175a);
    }

    /* renamed from: c */
    private void m17738c(Activity activity) {
        String str = this.f7178d.f6639W;
        String str2 = this.f7178d.f6637U;
        Logger.m18398d("PopWinActivityImpl", "showUrl = " + str2);
        if (TextUtils.isEmpty(str) || !new File(str.replace("file://", "")).exists()) {
            this.f7177c.loadUrl(str2);
        } else {
            this.f7177c.loadUrl(str);
        }
        C1374c.m18377a(this.f7176b, AidConstants.EVENT_REQUEST_STARTED, activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onBackPressed(Activity activity) {
        C1374c.m18377a(this.f7176b, 1006, activity.getApplicationContext());
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onConfigurationChanged(Activity activity, Configuration configuration) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onCreate(Activity activity, Bundle bundle) {
        C1320a.m18644e(activity);
        m17741a(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onDestroy(Activity activity) {
        WebView webView = this.f7177c;
        if (webView != null) {
            webView.removeAllViews();
            this.f7177c.destroy();
            this.f7177c = null;
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onEvent(Activity activity, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str) && str.equals("start_push_activity") && this.f7178d != null && this.f7177c != null) {
            String string = bundle.getString(SocialConstants.PARAM_URL);
            if (!TextUtils.isEmpty(string)) {
                this.f7178d.f6637U = string;
                Intent intent = new Intent(activity, PushActivity.class);
                intent.putExtra("msg_data", this.f7178d.m18420c());
                intent.putExtra(PushActivity.FROM_OTHER_WAY, true);
                intent.setFlags(335544320);
                activity.startActivity(intent);
            }
            activity.finish();
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onKeyDown(Activity activity, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onNewIntent(Activity activity, Intent intent) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onPause(Activity activity) {
        if (this.f7177c != null && Build.VERSION.SDK_INT >= 11) {
            this.f7177c.onPause();
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onRestart(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onResume(Activity activity) {
        if (this.f7177c != null) {
            if (Build.VERSION.SDK_INT >= 11) {
                this.f7177c.onResume();
            }
            HostJsScope.setWebViewHelper(f7175a);
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStart(Activity activity, Intent intent) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStop(Activity activity) {
    }
}
