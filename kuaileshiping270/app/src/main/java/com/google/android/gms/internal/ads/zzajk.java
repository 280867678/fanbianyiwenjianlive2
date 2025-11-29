package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzajk extends zzgkl<zzajk, zzajj> implements zzglw {
    public static final zzajk zzb;
    public int zze;
    public long zzf = -1;
    public int zzg = 1000;

    static {
        zzajk zzajkVar = new zzajk();
        zzb = zzajkVar;
        zzgkl.zzaK(zzajk.class, zzajkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဌ\u0001", new Object[]{"zze", "zzf", "zzg", zzajv.zza});
        }
        if (i2 == 3) {
            return new zzajk();
        }
        if (i2 == 4) {
            return new zzajj(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
