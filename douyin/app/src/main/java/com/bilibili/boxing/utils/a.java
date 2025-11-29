package com.bilibili.boxing.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* compiled from: BoxingExecutor.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final a f3392b = new a();

    /* renamed from: a  reason: collision with root package name */
    private ExecutorService f3393a;

    private a() {
    }

    public static a c() {
        return f3392b;
    }

    @Nullable
    public FutureTask<Boolean> a(@NonNull Callable<Boolean> callable) {
        Exception e;
        b();
        FutureTask<Boolean> futureTask = null;
        try {
            FutureTask<Boolean> futureTask2 = new FutureTask<>(callable);
            try {
                this.f3393a.submit(futureTask2);
                return futureTask2;
            } catch (Exception e2) {
                e = e2;
                futureTask = futureTask2;
                d.a("callable stop running unexpected. " + e.getMessage());
                return futureTask;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public void b(@NonNull Runnable runnable) {
        b();
        try {
            this.f3393a.execute(runnable);
        } catch (Exception e) {
            d.a("runnable stop running unexpected. " + e.getMessage());
        }
    }

    private void b() {
        if (this.f3393a == null) {
            this.f3393a = Executors.newCachedThreadPool();
        }
    }

    public void a(@NonNull Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        try {
            a().post(runnable);
        } catch (Exception e) {
            d.a("update UI task fail. " + e.getMessage());
        }
    }

    private Handler a() {
        return new Handler(Looper.getMainLooper());
    }
}
