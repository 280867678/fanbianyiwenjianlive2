package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbca extends zzgkl<zzbca, zzbbz> implements zzglw {
    public static final zzbca zzb;
    public int zze;
    public String zzf = "";
    public zzgku<zzbbw> zzg = zzgkl.zzaE();
    public int zzh = 1000;
    public int zzi = 1000;
    public int zzj = 1000;

    static {
        zzbca zzbcaVar = new zzbca();
        zzb = zzbcaVar;
        zzgkl.zzaK(zzbca.class, zzbcaVar);
    }

    public static zzbca zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzbca zzbcaVar, String str) {
        str.getClass();
        zzbcaVar.zze |= 1;
        zzbcaVar.zzf = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            zzgkp zzgkpVar = zzbcj.zza;
            return zzgkl.zzaJ(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဌ\u0002\u0005ဌ\u0003", new Object[]{"zze", "zzf", "zzg", zzbbw.class, "zzh", zzgkpVar, "zzi", zzgkpVar, "zzj", zzgkpVar});
        } else if (i2 == 3) {
            return new zzbca();
        } else {
            if (i2 == 4) {
                return new zzbbz(null);
            }
            if (i2 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
