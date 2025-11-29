package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzfjj extends zzgkl<zzfjj, zzfji> implements zzglw {
    public static final zzfjj zzb;
    public int zze;
    public boolean zzf;
    public long zzg;
    public int zzh;
    public int zzl;
    public int zzm;
    public int zzn;
    public long zzo;
    public int zzp;
    public String zzi = "";
    public String zzj = "";
    public String zzk = "";
    public String zzq = "";
    public String zzr = "";
    public String zzs = "";
    public String zzt = "";
    public String zzu = "";

    static {
        zzfjj zzfjjVar = new zzfjj();
        zzb = zzfjjVar;
        zzgkl.zzaK(zzfjj.class, zzfjjVar);
    }

    public static zzfji zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzi = str;
    }

    public static /* synthetic */ void zze(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzj = str;
    }

    public static /* synthetic */ void zzf(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzk = str;
    }

    public static /* synthetic */ void zzj(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzq = str;
    }

    public static /* synthetic */ void zzk(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzr = str;
    }

    public static /* synthetic */ void zzl(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzs = str;
    }

    public static /* synthetic */ void zzo(zzfjj zzfjjVar, String str) {
        str.getClass();
        zzfjjVar.zzu = str;
    }

    public static /* synthetic */ void zzr(zzfjj zzfjjVar, int i) {
        if (i != 1) {
            zzfjjVar.zzm = i - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void zzs(zzfjj zzfjjVar, int i) {
        if (i != 1) {
            zzfjjVar.zzp = i - 2;
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0011\u0000\u0000\u0001\u0011\u0011\u0000\u0000\u0000\u0001\f\u0002\u0007\u0003\u0002\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\f\n\u0004\u000b\u0002\f\f\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i2 == 3) {
            return new zzfjj();
        }
        if (i2 == 4) {
            return new zzfji(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
