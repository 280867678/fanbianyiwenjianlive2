package com.bumptech.glide.load.p245b.p247b;

import com.bumptech.glide.p241g.C2725j;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.b.b.c */
/* loaded from: classes.dex */
final class DiskCacheWriteLocker {

    /* renamed from: a */
    private final Map<String, C2763a> f13819a = new HashMap();

    /* renamed from: b */
    private final C2764b f13820b = new C2764b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10987a(String str) {
        C2763a aVar;
        synchronized (this) {
            aVar = this.f13819a.get(str);
            if (aVar == null) {
                aVar = this.f13820b.m10985a();
                this.f13819a.put(str, aVar);
            }
            aVar.f13822b++;
        }
        aVar.f13821a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10986b(String str) {
        C2763a aVar;
        synchronized (this) {
            aVar = (C2763a) C2725j.m11214a(this.f13819a.get(str));
            if (aVar.f13822b >= 1) {
                aVar.f13822b--;
                if (aVar.f13822b == 0) {
                    C2763a remove = this.f13819a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f13820b.m10984a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f13822b);
            }
        }
        aVar.f13821a.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: com.bumptech.glide.load.b.b.c$a */
    /* loaded from: classes.dex */
    public static class C2763a {

        /* renamed from: a */
        final Lock f13821a = new ReentrantLock();

        /* renamed from: b */
        int f13822b;

        C2763a() {
        }
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: com.bumptech.glide.load.b.b.c$b */
    /* loaded from: classes.dex */
    private static class C2764b {

        /* renamed from: a */
        private final Queue<C2763a> f13823a = new ArrayDeque();

        C2764b() {
        }

        /* renamed from: a */
        C2763a m10985a() {
            C2763a poll;
            synchronized (this.f13823a) {
                poll = this.f13823a.poll();
            }
            return poll == null ? new C2763a() : poll;
        }

        /* renamed from: a */
        void m10984a(C2763a aVar) {
            synchronized (this.f13823a) {
                if (this.f13823a.size() < 10) {
                    this.f13823a.offer(aVar);
                }
            }
        }
    }
}
