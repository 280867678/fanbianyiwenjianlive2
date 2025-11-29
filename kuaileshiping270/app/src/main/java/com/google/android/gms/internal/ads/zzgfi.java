package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgfi extends zzgkl<zzgfi, zzgfh> implements zzglw {
    public static final zzgfi zzb;
    public String zze = "";
    public zzgjf zzf = zzgjf.zzb;
    public int zzg;

    static {
        zzgfi zzgfiVar = new zzgfi();
        zzb = zzgfiVar;
        zzgkl.zzaK(zzgfi.class, zzgfiVar);
    }

    public static zzgfh zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ zzgfi zzc() {
        return zzb;
    }

    public static zzgfi zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzgfi zzgfiVar, String str) {
        str.getClass();
        zzgfiVar.zze = str;
    }

    public static /* synthetic */ void zzh(zzgfi zzgfiVar, zzgjf zzgjfVar) {
        zzgfiVar.zzf = zzgjfVar;
    }

    public static /* synthetic */ void zzj(zzgfi zzgfiVar, int i) {
        zzgfiVar.zzg = zzggj.zza(i);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgfi();
        }
        if (i2 == 4) {
            return new zzgfh(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgjf zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zze;
    }

    public final int zzi() {
        int zzb2 = zzggj.zzb(this.zzg);
        if (zzb2 == 0) {
            return 1;
        }
        return zzb2;
    }
}
