package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbeh extends zzgkl<zzbeh, zzbeg> implements zzglw {
    public static final zzbeh zzb;
    public int zze;
    public int zzf = 1000;
    public zzbed zzg;
    public int zzh;
    public int zzi;
    public int zzj;

    static {
        zzbeh zzbehVar = new zzbeh();
        zzb = zzbehVar;
        zzgkl.zzaK(zzbeh.class, zzbehVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zze", "zzf", zzbcj.zza, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzbeh();
        }
        if (i2 == 4) {
            return new zzbeg(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
