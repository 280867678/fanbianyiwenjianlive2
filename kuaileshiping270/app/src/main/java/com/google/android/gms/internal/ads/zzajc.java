package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzajc extends zzgkl<zzajc, zzajb> implements zzglw {
    public static final zzajc zzb;
    public int zze;
    public int zzf;

    static {
        zzajc zzajcVar = new zzajc();
        zzb = zzajcVar;
        zzgkl.zzaK(zzajc.class, zzajcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zze", "zzf", zzajg.zza});
        }
        if (i2 == 3) {
            return new zzajc();
        }
        if (i2 == 4) {
            return new zzajb(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
