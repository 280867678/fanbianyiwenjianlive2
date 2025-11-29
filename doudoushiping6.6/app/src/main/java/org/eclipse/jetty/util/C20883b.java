package org.eclipse.jetty.util;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: org.eclipse.jetty.util.b */
/* loaded from: classes.dex */
public class C20883b {
    private C20883b() {
    }

    /* renamed from: a */
    public static void m3498a(AtomicLong atomicLong, long j) {
        long j2 = atomicLong.get();
        while (j < j2 && !atomicLong.compareAndSet(j2, j)) {
            j2 = atomicLong.get();
        }
    }

    /* renamed from: b */
    public static void m3496b(AtomicLong atomicLong, long j) {
        long j2 = atomicLong.get();
        while (j > j2 && !atomicLong.compareAndSet(j2, j)) {
            j2 = atomicLong.get();
        }
    }

    /* renamed from: a */
    public static void m3499a(AtomicInteger atomicInteger, int i) {
        int i2 = atomicInteger.get();
        while (i < i2 && !atomicInteger.compareAndSet(i2, i)) {
            i2 = atomicInteger.get();
        }
    }

    /* renamed from: b */
    public static void m3497b(AtomicInteger atomicInteger, int i) {
        int i2 = atomicInteger.get();
        while (i > i2 && !atomicInteger.compareAndSet(i2, i)) {
            i2 = atomicInteger.get();
        }
    }
}
