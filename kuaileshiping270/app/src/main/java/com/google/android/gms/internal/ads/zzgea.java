package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgea extends zzgkl<zzgea, zzgdz> implements zzglw {
    public static final zzgea zzb;
    public zzgfi zze;

    static {
        zzgea zzgeaVar = new zzgea();
        zzb = zzgeaVar;
        zzgkl.zzaK(zzgea.class, zzgeaVar);
    }

    public static zzgdz zza() {
        return zzb.zzat();
    }

    public static zzgea zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzf(zzgea zzgeaVar, zzgfi zzgfiVar) {
        zzgfiVar.getClass();
        zzgeaVar.zze = zzgfiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzgea();
        }
        if (i2 == 4) {
            return new zzgdz(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgfi zze() {
        zzgfi zzgfiVar = this.zze;
        return zzgfiVar == null ? zzgfi.zzd() : zzgfiVar;
    }
}
