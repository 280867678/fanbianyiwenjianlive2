package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgez extends zzgkl<zzgez, zzgey> implements zzglw {
    public static final zzgez zzb;
    public zzgfc zze;
    public int zzf;
    public int zzg;

    static {
        zzgez zzgezVar = new zzgez();
        zzb = zzgezVar;
        zzgkl.zzaK(zzgez.class, zzgezVar);
    }

    public static zzgey zzc() {
        return zzb.zzat();
    }

    public static zzgez zze() {
        return zzb;
    }

    public static zzgez zzf(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgez) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzh(zzgez zzgezVar, zzgfc zzgfcVar) {
        zzgfcVar.getClass();
        zzgezVar.zze = zzgfcVar;
    }

    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgez();
        }
        if (i2 == 4) {
            return new zzgey(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgfc zzg() {
        zzgfc zzgfcVar = this.zze;
        return zzgfcVar == null ? zzgfc.zze() : zzgfcVar;
    }
}
