package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzggs extends zzgkl<zzggs, zzggr> implements zzglw {
    public static final zzggs zzb;
    public int zze;

    static {
        zzggs zzggsVar = new zzggs();
        zzb = zzggsVar;
        zzgkl.zzaK(zzggs.class, zzggsVar);
    }

    public static zzggs zzc() {
        return zzb;
    }

    public static zzggs zzd(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzggs) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzggs();
        }
        if (i2 == 4) {
            return new zzggr(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
