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
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0995k;
import com.alipay.sdk.util.C0998n;

/* renamed from: com.alipay.sdk.widget.p */
public class C1018p extends LinearLayout {

    /* renamed from: f */
    private static Handler f1115f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private ImageView f1116a;

    /* renamed from: b */
    private TextView f1117b;

    /* renamed from: c */
    private ImageView f1118c;

    /* renamed from: d */
    private ProgressBar f1119d;

    /* renamed from: e */
    private WebView f1120e;

    /* renamed from: g */
    private AbstractC1019a f1121g;

    /* renamed from: h */
    private AbstractC1020b f1122h;

    /* renamed from: i */
    private AbstractC1021c f1123i;

    /* renamed from: j */
    private final C0978a f1124j;

    /* renamed from: k */
    private View.OnClickListener f1125k;

    /* renamed from: l */
    private final float f1126l;

    /* renamed from: com.alipay.sdk.widget.p$a */
    public interface AbstractC1019a {
        /* renamed from: a */
        void mo12757a(C1018p pVar, String str);

        /* renamed from: a */
        boolean mo12761a(C1018p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult);
    }

    /* renamed from: com.alipay.sdk.widget.p$b */
    public interface AbstractC1020b {
        /* renamed from: a */
        boolean mo12759a(C1018p pVar, int i, String str, String str2);

        /* renamed from: a */
        boolean mo12760a(C1018p pVar, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: b */
        boolean mo12763b(C1018p pVar, String str);

        /* renamed from: c */
        boolean mo12764c(C1018p pVar, String str);
    }

    /* renamed from: com.alipay.sdk.widget.p$c */
    public interface AbstractC1021c {
        /* renamed from: a */
        void mo12756a(C1018p pVar);

        /* renamed from: b */
        void mo12762b(C1018p pVar);
    }

    public C1018p(Context context, C0978a aVar) {
        this(context, null, aVar);
    }

    public C1018p(Context context, AttributeSet attributeSet, C0978a aVar) {
        super(context, attributeSet);
        this.f1125k = new View$OnClickListenerC1022q(this);
        this.f1124j = aVar;
        this.f1126l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m1438a(context);
        m1441b(context);
        m1443c(context);
    }

    /* renamed from: a */
    private void m1438a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f1116a = new ImageView(context);
        this.f1116a.setOnClickListener(this.f1125k);
        this.f1116a.setScaleType(ImageView.ScaleType.CENTER);
        this.f1116a.setImageDrawable(C0995k.m1347a("iVBORw0KGgoAAAANSUhEUgAAAEgAAABIBAMAAACnw650AAAAFVBMVEUAAAARjusRkOkQjuoRkeoRj+oQjunya570AAAABnRSTlMAinWeSkk7CjRNAAAAZElEQVRIx+3MOw6AIBQF0YsrMDGx1obaLeGH/S9BQgkJ82rypp4ceTN1ilvyKizmZIAyU7FML0JVYig55BBAfQ2EU4V4CpZJ+2AiSj11C6rUoTannBpRn4W6xNQjLBSI2+TN0w/+3HT2wPClrQAAAABJRU5ErkJggg==", context));
        this.f1116a.setPadding(m1436a(12), 0, m1436a(12), 0);
        linearLayout.addView(this.f1116a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m1436a(1), m1436a(25)));
        this.f1117b = new TextView(context);
        this.f1117b.setTextColor(-15658735);
        this.f1117b.setTextSize(17.0f);
        this.f1117b.setMaxLines(1);
        this.f1117b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m1436a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f1117b, layoutParams);
        this.f1118c = new ImageView(context);
        this.f1118c.setOnClickListener(this.f1125k);
        this.f1118c.setScaleType(ImageView.ScaleType.CENTER);
        this.f1118c.setImageDrawable(C0995k.m1347a("iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAMAAABiM0N1AAAAmVBMVEUAAAARj+oQjuoRkOsVk/AQj+oRjuoQj+oSkO3///8Rj+kRj+oQkOsTk+whm/8Qj+oRj+oQj+oSkus2p/8QjuoQj+oQj+oQj+oQj+oRj+oTkuwRj+oQj+oRj+oRj+oSkOsSkO0ZlfMbk+8XnPgQj+oRj+oQj+oQj+sSj+sRkOoSkescqv8Rj+oQj+oSj+sXku4Rj+kQjuoQjumXGBCVAAAAMnRSTlMAxPtPF8ry7CoB9npbGwe6lm0wBODazb1+aSejm5GEYjcTDwvls6uJc0g/CdWfRCF20AXrk5QAAAJqSURBVFjD7ZfXmpswEIUFphmDCxi3talurGvm/R8uYSDe5FNBwlzsxf6XmvFBmiaZ/PCdWDk9CWn61OhHCMAaXfoRAth7wx6EkMXnWyrho4yg4bDpquI8Jy78Q7eoj9cmUFijsaLM0JsD9CD0uQAa9aNdPuCFvbA7B9t/Becap8Pu6Q/2jcyH81VHc/WCHDQZXwbvtUhQ61iDlqadncU6Rp31yGkZIzOAu7AjtPpYGREzq/pY5DRFHS1siyO6HfkOKTrMjdb2qevV4zosK7MbkFY2LmYk55hL6juCIFWMOI2KGzblmho3b18EIbxL1hs6r5m2Q2WaEElwS3NW4xh6ZZJuzTtUsBKT4G0h35s4y1mNgkNoS6TZ8SKBXTZQGBNYdPTozXGYKoyLAmOasttjThT4xT6Ch+2qIjRhV9Ja3NC87Kyo5We1vCNEMW1T+j1VLZ9UhE54Q1DL52r5piJ0YxdegvWlHOwTu76uKkJX+MOTHno4YFSEbHYdhViojsLrCTg/MKnhKWaEYzvkZFM8aOkPH7iTSvoFZKD7jGEJbarkRaxQyOeWvGVIbsji152jK7TbDgRzcIuz7SGj89BFU8d30TqWeDtrILxyTkD1IXfvmHseuU3lVHDz607bw0f3xDqejm5ncd0j8VDwfoibRy8RcgTkWHBvocbDbMlJsQAkGnAOHwGy90kLmQY1Wkob07/GaCNRIzdoWK7/+6y/XkLDJCcynOGFuUrKIMuCMonNr9VpSOQoIxBgJ0SacGbzZNy4ICrkscvU2fpElYz+U3sd+aQThjfVmjNa5i15kLcojM3Gz8kP34jf4VaV3X55gNEAAAAASUVORK5CYII=", context));
        this.f1118c.setPadding(m1436a(12), 0, m1436a(12), 0);
        linearLayout.addView(this.f1118c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m1436a(48)));
    }

    /* renamed from: b */
    private void m1441b(Context context) {
        this.f1119d = new ProgressBar(context, null, 16973855);
        this.f1119d.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f1119d.setMax(100);
        this.f1119d.setBackgroundColor(-218103809);
        addView(this.f1119d, new LinearLayout.LayoutParams(-1, m1436a(2)));
    }

    /* renamed from: c */
    private void m1443c(Context context) {
        this.f1120e = new WebView(context);
        this.f1120e.setVerticalScrollbarOverlay(true);
        mo12774a(this.f1120e, context);
        WebSettings settings = this.f1120e.getSettings();
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880);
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
            this.f1120e.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f1120e.removeJavascriptInterface("accessibility");
            this.f1120e.removeJavascriptInterface("accessibilityTraversal");
        } catch (Exception unused) {
        }
        addView(this.f1120e, new LinearLayout.LayoutParams(-1, -1));
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void mo12774a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        String packageName = context.getPackageName();
        String a = C0998n.m1361a(this.f1124j, context);
        webView.getSettings().setUserAgentString(userAgentString + " AlipaySDK(" + packageName + "/" + a + "/" + "15.7.4" + ")");
    }

    public void setChromeProxy(AbstractC1019a aVar) {
        this.f1121g = aVar;
        if (aVar == null) {
            this.f1120e.setWebChromeClient(null);
        } else {
            this.f1120e.setWebChromeClient(new C1024s(this));
        }
    }

    public void setWebClientProxy(AbstractC1020b bVar) {
        this.f1122h = bVar;
        if (bVar == null) {
            this.f1120e.setWebViewClient(null);
        } else {
            this.f1120e.setWebViewClient(new C1025t(this));
        }
    }

    public void setWebEventProxy(AbstractC1021c cVar) {
        this.f1123i = cVar;
    }

    public String getUrl() {
        return this.f1120e.getUrl();
    }

    /* renamed from: a */
    public void mo12775a(String str) {
        this.f1120e.loadUrl(str);
    }

    /* renamed from: a */
    public void mo12776a(String str, byte[] bArr) {
        this.f1120e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f1116a;
    }

    public TextView getTitle() {
        return this.f1117b;
    }

    public ImageView getRefreshButton() {
        return this.f1118c;
    }

    public ProgressBar getProgressbar() {
        return this.f1119d;
    }

    public WebView getWebView() {
        return this.f1120e;
    }

    /* renamed from: a */
    public void mo12773a() {
        removeAllViews();
        this.f1120e.removeAllViews();
        this.f1120e.setWebViewClient(null);
        this.f1120e.setWebChromeClient(null);
        this.f1120e.destroy();
    }

    /* renamed from: a */
    private int m1436a(int i) {
        return (int) (((float) i) * this.f1126l);
    }
}
