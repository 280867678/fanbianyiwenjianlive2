package com.efs.sdk.base.core.util.p312a;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.efs.sdk.base.core.util.a.d */
/* loaded from: classes.dex */
public final class C4195d {

    /* renamed from: a */
    private static ThreadPoolExecutor f15469a = new ThreadPoolExecutor(2, 2, 10, TimeUnit.MINUTES, new LinkedBlockingQueue((int) SubsamplingScaleImageView.TILE_SIZE_AUTO), new ThreadPoolExecutor.DiscardOldestPolicy());

    /* renamed from: a */
    public static Future<?> m13461a(Runnable runnable) {
        try {
            return f15469a.submit(runnable);
        } catch (Throwable th) {
            Log.m13485e("efs.util.concurrent", "submit task error!", th);
            return null;
        }
    }
}
