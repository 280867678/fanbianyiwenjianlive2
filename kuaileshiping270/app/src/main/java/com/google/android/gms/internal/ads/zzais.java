package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzais extends zzgkl<zzais, zzair> implements zzglw {
    public static final zzais zzb;
    public int zze;
    public zzaiu zzf;
    public zzaix zzg;

    static {
        zzais zzaisVar = new zzais();
        zzb = zzaisVar;
        zzgkl.zzaK(zzais.class, zzaisVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzais();
        }
        if (i2 == 4) {
            return new zzair(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
