package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzfni extends zzgkl<zzfni, zzfng> implements zzglw {
    public static final zzfni zzb;
    public int zze;
    public int zzf;
    public String zzg = "";
    public String zzh = "";
    public zzfne zzi;

    static {
        zzfni zzfniVar = new zzfni();
        zzb = zzfniVar;
        zzgkl.zzaK(zzfni.class, zzfniVar);
    }

    public static zzfng zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzfni zzfniVar, String str) {
        str.getClass();
        zzfniVar.zze |= 2;
        zzfniVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzfni zzfniVar, zzfne zzfneVar) {
        zzfneVar.getClass();
        zzfniVar.zzi = zzfneVar;
        zzfniVar.zze |= 8;
    }

    public static /* synthetic */ void zzf(zzfni zzfniVar, int i) {
        zzfniVar.zzf = 1;
        zzfniVar.zze = 1 | zzfniVar.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", zzfnh.zza, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzfni();
        }
        if (i2 == 4) {
            return new zzfng(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
