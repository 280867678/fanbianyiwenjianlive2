package com.alipay.sdk.widget;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* loaded from: classes2.dex */
class i implements DownloadListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ h f417a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h hVar) {
        this.f417a = hVar;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            this.f417a.f415a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
