package com.tencent.beacon.a.b;

import android.os.Handler;
import android.support.annotation.NonNull;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: AbsAsyncTask.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile a f5904a;

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f5904a == null) {
                f5904a = new f();
            }
            aVar = f5904a;
        }
        return aVar;
    }

    public abstract Handler a(int i2);

    public abstract void a(int i2, long j, long j2, @NonNull Runnable runnable);

    public abstract void a(int i2, boolean z);

    public abstract void a(long j, @NonNull Runnable runnable);

    public abstract void a(@NonNull Runnable runnable);

    public abstract void a(boolean z);

    public abstract void b();

    public abstract void b(int i2);

    public static synchronized void a(@NonNull ScheduledExecutorService scheduledExecutorService) {
        synchronized (a.class) {
            if (f5904a == null) {
                f5904a = new f(scheduledExecutorService);
            }
        }
    }
}
