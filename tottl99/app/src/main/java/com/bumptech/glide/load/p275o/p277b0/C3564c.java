package com.bumptech.glide.load.p275o.p277b0;

import com.bumptech.glide.p296t.C3938j;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.o.b0.c */
/* loaded from: classes.dex */
final class C3564c {

    /* renamed from: a */
    private final Map<String, C3565a> f14147a = new HashMap();

    /* renamed from: b */
    private final C3566b f14148b = new C3566b();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.b0.c$a */
    /* loaded from: classes.dex */
    public static class C3565a {

        /* renamed from: a */
        final Lock f14149a = new ReentrantLock();

        /* renamed from: b */
        int f14150b;

        C3565a() {
        }
    }

    /* renamed from: com.bumptech.glide.load.o.b0.c$b */
    /* loaded from: classes.dex */
    private static class C3566b {

        /* renamed from: a */
        private final Queue<C3565a> f14151a = new ArrayDeque();

        C3566b() {
        }

        /* renamed from: a */
        C3565a mo13083a() {
            C3565a poll;
            synchronized (this.f14151a) {
                poll = this.f14151a.poll();
            }
            return poll == null ? new C3565a() : poll;
        }

        /* renamed from: b */
        void mo13084b(C3565a c3565a) {
            synchronized (this.f14151a) {
                if (this.f14151a.size() < 10) {
                    this.f14151a.offer(c3565a);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo13081a(String str) {
        C3565a c3565a;
        synchronized (this) {
            c3565a = this.f14147a.get(str);
            if (c3565a == null) {
                c3565a = this.f14148b.mo13083a();
                this.f14147a.put(str, c3565a);
            }
            c3565a.f14150b++;
        }
        c3565a.f14149a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo13082b(String str) {
        C3565a c3565a;
        synchronized (this) {
            c3565a = (C3565a) C3938j.m17439d(this.f14147a.get(str));
            int i = c3565a.f14150b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c3565a.f14150b);
            }
            int i2 = i - 1;
            c3565a.f14150b = i2;
            if (i2 == 0) {
                C3565a remove = this.f14147a.remove(str);
                if (!remove.equals(c3565a)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c3565a + ", but actually removed: " + remove + ", safeKey: " + str);
                }
                this.f14148b.mo13084b(remove);
            }
        }
        c3565a.f14149a.unlock();
    }
}
