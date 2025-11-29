package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgog extends zzgkl<zzgog, zzgof> implements zzglw {
    public static final zzgog zzb;
    public int zze;
    public zzgjf zzf;
    public zzgjf zzg;
    public zzgjf zzh;

    static {
        zzgog zzgogVar = new zzgog();
        zzb = zzgogVar;
        zzgkl.zzaK(zzgog.class, zzgogVar);
    }

    public zzgog() {
        zzgjf zzgjfVar = zzgjf.zzb;
        this.zzf = zzgjfVar;
        this.zzg = zzgjfVar;
        this.zzh = zzgjfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzgog();
        }
        if (i2 == 4) {
            return new zzgof(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
