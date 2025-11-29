package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbby extends zzgkl<zzbby, zzbbx> implements zzglw {
    public static final zzbby zzb;
    public int zze;
    public String zzf = "";
    public zzgku<zzbbw> zzg = zzgkl.zzaE();
    public int zzh;

    static {
        zzbby zzbbyVar = new zzbby();
        zzb = zzbbyVar;
        zzgkl.zzaK(zzbby.class, zzbbyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဌ\u0001", new Object[]{"zze", "zzf", "zzg", zzbbw.class, "zzh", zzbcj.zza});
        }
        if (i2 == 3) {
            return new zzbby();
        }
        if (i2 == 4) {
            return new zzbbx(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
