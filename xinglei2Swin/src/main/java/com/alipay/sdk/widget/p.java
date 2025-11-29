package com.alipay.sdk.widget;

import android.content.Context;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alipay.sdk.util.k;
import com.alipay.sdk.util.n;

public class p extends LinearLayout {
    private static Handler f = new Handler(Looper.getMainLooper());
    private ImageView a;
    private TextView b;
    private ImageView c;
    private ProgressBar d;
    private WebView e;
    private a g;
    private b h;
    private c i;
    private final com.alipay.sdk.sys.a j;
    private OnClickListener k;
    private final float l;

    public interface a {
        void a(p pVar, String str);

        boolean a(p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    public interface b {
        boolean a(p pVar, int i, String str, String str2);

        boolean a(p pVar, SslErrorHandler sslErrorHandler, SslError sslError);

        boolean b(p pVar, String str);

        boolean c(p pVar, String str);
    }

    public interface c {
        void a(p pVar);

        void b(p pVar);
    }

    public p(Context context, com.alipay.sdk.sys.a aVar) {
        this(context, null, aVar);
    }

    public p(Context context, AttributeSet attributeSet, com.alipay.sdk.sys.a aVar) {
        super(context, attributeSet);
        this.k = new q(this);
        this.j = aVar;
        this.l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        a(context);
        b(context);
        c(context);
    }

    private void a(Context context) {
        View linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.a = new ImageView(context);
        this.a.setOnClickListener(this.k);
        this.a.setScaleType(ScaleType.CENTER);
        this.a.setImageDrawable(k.a(k.a, context));
        this.a.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.a, new LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LayoutParams(a(1), a(25)));
        this.b = new TextView(context);
        this.b.setTextColor(-15658735);
        this.b.setTextSize(17.0f);
        this.b.setMaxLines(1);
        this.b.setEllipsize(TruncateAt.END);
        ViewGroup.LayoutParams layoutParams = new LayoutParams(-1, -2);
        layoutParams.setMargins(a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.b, layoutParams);
        this.c = new ImageView(context);
        this.c.setOnClickListener(this.k);
        this.c.setScaleType(ScaleType.CENTER);
        this.c.setImageDrawable(k.a(k.b, context));
        this.c.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.c, new LayoutParams(-2, -2));
        addView(linearLayout, new LayoutParams(-1, a(48)));
    }

    private void b(Context context) {
        this.d = new ProgressBar(context, null, 16973855);
        this.d.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.d.setMax(100);
        this.d.setBackgroundColor(-218103809);
        addView(this.d, new LayoutParams(-1, a(2)));
    }

    private void c(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = new android.webkit.WebView;
        r0.<init>(r5);
        r4.e = r0;
        r0 = r4.e;
        r1 = 1;
        r0.setVerticalScrollbarOverlay(r1);
        r0 = r4.e;
        r4.a(r0, r5);
        r0 = r4.e;
        r0 = r0.getSettings();
        r0.setUseWideViewPort(r1);
        r2 = 5242880; // 0x500000 float:7.34684E-39 double:2.590327E-317;
        r0.setAppCacheMaxSize(r2);
        r5 = r5.getCacheDir();
        r5 = r5.getAbsolutePath();
        r0.setAppCachePath(r5);
        r0.setAllowFileAccess(r1);
        r0.setAppCacheEnabled(r1);
        r0.setJavaScriptEnabled(r1);
        r5 = -1;
        r0.setCacheMode(r5);
        r0.setSupportMultipleWindows(r1);
        r0.setJavaScriptEnabled(r1);
        r2 = 0;
        r0.setSavePassword(r2);
        r0.setJavaScriptCanOpenWindowsAutomatically(r1);
        r0.setDomStorageEnabled(r1);
        r0 = r4.e;	 Catch:{ Exception -> 0x005e }
        r1 = "searchBoxJavaBridge_";	 Catch:{ Exception -> 0x005e }
        r0.removeJavascriptInterface(r1);	 Catch:{ Exception -> 0x005e }
        r0 = r4.e;	 Catch:{ Exception -> 0x005e }
        r1 = "accessibility";	 Catch:{ Exception -> 0x005e }
        r0.removeJavascriptInterface(r1);	 Catch:{ Exception -> 0x005e }
        r0 = r4.e;	 Catch:{ Exception -> 0x005e }
        r1 = "accessibilityTraversal";	 Catch:{ Exception -> 0x005e }
        r0.removeJavascriptInterface(r1);	 Catch:{ Exception -> 0x005e }
    L_0x005e:
        r0 = new android.widget.LinearLayout$LayoutParams;
        r0.<init>(r5, r5);
        r5 = r4.e;
        r4.addView(r5, r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.p.c(android.content.Context):void");
    }

    protected void a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String packageName = context.getPackageName();
        context = n.a(this.j, context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(userAgentString);
        stringBuilder.append(" AlipaySDK(");
        stringBuilder.append(packageName);
        userAgentString = "/";
        stringBuilder.append(userAgentString);
        stringBuilder.append(context);
        stringBuilder.append(userAgentString);
        stringBuilder.append("15.7.4");
        stringBuilder.append(")");
        webView.getSettings().setUserAgentString(stringBuilder.toString());
    }

    public void setChromeProxy(a aVar) {
        this.g = aVar;
        if (aVar == null) {
            this.e.setWebChromeClient(null);
        } else {
            this.e.setWebChromeClient(new s(this));
        }
    }

    public void setWebClientProxy(b bVar) {
        this.h = bVar;
        if (bVar == null) {
            this.e.setWebViewClient(null);
        } else {
            this.e.setWebViewClient(new t(this));
        }
    }

    public void setWebEventProxy(c cVar) {
        this.i = cVar;
    }

    public String getUrl() {
        return this.e.getUrl();
    }

    public void a(String str) {
        this.e.loadUrl(str);
    }

    public void a(String str, byte[] bArr) {
        this.e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.a;
    }

    public TextView getTitle() {
        return this.b;
    }

    public ImageView getRefreshButton() {
        return this.c;
    }

    public ProgressBar getProgressbar() {
        return this.d;
    }

    public WebView getWebView() {
        return this.e;
    }

    public void a() {
        removeAllViews();
        this.e.removeAllViews();
        this.e.setWebViewClient(null);
        this.e.setWebChromeClient(null);
        this.e.destroy();
    }

    private int a(int i) {
        return (int) (((float) i) * this.l);
    }
}
