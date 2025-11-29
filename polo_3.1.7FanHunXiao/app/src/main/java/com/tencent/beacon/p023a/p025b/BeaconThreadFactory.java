package com.tencent.beacon.p023a.p025b;

import android.support.annotation.NonNull;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.beacon.a.b.g */
/* loaded from: classes2.dex */
public final class BeaconThreadFactory implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f9829a = new AtomicInteger(1);

    /* renamed from: a */
    public String m13034a() {
        return "beacon-thread-" + this.f9829a.getAndIncrement();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        try {
            return new Thread(runnable, m13034a());
        } catch (Exception e) {
            ELog.m12908a(e);
            return null;
        } catch (OutOfMemoryError unused) {
            ELog.m12904b("[task] memory not enough, create thread failed.", new Object[0]);
            return null;
        }
    }
}
