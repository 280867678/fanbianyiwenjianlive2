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
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2796l;
import com.alipay.sdk.util.C2799o;

/* renamed from: com.alipay.sdk.widget.p */
/* loaded from: classes2.dex */
public class C2819p extends LinearLayout {

    /* renamed from: f */
    private static Handler f5842f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private ImageView f5843a;

    /* renamed from: b */
    private TextView f5844b;

    /* renamed from: c */
    private ImageView f5845c;

    /* renamed from: d */
    private ProgressBar f5846d;

    /* renamed from: e */
    private WebView f5847e;

    /* renamed from: g */
    private AbstractC2820a f5848g;

    /* renamed from: h */
    private AbstractC2821b f5849h;

    /* renamed from: i */
    private AbstractC2822c f5850i;

    /* renamed from: j */
    private final C2773a f5851j;

    /* renamed from: k */
    private View.OnClickListener f5852k;

    /* renamed from: l */
    private final float f5853l;

    /* renamed from: com.alipay.sdk.widget.p$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2820a {
        /* renamed from: a */
        void mo66453a(C2819p pVar, String str);

        /* renamed from: a */
        boolean mo66452a(C2819p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    /* renamed from: com.alipay.sdk.widget.p$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2821b {
        /* renamed from: a */
        boolean mo66451a(C2819p pVar, int i, String str, String str2);

        /* renamed from: a */
        boolean mo66450a(C2819p pVar, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: b */
        boolean mo66449b(C2819p pVar, String str);

        /* renamed from: c */
        boolean mo66448c(C2819p pVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.p$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2822c {
        /* renamed from: a */
        void mo66447a(C2819p pVar);

        /* renamed from: b */
        void mo66446b(C2819p pVar);
    }

    public C2819p(Context context, C2773a aVar) {
        this(context, null, aVar);
    }

    public C2819p(Context context, AttributeSet attributeSet, C2773a aVar) {
        super(context, attributeSet);
        this.f5852k = new View$OnClickListenerC2823q(this);
        this.f5851j = aVar;
        this.f5853l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m66466a(context);
        m66460b(context);
        m66458c(context);
    }

    /* renamed from: a */
    private void m66466a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f5843a = new ImageView(context);
        this.f5843a.setOnClickListener(this.f5852k);
        this.f5843a.setScaleType(ImageView.ScaleType.CENTER);
        this.f5843a.setImageDrawable(C2796l.m66547a(C2796l.f5771a, context));
        this.f5843a.setPadding(m66467a(12), 0, m66467a(12), 0);
        linearLayout.addView(this.f5843a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m66467a(1), m66467a(25)));
        this.f5844b = new TextView(context);
        this.f5844b.setTextColor(-15658735);
        this.f5844b.setTextSize(17.0f);
        this.f5844b.setMaxLines(1);
        this.f5844b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m66467a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f5844b, layoutParams);
        this.f5845c = new ImageView(context);
        this.f5845c.setOnClickListener(this.f5852k);
        this.f5845c.setScaleType(ImageView.ScaleType.CENTER);
        this.f5845c.setImageDrawable(C2796l.m66547a(C2796l.f5772b, context));
        this.f5845c.setPadding(m66467a(12), 0, m66467a(12), 0);
        linearLayout.addView(this.f5845c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m66467a(48)));
    }

    /* renamed from: b */
    private void m66460b(Context context) {
        this.f5846d = new ProgressBar(context, null, 16973855);
        this.f5846d.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f5846d.setMax(100);
        this.f5846d.setBackgroundColor(-218103809);
        addView(this.f5846d, new LinearLayout.LayoutParams(-1, m66467a(2)));
    }

    /* renamed from: c */
    private void m66458c(Context context) {
        this.f5847e = new WebView(context);
        this.f5847e.setVerticalScrollbarOverlay(true);
        m66465a(this.f5847e, context);
        WebSettings settings = this.f5847e.getSettings();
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
            this.f5847e.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f5847e.removeJavascriptInterface("accessibility");
            this.f5847e.removeJavascriptInterface("accessibilityTraversal");
        } catch (Exception unused) {
        }
        addView(this.f5847e, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    protected void m66465a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String packageName = context.getPackageName();
        String a = C2799o.m66533a(this.f5851j, context);
        webView.getSettings().setUserAgentString(userAgentString + " AlipaySDK(" + packageName + "/" + a + "/15.7.4)");
    }

    public void setChromeProxy(AbstractC2820a aVar) {
        this.f5848g = aVar;
        if (aVar == null) {
            this.f5847e.setWebChromeClient(null);
        } else {
            this.f5847e.setWebChromeClient(new C2825s(this));
        }
    }

    public void setWebClientProxy(AbstractC2821b bVar) {
        this.f5849h = bVar;
        if (bVar == null) {
            this.f5847e.setWebViewClient(null);
        } else {
            this.f5847e.setWebViewClient(new C2826t(this));
        }
    }

    public void setWebEventProxy(AbstractC2822c cVar) {
        this.f5850i = cVar;
    }

    public String getUrl() {
        return this.f5847e.getUrl();
    }

    /* renamed from: a */
    public void m66463a(String str) {
        this.f5847e.loadUrl(str);
    }

    /* renamed from: a */
    public void m66462a(String str, byte[] bArr) {
        this.f5847e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f5843a;
    }

    public TextView getTitle() {
        return this.f5844b;
    }

    public ImageView getRefreshButton() {
        return this.f5845c;
    }

    public ProgressBar getProgressbar() {
        return this.f5846d;
    }

    public WebView getWebView() {
        return this.f5847e;
    }

    /* renamed from: a */
    public void m66468a() {
        removeAllViews();
        this.f5847e.removeAllViews();
        this.f5847e.setWebViewClient(null);
        this.f5847e.setWebChromeClient(null);
        this.f5847e.destroy();
    }

    /* renamed from: a */
    private int m66467a(int i) {
        return (int) (i * this.f5853l);
    }
}
