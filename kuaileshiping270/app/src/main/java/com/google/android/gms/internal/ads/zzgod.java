package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgod extends zzgkl<zzgod, zzgoc> implements zzglw {
    public static final zzgod zzb;
    public int zze;
    public zzgjf zzf;
    public zzgjf zzg;
    public byte zzh = 2;

    static {
        zzgod zzgodVar = new zzgod();
        zzb = zzgodVar;
        zzgkl.zzaK(zzgod.class, zzgodVar);
    }

    public zzgod() {
        zzgjf zzgjfVar = zzgjf.zzb;
        this.zzf = zzgjfVar;
        this.zzg = zzgjfVar;
    }

    public static zzgoc zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzgod zzgodVar, zzgjf zzgjfVar) {
        zzgodVar.zze |= 1;
        zzgodVar.zzf = zzgjfVar;
    }

    public static /* synthetic */ void zze(zzgod zzgodVar, zzgjf zzgjfVar) {
        zzgodVar.zze |= 2;
        zzgodVar.zzg = zzgjfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte b = 1;
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgod();
        }
        if (i2 == 4) {
            return new zzgoc(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (obj == null) {
            b = 0;
        }
        this.zzh = b;
        return null;
    }
}
