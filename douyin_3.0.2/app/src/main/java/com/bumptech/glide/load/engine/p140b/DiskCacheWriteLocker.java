package com.bumptech.glide.load.engine.p140b;

import com.bumptech.glide.util.C1995k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.bumptech.glide.load.engine.b.c */
/* loaded from: classes.dex */
final class DiskCacheWriteLocker {

    /* renamed from: a */
    private final Map<String, C1859a> f11745a = new HashMap();

    /* renamed from: b */
    private final C1860b f11746b = new C1860b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25029a(String str) {
        C1859a aVar;
        synchronized (this) {
            aVar = this.f11745a.get(str);
            if (aVar == null) {
                aVar = this.f11746b.m25027a();
                this.f11745a.put(str, aVar);
            }
            aVar.f11748b++;
        }
        aVar.f11747a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25028b(String str) {
        C1859a aVar;
        synchronized (this) {
            aVar = (C1859a) C1995k.m24189a(this.f11745a.get(str));
            if (aVar.f11748b >= 1) {
                aVar.f11748b--;
                if (aVar.f11748b == 0) {
                    C1859a remove = this.f11745a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f11746b.m25026a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f11748b);
            }
        }
        aVar.f11747a.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: com.bumptech.glide.load.engine.b.c$a */
    /* loaded from: classes.dex */
    public static class C1859a {

        /* renamed from: a */
        final Lock f11747a = new ReentrantLock();

        /* renamed from: b */
        int f11748b;

        C1859a() {
        }
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: com.bumptech.glide.load.engine.b.c$b */
    /* loaded from: classes.dex */
    private static class C1860b {

        /* renamed from: a */
        private static final int f11749a = 10;

        /* renamed from: b */
        private final Queue<C1859a> f11750b = new ArrayDeque();

        C1860b() {
        }

        /* renamed from: a */
        C1859a m25027a() {
            C1859a poll;
            synchronized (this.f11750b) {
                poll = this.f11750b.poll();
            }
            return poll == null ? new C1859a() : poll;
        }

        /* renamed from: a */
        void m25026a(C1859a aVar) {
            synchronized (this.f11750b) {
                if (this.f11750b.size() < 10) {
                    this.f11750b.offer(aVar);
                }
            }
        }
    }
}
