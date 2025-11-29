package com.tencent.beacon.p023a.p025b;

import android.os.Handler;
import android.support.annotation.NonNull;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.tencent.beacon.a.b.a */
/* loaded from: classes2.dex */
public abstract class AbsAsyncTask {

    /* renamed from: a */
    public static volatile AbsAsyncTask f9805a;

    /* renamed from: a */
    public static synchronized AbsAsyncTask m13063a() {
        AbsAsyncTask aVar;
        synchronized (AbsAsyncTask.class) {
            if (f9805a == null) {
                f9805a = new BeaconAsyncTask();
            }
            aVar = f9805a;
        }
        return aVar;
    }

    /* renamed from: a */
    public abstract Handler mo13052a(int i);

    /* renamed from: a */
    public abstract void mo13051a(int i, long j, long j2, @NonNull Runnable runnable);

    /* renamed from: a */
    public abstract void mo13050a(int i, boolean z);

    /* renamed from: a */
    public abstract void mo13049a(long j, @NonNull Runnable runnable);

    /* renamed from: a */
    public abstract void mo13048a(@NonNull Runnable runnable);

    /* renamed from: a */
    public abstract void mo13047a(boolean z);

    /* renamed from: b */
    public abstract void mo13046b();

    /* renamed from: b */
    public abstract void mo13045b(int i);

    /* renamed from: a */
    public static synchronized void m13062a(@NonNull ScheduledExecutorService scheduledExecutorService) {
        synchronized (AbsAsyncTask.class) {
            if (f9805a == null) {
                f9805a = new BeaconAsyncTask(scheduledExecutorService);
            }
        }
    }
}
