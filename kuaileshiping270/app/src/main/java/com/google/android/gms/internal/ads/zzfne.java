package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzfne extends zzgkl<zzfne, zzfnd> implements zzglw {
    public static final zzgkr<Integer, Object> zzb = new zzfnb();
    public static final zzfne zze;
    public int zzf;
    public zzgkq zzg = zzgkl.zzaB();
    public String zzh = "";
    public String zzi = "";
    public String zzj = "";

    static {
        zzfne zzfneVar = new zzfne();
        zze = zzfneVar;
        zzgkl.zzaK(zzfne.class, zzfneVar);
    }

    public static zzfnd zza() {
        return zze.zzat();
    }

    public static /* synthetic */ void zzd(zzfne zzfneVar, String str) {
        str.getClass();
        zzfneVar.zzf |= 1;
        zzfneVar.zzh = str;
    }

    public static /* synthetic */ void zze(zzfne zzfneVar, int i) {
        zzgkq zzgkqVar = zzfneVar.zzg;
        if (!zzgkqVar.zzc()) {
            zzfneVar.zzg = zzgkl.zzaC(zzgkqVar);
        }
        zzfneVar.zzg.zzh(2);
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001e\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzf", "zzg", zzfnc.zza, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzfne();
        }
        if (i2 == 4) {
            return new zzfnd(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
