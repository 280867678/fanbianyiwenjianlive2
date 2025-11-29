package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzrc implements zzqk {
    public final zzdh zza;
    public final zzrb zzc;
    public final zznb zze = new zznb();
    public final zztq zzd = new zztq(-1);
    public int zzb = 1048576;

    public zzrc(zzdh zzdhVar, zzww zzwwVar) {
        zzrb zzrbVar = new zzrb(zzwwVar);
        this.zza = zzdhVar;
        this.zzc = zzrbVar;
    }

    public final zzrc zza(int i) {
        this.zzb = i;
        return this;
    }

    public final zzre zzb(zzaz zzazVar) {
        if (zzazVar.zzd != null) {
            return new zzre(zzazVar, this.zza, this.zzc, zznk.zza, this.zzd, this.zzb, null, null);
        }
        throw null;
    }
}
