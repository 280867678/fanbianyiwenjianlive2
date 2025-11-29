package cn.jpush.android.p160t;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1331g;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p159s.C1443j;
import cn.jpush.android.p162ui.C1493a;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.webview.bridge.C1518a;
import cn.jpush.android.webview.bridge.C1521d;
import cn.jpush.android.webview.bridge.HostJsScope;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: cn.jpush.android.t.b */
/* loaded from: classes.dex */
public class C1467b {

    /* renamed from: a */
    protected final C1508c f7091a;

    /* renamed from: b */
    protected AbstractC1468a f7092b;

    /* renamed from: c */
    private final C1443j f7093c;

    /* renamed from: d */
    private WebView f7094d;

    /* renamed from: e */
    private C1521d f7095e;

    /* renamed from: cn.jpush.android.t.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1468a {
        /* renamed from: a */
        void mo17848a(Context context, View view, Object obj);
    }

    public C1467b(C1443j jVar, C1508c cVar) {
        this.f7093c = jVar;
        this.f7091a = cVar;
    }

    /* renamed from: e */
    private void m17849e() {
        try {
            C1331g.m18593a(this.f7094d, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{this.f7095e, "JPushWeb"});
        } catch (Throwable th) {
            th.printStackTrace();
            Logger.m18396e("InAppBindingWrapper", "addJavascriptInterface failed:" + th.toString());
        }
    }

    /* renamed from: a */
    public void mo17855a() {
        try {
            if (this.f7094d != null) {
                ViewParent parent = this.f7094d.getParent();
                if (parent != null) {
                    Logger.m18398d("InAppBindingWrapper", "webview parent view " + parent.toString());
                    ((ViewGroup) parent).removeView(this.f7094d);
                }
                this.f7094d.getSettings().setJavaScriptEnabled(false);
                this.f7094d.clearCache(true);
                this.f7094d.clearHistory();
                this.f7094d.clearView();
                this.f7094d.removeAllViews();
                this.f7094d.clearSslPreferences();
                this.f7094d.destroy();
                this.f7094d = null;
                Logger.m18398d("InAppBindingWrapper", "webview release completed.");
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppBindingWrapper", "web view destroy failed. error: " + th.getMessage());
        }
    }

    /* renamed from: a */
    public void mo17843a(Context context) {
        this.f7091a.f7257v = System.currentTimeMillis();
    }

    /* renamed from: a */
    public void m17854a(AbstractC1468a aVar) {
        this.f7092b = aVar;
    }

    /* renamed from: b */
    public C1508c m17853b() {
        return this.f7091a;
    }

    /* renamed from: b */
    public void mo17846b(Context context) {
    }

    /* renamed from: c */
    public View m17852c() {
        return this.f7094d;
    }

    /* renamed from: c */
    public boolean m17851c(Context context) {
        if (context == null) {
            Logger.m18388w("InAppBindingWrapper", "unexpected error, context is null");
            return false;
        }
        try {
            if (this.f7091a == null) {
                Logger.m18388w("InAppBindingWrapper", "unexpected error, message is null");
                return false;
            }
            String p = this.f7091a.m17693p();
            if (TextUtils.isEmpty(p)) {
                Logger.m18388w("InAppBindingWrapper", "in-app message web page url is empty, webview inflate failed.");
                return false;
            }
            Logger.m18392i("InAppBindingWrapper", "webview inflate, templateData: " + this.f7091a.m17692q());
            if (this.f7094d == null) {
                this.f7094d = new WebView(context);
                this.f7094d.setBackgroundColor(context.getResources().getColor(17170445));
                Logger.m18398d("InAppBindingWrapper", "create web view xxxxx");
            }
            this.f7094d.setHorizontalScrollBarEnabled(false);
            this.f7094d.setVerticalScrollBarEnabled(false);
            this.f7094d.setScrollbarFadingEnabled(true);
            this.f7094d.setScrollBarStyle(NTLMConstants.FLAG_UNIDENTIFIED_8);
            WebSettings settings = this.f7094d.getSettings();
            settings.setAllowFileAccess(true);
            C1320a.m18667a(settings);
            C1320a.m18666a(this.f7094d);
            C1356d s = this.f7091a.m17690s();
            this.f7095e = new C1521d(null, s);
            this.f7095e.m17635a(this.f7091a);
            if (Build.VERSION.SDK_INT >= 17) {
                Logger.m18397dd("InAppBindingWrapper", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
                m17849e();
            }
            this.f7094d.setWebChromeClient(new C1518a("JPushWeb", HostJsScope.class, null, null));
            this.f7094d.setWebViewClient(new C1493a(s, context));
            HostJsScope.setWebViewHelper(this.f7095e);
            this.f7094d.loadUrl(p);
            Logger.m18398d("InAppBindingWrapper", "in-app message webview load url completed. visibility: " + this.f7094d.getVisibility() + ", url: " + p);
            return true;
        } catch (Throwable th) {
            Logger.m18388w("InAppBindingWrapper", "webview inflate failed. " + th.getMessage());
            return false;
        }
    }

    /* renamed from: d */
    public C1443j m17850d() {
        return this.f7093c;
    }
}
