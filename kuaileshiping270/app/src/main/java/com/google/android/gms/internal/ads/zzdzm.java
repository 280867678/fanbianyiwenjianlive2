package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdzm {
    public static final Set<zzdlw<zzder>> zza(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzdeu>> zzb(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzdfm>> zzc(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzdgf>> zzd(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzdhm>> zze(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzaop>> zzf(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzbes>> zzg(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzdfl>> zzh(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final Set<zzdlw<zzfif>> zzi(zzdzw zzdzwVar, Executor executor) {
        return zzj(zzdzwVar, executor);
    }

    public static final <T> Set<zzdlw<T>> zzj(T t, Executor executor) {
        if (zzbmz.zza.zze().booleanValue()) {
            return Collections.singleton(new zzdlw(t, executor));
        }
        return Collections.emptySet();
    }
}
