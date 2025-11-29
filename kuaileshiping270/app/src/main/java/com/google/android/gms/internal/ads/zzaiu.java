package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaiu extends zzgkl<zzaiu, zzait> implements zzglw {
    public static final zzaiu zzb;
    public int zze;
    public int zzf = 2;

    static {
        zzaiu zzaiuVar = new zzaiu();
        zzb = zzaiuVar;
        zzgkl.zzaK(zzaiu.class, zzaiuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001bဌ\u0000", new Object[]{"zze", "zzf", zzaiv.zza});
        }
        if (i2 == 3) {
            return new zzaiu();
        }
        if (i2 == 4) {
            return new zzait(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
