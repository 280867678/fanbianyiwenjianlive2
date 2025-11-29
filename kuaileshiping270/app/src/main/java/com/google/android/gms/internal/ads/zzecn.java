package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzecn implements zzgpr<zzfxa<String>> {
    public final zzgqe<zzfie> zza;
    public final zzgqe<Context> zzb;

    public zzecn(zzgqe<zzfie> zzgqeVar, zzgqe<Context> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        final CookieManager zzl = zzt.zzq().zzl(this.zzb.zzb());
        zzfhy zzfhyVar = zzfhy.WEBVIEW_COOKIE;
        zzfhv zzi = zzfho.zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeck
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CookieManager cookieManager = zzl;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) zzbgq.zzc().zzb(zzblj.zzaC));
            }
        }, zzfhyVar, this.zza.zzb()).zzi(1L, TimeUnit.SECONDS);
        final zzecj zzecjVar = zzecj.zza;
        return zzi.zzc(Exception.class, new zzfvx() { // from class: com.google.android.gms.internal.ads.zzfhq
            @Override // com.google.android.gms.internal.ads.zzfvx
            public final zzfxa zza(Object obj) {
                Exception exc = (Exception) ((Throwable) obj);
                return zzfwq.zzi("");
            }
        }).zza();
    }
}
