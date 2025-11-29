package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzagy<T> {
    @Nullable
    public final T zza;
    @Nullable
    public final zzagb zzb;
    @Nullable
    public final zzahb zzc;
    public boolean zzd;

    public zzagy(zzahb zzahbVar) {
        this.zzd = false;
        this.zza = null;
        this.zzb = null;
        this.zzc = zzahbVar;
    }

    public zzagy(@Nullable T t, @Nullable zzagb zzagbVar) {
        this.zzd = false;
        this.zza = t;
        this.zzb = zzagbVar;
        this.zzc = null;
    }

    public static <T> zzagy<T> zza(zzahb zzahbVar) {
        return new zzagy<>(zzahbVar);
    }

    public static <T> zzagy<T> zzb(@Nullable T t, @Nullable zzagb zzagbVar) {
        return new zzagy<>(t, zzagbVar);
    }

    public final boolean zzc() {
        return this.zzc == null;
    }
}
