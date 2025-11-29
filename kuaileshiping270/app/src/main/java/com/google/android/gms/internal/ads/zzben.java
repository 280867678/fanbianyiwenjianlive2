package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzben extends zzgkl<zzben, zzbem> implements zzglw {
    public static final zzben zzb;
    public int zze;
    public int zzf = 1000;
    public zzbed zzg;
    public zzbdu zzh;

    static {
        zzben zzbenVar = new zzben();
        zzb = zzbenVar;
        zzgkl.zzaK(zzben.class, zzbenVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", zzbcj.zza, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzben();
        }
        if (i2 == 4) {
            return new zzbem(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
