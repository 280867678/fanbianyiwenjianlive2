package com.one.tomato.mvp.base.view;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* compiled from: BaseHtmlActivity.kt */
final class BaseHtmlActivity$initWebView$1 implements DownloadListener {
    final /* synthetic */ BaseHtmlActivity this$0;

    BaseHtmlActivity$initWebView$1(BaseHtmlActivity baseHtmlActivity) {
        this.this$0 = baseHtmlActivity;
    }

    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }
}
