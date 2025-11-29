package com.google.android.gms.internal.ads;

@Deprecated
/* loaded from: classes6.dex */
public final class zzgfl extends zzgkl<zzgfl, zzgfk> implements zzglw {
    public static final zzgfl zzb;
    public int zzg;
    public boolean zzh;
    public String zze = "";
    public String zzf = "";
    public String zzi = "";

    static {
        zzgfl zzgflVar = new zzgfl();
        zzb = zzgflVar;
        zzgkl.zzaK(zzgfl.class, zzgflVar);
    }

    public final int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgkl
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzgkl.zzaJ(zzb, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzgfl();
        }
        if (i2 == 4) {
            return new zzgfk(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String zzd() {
        return this.zzi;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzf;
    }

    public final boolean zzg() {
        return this.zzh;
    }
}
