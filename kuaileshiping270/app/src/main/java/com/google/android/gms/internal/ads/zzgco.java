package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgco extends zzgkl<zzgco, zzgcn> implements zzglw {
    public static final zzgco zzb;
    public int zze;

    static {
        zzgco zzgcoVar = new zzgco();
        zzb = zzgcoVar;
        zzgkl.zzaK(zzgco.class, zzgcoVar);
    }

    public static zzgcn zzc() {
        return zzb.zzat();
    }

    public static zzgco zze() {
        return zzb;
    }

    public final int zza() {
        return this.zze;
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
            return new zzgco();
        }
        if (i2 == 4) {
            return new zzgcn(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
