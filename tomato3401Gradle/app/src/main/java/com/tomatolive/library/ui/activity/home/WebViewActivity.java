package com.tomatolive.library.ui.activity.home;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebView;
import com.tomatolive.library.R$id;
import com.tomatolive.library.R$layout;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.base.BasePresenter;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.H5WebDataEntity;
import com.tomatolive.library.ui.view.widget.Html5WebView;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes3.dex */
public class WebViewActivity extends BaseActivity {
    private FrameLayout flContentView;
    private FrameLayout flRetryView;
    private ImageView ivPageBack;
    private ImageView ivPageRefresh;
    private ProgressBar mPb;
    private String mUrl;
    private Html5WebView mWebView;
    private TextView tvPageTitle;
    private boolean isFromService = false;
    private final int CONTENT_TYPE_LOADING = 1;
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private volatile boolean isLoadError = false;

    @Override // com.tomatolive.library.base.BaseActivity
    protected BasePresenter createPresenter() {
        return null;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return R$layout.fq_activity_web_view;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.isFromService = getIntent().getBooleanExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, false);
        this.mUrl = getIntent().getStringExtra("url");
        this.mPb = (ProgressBar) findViewById(R$id.pb);
        this.flContentView = (FrameLayout) findViewById(R$id.fl_content_view);
        this.flRetryView = (FrameLayout) findViewById(R$id.fl_retry_view);
        this.ivPageBack = (ImageView) findViewById(R$id.iv_page_back);
        this.ivPageRefresh = (ImageView) findViewById(R$id.iv_page_refresh);
        this.tvPageTitle = (TextView) findViewById(R$id.tv_page_title);
        this.tvPageTitle.setText(getIntent().getStringExtra("title"));
        initWebView();
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R$id.tv_btn_reload).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$WebViewActivity$wUM7_IYLVJ7q4H-YgPvg7tQdKdA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewActivity.this.lambda$initListener$0$WebViewActivity(view);
            }
        });
        this.ivPageBack.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.home.WebViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WebViewActivity.this.onBackPressed();
            }
        });
        this.ivPageRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.home.WebViewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WebViewActivity.this.reloadUrl();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$WebViewActivity(View view) {
        reloadUrl();
    }

    private void initWebView() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.mWebView = new Html5WebView(getApplicationContext());
        this.mWebView.setLayoutParams(layoutParams);
        this.flContentView.addView(this.mWebView);
        this.mWebView.setWebChromeClient(new Html5WebChromeClient());
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        if (this.isFromService) {
            this.mWebView.getSettings().setLoadWithOverviewMode(false);
            this.mWebView.getSettings().setUseWideViewPort(false);
            getContent();
        } else {
            this.mWebView.loadUrl(this.mUrl);
        }
        this.mWebView.setDownloadListener(new DownloadListener() { // from class: com.tomatolive.library.ui.activity.home.-$$Lambda$WebViewActivity$2Siz2DRKZ-vIjLb_qSvoySvP4UU
            @Override // com.tencent.smtt.sdk.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.lambda$initWebView$1$WebViewActivity(str, str2, str3, str4, j);
            }
        });
    }

    public /* synthetic */ void lambda$initWebView$1$WebViewActivity(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getContent() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(this.mUrl)).map(new ServerResultFunction<H5WebDataEntity>() { // from class: com.tomatolive.library.ui.activity.home.WebViewActivity.4
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>() { // from class: com.tomatolive.library.ui.activity.home.WebViewActivity.3
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.Observer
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

    /* JADX INFO: Access modifiers changed from: private */
    public void initContentView(int i) {
        int i2 = 0;
        this.mPb.setVisibility(i == 1 ? 0 : 8);
        this.flRetryView.setVisibility(i == 3 ? 0 : 4);
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadErrorView() {
        this.isLoadError = true;
        initContentView(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadUrl() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (this.isFromService) {
                getContent();
            } else {
                html5WebView.loadUrl(this.mUrl);
            }
            this.mWebView.postDelayed(new Runnable() { // from class: com.tomatolive.library.ui.activity.home.WebViewActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    if (WebViewActivity.this.mWebView != null) {
                        WebViewActivity.this.mWebView.clearHistory();
                    }
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class Html5WebChromeClient extends Html5WebView.BaseWebChromeClient {
        private Html5WebChromeClient() {
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WebViewActivity.this.mPb.setProgress(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class Html5WebViewClient extends Html5WebView.BaseWebViewClient {
        private Html5WebViewClient() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewActivity.this.isLoadError = false;
            WebViewActivity.this.initContentView(1);
        }

        @Override // com.tomatolive.library.ui.view.widget.Html5WebView.BaseWebViewClient, com.tencent.smtt.sdk.WebViewClient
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

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            LogManager.i("onReceivedError>>errorCode");
            if (Build.VERSION.SDK_INT < 23) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            LogManager.i("onReceivedError>>");
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            LogManager.i("onReceivedHttpError" + webResourceResponse.getStatusCode());
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            LogManager.i("onPageFinished>>>" + str);
            if (WebViewActivity.this.isLoadError) {
                WebViewActivity.this.loadErrorView();
                return;
            }
            WebViewActivity.this.isLoadError = false;
            WebViewActivity.this.initContentView(2);
        }
    }

    @Override // com.tomatolive.library.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onResume();
        }
    }

    @Override // com.tomatolive.library.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onPause();
        }
    }

    @Override // com.tomatolive.library.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onWebViewDestroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView == null || !html5WebView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.mWebView.goBack();
        }
    }
}
