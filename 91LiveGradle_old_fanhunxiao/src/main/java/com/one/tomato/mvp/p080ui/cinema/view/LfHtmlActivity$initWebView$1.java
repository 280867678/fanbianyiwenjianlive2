package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.LfHtmlActivity$initWebView$1 */
/* compiled from: LfHtmlActivity.kt */
public final class LfHtmlActivity$initWebView$1 implements DownloadListener {
    final /* synthetic */ LfHtmlActivity this$0;

    LfHtmlActivity$initWebView$1(LfHtmlActivity lfHtmlActivity) {
        this.this$0 = lfHtmlActivity;
    }

    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }
}
