package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbdo extends zzgkl<zzbdo, zzbdn> implements zzglw {
    public static final zzbdo zzb;
    public int zze;
    public int zzf;
    public int zzg;

    static {
        zzbdo zzbdoVar = new zzbdo();
        zzb = zzbdoVar;
        zzgkl.zzaK(zzbdo.class, zzbdoVar);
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
            return new zzbdo();
        }
        if (i2 == 4) {
            return new zzbdn(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
