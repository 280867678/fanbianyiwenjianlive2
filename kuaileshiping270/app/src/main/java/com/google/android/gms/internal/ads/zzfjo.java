package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzfjo extends zzgkl<zzfjo, zzfjl> implements zzglw {
    public static final zzfjo zzb;
    public zzgku<zzfjn> zze = zzgkl.zzaE();

    static {
        zzfjo zzfjoVar = new zzfjo();
        zzb = zzfjoVar;
        zzgkl.zzaK(zzfjo.class, zzfjoVar);
    }

    public static zzfjl zzc() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzf(zzfjo zzfjoVar, zzfjn zzfjnVar) {
        zzfjnVar.getClass();
        zzgku<zzfjn> zzgkuVar = zzfjoVar.zze;
        if (!zzgkuVar.zzc()) {
            zzfjoVar.zze = zzgkl.zzaF(zzgkuVar);
        }
        zzfjoVar.zze.add(zzfjnVar);
    }

    public final int zza() {
        return this.zze.size();
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzfjn.class});
        }
        if (i2 == 3) {
            return new zzfjo();
        }
        if (i2 == 4) {
            return new zzfjl(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
