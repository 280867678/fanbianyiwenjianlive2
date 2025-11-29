package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbch extends zzgkl<zzbch, zzbcf> implements zzglw {
    public static final zzbch zzb;
    public int zze;
    public int zzf;
    public zzbdw zzg;
    public String zzh = "";
    public String zzi = "";

    static {
        zzbch zzbchVar = new zzbch();
        zzb = zzbchVar;
        zzgkl.zzaK(zzbch.class, zzbchVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005ဌ\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zze", "zzf", zzbcg.zza, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzbch();
        }
        if (i2 == 4) {
            return new zzbcf(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
