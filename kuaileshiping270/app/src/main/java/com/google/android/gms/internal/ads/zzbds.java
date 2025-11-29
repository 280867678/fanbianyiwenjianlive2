package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbds extends zzgkl<zzbds, zzbdr> implements zzglw {
    public static final zzbds zzb;
    public int zze;
    public String zzf = "";
    public int zzg;
    public zzbdu zzh;

    static {
        zzbds zzbdsVar = new zzbds();
        zzb = zzbdsVar;
        zzgkl.zzaK(zzbds.class, zzbdsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", zzbcj.zza, "zzh"});
        }
        if (i2 == 3) {
            return new zzbds();
        }
        if (i2 == 4) {
            return new zzbdr(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
