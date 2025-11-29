package com.bumptech.glide.load.engine.p147b;

import com.bumptech.glide.util.C2280k;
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
    private final Map<String, C2144a> f13489a = new HashMap();

    /* renamed from: b */
    private final C2145b f13490b = new C2145b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28162a(String str) {
        C2144a aVar;
        synchronized (this) {
            aVar = this.f13489a.get(str);
            if (aVar == null) {
                aVar = this.f13490b.m28160a();
                this.f13489a.put(str, aVar);
            }
            aVar.f13492b++;
        }
        aVar.f13491a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m28161b(String str) {
        C2144a aVar;
        synchronized (this) {
            aVar = (C2144a) C2280k.m27322a(this.f13489a.get(str));
            if (aVar.f13492b >= 1) {
                aVar.f13492b--;
                if (aVar.f13492b == 0) {
                    C2144a remove = this.f13489a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f13490b.m28159a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f13492b);
            }
        }
        aVar.f13491a.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: com.bumptech.glide.load.engine.b.c$a */
    /* loaded from: classes.dex */
    public static class C2144a {

        /* renamed from: a */
        final Lock f13491a = new ReentrantLock();

        /* renamed from: b */
        int f13492b;

        C2144a() {
        }
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: com.bumptech.glide.load.engine.b.c$b */
    /* loaded from: classes.dex */
    private static class C2145b {

        /* renamed from: a */
        private static final int f13493a = 10;

        /* renamed from: b */
        private final Queue<C2144a> f13494b = new ArrayDeque();

        C2145b() {
        }

        /* renamed from: a */
        C2144a m28160a() {
            C2144a poll;
            synchronized (this.f13494b) {
                poll = this.f13494b.poll();
            }
            return poll == null ? new C2144a() : poll;
        }

        /* renamed from: a */
        void m28159a(C2144a aVar) {
            synchronized (this.f13494b) {
                if (this.f13494b.size() < 10) {
                    this.f13494b.offer(aVar);
                }
            }
        }
    }
}
