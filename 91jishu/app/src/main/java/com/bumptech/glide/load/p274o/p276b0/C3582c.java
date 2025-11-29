package com.bumptech.glide.load.p274o.p276b0;

import com.bumptech.glide.p295t.C3956j;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.o.b0.c */
/* loaded from: classes.dex */
final class C3582c {

    /* renamed from: a */
    private final Map<String, C3583a> f14153a = new HashMap();

    /* renamed from: b */
    private final C3584b f14154b = new C3584b();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.b0.c$a */
    /* loaded from: classes.dex */
    public static class C3583a {

        /* renamed from: a */
        final Lock f14155a = new ReentrantLock();

        /* renamed from: b */
        int f14156b;

        C3583a() {
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.c$b */
    /* loaded from: classes.dex */
    private static class C3584b {

        /* renamed from: a */
        private final Queue<C3583a> f14157a = new ArrayDeque();

        C3584b() {
        }

        /* renamed from: a */
        C3583a m13836a() {
            C3583a poll;
            synchronized (this.f14157a) {
                poll = this.f14157a.poll();
            }
            return poll == null ? new C3583a() : poll;
        }

        /* renamed from: b */
        void m13835b(C3583a c3583a) {
            synchronized (this.f14157a) {
                if (this.f14157a.size() < 10) {
                    this.f14157a.offer(c3583a);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13838a(String str) {
        C3583a c3583a;
        synchronized (this) {
            c3583a = this.f14153a.get(str);
            if (c3583a == null) {
                c3583a = this.f14154b.m13836a();
                this.f14153a.put(str, c3583a);
            }
            c3583a.f14156b++;
        }
        c3583a.f14155a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m13837b(String str) {
        C3583a c3583a;
        synchronized (this) {
            c3583a = (C3583a) C3956j.m12961d(this.f14153a.get(str));
            int i = c3583a.f14156b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c3583a.f14156b);
            }
            int i2 = i - 1;
            c3583a.f14156b = i2;
            if (i2 == 0) {
                C3583a remove = this.f14153a.remove(str);
                if (!remove.equals(c3583a)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c3583a + ", but actually removed: " + remove + ", safeKey: " + str);
                }
                this.f14154b.m13835b(remove);
            }
        }
        c3583a.f14155a.unlock();
    }
}
