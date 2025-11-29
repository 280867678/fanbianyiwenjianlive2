package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgfc extends zzgkl<zzgfc, zzgfb> implements zzglw {
    public static final zzgfc zzb;
    public int zze;
    public int zzf;

    static {
        zzgfc zzgfcVar = new zzgfc();
        zzb = zzgfcVar;
        zzgkl.zzaK(zzgfc.class, zzgfcVar);
    }

    public static zzgfb zzc() {
        return zzb.zzat();
    }

    public static zzgfc zze() {
        return zzb;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgfc();
        }
        if (i2 == 4) {
            return new zzgfb(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzg() {
        int zzb2 = zzget.zzb(this.zze);
        if (zzb2 == 0) {
            return 1;
        }
        return zzb2;
    }
}
