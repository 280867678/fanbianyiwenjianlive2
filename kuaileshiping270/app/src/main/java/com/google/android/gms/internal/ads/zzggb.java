package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzggb extends zzgkl<zzggb, zzgga> implements zzglw {
    public static final zzggb zzb;
    public String zze = "";

    static {
        zzggb zzggbVar = new zzggb();
        zzb = zzggbVar;
        zzgkl.zzaK(zzggb.class, zzggbVar);
    }

    public static zzggb zzc() {
        return zzb;
    }

    public static zzggb zzd(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzggb) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzggb();
        }
        if (i2 == 4) {
            return new zzgga(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zze() {
        return this.zze;
    }
}
