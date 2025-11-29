package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes6.dex */
public final class zzfxh {
    public static zzfxb zza(ExecutorService executorService) {
        zzfxb zzfxbVar;
        if (executorService instanceof zzfxb) {
            return (zzfxb) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            zzfxbVar = new zzfxg((ScheduledExecutorService) executorService);
        } else {
            zzfxbVar = new zzfxd(executorService);
        }
        return zzfxbVar;
    }

    public static Executor zzb() {
        return zzfwe.INSTANCE;
    }

    public static Executor zzc(Executor executor, zzfvg<?> zzfvgVar) {
        if (executor != null) {
            return executor == zzfwe.INSTANCE ? executor : new zzfxc(executor, zzfvgVar);
        }
        throw null;
    }
}
