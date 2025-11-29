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
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1707i;
import com.alipay.sdk.util.C1710l;
import java.lang.reflect.Method;

/* renamed from: com.alipay.sdk.widget.e */
/* loaded from: classes.dex */
public class C1728e extends LinearLayout {

    /* renamed from: g */
    private static Handler f11617g = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private ImageView f11618a;

    /* renamed from: b */
    private TextView f11619b;

    /* renamed from: c */
    private ImageView f11620c;

    /* renamed from: d */
    private ProgressBar f11621d;

    /* renamed from: e */
    private WebView f11622e;

    /* renamed from: f */
    private final C1734a f11623f;

    /* renamed from: h */
    private AbstractC1735b f11624h;

    /* renamed from: i */
    private AbstractC1736c f11625i;

    /* renamed from: j */
    private AbstractC1737d f11626j;

    /* renamed from: k */
    private final C1685a f11627k;

    /* renamed from: l */
    private View.OnClickListener f11628l;

    /* renamed from: m */
    private final float f11629m;

    /* renamed from: com.alipay.sdk.widget.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC1735b {
        /* renamed from: a */
        void mo32396a(C1728e eVar, String str);

        /* renamed from: a */
        boolean mo32395a(C1728e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    /* renamed from: com.alipay.sdk.widget.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC1736c {
        /* renamed from: a */
        boolean mo32394a(C1728e eVar, int i, String str, String str2);

        /* renamed from: a */
        boolean mo32393a(C1728e eVar, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: b */
        boolean mo32392b(C1728e eVar, String str);

        /* renamed from: c */
        boolean mo32391c(C1728e eVar, String str);

        /* renamed from: d */
        boolean mo32390d(C1728e eVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.e$d */
    /* loaded from: classes.dex */
    public interface AbstractC1737d {
        /* renamed from: a */
        void mo32389a(C1728e eVar);

        /* renamed from: b */
        void mo32388b(C1728e eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.widget.e$a */
    /* loaded from: classes.dex */
    public static final class C1734a {

        /* renamed from: a */
        private boolean f11637a;

        /* renamed from: b */
        private boolean f11638b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C1734a(boolean z, boolean z2) {
            this.f11637a = z;
            this.f11638b = z2;
        }
    }

    public C1728e(Context context, C1685a aVar, C1734a aVar2) {
        this(context, null, aVar, aVar2);
    }

    public C1728e(Context context, AttributeSet attributeSet, C1685a aVar, C1734a aVar2) {
        super(context, attributeSet);
        this.f11628l = new View.OnClickListener() { // from class: com.alipay.sdk.widget.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                AbstractC1737d dVar = C1728e.this.f11626j;
                if (dVar != null) {
                    view.setEnabled(false);
                    C1728e.f11617g.postDelayed(new Runnable() { // from class: com.alipay.sdk.widget.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            view.setEnabled(true);
                        }
                    }, 256L);
                    if (view == C1728e.this.f11618a) {
                        dVar.mo32389a(C1728e.this);
                    } else if (view == C1728e.this.f11620c) {
                        dVar.mo32388b(C1728e.this);
                    }
                }
            }
        };
        this.f11623f = aVar2 == null ? new C1734a(false, false) : aVar2;
        this.f11627k = aVar;
        this.f11629m = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m32412a(context);
        m32406b(context);
        m32404c(context);
    }

    /* renamed from: a */
    private void m32412a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.f11623f.f11637a ? 0 : 8);
        this.f11618a = new ImageView(context);
        this.f11618a.setOnClickListener(this.f11628l);
        this.f11618a.setScaleType(ImageView.ScaleType.CENTER);
        this.f11618a.setImageDrawable(C1707i.m32502a(C1707i.f11543a, context));
        this.f11618a.setPadding(m32413a(12), 0, m32413a(12), 0);
        linearLayout.addView(this.f11618a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m32413a(1), m32413a(25)));
        this.f11619b = new TextView(context);
        this.f11619b.setTextColor(-15658735);
        this.f11619b.setTextSize(17.0f);
        this.f11619b.setMaxLines(1);
        this.f11619b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m32413a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f11619b, layoutParams);
        this.f11620c = new ImageView(context);
        this.f11620c.setOnClickListener(this.f11628l);
        this.f11620c.setScaleType(ImageView.ScaleType.CENTER);
        this.f11620c.setImageDrawable(C1707i.m32502a(C1707i.f11544b, context));
        this.f11620c.setPadding(m32413a(12), 0, m32413a(12), 0);
        linearLayout.addView(this.f11620c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m32413a(48)));
    }

    /* renamed from: b */
    private void m32406b(Context context) {
        this.f11621d = new ProgressBar(context, null, 16973855);
        this.f11621d.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f11621d.setMax(100);
        this.f11621d.setBackgroundColor(-218103809);
        addView(this.f11621d, new LinearLayout.LayoutParams(-1, m32413a(2)));
    }

    /* renamed from: c */
    private void m32404c(final Context context) {
        this.f11622e = new WebView(context);
        this.f11622e.setVerticalScrollbarOverlay(true);
        m32411a(this.f11622e, context);
        WebSettings settings = this.f11622e.getSettings();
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
        this.f11622e.setVerticalScrollbarOverlay(true);
        this.f11622e.setDownloadListener(new DownloadListener() { // from class: com.alipay.sdk.widget.e.2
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
                this.f11622e.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f11622e.removeJavascriptInterface("accessibility");
                this.f11622e.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        } catch (Exception unused2) {
            Method method = this.f11622e.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method != null) {
                method.invoke(this.f11622e, "searchBoxJavaBridge_");
                method.invoke(this.f11622e, "accessibility");
                method.invoke(this.f11622e, "accessibilityTraversal");
            }
        }
        AbstractC1720c.m32433a(this.f11622e);
        addView(this.f11622e, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    protected void m32411a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        WebSettings settings = webView.getSettings();
        settings.setUserAgentString(userAgentString + C1710l.m32467c(context));
    }

    public void setChromeProxy(AbstractC1735b bVar) {
        this.f11624h = bVar;
        if (bVar == null) {
            this.f11622e.setWebChromeClient(null);
        } else {
            this.f11622e.setWebChromeClient(new WebChromeClient() { // from class: com.alipay.sdk.widget.e.3
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    if (!C1728e.this.f11623f.f11638b) {
                        C1728e.this.f11621d.setVisibility(8);
                    } else if (i > 90) {
                        C1728e.this.f11621d.setVisibility(4);
                    } else {
                        if (C1728e.this.f11621d.getVisibility() == 4) {
                            C1728e.this.f11621d.setVisibility(0);
                        }
                        C1728e.this.f11621d.setProgress(i);
                    }
                }

                @Override // android.webkit.WebChromeClient
                public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                    return C1728e.this.f11624h.mo32395a(C1728e.this, str, str2, str3, jsPromptResult);
                }

                @Override // android.webkit.WebChromeClient
                public void onReceivedTitle(WebView webView, String str) {
                    C1728e.this.f11624h.mo32396a(C1728e.this, str);
                }
            });
        }
    }

    public void setWebClientProxy(AbstractC1736c cVar) {
        this.f11625i = cVar;
        if (cVar == null) {
            this.f11622e.setWebViewClient(null);
        } else {
            this.f11622e.setWebViewClient(new WebViewClient() { // from class: com.alipay.sdk.widget.e.4
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!C1728e.this.f11625i.mo32392b(C1728e.this, str)) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    if (!C1728e.this.f11625i.mo32391c(C1728e.this, str)) {
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (!C1728e.this.f11625i.mo32390d(C1728e.this, str)) {
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    if (!C1728e.this.f11625i.mo32394a(C1728e.this, i, str, str2)) {
                        super.onReceivedError(webView, i, str, str2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (!C1728e.this.f11625i.mo32393a(C1728e.this, sslErrorHandler, sslError)) {
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }
                }
            });
        }
    }

    public void setWebEventProxy(AbstractC1737d dVar) {
        this.f11626j = dVar;
    }

    public String getUrl() {
        return this.f11622e.getUrl();
    }

    /* renamed from: a */
    public void m32409a(String str) {
        this.f11622e.loadUrl(str);
        AbstractC1720c.m32433a(this.f11622e);
    }

    /* renamed from: a */
    public void m32408a(String str, byte[] bArr) {
        this.f11622e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f11618a;
    }

    public TextView getTitle() {
        return this.f11619b;
    }

    public ImageView getRefreshButton() {
        return this.f11620c;
    }

    public ProgressBar getProgressbar() {
        return this.f11621d;
    }

    public WebView getWebView() {
        return this.f11622e;
    }

    /* renamed from: a */
    public void m32414a() {
        removeAllViews();
        this.f11622e.removeAllViews();
        this.f11622e.setWebViewClient(null);
        this.f11622e.setWebChromeClient(null);
        this.f11622e.destroy();
    }

    /* renamed from: a */
    private int m32413a(int i) {
        return (int) (i * this.f11629m);
    }
}
