package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbbk extends zzgkl<zzbbk, zzbbj> implements zzglw {
    public static final zzbbk zzb;
    public int zze;
    public int zzf;
    public zzbbo zzg;
    public zzbbq zzh;

    static {
        zzbbk zzbbkVar = new zzbbk();
        zzb = zzbbkVar;
        zzgkl.zzaK(zzbbk.class, zzbbkVar);
    }

    public static zzbbj zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzbbk zzbbkVar, zzbbo zzbboVar) {
        zzbboVar.getClass();
        zzbbkVar.zzg = zzbboVar;
        zzbbkVar.zze |= 2;
    }

    public static /* synthetic */ void zze(zzbbk zzbbkVar, zzbbq zzbbqVar) {
        zzbbqVar.getClass();
        zzbbkVar.zzh = zzbbqVar;
        zzbbkVar.zze |= 4;
    }

    public static /* synthetic */ void zzf(zzbbk zzbbkVar, int i) {
        zzbbkVar.zzf = 1;
        zzbbkVar.zze = 1 | zzbbkVar.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", zzbbm.zza, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzbbk();
        }
        if (i2 == 4) {
            return new zzbbj(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
