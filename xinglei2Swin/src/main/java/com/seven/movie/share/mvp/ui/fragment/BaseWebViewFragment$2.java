package com.seven.movie.share.mvp.ui.fragment;

import android.net.http.SslError;
import android.os.Build.VERSION;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;

class BaseWebViewFragment$2 extends WebViewClient {
    final /* synthetic */ BaseWebViewFragment this$0;

    BaseWebViewFragment$2(BaseWebViewFragment baseWebViewFragment) {
        this.this$0 = baseWebViewFragment;
    }

    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (VERSION.SDK_INT >= 21 && StringUtils.emptyString(webView.getOriginalUrl()).equals(webResourceRequest.getUrl()) != null) {
            webView = new StringBuilder();
            webView.append("加载地址：");
            webView.append(StringUtils.emptyString(this.this$0.webUrl));
            ToastUtils.showShort(webView.toString());
            BaseWebViewFragment.access$202(this.this$0, null);
            this.this$0.showErrorView();
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (VERSION.SDK_INT < 23 && StringUtils.emptyString(webView.getOriginalUrl()).equals(str2) != null) {
            webView = new StringBuilder();
            webView.append("加载地址：");
            webView.append(StringUtils.emptyString(this.this$0.webUrl));
            webView.append(" 错误信息：");
            webView.append(str);
            ToastUtils.showShort(webView.toString());
            BaseWebViewFragment.access$202(this.this$0, 0);
            this.this$0.showErrorView();
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (VERSION.SDK_INT >= 21 && StringUtils.emptyString(webView.getOriginalUrl()).equals(webResourceRequest.getUrl()) != null) {
            webView = new StringBuilder();
            webView.append("加载地址：");
            webView.append(StringUtils.emptyString(this.this$0.webUrl));
            webView.append(" 错误信息P：");
            webView.append(webResourceResponse.getReasonPhrase());
            ToastUtils.showShort(webView.toString());
            BaseWebViewFragment.access$202(this.this$0, null);
            this.this$0.showErrorView();
        }
    }

    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (BaseWebViewFragment.access$200(this.this$0) == null) {
            this.this$0.showErrorView();
        } else {
            this.this$0.showData();
        }
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.endsWith(".apk")) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        BaseWebViewFragment.access$300(this.this$0, str);
        return true;
    }
}
