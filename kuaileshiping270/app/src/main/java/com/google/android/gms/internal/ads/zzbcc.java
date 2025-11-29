package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbcc extends zzgkl<zzbcc, zzbcb> implements zzglw {
    public static final zzbcc zzb;
    public int zze;
    public int zzf;
    public zzbdu zzg;
    public zzbdu zzh;
    public zzbdu zzi;
    public zzgku<zzbdu> zzj = zzgkl.zzaE();
    public int zzk;

    static {
        zzbcc zzbccVar = new zzbcc();
        zzb = zzbccVar;
        zzgkl.zzaK(zzbcc.class, zzbccVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006င\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzbdu.class, "zzk"});
        }
        if (i2 == 3) {
            return new zzbcc();
        }
        if (i2 == 4) {
            return new zzbcb(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
