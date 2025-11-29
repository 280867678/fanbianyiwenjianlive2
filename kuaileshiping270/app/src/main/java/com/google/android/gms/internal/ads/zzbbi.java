package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbbi extends zzgkl<zzbbi, zzbbh> implements zzglw {
    public static final zzbbi zzb;
    public int zze;
    public int zzf;
    public zzbby zzh;
    public zzbca zzi;
    public zzbcc zzk;
    public zzbdm zzl;
    public zzbdc zzm;
    public zzbcq zzn;
    public zzbcs zzo;
    public int zzg = 1000;
    public zzgku<zzbbw> zzj = zzgkl.zzaE();
    public zzgku<zzbdy> zzp = zzgkl.zzaE();

    static {
        zzbbi zzbbiVar = new zzbbi();
        zzb = zzbbiVar;
        zzgkl.zzaK(zzbbi.class, zzbbiVar);
    }

    public static zzbbi zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzbbi zzbbiVar, zzbbg zzbbgVar) {
        zzbbiVar.zzf = zzbbgVar.zza();
        zzbbiVar.zze |= 1;
    }

    public static /* synthetic */ void zzf(zzbbi zzbbiVar, zzbca zzbcaVar) {
        zzbcaVar.getClass();
        zzbbiVar.zzi = zzbcaVar;
        zzbbiVar.zze |= 8;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007ဌ\u0000\bဌ\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zze", "zzf", zzbbg.zzc(), "zzg", zzbcj.zza, "zzh", "zzi", "zzj", zzbbw.class, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", zzbdy.class});
        }
        if (i2 == 3) {
            return new zzbbi();
        }
        if (i2 == 4) {
            return new zzbbh(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzbca zzd() {
        zzbca zzbcaVar = this.zzi;
        return zzbcaVar == null ? zzbca.zzc() : zzbcaVar;
    }
}
