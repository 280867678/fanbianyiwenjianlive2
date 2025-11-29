package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaip extends zzgkl<zzaip, zzail> implements zzglw {
    public static final zzaip zzb;
    public int zze;
    public long zzg;
    public long zzk;
    public long zzl;
    public long zzn;
    public int zzr;
    public String zzf = "";
    public String zzh = "";
    public String zzi = "";
    public String zzj = "";
    public String zzm = "";
    public String zzo = "";
    public String zzp = "";
    public zzgku<zzain> zzq = zzgkl.zzaE();

    static {
        zzaip zzaipVar = new zzaip();
        zzb = zzaipVar;
        zzgkl.zzaK(zzaip.class, zzaipVar);
    }

    public static zzail zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzaip zzaipVar, long j) {
        zzaipVar.zze |= 2;
        zzaipVar.zzg = j;
    }

    public static /* synthetic */ void zze(zzaip zzaipVar, String str) {
        str.getClass();
        zzaipVar.zze |= 4;
        zzaipVar.zzh = str;
    }

    public static /* synthetic */ void zzf(zzaip zzaipVar, String str) {
        str.getClass();
        zzaipVar.zze |= 8;
        zzaipVar.zzi = str;
    }

    public static /* synthetic */ void zzg(zzaip zzaipVar, String str) {
        zzaipVar.zze |= 16;
        zzaipVar.zzj = str;
    }

    public static /* synthetic */ void zzh(zzaip zzaipVar, String str) {
        zzaipVar.zze |= 1024;
        zzaipVar.zzp = str;
    }

    public static /* synthetic */ void zzi(zzaip zzaipVar, String str) {
        str.getClass();
        zzaipVar.zze |= 1;
        zzaipVar.zzf = str;
    }

    public static /* synthetic */ void zzj(zzaip zzaipVar, int i) {
        zzaipVar.zzr = i - 1;
        zzaipVar.zze |= 2048;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\rဌ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", zzain.class, "zzr", zzaio.zza});
        }
        if (i2 == 3) {
            return new zzaip();
        }
        if (i2 == 4) {
            return new zzail(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
