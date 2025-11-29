package com.alipay.sdk.widget;

import android.content.Context;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1049k;
import com.alipay.sdk.util.C1052n;

/* renamed from: com.alipay.sdk.widget.p */
/* loaded from: classes.dex */
public class C1072p extends LinearLayout {

    /* renamed from: f */
    private static Handler f727f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private ImageView f728a;

    /* renamed from: b */
    private TextView f729b;

    /* renamed from: c */
    private ImageView f730c;

    /* renamed from: d */
    private ProgressBar f731d;

    /* renamed from: e */
    private WebView f732e;

    /* renamed from: g */
    private AbstractC1073a f733g;

    /* renamed from: h */
    private AbstractC1074b f734h;

    /* renamed from: i */
    private AbstractC1075c f735i;

    /* renamed from: j */
    private final C1031a f736j;

    /* renamed from: k */
    private View.OnClickListener f737k;

    /* renamed from: l */
    private final float f738l;

    /* renamed from: com.alipay.sdk.widget.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC1073a {
        /* renamed from: a */
        void mo2031a(C1072p pVar, String str);

        /* renamed from: a */
        boolean mo2030a(C1072p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    /* renamed from: com.alipay.sdk.widget.p$b */
    /* loaded from: classes.dex */
    public interface AbstractC1074b {
        /* renamed from: a */
        boolean mo2029a(C1072p pVar, int i, String str, String str2);

        /* renamed from: a */
        boolean mo2028a(C1072p pVar, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: b */
        boolean mo2027b(C1072p pVar, String str);

        /* renamed from: c */
        boolean mo2026c(C1072p pVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.p$c */
    /* loaded from: classes.dex */
    public interface AbstractC1075c {
        /* renamed from: a */
        void mo2025a(C1072p pVar);

        /* renamed from: b */
        void mo2024b(C1072p pVar);
    }

    public C1072p(Context context, C1031a aVar) {
        this(context, null, aVar);
    }

    public C1072p(Context context, AttributeSet attributeSet, C1031a aVar) {
        super(context, attributeSet);
        this.f737k = new View$OnClickListenerC1076q(this);
        this.f736j = aVar;
        this.f738l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m2044a(context);
        m2038b(context);
        m2036c(context);
    }

    /* renamed from: a */
    private void m2044a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f728a = new ImageView(context);
        this.f728a.setOnClickListener(this.f737k);
        this.f728a.setScaleType(ImageView.ScaleType.CENTER);
        this.f728a.setImageDrawable(C1049k.m2125a(C1049k.f656a, context));
        this.f728a.setPadding(m2045a(12), 0, m2045a(12), 0);
        linearLayout.addView(this.f728a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m2045a(1), m2045a(25)));
        this.f729b = new TextView(context);
        this.f729b.setTextColor(-15658735);
        this.f729b.setTextSize(17.0f);
        this.f729b.setMaxLines(1);
        this.f729b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m2045a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f729b, layoutParams);
        this.f730c = new ImageView(context);
        this.f730c.setOnClickListener(this.f737k);
        this.f730c.setScaleType(ImageView.ScaleType.CENTER);
        this.f730c.setImageDrawable(C1049k.m2125a(C1049k.f657b, context));
        this.f730c.setPadding(m2045a(12), 0, m2045a(12), 0);
        linearLayout.addView(this.f730c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m2045a(48)));
    }

    /* renamed from: b */
    private void m2038b(Context context) {
        this.f731d = new ProgressBar(context, null, 16973855);
        this.f731d.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f731d.setMax(100);
        this.f731d.setBackgroundColor(-218103809);
        addView(this.f731d, new LinearLayout.LayoutParams(-1, m2045a(2)));
    }

    /* renamed from: c */
    private void m2036c(Context context) {
        this.f732e = new WebView(context);
        this.f732e.setVerticalScrollbarOverlay(true);
        m2043a(this.f732e, context);
        WebSettings settings = this.f732e.getSettings();
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880L);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        try {
            this.f732e.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f732e.removeJavascriptInterface("accessibility");
            this.f732e.removeJavascriptInterface("accessibilityTraversal");
        } catch (Exception unused) {
        }
        addView(this.f732e, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    protected void m2043a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String packageName = context.getPackageName();
        String a = C1052n.m2111a(this.f736j, context);
        webView.getSettings().setUserAgentString(userAgentString + " AlipaySDK(" + packageName + "/" + a + "/15.7.4)");
    }

    public void setChromeProxy(AbstractC1073a aVar) {
        this.f733g = aVar;
        if (aVar == null) {
            this.f732e.setWebChromeClient(null);
        } else {
            this.f732e.setWebChromeClient(new C1078s(this));
        }
    }

    public void setWebClientProxy(AbstractC1074b bVar) {
        this.f734h = bVar;
        if (bVar == null) {
            this.f732e.setWebViewClient(null);
        } else {
            this.f732e.setWebViewClient(new C1079t(this));
        }
    }

    public void setWebEventProxy(AbstractC1075c cVar) {
        this.f735i = cVar;
    }

    public String getUrl() {
        return this.f732e.getUrl();
    }

    /* renamed from: a */
    public void m2041a(String str) {
        this.f732e.loadUrl(str);
    }

    /* renamed from: a */
    public void m2040a(String str, byte[] bArr) {
        this.f732e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f728a;
    }

    public TextView getTitle() {
        return this.f729b;
    }

    public ImageView getRefreshButton() {
        return this.f730c;
    }

    public ProgressBar getProgressbar() {
        return this.f731d;
    }

    public WebView getWebView() {
        return this.f732e;
    }

    /* renamed from: a */
    public void m2046a() {
        removeAllViews();
        this.f732e.removeAllViews();
        this.f732e.setWebViewClient(null);
        this.f732e.setWebChromeClient(null);
        this.f732e.destroy();
    }

    /* renamed from: a */
    private int m2045a(int i) {
        return (int) (i * this.f738l);
    }
}
