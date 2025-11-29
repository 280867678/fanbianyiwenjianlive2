package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgok extends zzgkl<zzgok, zzgoj> implements zzglw {
    public static final zzgok zzb;
    public int zze;
    public int zzf;
    public zzgjf zzg;
    public zzgjf zzh;

    static {
        zzgok zzgokVar = new zzgok();
        zzb = zzgokVar;
        zzgkl.zzaK(zzgok.class, zzgokVar);
    }

    public zzgok() {
        zzgjf zzgjfVar = zzgjf.zzb;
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
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzgok();
        }
        if (i2 == 4) {
            return new zzgoj(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
