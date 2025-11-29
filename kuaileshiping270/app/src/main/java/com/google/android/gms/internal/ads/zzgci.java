package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgci extends zzgkl<zzgci, zzgch> implements zzglw {
    public static final zzgci zzb;
    public int zze;
    public zzgco zzf;
    public zzgjf zzg = zzgjf.zzb;

    static {
        zzgci zzgciVar = new zzgci();
        zzb = zzgciVar;
        zzgkl.zzaK(zzgci.class, zzgciVar);
    }

    public static zzgch zzc() {
        return zzb.zzat();
    }

    public static zzgci zze() {
        return zzb;
    }

    public static zzgci zzf(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgci) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzj(zzgci zzgciVar, zzgco zzgcoVar) {
        zzgcoVar.getClass();
        zzgciVar.zzf = zzgcoVar;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgci();
        }
        if (i2 == 4) {
            return new zzgch(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgco zzg() {
        zzgco zzgcoVar = this.zzf;
        return zzgcoVar == null ? zzgco.zze() : zzgcoVar;
    }

    public final zzgjf zzh() {
        return this.zzg;
    }
}
