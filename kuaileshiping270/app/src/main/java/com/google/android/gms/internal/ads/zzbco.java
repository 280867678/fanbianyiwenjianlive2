package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbco extends zzgkl<zzbco, zzbcn> implements zzglw {
    public static final zzbco zzb;
    public int zze;
    public int zzg;
    public zzbdu zzi;
    public String zzf = "";
    public zzgkq zzh = zzgkl.zzaB();

    static {
        zzbco zzbcoVar = new zzbco();
        zzb = zzbcoVar;
        zzgkl.zzaK(zzbco.class, zzbcoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003\u0016\u0004ဉ\u0002", new Object[]{"zze", "zzf", "zzg", zzbcj.zza, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzbco();
        }
        if (i2 == 4) {
            return new zzbcn(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
