package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgcc extends zzgkl<zzgcc, zzgcb> implements zzglw {
    public static final zzgcc zzb;
    public int zze;
    public zzgci zzf;
    public zzgew zzg;

    static {
        zzgcc zzgccVar = new zzgcc();
        zzb = zzgccVar;
        zzgkl.zzaK(zzgcc.class, zzgccVar);
    }

    public static zzgcb zzc() {
        return zzb.zzat();
    }

    public static zzgcc zze(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgcc) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzi(zzgcc zzgccVar, zzgci zzgciVar) {
        zzgciVar.getClass();
        zzgccVar.zzf = zzgciVar;
    }

    public static /* synthetic */ void zzj(zzgcc zzgccVar, zzgew zzgewVar) {
        zzgewVar.getClass();
        zzgccVar.zzg = zzgewVar;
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
            return zzgkl.zzaJ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgcc();
        }
        if (i2 == 4) {
            return new zzgcb(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgci zzf() {
        zzgci zzgciVar = this.zzf;
        return zzgciVar == null ? zzgci.zze() : zzgciVar;
    }

    public final zzgew zzg() {
        zzgew zzgewVar = this.zzg;
        return zzgewVar == null ? zzgew.zze() : zzgewVar;
    }
}
