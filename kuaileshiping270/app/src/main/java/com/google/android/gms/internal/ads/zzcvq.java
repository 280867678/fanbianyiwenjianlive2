package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcvq implements zzgpr<zzcvp> {
    public final zzgqe<Map<String, zzcvs>> zza;
    public final zzgqe<Map<String, zzcvr>> zzb;

    public zzcvq(zzgqe<Map<String, zzcvs>> zzgqeVar, zzgqe<Map<String, zzcvr>> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    /* renamed from: zza */
    public final zzcvp zzb() {
        return new zzcvp(((zzgpv) this.zza).zzb(), ((zzgpv) this.zzb).zzb());
    }
}
