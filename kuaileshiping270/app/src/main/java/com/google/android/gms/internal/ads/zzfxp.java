package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzfxp<V> extends zzfwg<V> implements RunnableFuture<V> {
    @CheckForNull
    public volatile zzfwz<?> zza;

    public zzfxp(zzfvw<V> zzfvwVar) {
        this.zza = new zzfxn(this, zzfvwVar);
    }

    public static <V> zzfxp<V> zza(Runnable runnable, V v) {
        return new zzfxp<>(Executors.callable(runnable, v));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzfwz<?> zzfwzVar = this.zza;
        if (zzfwzVar != null) {
            zzfwzVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    @CheckForNull
    public final String zzd() {
        zzfwz<?> zzfwzVar = this.zza;
        if (zzfwzVar == null) {
            return super.zzd();
        }
        String zzfwzVar2 = zzfwzVar.toString();
        StringBuilder sb = new StringBuilder(zzfwzVar2.length() + 7);
        sb.append("task=[");
        sb.append(zzfwzVar2);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final void zze() {
        zzfwz<?> zzfwzVar;
        if (zzv() && (zzfwzVar = this.zza) != null) {
            zzfwzVar.zzh();
        }
        this.zza = null;
    }

    public zzfxp(Callable<V> callable) {
        this.zza = new zzfxo(this, callable);
    }
}
