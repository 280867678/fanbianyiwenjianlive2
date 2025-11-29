package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgcu extends zzgkl<zzgcu, zzgct> implements zzglw {
    public static final zzgcu zzb;
    public zzgcx zze;
    public int zzf;

    static {
        zzgcu zzgcuVar = new zzgcu();
        zzb = zzgcuVar;
        zzgkl.zzaK(zzgcu.class, zzgcuVar);
    }

    public static zzgct zzc() {
        return zzb.zzat();
    }

    public static zzgcu zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgcu) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzg(zzgcu zzgcuVar, zzgcx zzgcxVar) {
        zzgcxVar.getClass();
        zzgcuVar.zze = zzgcxVar;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgcu();
        }
        if (i2 == 4) {
            return new zzgct(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgcx zzf() {
        zzgcx zzgcxVar = this.zze;
        return zzgcxVar == null ? zzgcx.zze() : zzgcxVar;
    }
}
