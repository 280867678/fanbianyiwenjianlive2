package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbda extends zzgkl<zzbda, zzbct> implements zzglw {
    public static final zzbda zzb;
    public int zze;
    public int zzf;
    public int zzg;

    static {
        zzbda zzbdaVar = new zzbda();
        zzb = zzbdaVar;
        zzgkl.zzaK(zzbda.class, zzbdaVar);
    }

    public static zzbct zza() {
        return zzb.zzat();
    }

    public static zzbda zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzbda zzbdaVar, int i) {
        zzbdaVar.zzf = i - 1;
        zzbdaVar.zze |= 1;
    }

    public static /* synthetic */ void zzj(zzbda zzbdaVar, int i) {
        zzbdaVar.zzg = i - 1;
        zzbdaVar.zze |= 2;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zze", "zzf", zzbcy.zza, "zzg", zzbcv.zza});
        }
        if (i2 == 3) {
            return new zzbda();
        }
        if (i2 == 4) {
            return new zzbct(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zze() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }

    public final int zzg() {
        int zza = zzbcw.zza(this.zzg);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zzh() {
        int zza = zzbcz.zza(this.zzf);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }
}
