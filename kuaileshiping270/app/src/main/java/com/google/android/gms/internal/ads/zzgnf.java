package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes6.dex */
public abstract class zzgnf<T, B> {
    public abstract int zza(T t);

    public abstract int zzb(T t);

    public abstract B zzc(Object obj);

    public abstract T zzd(Object obj);

    public abstract T zze(T t, T t2);

    public abstract B zzf();

    public abstract T zzg(B b);

    public abstract void zzh(B b, int i, int i2);

    public abstract void zzi(B b, int i, long j);

    public abstract void zzj(B b, int i, T t);

    public abstract void zzk(B b, int i, zzgjf zzgjfVar);

    public abstract void zzl(B b, int i, long j);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, B b);

    public abstract void zzo(Object obj, T t);

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zzp(B b, zzgmg zzgmgVar) throws IOException {
        int zzd = zzgmgVar.zzd();
        int i = zzd >>> 3;
        int i2 = zzd & 7;
        if (i2 == 0) {
            zzl(b, i, zzgmgVar.zzl());
            return true;
        } else if (i2 == 1) {
            zzi(b, i, zzgmgVar.zzk());
            return true;
        } else if (i2 == 2) {
            zzk(b, i, zzgmgVar.zzp());
            return true;
        } else if (i2 == 3) {
            Object zzf = zzf();
            int i3 = 4 | (i << 3);
            while (zzgmgVar.zzc() != Integer.MAX_VALUE && zzp(zzf, zzgmgVar)) {
            }
            if (i3 == zzgmgVar.zzd()) {
                zzg(zzf);
                zzj(b, i, zzf);
                return true;
            }
            throw zzgkx.zzb();
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                zzh(b, i, zzgmgVar.zzf());
                return true;
            }
            throw zzgkx.zza();
        }
    }

    public abstract boolean zzq(zzgmg zzgmgVar);

    public abstract void zzr(T t, zzgjt zzgjtVar) throws IOException;
}
