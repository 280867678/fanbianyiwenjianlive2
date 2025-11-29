package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class DiskCacheWriteLocker {

    /* renamed from: a */
    public final Map<String, WriteLock> f11734a = new HashMap();

    /* renamed from: b */
    public final WriteLockPool f11735b = new WriteLockPool();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class WriteLock {

        /* renamed from: a */
        public final Lock f11736a = new ReentrantLock();

        /* renamed from: b */
        public int f11737b;
    }

    /* renamed from: a */
    public void m32744a(String str) {
        WriteLock writeLock;
        synchronized (this) {
            writeLock = this.f11734a.get(str);
            if (writeLock == null) {
                writeLock = this.f11735b.m32742a();
                this.f11734a.put(str, writeLock);
            }
            writeLock.f11737b++;
        }
        writeLock.f11736a.lock();
    }

    /* renamed from: b */
    public void m32743b(String str) {
        WriteLock writeLock;
        synchronized (this) {
            WriteLock writeLock2 = this.f11734a.get(str);
            Preconditions.m32081a(writeLock2);
            writeLock = writeLock2;
            if (writeLock.f11737b >= 1) {
                writeLock.f11737b--;
                if (writeLock.f11737b == 0) {
                    WriteLock remove = this.f11734a.remove(str);
                    if (remove.equals(writeLock)) {
                        this.f11735b.m32741a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + writeLock + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + writeLock.f11737b);
            }
        }
        writeLock.f11736a.unlock();
    }

    /* loaded from: classes.dex */
    private static class WriteLockPool {

        /* renamed from: a */
        public final Queue<WriteLock> f11738a = new ArrayDeque();

        /* renamed from: a */
        public WriteLock m32742a() {
            WriteLock poll;
            synchronized (this.f11738a) {
                poll = this.f11738a.poll();
            }
            return poll == null ? new WriteLock() : poll;
        }

        /* renamed from: a */
        public void m32741a(WriteLock writeLock) {
            synchronized (this.f11738a) {
                if (this.f11738a.size() < 10) {
                    this.f11738a.offer(writeLock);
                }
            }
        }
    }
}
