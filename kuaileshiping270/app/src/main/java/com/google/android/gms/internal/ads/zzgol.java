package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgol extends zzgkl<zzgol, zzgoi> implements zzglw {
    public static final zzgol zzb;
    public int zze;
    public zzgok zzf;
    public zzgjf zzh;
    public zzgjf zzi;
    public int zzj;
    public zzgjf zzk;
    public byte zzl = 2;
    public zzgku<zzgod> zzg = zzgkl.zzaE();

    static {
        zzgol zzgolVar = new zzgol();
        zzb = zzgolVar;
        zzgkl.zzaK(zzgol.class, zzgolVar);
    }

    public zzgol() {
        zzgjf zzgjfVar = zzgjf.zzb;
        this.zzh = zzgjfVar;
        this.zzi = zzgjfVar;
        this.zzk = zzgjfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        byte b = 1;
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zze", "zzf", "zzg", zzgod.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new zzgol();
        }
        if (i2 == 4) {
            return new zzgoi(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (obj == null) {
            b = 0;
        }
        this.zzl = b;
        return null;
    }
}
