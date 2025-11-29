package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzged extends zzgkl<zzged, zzgec> implements zzglw {
    public static final zzged zzb;
    public zzgeg zze;

    static {
        zzged zzgedVar = new zzged();
        zzb = zzgedVar;
        zzgkl.zzaK(zzged.class, zzgedVar);
    }

    public static zzgec zza() {
        return zzb.zzat();
    }

    public static zzged zzd(zzgjf zzgjfVar, zzgjx zzgjxVar) throws zzgkx {
        return (zzged) zzgkl.zzay(zzb, zzgjfVar, zzgjxVar);
    }

    public static /* synthetic */ void zzf(zzged zzgedVar, zzgeg zzgegVar) {
        zzgegVar.getClass();
        zzgedVar.zze = zzgegVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzged();
        }
        if (i2 == 4) {
            return new zzgec(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgeg zze() {
        zzgeg zzgegVar = this.zze;
        return zzgegVar == null ? zzgeg.zze() : zzgegVar;
    }
}
