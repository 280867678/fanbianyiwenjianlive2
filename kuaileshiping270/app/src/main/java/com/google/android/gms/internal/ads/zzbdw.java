package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbdw extends zzgkl<zzbdw, zzbdv> implements zzglw {
    public static final zzbdw zzb;
    public int zze;
    public int zzf;
    public int zzg;
    public int zzh;

    static {
        zzbdw zzbdwVar = new zzbdw();
        zzb = zzbdwVar;
        zzgkl.zzaK(zzbdw.class, zzbdwVar);
    }

    public static zzbdv zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzbdw zzbdwVar, int i) {
        zzbdwVar.zze |= 1;
        zzbdwVar.zzf = i;
    }

    public static /* synthetic */ void zze(zzbdw zzbdwVar, int i) {
        zzbdwVar.zze |= 2;
        zzbdwVar.zzg = i;
    }

    public static /* synthetic */ void zzf(zzbdw zzbdwVar, int i) {
        zzbdwVar.zze |= 4;
        zzbdwVar.zzh = i;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzbdw();
        }
        if (i2 == 4) {
            return new zzbdv(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
