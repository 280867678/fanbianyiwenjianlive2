package com.bumptech.glide.load.p279o.p281b0;

import com.bumptech.glide.p300t.C4029j;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.o.b0.c */
/* loaded from: classes.dex */
final class C3655c {

    /* renamed from: a */
    private final Map<String, C3656a> f14326a = new HashMap();

    /* renamed from: b */
    private final C3657b f14327b = new C3657b();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.b0.c$a */
    /* loaded from: classes.dex */
    public static class C3656a {

        /* renamed from: a */
        final Lock f14328a = new ReentrantLock();

        /* renamed from: b */
        int f14329b;

        C3656a() {
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.c$b */
    /* loaded from: classes.dex */
    private static class C3657b {

        /* renamed from: a */
        private final Queue<C3656a> f14330a = new ArrayDeque();

        C3657b() {
        }

        /* renamed from: a */
        C3656a m14747a() {
            C3656a poll;
            synchronized (this.f14330a) {
                poll = this.f14330a.poll();
            }
            return poll == null ? new C3656a() : poll;
        }

        /* renamed from: b */
        void m14746b(C3656a c3656a) {
            synchronized (this.f14330a) {
                if (this.f14330a.size() < 10) {
                    this.f14330a.offer(c3656a);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14749a(String str) {
        C3656a c3656a;
        synchronized (this) {
            c3656a = this.f14326a.get(str);
            if (c3656a == null) {
                c3656a = this.f14327b.m14747a();
                this.f14326a.put(str, c3656a);
            }
            c3656a.f14329b++;
        }
        c3656a.f14328a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14748b(String str) {
        C3656a c3656a;
        synchronized (this) {
            c3656a = (C3656a) C4029j.m13872d(this.f14326a.get(str));
            int i = c3656a.f14329b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c3656a.f14329b);
            }
            int i2 = i - 1;
            c3656a.f14329b = i2;
            if (i2 == 0) {
                C3656a remove = this.f14326a.remove(str);
                if (!remove.equals(c3656a)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c3656a + ", but actually removed: " + remove + ", safeKey: " + str);
                }
                this.f14327b.m14746b(remove);
            }
        }
        c3656a.f14328a.unlock();
    }
}
