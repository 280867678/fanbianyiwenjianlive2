package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzain extends zzgkl<zzain, zzaim> implements zzglw {
    public static final zzain zzb;
    public int zze;
    public String zzf = "";
    public String zzg = "";

    static {
        zzain zzainVar = new zzain();
        zzb = zzainVar;
        zzgkl.zzaK(zzain.class, zzainVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzain();
        }
        if (i2 == 4) {
            return new zzaim(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
