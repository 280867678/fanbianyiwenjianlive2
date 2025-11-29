package com.bilibili.boxing.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* renamed from: com.bilibili.boxing.utils.a */
/* loaded from: classes.dex */
public class BoxingExecutor {

    /* renamed from: a */
    private static final BoxingExecutor f12075a = new BoxingExecutor();

    /* renamed from: b */
    private ExecutorService f12076b;

    private BoxingExecutor() {
    }

    /* renamed from: a */
    public static BoxingExecutor m31735a() {
        return f12075a;
    }

    /* renamed from: a */
    public void m31734a(@NonNull Runnable runnable) {
        m31732b();
        try {
            this.f12076b.execute(runnable);
        } catch (Exception e) {
            BoxingLog.m31721a("runnable stop running unexpected. " + e.getMessage());
        }
    }

    @Nullable
    /* renamed from: a */
    public FutureTask<Boolean> m31733a(@NonNull Callable<Boolean> callable) {
        Exception e;
        m31732b();
        FutureTask<Boolean> futureTask = null;
        try {
            FutureTask<Boolean> futureTask2 = new FutureTask<>(callable);
            try {
                this.f12076b.submit(futureTask2);
                return futureTask2;
            } catch (Exception e2) {
                e = e2;
                futureTask = futureTask2;
                BoxingLog.m31721a("callable stop running unexpected. " + e.getMessage());
                return futureTask;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: b */
    public void m31731b(@NonNull Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        try {
            m31730c().post(runnable);
        } catch (Exception e) {
            BoxingLog.m31721a("update UI task fail. " + e.getMessage());
        }
    }

    /* renamed from: b */
    private void m31732b() {
        if (this.f12076b == null) {
            this.f12076b = Executors.newCachedThreadPool();
        }
    }

    /* renamed from: c */
    private Handler m31730c() {
        return new Handler(Looper.getMainLooper());
    }
}
