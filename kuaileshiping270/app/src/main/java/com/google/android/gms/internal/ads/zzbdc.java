package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbdc extends zzgkl<zzbdc, zzbdb> implements zzglw {
    public static final zzbdc zzb;
    public int zze;
    public int zzf;
    public zzbdu zzg;

    static {
        zzbdc zzbdcVar = new zzbdc();
        zzb = zzbdcVar;
        zzgkl.zzaK(zzbdc.class, zzbdcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzbcj.zza, "zzg"});
        }
        if (i2 == 3) {
            return new zzbdc();
        }
        if (i2 == 4) {
            return new zzbdb(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
