package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* loaded from: classes6.dex */
public final class zzfle implements Runnable {
    public final /* synthetic */ zzflf zza;
    public final WebView zzb;

    public zzfle(zzflf zzflfVar) {
        WebView webView;
        this.zza = zzflfVar;
        webView = this.zza.zza;
        this.zzb = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
