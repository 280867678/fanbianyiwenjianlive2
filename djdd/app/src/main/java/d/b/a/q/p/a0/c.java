package d.b.a.q.p.a0;

import d.b.a.w.j;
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
    private final Map<String, a> f6492a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final b f6493b = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Lock f6494a = new ReentrantLock();

        /* renamed from: b  reason: collision with root package name */
        int f6495b;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        a aVar;
        synchronized (this) {
            aVar = this.f6492a.get(str);
            if (aVar == null) {
                aVar = this.f6493b.a();
                this.f6492a.put(str, aVar);
            }
            aVar.f6495b++;
        }
        aVar.f6494a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) j.a(this.f6492a.get(str));
            if (aVar.f6495b >= 1) {
                aVar.f6495b--;
                if (aVar.f6495b == 0) {
                    a remove = this.f6492a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f6493b.a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f6495b);
            }
        }
        aVar.f6494a.unlock();
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: b  reason: collision with root package name */
        private static final int f6496b = 10;

        /* renamed from: a  reason: collision with root package name */
        private final Queue<a> f6497a = new ArrayDeque();

        b() {
        }

        a a() {
            a poll;
            synchronized (this.f6497a) {
                poll = this.f6497a.poll();
            }
            return poll == null ? new a() : poll;
        }

        void a(a aVar) {
            synchronized (this.f6497a) {
                if (this.f6497a.size() < 10) {
                    this.f6497a.offer(aVar);
                }
            }
        }
    }
}
