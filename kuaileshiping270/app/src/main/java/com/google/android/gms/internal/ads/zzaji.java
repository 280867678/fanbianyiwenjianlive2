package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaji extends zzgkl<zzaji, zzajh> implements zzglw {
    public static final zzaji zzb;
    public int zze;
    public int zzf;
    public long zzg = -1;

    static {
        zzaji zzajiVar = new zzaji();
        zzb = zzajiVar;
        zzgkl.zzaK(zzaji.class, zzajiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", zzaje.zza, "zzg"});
        }
        if (i2 == 3) {
            return new zzaji();
        }
        if (i2 == 4) {
            return new zzajh(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
