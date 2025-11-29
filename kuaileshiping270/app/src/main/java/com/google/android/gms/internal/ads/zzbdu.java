package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbdu extends zzgkl<zzbdu, zzbdt> implements zzglw {
    public static final zzbdu zzb;
    public int zze;
    public int zzf;
    public int zzg;

    static {
        zzbdu zzbduVar = new zzbdu();
        zzb = zzbduVar;
        zzgkl.zzaK(zzbdu.class, zzbduVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzbdu();
        }
        if (i2 == 4) {
            return new zzbdt(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
