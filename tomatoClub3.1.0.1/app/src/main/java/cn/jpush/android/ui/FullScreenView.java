package cn.jpush.android.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.jpush.android.data.b;
import cn.jpush.android.data.g;
import cn.jpush.android.e.a;
import cn.jpush.android.e.k;
import cn.jpush.android.f.a.f;

/* loaded from: classes.dex */
public class FullScreenView extends LinearLayout {
    private static final String TAG = "FullScreenView";
    public static f webViewHelper;
    private View.OnClickListener btnBackClickListener = new a(this);
    private ImageButton imgBtnBack;
    private final Context mContext;
    private WebView mWebView;
    private ProgressBar pushPrograssBar;
    private RelativeLayout rlTitleBar;
    private TextView tvTitle;

    public FullScreenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
    }

    private void quitFullScreen() {
        try {
            WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
            attributes.flags &= -1025;
            ((Activity) this.mContext).getWindow().setAttributes(attributes);
            ((Activity) this.mContext).getWindow().clearFlags(512);
        } catch (Exception unused) {
        }
    }

    private void reflectAddJsInterface() {
        try {
            k.a(this.mWebView, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{webViewHelper, "JPushWeb"});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destory() {
        removeAllViews();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.removeAllViews();
            this.mWebView.clearSslPreferences();
            this.mWebView.destroy();
            this.mWebView = null;
        }
    }

    public void initModule(Context context, b bVar) {
        g gVar = (g) bVar;
        String str = gVar.b;
        setFocusable(true);
        this.mWebView = (WebView) findViewById(getResources().getIdentifier("fullWebView", "id", context.getPackageName()));
        this.rlTitleBar = (RelativeLayout) findViewById(getResources().getIdentifier("rlRichpushTitleBar", "id", context.getPackageName()));
        this.tvTitle = (TextView) findViewById(getResources().getIdentifier("tvRichpushTitle", "id", context.getPackageName()));
        this.imgBtnBack = (ImageButton) findViewById(getResources().getIdentifier("imgRichpushBtnBack", "id", context.getPackageName()));
        this.pushPrograssBar = (ProgressBar) findViewById(getResources().getIdentifier("pushPrograssBar", "id", context.getPackageName()));
        if (this.mWebView == null || this.rlTitleBar == null || this.tvTitle == null || this.imgBtnBack == null) {
            cn.jpush.android.e.g.d(TAG, "Please use default code in jpush_webview_layout.xml!");
            ((Activity) this.mContext).finish();
        }
        if (1 == gVar.ab) {
            this.rlTitleBar.setVisibility(8);
            ((Activity) context).getWindow().setFlags(1024, 1024);
        } else {
            this.tvTitle.setText(str);
            this.imgBtnBack.setOnClickListener(this.btnBackClickListener);
        }
        this.mWebView.setScrollbarFadingEnabled(true);
        this.mWebView.setScrollBarStyle(33554432);
        WebSettings settings = this.mWebView.getSettings();
        a.a(settings);
        a.a(this.mWebView);
        settings.setSavePassword(false);
        webViewHelper = new f(context, bVar);
        if (Build.VERSION.SDK_INT >= 17) {
            cn.jpush.android.e.g.a(TAG, "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
            reflectAddJsInterface();
        }
        this.mWebView.setWebChromeClient(new cn.jpush.android.f.a.a("JPushWeb", cn.jpush.android.f.a.b.class, this.pushPrograssBar, this.tvTitle));
        this.mWebView.setWebViewClient(new c(bVar, context));
        cn.jpush.android.f.a.b.setWebViewHelper(webViewHelper);
    }

    public void loadUrl(String str) {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void pause() {
        WebView webView = this.mWebView;
        if (webView != null && Build.VERSION.SDK_INT >= 11) {
            webView.onPause();
        }
    }

    public void resume() {
        WebView webView = this.mWebView;
        if (webView != null) {
            if (Build.VERSION.SDK_INT >= 11) {
                webView.onResume();
            }
            cn.jpush.android.f.a.b.setWebViewHelper(webViewHelper);
        }
    }

    public void showTitleBar() {
        RelativeLayout relativeLayout = this.rlTitleBar;
        if (relativeLayout != null && relativeLayout.getVisibility() == 8) {
            this.rlTitleBar.setVisibility(0);
            quitFullScreen();
            this.imgBtnBack.setOnClickListener(this.btnBackClickListener);
            WebView webView = this.mWebView;
            if (webView != null) {
                webView.postDelayed(new b(this), 1000L);
            }
        }
    }

    public boolean webviewCanGoBack() {
        WebView webView = this.mWebView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    public void webviewGoBack() {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.goBack();
        }
    }
}
