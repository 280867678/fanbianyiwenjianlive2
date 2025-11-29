package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbdm extends zzgkl<zzbdm, zzbdl> implements zzglw {
    public static final zzbdm zzb;
    public int zze;
    public int zzf = 1000;
    public int zzg = 1000;
    public int zzh;
    public int zzi;
    public int zzj;
    public int zzk;
    public int zzl;
    public int zzm;
    public int zzn;
    public int zzo;
    public zzbdo zzp;

    static {
        zzbdm zzbdmVar = new zzbdm();
        zzb = zzbdmVar;
        zzgkl.zzaK(zzbdm.class, zzbdmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            zzgkp zzgkpVar = zzbcj.zza;
            return zzgkl.zzaJ(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bဉ\n", new Object[]{"zze", "zzf", zzgkpVar, "zzg", zzgkpVar, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        } else if (i2 == 3) {
            return new zzbdm();
        } else {
            if (i2 == 4) {
                return new zzbdl(null);
            }
            if (i2 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
