package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgfu extends zzgkl<zzgfu, zzgft> implements zzglw {
    public static final zzgfu zzb;
    public String zze = "";
    public int zzf;
    public int zzg;
    public int zzh;

    static {
        zzgfu zzgfuVar = new zzgfu();
        zzb = zzgfuVar;
        zzgkl.zzaK(zzgfu.class, zzgfuVar);
    }

    public static zzgft zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzgfu zzgfuVar, String str) {
        str.getClass();
        zzgfuVar.zze = str;
    }

    public static /* synthetic */ void zzg(zzgfu zzgfuVar, int i) {
        if (i != 1) {
            zzgfuVar.zzf = i - 2;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzgfu();
        }
        if (i2 == 4) {
            return new zzgft(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
