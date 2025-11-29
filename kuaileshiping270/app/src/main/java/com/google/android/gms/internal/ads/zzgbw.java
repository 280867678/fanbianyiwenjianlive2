package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgbw extends zzgkl<zzgbw, zzgbv> implements zzglw {
    public static final zzgbw zzb;
    public int zze;
    public zzgbz zzf;

    static {
        zzgbw zzgbwVar = new zzgbw();
        zzb = zzgbwVar;
        zzgkl.zzaK(zzgbw.class, zzgbwVar);
    }

    public static zzgbv zzc() {
        return zzb.zzat();
    }

    public static zzgbw zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgbw) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzh(zzgbw zzgbwVar, zzgbz zzgbzVar) {
        zzgbzVar.getClass();
        zzgbwVar.zzf = zzgbzVar;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgbw();
        }
        if (i2 == 4) {
            return new zzgbv(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgbz zzf() {
        zzgbz zzgbzVar = this.zzf;
        return zzgbzVar == null ? zzgbz.zze() : zzgbzVar;
    }
}
