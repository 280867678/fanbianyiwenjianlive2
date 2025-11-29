package com.alipay.sdk.widget;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.i */
public class C1010i implements DownloadListener {

    /* renamed from: a */
    final /* synthetic */ C1009h f1099a;

    C1010i(C1009h hVar) {
        this.f1099a = hVar;
    }

    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            this.f1099a.f1096a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
