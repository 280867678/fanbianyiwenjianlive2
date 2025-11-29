package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbcm extends zzgkl<zzbcm, zzbcl> implements zzglw {
    public static final zzbcm zzb;
    public int zze;
    public int zzf;
    public int zzh;
    public zzbdw zzj;
    public zzbce zzl;
    public zzbch zzm;
    public zzbda zzn;
    public zzbbi zzo;
    public zzbdk zzp;
    public zzber zzq;
    public zzbbr zzr;
    public String zzg = "";
    public int zzi = 1000;
    public zzgkt zzk = zzgkl.zzaD();

    static {
        zzbcm zzbcmVar = new zzbcm();
        zzb = zzbcmVar;
        zzgkl.zzaK(zzbcm.class, zzbcmVar);
    }

    public static zzbcl zzd() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzg(zzbcm zzbcmVar, String str) {
        str.getClass();
        zzbcmVar.zze |= 2;
        zzbcmVar.zzg = str;
    }

    public static /* synthetic */ void zzh(zzbcm zzbcmVar, Iterable iterable) {
        zzgkt zzgktVar = zzbcmVar.zzk;
        if (!zzgktVar.zzc()) {
            int size = zzgktVar.size();
            zzbcmVar.zzk = zzgktVar.zza(size == 0 ? 10 : size + size);
        }
        zzgin.zzap(iterable, zzbcmVar.zzk);
    }

    public static /* synthetic */ void zzj(zzbcm zzbcmVar, zzbce zzbceVar) {
        zzbceVar.getClass();
        zzbcmVar.zzl = zzbceVar;
        zzbcmVar.zze |= 32;
    }

    public static /* synthetic */ void zzk(zzbcm zzbcmVar, zzbbi zzbbiVar) {
        zzbbiVar.getClass();
        zzbcmVar.zzo = zzbbiVar;
        zzbcmVar.zze |= 256;
    }

    public static /* synthetic */ void zzl(zzbcm zzbcmVar, zzbdk zzbdkVar) {
        zzbdkVar.getClass();
        zzbcmVar.zzp = zzbdkVar;
        zzbcmVar.zze |= 512;
    }

    public static /* synthetic */ void zzm(zzbcm zzbcmVar, zzber zzberVar) {
        zzberVar.getClass();
        zzbcmVar.zzq = zzberVar;
        zzbcmVar.zze |= 1024;
    }

    public static /* synthetic */ void zzn(zzbcm zzbcmVar, zzbbr zzbbrVar) {
        zzbbrVar.getClass();
        zzbcmVar.zzr = zzbbrVar;
        zzbcmVar.zze |= 2048;
    }

    public final zzbbi zza() {
        zzbbi zzbbiVar = this.zzo;
        return zzbbiVar == null ? zzbbi.zzc() : zzbbiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\fဌ\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzbcj.zza, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new zzbcm();
        }
        if (i2 == 4) {
            return new zzbcl(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzbce zzc() {
        zzbce zzbceVar = this.zzl;
        return zzbceVar == null ? zzbce.zzc() : zzbceVar;
    }

    public final String zzf() {
        return this.zzg;
    }
}
