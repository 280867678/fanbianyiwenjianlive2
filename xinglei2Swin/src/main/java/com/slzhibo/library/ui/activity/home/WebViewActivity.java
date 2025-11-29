package com.slzhibo.library.ui.activity.home;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.blankj.utilcode.util.LogUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebChromeClient;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONObject;

public class WebViewActivity extends BaseActivity {
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private final int CONTENT_TYPE_LOADING = 1;
    private final String JsMsgAc = "action";
    private final String JsMsgActivityId = "bagId";
    private final String JsMsgClick = "click";
    private final String JsMsgClose = "close";
    private final String JsMsgCommon = "common";
    private final String JsMsgHandlerName = "messageHandlers";
    private final String JsMsgHide = "hide";
    private final String JsMsgOpenPage = "openPage";
    private final String JsMsgParams = "params";
    private final String JsMsgReady = "ready";
    private final String JsMsgType = "type";
    private final String JsMsgUrl = "url";
    private FrameLayout flContentView;
    private FrameLayout flRetryView;
    private boolean isFromService = false;
    private volatile boolean isLoadError = false;
    private ImageView ivPageBack;
    private ImageView ivPageRefresh;
    private ProgressBar mPb;
    private String mUrl;
    private Html5WebView mWebView;
    private TextView tvPageTitle;

    private class Html5WebChromeClient extends BaseWebChromeClient {
        private Html5WebChromeClient() {
        }

        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WebViewActivity.this.mPb.setProgress(i);
        }
    }

    private class Html5WebViewClient extends BaseWebViewClient {
        private Html5WebViewClient() {
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewActivity.this.isLoadError = null;
            WebViewActivity.this.initContentView(1);
        }

        public boolean shouldOverrideUrlLoading(com.tencent.smtt.sdk.WebView r4, java.lang.String r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r3 = this;
            r0 = "pt://";
            r0 = r5.startsWith(r0);
            r1 = 0;
            if (r0 == 0) goto L_0x0020;
        L_0x0009:
            r5 = android.net.Uri.parse(r5);	 Catch:{ Exception -> 0x001a }
            r0 = new android.content.Intent;	 Catch:{ Exception -> 0x001a }
            r2 = "android.intent.action.VIEW";	 Catch:{ Exception -> 0x001a }
            r0.<init>(r2, r5);	 Catch:{ Exception -> 0x001a }
            r5 = com.slzhibo.library.ui.activity.home.WebViewActivity.this;	 Catch:{ Exception -> 0x001a }
            r5.startActivity(r0);	 Catch:{ Exception -> 0x001a }
            goto L_0x001f;
        L_0x001a:
            r5 = "https://www.potato.im/p/androids";
            r4.loadUrl(r5);
        L_0x001f:
            return r1;
        L_0x0020:
            r0 = android.os.Build.VERSION.SDK_INT;
            r2 = 26;
            if (r0 >= r2) goto L_0x002b;
        L_0x0026:
            r4.loadUrl(r5);
            r4 = 1;
            return r4;
        L_0x002b:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.home.WebViewActivity.Html5WebViewClient.shouldOverrideUrlLoading(com.tencent.smtt.sdk.WebView, java.lang.String):boolean");
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (VERSION.SDK_INT < 23) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame() != null) {
                WebViewActivity.this.loadErrorView();
            }
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame() != null) {
                WebViewActivity.this.loadErrorView();
            }
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewActivity.this.isLoadError != null) {
                WebViewActivity.this.loadErrorView();
                return;
            }
            WebViewActivity.this.isLoadError = null;
            WebViewActivity.this.initContentView(2);
        }
    }

    static /* synthetic */ void lambda$null$2(String str) {
    }

    protected BasePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_web_view;
    }

    public void initView(Bundle bundle) {
        this.isFromService = getIntent().getBooleanExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, false);
        this.mUrl = getIntent().getStringExtra("url");
        this.mPb = (ProgressBar) findViewById(R.id.pb);
        this.flContentView = (FrameLayout) findViewById(R.id.fl_content_view);
        this.flRetryView = (FrameLayout) findViewById(R.id.fl_retry_view);
        this.ivPageBack = (ImageView) findViewById(R.id.iv_page_back);
        this.ivPageRefresh = (ImageView) findViewById(R.id.iv_page_refresh);
        this.tvPageTitle = (TextView) findViewById(R.id.tv_page_title);
        this.tvPageTitle.setText(getIntent().getStringExtra("title"));
        initWebView();
    }

    public void initListener() {
        super.initListener();
        findViewById(R.id.tv_btn_reload).setOnClickListener(new -$$Lambda$WebViewActivity$IAFotuSE3lr1qoaguylz5xzXquo());
        this.ivPageBack.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                WebViewActivity.this.onBackPressed();
            }
        });
        this.ivPageRefresh.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                WebViewActivity.this.reloadUrl();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$WebViewActivity(View view) {
        reloadUrl();
    }

    private void initWebView() {
        LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.mWebView = new Html5WebView(getApplicationContext());
        this.mWebView.setLayoutParams(layoutParams);
        this.flContentView.addView(this.mWebView);
        this.mWebView.setWebChromeClient(new Html5WebChromeClient());
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        this.mWebView.addJavascriptInterface(this, "messageHandlers");
        if (this.isFromService) {
            this.mWebView.getSettings().setLoadWithOverviewMode(false);
            this.mWebView.getSettings().setUseWideViewPort(false);
            getContent();
        } else {
            this.mWebView.loadUrl(this.mUrl);
        }
        this.mWebView.setDownloadListener(new -$$Lambda$WebViewActivity$QQCC-7sdFxwqak7ly4mWJ9gV0lY());
    }

    public /* synthetic */ void lambda$initWebView$1$WebViewActivity(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (String str5) {
            str5.printStackTrace();
        }
    }

    private void getContent() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(this.mUrl)).map(new ServerResultFunction<H5WebDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>() {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    WebViewActivity.this.mWebView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }
        });
    }

    private void initContentView(int i) {
        int i2 = 0;
        this.mPb.setVisibility(i == 1 ? 0 : 8);
        this.flRetryView.setVisibility(i == 3 ? 0 : 4);
        WebView webView = this.mWebView;
        if (webView != null) {
            if (i != 2) {
                i2 = 4;
            }
            webView.setVisibility(i2);
        }
    }

    private void loadErrorView() {
        this.isLoadError = true;
        initContentView(3);
    }

    private void reloadUrl() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (this.isFromService) {
                getContent();
            } else {
                html5WebView.loadUrl(this.mUrl);
            }
            this.mWebView.postDelayed(new Runnable() {
                public void run() {
                    if (WebViewActivity.this.mWebView != null) {
                        WebViewActivity.this.mWebView.clearHistory();
                    }
                }
            }, 1000);
        }
    }

    public void onResume() {
        super.onResume();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onResume();
        }
    }

    public void onPause() {
        super.onPause();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onPause();
        }
    }

    public void onDestroy() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onWebViewDestroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }

    public void onBackPressed() {
        WebView webView = this.mWebView;
        if (webView == null || !webView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.mWebView.goBack();
        }
    }

    @JavascriptInterface
    @RequiresApi(api = 19)
    public void receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            str = jSONObject.getString("action");
            jSONObject = jSONObject.getJSONObject("params");
            int i = -1;
            switch (str.hashCode()) {
                case -1354814997:
                    if (str.equals("common") != null) {
                        i = 1;
                        break;
                    }
                    break;
                case -504772615:
                    if (str.equals("openPage") != null) {
                        i = 4;
                        break;
                    }
                    break;
                case 3202370:
                    if (str.equals("hide") != null) {
                        i = 3;
                        break;
                    }
                    break;
                case 94750088:
                    if (str.equals("click") != null) {
                        i = 5;
                        break;
                    }
                    break;
                case 94756344:
                    if (str.equals("close") != null) {
                        i = 2;
                        break;
                    }
                    break;
                case 108386723:
                    if (str.equals("ready") != null) {
                        i = 0;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i != 0) {
                if (i != 1 && i != 2 && i != 3) {
                    if (i == 4) {
                        AppUtils.onSysWebView(this.mContext, jSONObject.getString("url"));
                    }
                }
            } else if (TextUtils.isEmpty(jSONObject.getString("type")) == null) {
                sendReadyJS(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    @RequiresApi(api = 19)
    public void sendReadyJS(String str) {
        this.mWebView.post(new -$$Lambda$WebViewActivity$eKSocOTTS8j_vPRYza78yI4kJh8(this, str));
    }

    public /* synthetic */ void lambda$sendReadyJS$3$WebViewActivity(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("javascript:");
            stringBuilder.append("postData");
            stringBuilder.append("(");
            stringBuilder.append(str);
            stringBuilder.append(")");
            LogUtils.i(new Object[]{stringBuilder.toString()});
            WebView webView = this.mWebView;
            if (webView != null) {
                webView.evaluateJavascript(str, -$$Lambda$WebViewActivity$Pm3xNYvD0b1etr1VNlcUp_m0QqA.INSTANCE);
            }
        }
    }
}
