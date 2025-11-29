package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbef extends zzgkl<zzbef, zzbee> implements zzglw {
    public static final zzbef zzb;
    public int zze;
    public zzbdw zzf;
    public int zzg = 1000;
    public zzbed zzh;
    public zzbdu zzi;

    static {
        zzbef zzbefVar = new zzbef();
        zzb = zzbefVar;
        zzgkl.zzaK(zzbef.class, zzbefVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", zzbcj.zza, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzbef();
        }
        if (i2 == 4) {
            return new zzbee(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
