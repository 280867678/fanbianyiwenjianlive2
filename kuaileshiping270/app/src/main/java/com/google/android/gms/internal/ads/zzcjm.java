package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzcjm {
    public static final zzfxb zza;
    public static final zzfxb zzb;
    public static final zzfxb zzc;
    public static final ScheduledExecutorService zzd;
    public static final zzfxb zze;
    public static final zzfxb zzf;

    static {
        Executor executor;
        ExecutorService executorService;
        ExecutorService executorService2;
        if (ClientLibraryUtils.isPackageSide()) {
            zzfpi.zza();
            executor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzcji("Default")));
        } else {
            executor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzcji("Default"));
        }
        zza = new zzcjl(executor, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorService = zzfpi.zza().zzc(5, new zzcji("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcji("Loader"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorService = threadPoolExecutor;
        }
        zzb = new zzcjl(executorService, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorService2 = zzfpi.zza().zzb(new zzcji("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcji("Activeview"));
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            executorService2 = threadPoolExecutor2;
        }
        zzc = new zzcjl(executorService2, null);
        zzd = new zzcjh(3, new zzcji("Schedule"));
        zze = new zzcjl(new zzcjj(), null);
        zzf = new zzcjl(zzfxh.zzb(), null);
    }
}
