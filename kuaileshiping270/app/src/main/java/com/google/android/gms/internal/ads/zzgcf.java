package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgcf extends zzgkl<zzgcf, zzgce> implements zzglw {
    public static final zzgcf zzb;
    public zzgcl zze;
    public zzgez zzf;

    static {
        zzgcf zzgcfVar = new zzgcf();
        zzb = zzgcfVar;
        zzgkl.zzaK(zzgcf.class, zzgcfVar);
    }

    public static zzgce zza() {
        return zzb.zzat();
    }

    public static zzgcf zzd(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgcf) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzg(zzgcf zzgcfVar, zzgcl zzgclVar) {
        zzgclVar.getClass();
        zzgcfVar.zze = zzgclVar;
    }

    public static /* synthetic */ void zzh(zzgcf zzgcfVar, zzgez zzgezVar) {
        zzgezVar.getClass();
        zzgcfVar.zzf = zzgezVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgcf();
        }
        if (i2 == 4) {
            return new zzgce(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgcl zze() {
        zzgcl zzgclVar = this.zze;
        return zzgclVar == null ? zzgcl.zze() : zzgclVar;
    }

    public final zzgez zzf() {
        zzgez zzgezVar = this.zzf;
        return zzgezVar == null ? zzgez.zze() : zzgezVar;
    }
}
