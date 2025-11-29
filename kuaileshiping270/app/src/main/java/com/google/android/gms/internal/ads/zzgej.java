package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgej extends zzgkl<zzgej, zzgei> implements zzglw {
    public static final zzgej zzb;
    public int zze;
    public zzgem zzf;
    public zzgjf zzg = zzgjf.zzb;

    static {
        zzgej zzgejVar = new zzgej();
        zzb = zzgejVar;
        zzgkl.zzaK(zzgej.class, zzgejVar);
    }

    public static zzgei zzc() {
        return zzb.zzat();
    }

    public static zzgej zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgej) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzi(zzgej zzgejVar, zzgem zzgemVar) {
        zzgemVar.getClass();
        zzgejVar.zzf = zzgemVar;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgej();
        }
        if (i2 == 4) {
            return new zzgei(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgem zzf() {
        zzgem zzgemVar = this.zzf;
        return zzgemVar == null ? zzgem.zzf() : zzgemVar;
    }

    public final zzgjf zzg() {
        return this.zzg;
    }
}
