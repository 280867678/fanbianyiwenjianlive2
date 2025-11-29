package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final class zzani implements Callable {
    public final zzams zza;
    public final zzaiz zzb;

    public zzani(zzams zzamsVar, zzaiz zzaizVar) {
        this.zza = zzamsVar;
        this.zzb = zzaizVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (this.zza.zzl() != null) {
            this.zza.zzl().get();
        }
        zzajp zzc = this.zza.zzc();
        if (zzc == null) {
            return null;
        }
        try {
            synchronized (this.zzb) {
                zzaiz zzaizVar = this.zzb;
                byte[] zzar = zzc.zzar();
                zzaizVar.zzag(zzar, 0, zzar.length, zzgjx.zza());
            }
            return null;
        } catch (zzgkx | NullPointerException unused) {
            return null;
        }
    }
}
