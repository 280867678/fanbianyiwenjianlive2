package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaka extends zzgkl<zzaka, zzajz> implements zzglw {
    public static final zzaka zzb;
    public int zze;
    public String zzf = "";

    static {
        zzaka zzakaVar = new zzaka();
        zzb = zzakaVar;
        zzgkl.zzaK(zzaka.class, zzakaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzaka();
        }
        if (i2 == 4) {
            return new zzajz(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
