package com.liulishuo.okdownload.p380a.p387g;

import com.liulishuo.okdownload.p380a.C3609c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* renamed from: com.liulishuo.okdownload.a.g.c */
/* loaded from: classes.dex */
public class FileLock {

    /* renamed from: c */
    private static final long f16874c = TimeUnit.MILLISECONDS.toNanos(100);

    /* renamed from: a */
    private final Map<String, AtomicInteger> f16875a;

    /* renamed from: b */
    private final Map<String, Thread> f16876b;

    FileLock(Map<String, AtomicInteger> map, Map<String, Thread> map2) {
        this.f16875a = map;
        this.f16876b = map2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileLock() {
        this(new HashMap(), new HashMap());
    }

    /* renamed from: a */
    public void m7105a(String str) {
        AtomicInteger atomicInteger;
        synchronized (this.f16875a) {
            atomicInteger = this.f16875a.get(str);
        }
        if (atomicInteger != null && atomicInteger.get() > 0) {
            synchronized (this.f16876b) {
                this.f16876b.put(str, Thread.currentThread());
            }
            C3609c.m7258b("FileLock", "waitForRelease start " + str);
            while (!m7104a(atomicInteger)) {
                m7106a();
            }
            C3609c.m7258b("FileLock", "waitForRelease finish " + str);
        }
    }

    /* renamed from: a */
    boolean m7104a(AtomicInteger atomicInteger) {
        return atomicInteger.get() <= 0;
    }

    /* renamed from: a */
    void m7106a() {
        LockSupport.park(Long.valueOf(f16874c));
    }
}
