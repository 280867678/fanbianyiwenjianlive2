package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzfwp<V> {
    public final boolean zza;
    public final zzfss<zzfxa<? extends V>> zzb;

    public /* synthetic */ zzfwp(boolean z, zzfss zzfssVar, zzfwo zzfwoVar) {
        this.zza = z;
        this.zzb = zzfssVar;
    }

    public final <C> zzfxa<C> zza(Callable<C> callable, Executor executor) {
        return new zzfwd(this.zzb, this.zza, executor, callable);
    }
}
