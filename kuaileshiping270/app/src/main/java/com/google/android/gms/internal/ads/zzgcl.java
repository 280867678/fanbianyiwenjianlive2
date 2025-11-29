package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgcl extends zzgkl<zzgcl, zzgck> implements zzglw {
    public static final zzgcl zzb;
    public zzgco zze;
    public int zzf;

    static {
        zzgcl zzgclVar = new zzgcl();
        zzb = zzgclVar;
        zzgkl.zzaK(zzgcl.class, zzgclVar);
    }

    public static zzgck zzc() {
        return zzb.zzat();
    }

    public static zzgcl zze() {
        return zzb;
    }

    public static zzgcl zzf(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzgcl) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzh(zzgcl zzgclVar, zzgco zzgcoVar) {
        zzgcoVar.getClass();
        zzgclVar.zze = zzgcoVar;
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
            return new zzgcl();
        }
        if (i2 == 4) {
            return new zzgck(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgco zzg() {
        zzgco zzgcoVar = this.zze;
        return zzgcoVar == null ? zzgco.zze() : zzgcoVar;
    }
}
