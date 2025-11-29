package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbcq extends zzgkl<zzbcq, zzbcp> implements zzglw {
    public static final zzbcq zzb;
    public int zze;
    public int zzf;
    public zzgkq zzg = zzgkl.zzaB();

    static {
        zzbcq zzbcqVar = new zzbcq();
        zzb = zzbcqVar;
        zzgkl.zzaK(zzbcq.class, zzbcqVar);
    }

    public static /* synthetic */ zzbcq zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u0016", new Object[]{"zze", "zzf", zzbcj.zza, "zzg"});
        }
        if (i2 == 3) {
            return new zzbcq();
        }
        if (i2 == 4) {
            return new zzbcp(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
