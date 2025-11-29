package tencent.p367l2;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: tencent.l2.c */
/* loaded from: classes.dex */
public final class DiskCacheWriteLocker {

    /* renamed from: a */
    public final Map<String, C3022a> f13048a = new HashMap();

    /* renamed from: b */
    public final C3023b f13049b = new C3023b();

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: tencent.l2.c$a */
    /* loaded from: classes.dex */
    public static class C3022a {

        /* renamed from: a */
        public final Lock f13050a = new ReentrantLock();

        /* renamed from: b */
        public int f13051b;
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: tencent.l2.c$b */
    /* loaded from: classes.dex */
    public static class C3023b {

        /* renamed from: a */
        public final Queue<C3022a> f13052a = new ArrayDeque();
    }

    /* renamed from: a */
    public void m7256a(String str) {
        C3022a aVar;
        synchronized (this) {
            C3022a aVar2 = this.f13048a.get(str);
            Objects.requireNonNull(aVar2, "Argument must not be null");
            aVar = aVar2;
            int i = aVar.f13051b;
            if (i >= 1) {
                int i2 = i - 1;
                aVar.f13051b = i2;
                if (i2 == 0) {
                    C3022a remove = this.f13048a.remove(str);
                    if (remove.equals(aVar)) {
                        C3023b bVar = this.f13049b;
                        synchronized (bVar.f13052a) {
                            if (bVar.f13052a.size() < 10) {
                                bVar.f13052a.offer(remove);
                            }
                        }
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f13051b);
            }
        }
        aVar.f13050a.unlock();
    }
}
