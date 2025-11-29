package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgow extends zzgkl<zzgow, zzgov> implements zzglw {
    public static final zzgow zzb;
    public int zze;
    public String zzf = "";
    public long zzg;
    public boolean zzh;

    static {
        zzgow zzgowVar = new zzgow();
        zzb = zzgowVar;
        zzgkl.zzaK(zzgow.class, zzgowVar);
    }

    public static zzgov zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzgow zzgowVar, String str) {
        zzgowVar.zze |= 1;
        zzgowVar.zzf = str;
    }

    public static /* synthetic */ void zze(zzgow zzgowVar, long j) {
        zzgowVar.zze |= 2;
        zzgowVar.zzg = j;
    }

    public static /* synthetic */ void zzf(zzgow zzgowVar, boolean z) {
        zzgowVar.zze |= 4;
        zzgowVar.zzh = z;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzgow();
        }
        if (i2 == 4) {
            return new zzgov(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
