package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes6.dex */
public final class zzdmh {
    public final List<String> zza;
    public final zzfjs zzb;
    public boolean zzc;

    public zzdmh(zzfdn zzfdnVar, zzfjs zzfjsVar) {
        this.zza = zzfdnVar.zzq;
        this.zzb = zzfjsVar;
    }

    public final void zza() {
        if (!this.zzc) {
            this.zzb.zzc(this.zza);
            this.zzc = true;
        }
    }
}
