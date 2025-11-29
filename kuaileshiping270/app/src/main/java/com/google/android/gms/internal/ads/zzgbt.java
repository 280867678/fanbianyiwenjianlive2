package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgbt extends zzgkl<zzgbt, zzgbs> implements zzglw {
    public static final zzgbt zzb;
    public int zze;
    public zzgjf zzf = zzgjf.zzb;
    public zzgbz zzg;

    static {
        zzgbt zzgbtVar = new zzgbt();
        zzb = zzgbtVar;
        zzgkl.zzaK(zzgbt.class, zzgbtVar);
    }

    public static zzgbs zzc() {
        return zzb.zzat();
    }

    public static zzgbt zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgbt) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzj(zzgbt zzgbtVar, zzgbz zzgbzVar) {
        zzgbzVar.getClass();
        zzgbtVar.zzg = zzgbzVar;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgbt();
        }
        if (i2 == 4) {
            return new zzgbs(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgbz zzf() {
        zzgbz zzgbzVar = this.zzg;
        return zzgbzVar == null ? zzgbz.zze() : zzgbzVar;
    }

    public final zzgjf zzg() {
        return this.zzf;
    }
}
