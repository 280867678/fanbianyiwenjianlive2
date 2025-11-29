package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgfy extends zzgkl<zzgfy, zzgfx> implements zzglw {
    public static final zzgfy zzb;
    public int zze;
    public zzggb zzf;

    static {
        zzgfy zzgfyVar = new zzgfy();
        zzb = zzgfyVar;
        zzgkl.zzaK(zzgfy.class, zzgfyVar);
    }

    public static zzgfx zzc() {
        return zzb.zzat();
    }

    public static zzgfy zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgfy) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzh(zzgfy zzgfyVar, zzggb zzggbVar) {
        zzggbVar.getClass();
        zzgfyVar.zzf = zzggbVar;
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
            return new zzgfy();
        }
        if (i2 == 4) {
            return new zzgfx(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzggb zzf() {
        zzggb zzggbVar = this.zzf;
        return zzggbVar == null ? zzggb.zzc() : zzggbVar;
    }
}
