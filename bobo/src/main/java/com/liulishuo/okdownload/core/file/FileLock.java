package com.liulishuo.okdownload.core.file;

import android.support.annotation.NonNull;
import com.liulishuo.okdownload.core.Util;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

public class FileLock {
    private static final String TAG = "FileLock";
    private static final long WAIT_RELEASE_LOCK_NANO = TimeUnit.MILLISECONDS.toNanos(100);
    @NonNull
    private final Map<String, AtomicInteger> fileLockCountMap;
    @NonNull
    private final Map<String, Thread> waitThreadForFileLockMap;

    FileLock(@NonNull Map<String, AtomicInteger> map, @NonNull Map<String, Thread> map2) {
        this.fileLockCountMap = map;
        this.waitThreadForFileLockMap = map2;
    }

    FileLock() {
        this(new HashMap(), new HashMap());
    }

    public void increaseLock(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.fileLockCountMap) {
            atomicInteger = this.fileLockCountMap.get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (this.fileLockCountMap) {
                this.fileLockCountMap.put(str, atomicInteger);
            }
        }
        Util.d(TAG, "increaseLock increase lock-count to " + atomicInteger.incrementAndGet() + str);
    }

    public void decreaseLock(@NonNull String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (this.fileLockCountMap) {
            atomicInteger = this.fileLockCountMap.get(str);
        }
        if (atomicInteger != null && atomicInteger.decrementAndGet() == 0) {
            Util.d(TAG, "decreaseLock decrease lock-count to 0 " + str);
            synchronized (this.waitThreadForFileLockMap) {
                thread = this.waitThreadForFileLockMap.get(str);
                if (thread != null) {
                    this.waitThreadForFileLockMap.remove(str);
                }
            }
            if (thread != null) {
                Util.d(TAG, "decreaseLock " + str + " unpark locked thread " + atomicInteger);
                unpark(thread);
            }
            synchronized (this.fileLockCountMap) {
                this.fileLockCountMap.remove(str);
            }
        }
    }

    public void waitForRelease(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.fileLockCountMap) {
            atomicInteger = this.fileLockCountMap.get(str);
        }
        if (atomicInteger != null && atomicInteger.get() > 0) {
            synchronized (this.waitThreadForFileLockMap) {
                this.waitThreadForFileLockMap.put(str, Thread.currentThread());
            }
            Util.d(TAG, "waitForRelease start " + str);
            while (!isNotLocked(atomicInteger)) {
                park();
            }
            Util.d(TAG, "waitForRelease finish " + str);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isNotLocked(AtomicInteger atomicInteger) {
        return atomicInteger.get() <= 0;
    }

    /* access modifiers changed from: package-private */
    public void park() {
        LockSupport.park(Long.valueOf(WAIT_RELEASE_LOCK_NANO));
    }

    /* access modifiers changed from: package-private */
    public void unpark(@NonNull Thread thread) {
        LockSupport.unpark(thread);
    }
}
