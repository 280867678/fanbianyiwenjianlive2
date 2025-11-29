package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbcs extends zzgkl<zzbcs, zzbcr> implements zzglw {
    public static final zzbcs zzb;
    public int zze;
    public zzbco zzf;
    public zzgku<zzbds> zzg = zzgkl.zzaE();
    public int zzh;
    public zzbdu zzi;

    static {
        zzbcs zzbcsVar = new zzbcs();
        zzb = zzbcsVar;
        zzgkl.zzaK(zzbcs.class, zzbcsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဉ\u0002", new Object[]{"zze", "zzf", "zzg", zzbds.class, "zzh", zzbcj.zza, "zzi"});
        }
        if (i2 == 3) {
            return new zzbcs();
        }
        if (i2 == 4) {
            return new zzbcr(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
