package com.bumptech.glide.load.engine.a0;

import com.bumptech.glide.util.k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: DiskCacheWriteLocker.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f3742a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final b f3743b = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Lock f3744a = new ReentrantLock();

        /* renamed from: b  reason: collision with root package name */
        int f3745b;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        a aVar;
        synchronized (this) {
            aVar = this.f3742a.get(str);
            if (aVar == null) {
                aVar = this.f3743b.a();
                this.f3742a.put(str, aVar);
            }
            aVar.f3745b++;
        }
        aVar.f3744a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) k.a(this.f3742a.get(str));
            if (aVar.f3745b >= 1) {
                aVar.f3745b--;
                if (aVar.f3745b == 0) {
                    a remove = this.f3742a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f3743b.a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f3745b);
            }
        }
        aVar.f3744a.unlock();
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: b  reason: collision with root package name */
        private static final int f3746b = 10;

        /* renamed from: a  reason: collision with root package name */
        private final Queue<a> f3747a = new ArrayDeque();

        b() {
        }

        a a() {
            a poll;
            synchronized (this.f3747a) {
                poll = this.f3747a.poll();
            }
            return poll == null ? new a() : poll;
        }

        void a(a aVar) {
            synchronized (this.f3747a) {
                if (this.f3747a.size() < 10) {
                    this.f3747a.offer(aVar);
                }
            }
        }
    }
}
