package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzggp extends zzgkl<zzggp, zzggo> implements zzglw {
    public static final zzggp zzb;
    public int zze;
    public zzgjf zzf = zzgjf.zzb;

    static {
        zzggp zzggpVar = new zzggp();
        zzb = zzggpVar;
        zzgkl.zzaK(zzggp.class, zzggpVar);
    }

    public static zzggo zzc() {
        return zzb.zzat();
    }

    public static zzggp zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzggp) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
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
            return zzgkl.zzaJ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzggp();
        }
        if (i2 == 4) {
            return new zzggo(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgjf zzf() {
        return this.zzf;
    }
}
