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
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.util.C2622h;
import com.alipay.sdk.util.C2625k;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.reflect.Method;

/* renamed from: com.alipay.sdk.widget.e */
/* loaded from: classes.dex */
public class C2643e extends LinearLayout {

    /* renamed from: a */
    public static Handler f9009a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public ImageView f9010b;

    /* renamed from: c */
    public TextView f9011c;

    /* renamed from: d */
    public ImageView f9012d;

    /* renamed from: e */
    public ProgressBar f9013e;

    /* renamed from: f */
    public WebView f9014f;

    /* renamed from: g */
    public final C2649a f9015g;

    /* renamed from: h */
    public AbstractC2650b f9016h;

    /* renamed from: i */
    public AbstractC2651c f9017i;

    /* renamed from: j */
    public AbstractC2652d f9018j;

    /* renamed from: k */
    public final C2605a f9019k;

    /* renamed from: l */
    public View.OnClickListener f9020l;

    /* renamed from: m */
    public final float f9021m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.widget.e$a */
    /* loaded from: classes.dex */
    public static final class C2649a {

        /* renamed from: a */
        public boolean f9029a;

        /* renamed from: b */
        public boolean f9030b;

        public C2649a(boolean z, boolean z2) {
            this.f9029a = z;
            this.f9030b = z2;
        }
    }

    /* renamed from: com.alipay.sdk.widget.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC2650b {
        /* renamed from: a */
        boolean mo35335a(C2643e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult);

        /* renamed from: c */
        void mo35334c(C2643e eVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC2651c {
        /* renamed from: a */
        boolean mo35333a(C2643e eVar, int i, String str, String str2);

        /* renamed from: a */
        boolean mo35332a(C2643e eVar, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: a */
        boolean mo35331a(C2643e eVar, String str);

        /* renamed from: b */
        boolean mo35330b(C2643e eVar, String str);

        /* renamed from: d */
        boolean mo35329d(C2643e eVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.e$d */
    /* loaded from: classes.dex */
    public interface AbstractC2652d {
        /* renamed from: a */
        void mo35328a(C2643e eVar);

        /* renamed from: b */
        void mo35327b(C2643e eVar);
    }

    public C2643e(Context context, C2605a aVar, C2649a aVar2) {
        this(context, null, aVar, aVar2);
    }

    public ImageView getBackButton() {
        return this.f9010b;
    }

    public ProgressBar getProgressbar() {
        return this.f9013e;
    }

    public ImageView getRefreshButton() {
        return this.f9012d;
    }

    public TextView getTitle() {
        return this.f9011c;
    }

    public String getUrl() {
        return this.f9014f.getUrl();
    }

    public WebView getWebView() {
        return this.f9014f;
    }

    public void setChromeProxy(AbstractC2650b bVar) {
        this.f9016h = bVar;
        if (bVar == null) {
            this.f9014f.setWebChromeClient(null);
        } else {
            this.f9014f.setWebChromeClient(new WebChromeClient() { // from class: com.alipay.sdk.widget.e.3
                @Override // android.webkit.WebChromeClient
                public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                    return C2643e.this.f9016h.mo35335a(C2643e.this, str, str2, str3, jsPromptResult);
                }

                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    if (!C2643e.this.f9015g.f9030b) {
                        C2643e.this.f9013e.setVisibility(8);
                    } else if (i > 90) {
                        C2643e.this.f9013e.setVisibility(4);
                    } else {
                        if (C2643e.this.f9013e.getVisibility() == 4) {
                            C2643e.this.f9013e.setVisibility(0);
                        }
                        C2643e.this.f9013e.setProgress(i);
                    }
                }

                @Override // android.webkit.WebChromeClient
                public void onReceivedTitle(WebView webView, String str) {
                    C2643e.this.f9016h.mo35334c(C2643e.this, str);
                }
            });
        }
    }

    public void setWebClientProxy(AbstractC2651c cVar) {
        this.f9017i = cVar;
        if (cVar == null) {
            this.f9014f.setWebViewClient(null);
        } else {
            this.f9014f.setWebViewClient(new WebViewClient() { // from class: com.alipay.sdk.widget.e.4
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (!C2643e.this.f9017i.mo35330b(C2643e.this, str)) {
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    if (!C2643e.this.f9017i.mo35331a(C2643e.this, str)) {
                        super.onPageFinished(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    if (!C2643e.this.f9017i.mo35333a(C2643e.this, i, str, str2)) {
                        super.onReceivedError(webView, i, str, str2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (!C2643e.this.f9017i.mo35332a(C2643e.this, sslErrorHandler, sslError)) {
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!C2643e.this.f9017i.mo35329d(C2643e.this, str)) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    return true;
                }
            });
        }
    }

    public void setWebEventProxy(AbstractC2652d dVar) {
        this.f9018j = dVar;
    }

    public C2643e(Context context, AttributeSet attributeSet, C2605a aVar, C2649a aVar2) {
        super(context, attributeSet);
        this.f9020l = new View.OnClickListener() { // from class: com.alipay.sdk.widget.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                AbstractC2652d dVar = C2643e.this.f9018j;
                if (dVar != null) {
                    view.setEnabled(false);
                    C2643e.f9009a.postDelayed(new Runnable() { // from class: com.alipay.sdk.widget.e.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            view.setEnabled(true);
                        }
                    }, 256L);
                    if (view == C2643e.this.f9010b) {
                        dVar.mo35328a(C2643e.this);
                    } else if (view == C2643e.this.f9012d) {
                        dVar.mo35327b(C2643e.this);
                    }
                }
            }
        };
        this.f9015g = aVar2 == null ? new C2649a(false, false) : aVar2;
        this.f9019k = aVar;
        this.f9021m = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m35351a(context);
        m35345b(context);
        m35343c(context);
    }

    /* renamed from: a */
    public final void m35351a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.f9015g.f9029a ? 0 : 8);
        this.f9010b = new ImageView(context);
        this.f9010b.setOnClickListener(this.f9020l);
        this.f9010b.setScaleType(ImageView.ScaleType.CENTER);
        this.f9010b.setImageDrawable(C2622h.m35434a("iVBORw0KGgoAAAANSUhEUgAAAEgAAABIBAMAAACnw650AAAAFVBMVEUAAAARjusRkOkQjuoRkeoRj+oQjunya570AAAABnRSTlMAinWeSkk7CjRNAAAAZElEQVRIx+3MOw6AIBQF0YsrMDGx1obaLeGH/S9BQgkJ82rypp4ceTN1ilvyKizmZIAyU7FML0JVYig55BBAfQ2EU4V4CpZJ+2AiSj11C6rUoTannBpRn4W6xNQjLBSI2+TN0w/+3HT2wPClrQAAAABJRU5ErkJggg==", context));
        this.f9010b.setPadding(m35352a(12), 0, m35352a(12), 0);
        linearLayout.addView(this.f9010b, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m35352a(1), m35352a(25)));
        this.f9011c = new TextView(context);
        this.f9011c.setTextColor(-15658735);
        this.f9011c.setTextSize(17.0f);
        this.f9011c.setMaxLines(1);
        this.f9011c.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m35352a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f9011c, layoutParams);
        this.f9012d = new ImageView(context);
        this.f9012d.setOnClickListener(this.f9020l);
        this.f9012d.setScaleType(ImageView.ScaleType.CENTER);
        this.f9012d.setImageDrawable(C2622h.m35434a("iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAMAAABiM0N1AAAAmVBMVEUAAAARj+oQjuoRkOsVk/AQj+oRjuoQj+oSkO3///8Rj+kRj+oQkOsTk+whm/8Qj+oRj+oQj+oSkus2p/8QjuoQj+oQj+oQj+oQj+oRj+oTkuwRj+oQj+oRj+oRj+oSkOsSkO0ZlfMbk+8XnPgQj+oRj+oQj+oQj+sSj+sRkOoSkescqv8Rj+oQj+oSj+sXku4Rj+kQjuoQjumXGBCVAAAAMnRSTlMAxPtPF8ry7CoB9npbGwe6lm0wBODazb1+aSejm5GEYjcTDwvls6uJc0g/CdWfRCF20AXrk5QAAAJqSURBVFjD7ZfXmpswEIUFphmDCxi3talurGvm/R8uYSDe5FNBwlzsxf6XmvFBmiaZ/PCdWDk9CWn61OhHCMAaXfoRAth7wx6EkMXnWyrho4yg4bDpquI8Jy78Q7eoj9cmUFijsaLM0JsD9CD0uQAa9aNdPuCFvbA7B9t/Becap8Pu6Q/2jcyH81VHc/WCHDQZXwbvtUhQ61iDlqadncU6Rp31yGkZIzOAu7AjtPpYGREzq/pY5DRFHS1siyO6HfkOKTrMjdb2qevV4zosK7MbkFY2LmYk55hL6juCIFWMOI2KGzblmho3b18EIbxL1hs6r5m2Q2WaEElwS3NW4xh6ZZJuzTtUsBKT4G0h35s4y1mNgkNoS6TZ8SKBXTZQGBNYdPTozXGYKoyLAmOasttjThT4xT6Ch+2qIjRhV9Ja3NC87Kyo5We1vCNEMW1T+j1VLZ9UhE54Q1DL52r5piJ0YxdegvWlHOwTu76uKkJX+MOTHno4YFSEbHYdhViojsLrCTg/MKnhKWaEYzvkZFM8aOkPH7iTSvoFZKD7jGEJbarkRaxQyOeWvGVIbsji152jK7TbDgRzcIuz7SGj89BFU8d30TqWeDtrILxyTkD1IXfvmHseuU3lVHDz607bw0f3xDqejm5ncd0j8VDwfoibRy8RcgTkWHBvocbDbMlJsQAkGnAOHwGy90kLmQY1Wkob07/GaCNRIzdoWK7/+6y/XkLDJCcynOGFuUrKIMuCMonNr9VpSOQoIxBgJ0SacGbzZNy4ICrkscvU2fpElYz+U3sd+aQThjfVmjNa5i15kLcojM3Gz8kP34jf4VaV3X55gNEAAAAASUVORK5CYII=", context));
        this.f9012d.setPadding(m35352a(12), 0, m35352a(12), 0);
        linearLayout.addView(this.f9012d, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m35352a(48)));
    }

    /* renamed from: c */
    public final void m35343c(final Context context) {
        this.f9014f = new WebView(context);
        this.f9014f.setVerticalScrollbarOverlay(true);
        m35350a(this.f9014f, context);
        WebSettings settings = this.f9014f.getSettings();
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
        this.f9014f.setVerticalScrollbarOverlay(true);
        this.f9014f.setDownloadListener(new DownloadListener() { // from class: com.alipay.sdk.widget.e.2
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
                    context.startActivity(intent);
                } catch (Throwable unused) {
                }
            }
        });
        try {
            try {
                this.f9014f.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f9014f.removeJavascriptInterface("accessibility");
                this.f9014f.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        } catch (Exception unused2) {
            Method method = this.f9014f.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method != null) {
                method.invoke(this.f9014f, "searchBoxJavaBridge_");
                method.invoke(this.f9014f, "accessibility");
                method.invoke(this.f9014f, "accessibilityTraversal");
            }
        }
        AbstractC2635c.m35372a(this.f9014f);
        addView(this.f9014f, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: b */
    public final void m35345b(Context context) {
        this.f9013e = new ProgressBar(context, null, 16973855);
        this.f9013e.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f9013e.setMax(100);
        this.f9013e.setBackgroundColor(-218103809);
        addView(this.f9013e, new LinearLayout.LayoutParams(-1, m35352a(2)));
    }

    /* renamed from: a */
    public void m35350a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        WebSettings settings = webView.getSettings();
        settings.setUserAgentString(userAgentString + C2625k.m35402c(context));
    }

    /* renamed from: a */
    public void m35348a(String str) {
        this.f9014f.loadUrl(str);
        AbstractC2635c.m35372a(this.f9014f);
    }

    /* renamed from: a */
    public void m35347a(String str, byte[] bArr) {
        this.f9014f.postUrl(str, bArr);
    }

    /* renamed from: a */
    public void m35353a() {
        removeAllViews();
        this.f9014f.removeAllViews();
        this.f9014f.setWebViewClient(null);
        this.f9014f.setWebChromeClient(null);
        this.f9014f.destroy();
    }

    /* renamed from: a */
    public final int m35352a(int i) {
        return (int) (i * this.f9021m);
    }
}
