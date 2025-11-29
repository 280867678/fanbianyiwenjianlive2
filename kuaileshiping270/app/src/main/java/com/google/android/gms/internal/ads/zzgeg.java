package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgeg extends zzgkl<zzgeg, zzgef> implements zzglw {
    public static final zzgeg zzb;
    public zzgep zze;
    public zzgea zzf;
    public int zzg;

    static {
        zzgeg zzgegVar = new zzgeg();
        zzb = zzgegVar;
        zzgkl.zzaK(zzgeg.class, zzgegVar);
    }

    public static zzgef zzc() {
        return zzb.zzat();
    }

    public static zzgeg zze() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzgeg zzgegVar, zzgep zzgepVar) {
        zzgepVar.getClass();
        zzgegVar.zze = zzgepVar;
    }

    public static /* synthetic */ void zzh(zzgeg zzgegVar, zzgea zzgeaVar) {
        zzgeaVar.getClass();
        zzgegVar.zzf = zzgeaVar;
    }

    public final zzgea zza() {
        zzgea zzgeaVar = this.zzf;
        return zzgeaVar == null ? zzgea.zzd() : zzgeaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgeg();
        }
        if (i2 == 4) {
            return new zzgef(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgep zzf() {
        zzgep zzgepVar = this.zze;
        return zzgepVar == null ? zzgep.zzd() : zzgepVar;
    }

    public final int zzi() {
        int i = this.zzg;
        int i2 = 3;
        if (i == 0) {
            i2 = 2;
        } else if (i != 1) {
            i2 = i != 2 ? i != 3 ? 0 : 5 : 4;
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }
}
