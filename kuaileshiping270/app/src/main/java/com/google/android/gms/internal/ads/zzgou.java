package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgou extends zzgkl<zzgou, zzgot> implements zzglw {
    public static final zzgou zzb;
    public int zze;
    public int zzf;
    public zzgoh zzh;
    public zzgol zzi;
    public int zzj;
    public int zzm;
    public byte zzo = 2;
    public String zzg = "";
    public zzgkq zzk = zzgkl.zzaB();
    public String zzl = "";
    public zzgku<String> zzn = zzgkl.zzaE();

    static {
        zzgou zzgouVar = new zzgou();
        zzb = zzgouVar;
        zzgkl.zzaK(zzgou.class, zzgouVar);
    }

    public static zzgot zzc() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzf(zzgou zzgouVar, int i) {
        zzgouVar.zze |= 1;
        zzgouVar.zzf = i;
    }

    public static /* synthetic */ void zzg(zzgou zzgouVar, String str) {
        str.getClass();
        zzgouVar.zze |= 2;
        zzgouVar.zzg = str;
    }

    public static /* synthetic */ void zzh(zzgou zzgouVar, zzgoh zzgohVar) {
        zzgohVar.getClass();
        zzgouVar.zzh = zzgohVar;
        zzgouVar.zze |= 4;
    }

    public static /* synthetic */ void zzi(zzgou zzgouVar, String str) {
        str.getClass();
        zzgku<String> zzgkuVar = zzgouVar.zzn;
        if (!zzgkuVar.zzc()) {
            zzgouVar.zzn = zzgkl.zzaF(zzgkuVar);
        }
        zzgouVar.zzn.add(str);
    }

    public static /* synthetic */ void zzj(zzgou zzgouVar, int i) {
        zzgouVar.zzm = i - 1;
        zzgouVar.zze |= 64;
    }

    public final int zza() {
        return this.zzn.size();
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzo);
        }
        byte b = 1;
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\bဌ\u0006\t\u001a", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzgor.zza, "zzn"});
        }
        if (i2 == 3) {
            return new zzgou();
        }
        if (i2 == 4) {
            return new zzgot(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (obj == null) {
            b = 0;
        }
        this.zzo = b;
        return null;
    }

    public final String zze() {
        return this.zzg;
    }
}
