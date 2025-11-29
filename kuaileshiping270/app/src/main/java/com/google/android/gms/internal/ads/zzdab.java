package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzdab implements zzgpr<Boolean> {
    public final zzgqe<zzfef> zza;

    public zzdab(zzgqe<zzfef> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    /* renamed from: zza */
    public final Boolean zzb() {
        boolean z = true;
        if (((zzdei) this.zza).zza().zza() == null) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzdX)).booleanValue()) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
