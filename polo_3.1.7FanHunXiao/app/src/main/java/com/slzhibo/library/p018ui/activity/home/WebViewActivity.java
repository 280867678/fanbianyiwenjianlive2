package com.slzhibo.library.p018ui.activity.home;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebView;
import org.json.JSONException;
import org.json.JSONObject;
import p067e.p099b.p100a.p102b.LogUtils;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p316h.p317a.p318a.C4862g0;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity */
/* loaded from: classes2.dex */
public class WebViewActivity extends BaseActivity {

    /* renamed from: n */
    public ProgressBar f4766n;

    /* renamed from: o */
    public FrameLayout f4767o;

    /* renamed from: p */
    public FrameLayout f4768p;

    /* renamed from: q */
    public ImageView f4769q;

    /* renamed from: r */
    public ImageView f4770r;

    /* renamed from: s */
    public TextView f4771s;

    /* renamed from: t */
    public Html5WebView f4772t;

    /* renamed from: u */
    public String f4773u;

    /* renamed from: v */
    public boolean f4774v = false;

    /* renamed from: w */
    public volatile boolean f4775w = false;

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2000a implements View.OnClickListener {
        public View$OnClickListenerC2000a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewActivity.this.onBackPressed();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2001b implements View.OnClickListener {
        public View$OnClickListenerC2001b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewActivity.this.m18238k0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$c */
    /* loaded from: classes2.dex */
    public class C2002c extends SimpleRxObserver<H5WebDataEntity> {
        public C2002c() {
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                WebViewActivity.this.f4772t.m14372a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$d */
    /* loaded from: classes2.dex */
    public class C2003d extends ServerResultFunction<H5WebDataEntity> {
        public C2003d(WebViewActivity webViewActivity) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$e */
    /* loaded from: classes2.dex */
    public class RunnableC2004e implements Runnable {
        public RunnableC2004e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WebViewActivity.this.f4772t != null) {
                WebViewActivity.this.f4772t.clearHistory();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$f */
    /* loaded from: classes2.dex */
    public class C2005f extends Html5WebView.C2839a {
        public C2005f() {
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WebViewActivity.this.f4766n.setProgress(i);
        }

        public /* synthetic */ C2005f(WebViewActivity webViewActivity, View$OnClickListenerC2000a aVar) {
            this();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.WebViewActivity$g */
    /* loaded from: classes2.dex */
    public class C2006g extends Html5WebView.C2840b {
        public C2006g() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewActivity.this.f4775w) {
                WebViewActivity.this.m18241j0();
                return;
            }
            WebViewActivity.this.f4775w = false;
            WebViewActivity.this.m18240k(2);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewActivity.this.f4775w = false;
            WebViewActivity.this.m18240k(1);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                WebViewActivity.this.m18241j0();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.m18241j0();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.Html5WebView.C2840b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("pt://")) {
                try {
                    WebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } catch (Exception unused) {
                    webView.loadUrl("https://www.potato.im/p/androids");
                }
                return false;
            } else if (Build.VERSION.SDK_INT >= 26) {
                return false;
            } else {
                webView.loadUrl(str);
                return true;
            }
        }

        public /* synthetic */ C2006g(WebViewActivity webViewActivity, View$OnClickListenerC2000a aVar) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.m18241j0();
            }
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m18237l(String str) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_web_view;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        findViewById(R$id.tv_btn_reload).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewActivity.this.m18253a(view);
            }
        });
        this.f4769q.setOnClickListener(new View$OnClickListenerC2000a());
        this.f4770r.setOnClickListener(new View$OnClickListenerC2001b());
    }

    /* renamed from: h0 */
    public final void m18244h0() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(this.f4773u)).m484c(new C2003d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2002c());
    }

    /* renamed from: i0 */
    public final void m18243i0() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f4772t = new Html5WebView(getApplicationContext());
        this.f4772t.setLayoutParams(layoutParams);
        this.f4767o.addView(this.f4772t);
        this.f4772t.setWebChromeClient(new C2005f(this, null));
        this.f4772t.setWebViewClient(new C2006g(this, null));
        this.f4772t.addJavascriptInterface(this, "messageHandlers");
        if (this.f4774v) {
            this.f4772t.getSettings().setLoadWithOverviewMode(false);
            this.f4772t.getSettings().setUseWideViewPort(false);
            m18244h0();
        } else {
            this.f4772t.loadUrl(this.f4773u);
        }
        this.f4772t.setDownloadListener(new DownloadListener() { // from class: e.t.a.h.a.a.h0
            @Override // com.tencent.smtt.sdk.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.m18249a(str, str2, str3, str4, j);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f4774v = getIntent().getBooleanExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, false);
        this.f4773u = getIntent().getStringExtra("url");
        this.f4766n = (ProgressBar) findViewById(R$id.f4542pb);
        this.f4767o = (FrameLayout) findViewById(R$id.fl_content_view);
        this.f4768p = (FrameLayout) findViewById(R$id.fl_retry_view);
        this.f4769q = (ImageView) findViewById(R$id.iv_page_back);
        this.f4770r = (ImageView) findViewById(R$id.iv_page_refresh);
        this.f4771s = (TextView) findViewById(R$id.tv_page_title);
        this.f4771s.setText(getIntent().getStringExtra("title"));
        m18243i0();
    }

    /* renamed from: j */
    public /* synthetic */ void m18242j(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "javascript:postData(" + str + ")";
            LogUtils.m10305b(str2);
            Html5WebView html5WebView = this.f4772t;
            if (html5WebView != null) {
                html5WebView.evaluateJavascript(str2, C4862g0.f17675a);
            }
        }
    }

    /* renamed from: j0 */
    public final void m18241j0() {
        this.f4775w = true;
        m18240k(3);
    }

    /* renamed from: k */
    public final void m18240k(int i) {
        int i2 = 0;
        this.f4766n.setVisibility(i == 1 ? 0 : 8);
        this.f4768p.setVisibility(i == 3 ? 0 : 4);
        Html5WebView html5WebView = this.f4772t;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    /* renamed from: k0 */
    public final void m18238k0() {
        Html5WebView html5WebView = this.f4772t;
        if (html5WebView != null) {
            if (this.f4774v) {
                m18244h0();
            } else {
                html5WebView.loadUrl(this.f4773u);
            }
            this.f4772t.postDelayed(new RunnableC2004e(), 1000L);
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Html5WebView html5WebView = this.f4772t;
        if (html5WebView == null || !html5WebView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.f4772t.goBack();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Html5WebView html5WebView = this.f4772t;
        if (html5WebView != null) {
            html5WebView.m14368j();
            this.f4772t = null;
        }
        super.onDestroy();
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Html5WebView html5WebView = this.f4772t;
        if (html5WebView != null) {
            html5WebView.onPause();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Html5WebView html5WebView = this.f4772t;
        if (html5WebView != null) {
            html5WebView.onResume();
        }
    }

    @RequiresApi(api = 19)
    @JavascriptInterface
    public void receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            char c = 65535;
            switch (string.hashCode()) {
                case -1354814997:
                    if (string.equals("common")) {
                        c = 1;
                        break;
                    }
                    break;
                case -504772615:
                    if (string.equals("openPage")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3202370:
                    if (string.equals("hide")) {
                        c = 3;
                        break;
                    }
                    break;
                case 94750088:
                    if (string.equals("click")) {
                        c = 5;
                        break;
                    }
                    break;
                case 94756344:
                    if (string.equals(HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE)) {
                        c = 2;
                        break;
                    }
                    break;
                case 108386723:
                    if (string.equals("ready")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (!(c == 1 || c == 2 || c == 3 || c != 4)) {
                    AppUtils.onSysWebView(this.f4601c, jSONObject2.getString("url"));
                }
            } else if (!TextUtils.isEmpty(jSONObject2.getString("type"))) {
                m18239k(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }

    /* renamed from: a */
    public /* synthetic */ void m18253a(View view) {
        m18238k0();
    }

    /* renamed from: a */
    public /* synthetic */ void m18249a(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: k */
    public void m18239k(final String str) {
        this.f4772t.post(new Runnable() { // from class: e.t.a.h.a.a.i0
            @Override // java.lang.Runnable
            public final void run() {
                WebViewActivity.this.m18242j(str);
            }
        });
    }
}
