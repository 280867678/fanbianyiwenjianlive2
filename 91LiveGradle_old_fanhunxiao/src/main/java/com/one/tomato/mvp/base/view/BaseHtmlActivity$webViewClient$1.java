package com.one.tomato.mvp.base.view;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.one.tomato.utils.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseHtmlActivity.kt */
public final class BaseHtmlActivity$webViewClient$1 extends WebViewClient {
    final /* synthetic */ BaseHtmlActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    BaseHtmlActivity$webViewClient$1(BaseHtmlActivity baseHtmlActivity) {
        this.this$0 = baseHtmlActivity;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "url");
        String tag = this.this$0.getTAG();
        LogUtil.m2061i(tag, "重定向的url:" + str);
        return false;
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "url");
        super.onPageStarted(webView, str, bitmap);
        String tag = this.this$0.getTAG();
        LogUtil.m2061i(tag, "页面开始加载的url:" + str);
        this.this$0.showWaitingDialog();
        this.this$0.webViewPageStarted();
    }

    public void onPageFinished(WebView webView, String str) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "url");
        super.onPageFinished(webView, str);
        String tag = this.this$0.getTAG();
        LogUtil.m2061i(tag, "页面加载结束的url:" + str);
        this.this$0.hideWaitingDialog();
        this.this$0.webViewPageFinished();
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "description");
        Intrinsics.checkParameterIsNotNull(str2, "failingUrl");
        super.onReceivedError(webView, i, str, str2);
        this.this$0.hideWaitingDialog();
    }

    public void onFormResubmission(WebView webView, Message message, Message message2) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(message, "dontResend");
        Intrinsics.checkParameterIsNotNull(message2, "resend");
        message2.sendToTarget();
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(sslErrorHandler, "handler");
        Intrinsics.checkParameterIsNotNull(sslError, "error");
        sslErrorHandler.proceed();
    }
}
