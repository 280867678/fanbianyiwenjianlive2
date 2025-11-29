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
    private static final BoxingExecutor f10557a = new BoxingExecutor();

    /* renamed from: b */
    private ExecutorService f10558b;

    private BoxingExecutor() {
    }

    /* renamed from: a */
    public static BoxingExecutor m27856a() {
        return f10557a;
    }

    /* renamed from: a */
    public void m27855a(@NonNull Runnable runnable) {
        m27853b();
        try {
            this.f10558b.execute(runnable);
        } catch (Exception e) {
            BoxingLog.m27842a("runnable stop running unexpected. " + e.getMessage());
        }
    }

    @Nullable
    /* renamed from: a */
    public FutureTask<Boolean> m27854a(@NonNull Callable<Boolean> callable) {
        Exception e;
        m27853b();
        FutureTask<Boolean> futureTask = null;
        try {
            FutureTask<Boolean> futureTask2 = new FutureTask<>(callable);
            try {
                this.f10558b.submit(futureTask2);
                return futureTask2;
            } catch (Exception e2) {
                e = e2;
                futureTask = futureTask2;
                BoxingLog.m27842a("callable stop running unexpected. " + e.getMessage());
                return futureTask;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: b */
    public void m27852b(@NonNull Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        try {
            m27851c().post(runnable);
        } catch (Exception e) {
            BoxingLog.m27842a("update UI task fail. " + e.getMessage());
        }
    }

    /* renamed from: b */
    private void m27853b() {
        if (this.f10558b == null) {
            this.f10558b = Executors.newCachedThreadPool();
        }
    }

    /* renamed from: c */
    private Handler m27851c() {
        return new Handler(Looper.getMainLooper());
    }
}
