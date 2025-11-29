package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: classes6.dex */
public abstract class zzfsh {
    public static final zzfsh zza = new zzfse();
    public static final zzfsh zzb = new zzfsf(-1);
    public static final zzfsh zzc = new zzfsf(1);

    public /* synthetic */ zzfsh(zzfsg zzfsgVar) {
    }

    public static zzfsh zzj() {
        return zza;
    }

    public abstract int zza();

    public abstract zzfsh zzb(int i, int i2);

    public abstract <T> zzfsh zzc(T t, T t2, Comparator<T> comparator);

    public abstract zzfsh zzd(boolean z, boolean z2);

    public abstract zzfsh zze(boolean z, boolean z2);
}
