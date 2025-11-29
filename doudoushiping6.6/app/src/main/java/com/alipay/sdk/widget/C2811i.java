package com.alipay.sdk.widget;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.alipay.sdk.widget.i */
/* loaded from: classes2.dex */
class C2811i implements DownloadListener {

    /* renamed from: a */
    final /* synthetic */ C2810h f5807a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2811i(C2810h hVar) {
        this.f5807a = hVar;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(C16398a.f51297ad);
            this.f5807a.f5804a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
