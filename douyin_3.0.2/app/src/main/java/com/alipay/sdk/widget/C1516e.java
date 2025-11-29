package com.alipay.sdk.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1495i;
import com.alipay.sdk.util.C1498l;
import java.lang.reflect.Method;

/* renamed from: com.alipay.sdk.widget.e */
/* loaded from: classes.dex */
public class C1516e extends LinearLayout {

    /* renamed from: g */
    private static Handler f10087g = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private ImageView f10088a;

    /* renamed from: b */
    private TextView f10089b;

    /* renamed from: c */
    private ImageView f10090c;

    /* renamed from: d */
    private ProgressBar f10091d;

    /* renamed from: e */
    private WebView f10092e;

    /* renamed from: f */
    private final C1522a f10093f;

    /* renamed from: h */
    private AbstractC1523b f10094h;

    /* renamed from: i */
    private AbstractC1524c f10095i;

    /* renamed from: j */
    private AbstractC1525d f10096j;

    /* renamed from: k */
    private final C1473a f10097k;

    /* renamed from: l */
    private View.OnClickListener f10098l;

    /* renamed from: m */
    private final float f10099m;

    /* renamed from: com.alipay.sdk.widget.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC1523b {
        /* renamed from: a */
        void mo28552a(C1516e eVar, String str);

        /* renamed from: a */
        boolean mo28551a(C1516e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    /* renamed from: com.alipay.sdk.widget.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC1524c {
        /* renamed from: a */
        boolean mo28550a(C1516e eVar, int i, String str, String str2);

        /* renamed from: a */
        boolean mo28549a(C1516e eVar, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: b */
        boolean mo28548b(C1516e eVar, String str);

        /* renamed from: c */
        boolean mo28547c(C1516e eVar, String str);

        /* renamed from: d */
        boolean mo28546d(C1516e eVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.e$d */
    /* loaded from: classes.dex */
    public interface AbstractC1525d {
        /* renamed from: a */
        void mo28545a(C1516e eVar);

        /* renamed from: b */
        void mo28544b(C1516e eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.widget.e$a */
    /* loaded from: classes.dex */
    public static final class C1522a {

        /* renamed from: a */
        private boolean f10107a;

        /* renamed from: b */
        private boolean f10108b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C1522a(boolean z, boolean z2) {
            this.f10107a = z;
            this.f10108b = z2;
        }
    }

    public C1516e(Context context, C1473a aVar, C1522a aVar2) {
        this(context, null, aVar, aVar2);
    }

    public C1516e(Context context, AttributeSet attributeSet, C1473a aVar, C1522a aVar2) {
        super(context, attributeSet);
        this.f10098l = new View.OnClickListener() { // from class: com.alipay.sdk.widget.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                AbstractC1525d dVar = C1516e.this.f10096j;
                if (dVar != null) {
                    view.setEnabled(false);
                    C1516e.f10087g.postDelayed(new Runnable() { // from class: com.alipay.sdk.widget.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            view.setEnabled(true);
                        }
                    }, 256L);
                    if (view == C1516e.this.f10088a) {
                        dVar.mo28545a(C1516e.this);
                    } else if (view == C1516e.this.f10090c) {
                        dVar.mo28544b(C1516e.this);
                    }
                }
            }
        };
        this.f10093f = aVar2 == null ? new C1522a(false, false) : aVar2;
        this.f10097k = aVar;
        this.f10099m = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m28568a(context);
        m28562b(context);
        m28560c(context);
    }

    /* renamed from: a */
    private void m28568a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.f10093f.f10107a ? 0 : 8);
        this.f10088a = new ImageView(context);
        this.f10088a.setOnClickListener(this.f10098l);
        this.f10088a.setScaleType(ImageView.ScaleType.CENTER);
        this.f10088a.setImageDrawable(C1495i.m28658a(C1495i.f10013a, context));
        this.f10088a.setPadding(m28569a(12), 0, m28569a(12), 0);
        linearLayout.addView(this.f10088a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m28569a(1), m28569a(25)));
        this.f10089b = new TextView(context);
        this.f10089b.setTextColor(-15658735);
        this.f10089b.setTextSize(17.0f);
        this.f10089b.setMaxLines(1);
        this.f10089b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m28569a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f10089b, layoutParams);
        this.f10090c = new ImageView(context);
        this.f10090c.setOnClickListener(this.f10098l);
        this.f10090c.setScaleType(ImageView.ScaleType.CENTER);
        this.f10090c.setImageDrawable(C1495i.m28658a(C1495i.f10014b, context));
        this.f10090c.setPadding(m28569a(12), 0, m28569a(12), 0);
        linearLayout.addView(this.f10090c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m28569a(48)));
    }

    /* renamed from: b */
    private void m28562b(Context context) {
        this.f10091d = new ProgressBar(context, null, 16973855);
        this.f10091d.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f10091d.setMax(100);
        this.f10091d.setBackgroundColor(-218103809);
        addView(this.f10091d, new LinearLayout.LayoutParams(-1, m28569a(2)));
    }

    /* renamed from: c */
    private void m28560c(final Context context) {
        this.f10092e = new WebView(context);
        this.f10092e.setVerticalScrollbarOverlay(true);
        m28567a(this.f10092e, context);
        WebSettings settings = this.f10092e.getSettings();
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880L);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setCacheMode(1);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(false);
        this.f10092e.setVerticalScrollbarOverlay(true);
        this.f10092e.setDownloadListener(new DownloadListener() { // from class: com.alipay.sdk.widget.e.2
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                } catch (Throwable unused) {
                }
            }
        });
        try {
            try {
                this.f10092e.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f10092e.removeJavascriptInterface("accessibility");
                this.f10092e.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        } catch (Exception unused2) {
            Method method = this.f10092e.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method != null) {
                method.invoke(this.f10092e, "searchBoxJavaBridge_");
                method.invoke(this.f10092e, "accessibility");
                method.invoke(this.f10092e, "accessibilityTraversal");
            }
        }
        AbstractC1508c.m28589a(this.f10092e);
        addView(this.f10092e, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    protected void m28567a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        WebSettings settings = webView.getSettings();
        settings.setUserAgentString(userAgentString + C1498l.m28623c(context));
    }

    public void setChromeProxy(AbstractC1523b bVar) {
        this.f10094h = bVar;
        if (bVar == null) {
            this.f10092e.setWebChromeClient(null);
        } else {
            this.f10092e.setWebChromeClient(new WebChromeClient() { // from class: com.alipay.sdk.widget.e.3
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    if (!C1516e.this.f10093f.f10108b) {
                        C1516e.this.f10091d.setVisibility(8);
                    } else if (i > 90) {
                        C1516e.this.f10091d.setVisibility(4);
                    } else {
                        if (C1516e.this.f10091d.getVisibility() == 4) {
                            C1516e.this.f10091d.setVisibility(0);
                        }
                        C1516e.this.f10091d.setProgress(i);
                    }
                }

                @Override // android.webkit.WebChromeClient
                public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                    return C1516e.this.f10094h.mo28551a(C1516e.this, str, str2, str3, jsPromptResult);
                }

                @Override // android.webkit.WebChromeClient
                public void onReceivedTitle(WebView webView, String str) {
                    C1516e.this.f10094h.mo28552a(C1516e.this, str);
                }
            });
        }
    }

    public void setWebClientProxy(AbstractC1524c cVar) {
        this.f10095i = cVar;
        if (cVar == null) {
            this.f10092e.setWebViewClient(null);
        } else {
            this.f10092e.setWebViewClient(new WebViewClient() { // from class: com.alipay.sdk.widget.e.4
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!C1516e.this.f10095i.mo28548b(C1516e.this, str)) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    if (!C1516e.this.f10095i.mo28547c(C1516e.this, str)) {
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (!C1516e.this.f10095i.mo28546d(C1516e.this, str)) {
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    if (!C1516e.this.f10095i.mo28550a(C1516e.this, i, str, str2)) {
                        super.onReceivedError(webView, i, str, str2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (!C1516e.this.f10095i.mo28549a(C1516e.this, sslErrorHandler, sslError)) {
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }
                }
            });
        }
    }

    public void setWebEventProxy(AbstractC1525d dVar) {
        this.f10096j = dVar;
    }

    public String getUrl() {
        return this.f10092e.getUrl();
    }

    /* renamed from: a */
    public void m28565a(String str) {
        this.f10092e.loadUrl(str);
        AbstractC1508c.m28589a(this.f10092e);
    }

    /* renamed from: a */
    public void m28564a(String str, byte[] bArr) {
        this.f10092e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f10088a;
    }

    public TextView getTitle() {
        return this.f10089b;
    }

    public ImageView getRefreshButton() {
        return this.f10090c;
    }

    public ProgressBar getProgressbar() {
        return this.f10091d;
    }

    public WebView getWebView() {
        return this.f10092e;
    }

    /* renamed from: a */
    public void m28570a() {
        removeAllViews();
        this.f10092e.removeAllViews();
        this.f10092e.setWebViewClient(null);
        this.f10092e.setWebChromeClient(null);
        this.f10092e.destroy();
    }

    /* renamed from: a */
    private int m28569a(int i) {
        return (int) (i * this.f10099m);
    }
}
