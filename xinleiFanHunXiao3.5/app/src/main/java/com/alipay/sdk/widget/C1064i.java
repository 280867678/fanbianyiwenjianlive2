package com.alipay.sdk.widget;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* renamed from: com.alipay.sdk.widget.i */
/* loaded from: classes.dex */
class C1064i implements DownloadListener {

    /* renamed from: a */
    final /* synthetic */ C1063h f692a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1064i(C1063h hVar) {
        this.f692a = hVar;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            this.f692a.f689a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
