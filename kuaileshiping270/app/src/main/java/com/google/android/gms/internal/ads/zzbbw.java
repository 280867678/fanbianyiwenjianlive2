package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbbw extends zzgkl<zzbbw, zzbbv> implements zzglw {
    public static final zzbbw zzb;
    public int zze;
    public int zzf;
    public zzbdq zzg;

    static {
        zzbbw zzbbwVar = new zzbbw();
        zzb = zzbbwVar;
        zzgkl.zzaK(zzbbw.class, zzbbwVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzbbu.zzc(), "zzg"});
        }
        if (i2 == 3) {
            return new zzbbw();
        }
        if (i2 == 4) {
            return new zzbbv(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
