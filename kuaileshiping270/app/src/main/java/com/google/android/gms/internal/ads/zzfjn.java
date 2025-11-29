package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzfjn extends zzgkl<zzfjn, zzfjm> implements zzglw {
    public static final zzfjn zzb;
    public zzfjj zze;

    static {
        zzfjn zzfjnVar = new zzfjn();
        zzb = zzfjnVar;
        zzgkl.zzaK(zzfjn.class, zzfjnVar);
    }

    public static zzfjm zza() {
        return zzb.zzat();
    }

    public static /* synthetic */ void zzd(zzfjn zzfjnVar, zzfjj zzfjjVar) {
        zzfjjVar.getClass();
        zzfjnVar.zze = zzfjjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0001\u0000\u0000\u0006\u0006\u0001\u0000\u0000\u0000\u0006\t", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzfjn();
        }
        if (i2 == 4) {
            return new zzfjm(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
