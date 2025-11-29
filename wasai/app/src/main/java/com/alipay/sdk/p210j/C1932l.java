package com.alipay.sdk.p210j;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* renamed from: com.alipay.sdk.j.l */
/* loaded from: classes.dex */
final class C1932l implements DownloadListener {

    /* renamed from: a */
    final /* synthetic */ Context f8335a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1932l(Context context) {
        this.f8335a = context;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            this.f8335a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
