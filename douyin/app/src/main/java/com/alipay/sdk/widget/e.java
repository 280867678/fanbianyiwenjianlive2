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
import com.alipay.sdk.util.i;
import com.alipay.sdk.util.l;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class e extends LinearLayout {
    private static Handler A0 = new Handler(Looper.getMainLooper());
    private ImageView o0;
    private TextView p0;
    private ImageView q0;
    private ProgressBar r0;
    private WebView s0;
    private final C0121e t0;
    private f u0;
    private g v0;
    private h w0;
    private final c.a.b.i.a x0;
    private View.OnClickListener y0;
    private final float z0;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: com.alipay.sdk.widget.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0120a implements Runnable {
            final /* synthetic */ View o0;

            RunnableC0120a(View view) {
                this.o0 = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.setEnabled(true);
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h hVar = e.this.w0;
            if (hVar != null) {
                view.setEnabled(false);
                e.A0.postDelayed(new RunnableC0120a(view), 256L);
                if (view == e.this.o0) {
                    hVar.a(e.this);
                } else if (view == e.this.q0) {
                    hVar.b(e.this);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements DownloadListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f3222a;

        b(Context context) {
            this.f3222a = context;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                this.f3222a.startActivity(intent);
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends WebChromeClient {
        c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return e.this.u0.a(e.this, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (!e.this.t0.f3227b) {
                e.this.r0.setVisibility(8);
            } else if (i > 90) {
                e.this.r0.setVisibility(4);
            } else {
                if (e.this.r0.getVisibility() == 4) {
                    e.this.r0.setVisibility(0);
                }
                e.this.r0.setProgress(i);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            e.this.u0.c(e.this, str);
        }
    }

    /* loaded from: classes.dex */
    class d extends WebViewClient {
        d() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (!e.this.v0.b(e.this, str)) {
                super.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (!e.this.v0.a(e.this, str)) {
                super.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            if (!e.this.v0.a(e.this, i, str, str2)) {
                super.onReceivedError(webView, i, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (!e.this.v0.a(e.this, sslErrorHandler, sslError)) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!e.this.v0.d(e.this, str)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.widget.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0121e {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3226a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3227b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0121e(boolean z, boolean z2) {
            this.f3226a = z;
            this.f3227b = z2;
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        boolean a(e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult);

        void c(e eVar, String str);
    }

    /* loaded from: classes.dex */
    public interface g {
        boolean a(e eVar, int i, String str, String str2);

        boolean a(e eVar, SslErrorHandler sslErrorHandler, SslError sslError);

        boolean a(e eVar, String str);

        boolean b(e eVar, String str);

        boolean d(e eVar, String str);
    }

    /* loaded from: classes.dex */
    public interface h {
        void a(e eVar);

        void b(e eVar);
    }

    public e(Context context, c.a.b.i.a aVar, C0121e eVar) {
        this(context, null, aVar, eVar);
    }

    public ImageView getBackButton() {
        return this.o0;
    }

    public ProgressBar getProgressbar() {
        return this.r0;
    }

    public ImageView getRefreshButton() {
        return this.q0;
    }

    public TextView getTitle() {
        return this.p0;
    }

    public String getUrl() {
        return this.s0.getUrl();
    }

    public WebView getWebView() {
        return this.s0;
    }

    public void setChromeProxy(f fVar) {
        this.u0 = fVar;
        if (fVar == null) {
            this.s0.setWebChromeClient(null);
        } else {
            this.s0.setWebChromeClient(new c());
        }
    }

    public void setWebClientProxy(g gVar) {
        this.v0 = gVar;
        if (gVar == null) {
            this.s0.setWebViewClient(null);
        } else {
            this.s0.setWebViewClient(new d());
        }
    }

    public void setWebEventProxy(h hVar) {
        this.w0 = hVar;
    }

    public e(Context context, AttributeSet attributeSet, c.a.b.i.a aVar, C0121e eVar) {
        super(context, attributeSet);
        this.y0 = new a();
        this.t0 = eVar == null ? new C0121e(false, false) : eVar;
        this.x0 = aVar;
        this.z0 = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        a(context);
        b(context);
        c(context);
    }

    private void a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.t0.f3226a ? 0 : 8);
        this.o0 = new ImageView(context);
        this.o0.setOnClickListener(this.y0);
        this.o0.setScaleType(ImageView.ScaleType.CENTER);
        this.o0.setImageDrawable(i.a(i.f3197a, context));
        this.o0.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.o0, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(a(1), a(25)));
        this.p0 = new TextView(context);
        this.p0.setTextColor(-15658735);
        this.p0.setTextSize(17.0f);
        this.p0.setMaxLines(1);
        this.p0.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.p0, layoutParams);
        this.q0 = new ImageView(context);
        this.q0.setOnClickListener(this.y0);
        this.q0.setScaleType(ImageView.ScaleType.CENTER);
        this.q0.setImageDrawable(i.a(i.f3198b, context));
        this.q0.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.q0, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, a(48)));
    }

    private void c(Context context) {
        this.s0 = new WebView(context);
        this.s0.setVerticalScrollbarOverlay(true);
        a(this.s0, context);
        WebSettings settings = this.s0.getSettings();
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
        this.s0.setVerticalScrollbarOverlay(true);
        this.s0.setDownloadListener(new b(context));
        try {
            try {
                this.s0.removeJavascriptInterface("searchBoxJavaBridge_");
                this.s0.removeJavascriptInterface("accessibility");
                this.s0.removeJavascriptInterface("accessibilityTraversal");
            } catch (Exception unused) {
                Method method = this.s0.getClass().getMethod("removeJavascriptInterface", new Class[0]);
                if (method != null) {
                    method.invoke(this.s0, "searchBoxJavaBridge_");
                    method.invoke(this.s0, "accessibility");
                    method.invoke(this.s0, "accessibilityTraversal");
                }
            }
        } catch (Throwable unused2) {
        }
        com.alipay.sdk.widget.c.a(this.s0);
        addView(this.s0, new LinearLayout.LayoutParams(-1, -1));
    }

    private void b(Context context) {
        this.r0 = new ProgressBar(context, null, 16973855);
        this.r0.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.r0.setMax(100);
        this.r0.setBackgroundColor(-218103809);
        addView(this.r0, new LinearLayout.LayoutParams(-1, a(2)));
    }

    protected void a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        WebSettings settings = webView.getSettings();
        settings.setUserAgentString(userAgentString + l.c(context));
    }

    public void a(String str) {
        this.s0.loadUrl(str);
        com.alipay.sdk.widget.c.a(this.s0);
    }

    public void a(String str, byte[] bArr) {
        this.s0.postUrl(str, bArr);
    }

    public void a() {
        removeAllViews();
        this.s0.removeAllViews();
        this.s0.setWebViewClient(null);
        this.s0.setWebChromeClient(null);
        this.s0.destroy();
    }

    private int a(int i) {
        return (int) (i * this.z0);
    }
}
