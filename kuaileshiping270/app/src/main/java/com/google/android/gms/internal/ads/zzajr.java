package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzajr extends zzgkl<zzajr, zzajq> implements zzglw {
    public static final zzajr zzb;
    public int zze;
    public long zzf;
    public int zzg;
    public boolean zzh;
    public zzgkq zzi = zzgkl.zzaB();
    public long zzj;

    static {
        zzajr zzajrVar = new zzajr();
        zzb = zzajrVar;
        zzgkl.zzaK(zzajr.class, zzajrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဂ\u0000\u0002င\u0001\u0003ဇ\u0002\u0004\u0016\u0005ဃ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzajr();
        }
        if (i2 == 4) {
            return new zzajq(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
