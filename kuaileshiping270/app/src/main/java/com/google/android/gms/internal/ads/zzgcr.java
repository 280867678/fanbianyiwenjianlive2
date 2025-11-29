package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgcr extends zzgkl<zzgcr, zzgcq> implements zzglw {
    public static final zzgcr zzb;
    public int zze;
    public zzgcx zzf;
    public zzgjf zzg = zzgjf.zzb;

    static {
        zzgcr zzgcrVar = new zzgcr();
        zzb = zzgcrVar;
        zzgkl.zzaK(zzgcr.class, zzgcrVar);
    }

    public static zzgcq zzc() {
        return zzb.zzat();
    }

    public static zzgcr zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgcr) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzi(zzgcr zzgcrVar, zzgcx zzgcxVar) {
        zzgcxVar.getClass();
        zzgcrVar.zzf = zzgcxVar;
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
            return new zzgcr();
        }
        if (i2 == 4) {
            return new zzgcq(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgcx zzf() {
        zzgcx zzgcxVar = this.zzf;
        return zzgcxVar == null ? zzgcx.zze() : zzgcxVar;
    }

    public final zzgjf zzg() {
        return this.zzg;
    }
}
