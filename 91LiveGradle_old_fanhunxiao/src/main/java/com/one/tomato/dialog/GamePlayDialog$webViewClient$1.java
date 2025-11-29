package com.one.tomato.dialog;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GamePlayDialog.kt */
public final class GamePlayDialog$webViewClient$1 extends WebViewClient {
    final /* synthetic */ GamePlayDialog this$0;

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "url");
        return false;
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    GamePlayDialog$webViewClient$1(GamePlayDialog gamePlayDialog) {
        this.this$0 = gamePlayDialog;
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "url");
        Intrinsics.checkParameterIsNotNull(bitmap, "favicon");
        super.onPageStarted(webView, str, bitmap);
        this.this$0.webViewPageStarted();
    }

    public void onPageFinished(WebView webView, String str) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "url");
        super.onPageFinished(webView, str);
        this.this$0.webViewPageFinished();
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, "description");
        Intrinsics.checkParameterIsNotNull(str2, "failingUrl");
        super.onReceivedError(webView, i, str, str2);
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
