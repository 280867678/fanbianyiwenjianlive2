package com.wasai.apk.fragment;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.p036v7.app.AlertDialog;
import android.util.Log;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.open.SocialConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseFragment;

/* loaded from: classes2.dex */
public class WebFragment extends BaseFragment {
    ProgressBar mProgressBar;
    TextView mRetryTv;
    WebView mWebView;
    private WebViewClient webViewClient = new WebViewClient() { // from class: com.wasai.apk.fragment.WebFragment.1
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (WebFragment.this.mProgressBar != null) {
                WebFragment.this.mProgressBar.setVisibility(8);
            }
            if (WebFragment.this.mRetryTv != null && WebFragment.this.mRetryTv.getVisibility() == 0) {
                if (WebFragment.this.mRetryTv.getTag() == null || !webView.getUrl().equals(WebFragment.this.mRetryTv.getTag().toString())) {
                    WebFragment.this.mRetryTv.setVisibility(8);
                } else {
                    WebFragment.this.mRetryTv.setVisibility(0);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (WebFragment.this.mProgressBar != null) {
                WebFragment.this.mProgressBar.setVisibility(0);
            }
            if (WebFragment.this.mRetryTv != null) {
                WebFragment.this.mRetryTv.setTag(null);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (Build.VERSION.SDK_INT >= 21 && webResourceRequest.isForMainFrame() && WebFragment.this.mRetryTv != null) {
                WebFragment.this.mRetryTv.setTag(webView.getUrl());
                WebFragment.this.mRetryTv.setVisibility(0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT >= 23 && WebFragment.this.mRetryTv != null) {
                WebFragment.this.mRetryTv.setTag(webView.getUrl());
                WebFragment.this.mRetryTv.setVisibility(0);
            }
        }
    };
    private WebChromeClient webChromeClient = new WebChromeClient() { // from class: com.wasai.apk.fragment.WebFragment.2
        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            AlertDialog.C0541a aVar = new AlertDialog.C0541a(webView.getContext());
            aVar.m23335b(str2).m23338a("确定", (DialogInterface.OnClickListener) null);
            aVar.m23337a(false);
            aVar.m23336b().show();
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (WebFragment.this.mProgressBar != null) {
                WebFragment.this.mProgressBar.setProgress(i);
            }
        }
    };

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_web;
    }

    public static WebFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(SocialConstants.PARAM_URL, str);
        WebFragment webFragment = new WebFragment();
        webFragment.setArguments(bundle);
        return webFragment;
    }

    @JavascriptInterface
    public void getClient(String str) {
        Log.i("ansen", "html调用客户端:" + str);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.destroy();
            this.mWebView = null;
        }
        if (this.webChromeClient != null) {
            this.webChromeClient = null;
        }
        if (this.webViewClient != null) {
            this.webViewClient = null;
        }
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mRetryTv = (TextView) view.findViewById(R.id.retry_tv);
        this.mRetryTv.setVisibility(8);
        this.mRetryTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.WebFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                WebFragment.this.mWebView.reload();
            }
        });
        this.mWebView = (WebView) view.findViewById(R.id.content_wb);
        this.mProgressBar = (ProgressBar) view.findViewById(R.id.progressbar);
        this.mWebView.addJavascriptInterface(this, "android");
        this.mWebView.setWebChromeClient(this.webChromeClient);
        this.mWebView.setWebViewClient(this.webViewClient);
        if (Build.VERSION.SDK_INT >= 26) {
            this.mWebView.getSettings().setSafeBrowsingEnabled(false);
        }
        WebSettings settings = this.mWebView.getSettings();
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(false);
        settings.setAppCacheEnabled(true);
        settings.setCacheMode(-1);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setAppCacheMaxSize(Long.MAX_VALUE);
        settings.setAppCachePath(getActivity().getDir("appcache", 0).getPath());
        settings.setDatabasePath(getActivity().getDir("databases", 0).getPath());
        settings.setGeolocationDatabasePath(getActivity().getDir("geolocation", 0).getPath());
        settings.setPluginState(WebSettings.PluginState.ON_DEMAND);
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        this.mWebView.loadUrl(getArguments().getString(SocialConstants.PARAM_URL));
    }
}
