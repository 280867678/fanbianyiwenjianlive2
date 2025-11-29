package com.tencent.beacon.a.b;

import android.support.annotation.NonNull;
import com.tencent.beacon.a.e.c;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BeaconThreadFactory.java */
/* loaded from: classes2.dex */
public final class g implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f5928a = new AtomicInteger(1);

    public String a() {
        return "beacon-thread-" + this.f5928a.getAndIncrement();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        try {
            return new Thread(runnable, a());
        } catch (Exception e2) {
            c.a(e2);
            return null;
        } catch (OutOfMemoryError unused) {
            c.b("[task] memory not enough, create thread failed.", new Object[0]);
            return null;
        }
    }
}
