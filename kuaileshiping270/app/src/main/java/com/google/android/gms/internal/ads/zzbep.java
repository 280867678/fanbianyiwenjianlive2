package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbep extends zzgkl<zzbep, zzbeo> implements zzglw {
    public static final zzbep zzb;
    public int zze;
    public int zzf = 1000;
    public zzbed zzg;

    static {
        zzbep zzbepVar = new zzbep();
        zzb = zzbepVar;
        zzgkl.zzaK(zzbep.class, zzbepVar);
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
            return new zzbep();
        }
        if (i2 == 4) {
            return new zzbeo(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
