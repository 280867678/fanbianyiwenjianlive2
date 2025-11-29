package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbce extends zzgkl<zzbce, zzbcd> implements zzglw {
    public static final zzbce zzb;
    public int zze;
    public zzbdu zzg;
    public int zzh;
    public zzbdw zzi;
    public int zzj;
    public String zzf = "";
    public int zzk = 1000;
    public int zzl = 1000;
    public int zzm = 1000;

    static {
        zzbce zzbceVar = new zzbce();
        zzb = zzbceVar;
        zzgkl.zzaK(zzbce.class, zzbceVar);
    }

    public static zzbce zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzbce zzbceVar, String str) {
        zzbceVar.zze |= 1;
        zzbceVar.zzf = str;
    }

    public static /* synthetic */ void zze(zzbce zzbceVar, zzbdw zzbdwVar) {
        zzbdwVar.getClass();
        zzbceVar.zzi = zzbdwVar;
        zzbceVar.zze |= 8;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            zzgkp zzgkpVar = zzbcj.zza;
            return zzgkl.zzaJ(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဌ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzgkpVar, "zzl", zzgkpVar, "zzm", zzgkpVar});
        } else if (i2 == 3) {
            return new zzbce();
        } else {
            if (i2 == 4) {
                return new zzbcd(null);
            }
            if (i2 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
