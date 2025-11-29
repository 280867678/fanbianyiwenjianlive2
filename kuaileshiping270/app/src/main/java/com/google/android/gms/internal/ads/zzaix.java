package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaix extends zzgkl<zzaix, zzaiw> implements zzglw {
    public static final zzaix zzb;
    public int zze;
    public String zzf = "";
    public String zzg = "";
    public String zzh = "";
    public String zzi = "";
    public String zzj = "";
    public String zzk = "";

    static {
        zzaix zzaixVar = new zzaix();
        zzb = zzaixVar;
        zzgkl.zzaK(zzaix.class, zzaixVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new zzaix();
        }
        if (i2 == 4) {
            return new zzaiw(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
