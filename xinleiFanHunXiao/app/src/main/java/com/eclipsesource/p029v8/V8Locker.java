package com.eclipsesource.p029v8;

/* renamed from: com.eclipsesource.v8.V8Locker */
/* loaded from: classes6.dex */
public class V8Locker {
    private C1746V8 runtime;
    private Thread thread = null;
    private boolean released = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public V8Locker(C1746V8 v8) {
        this.runtime = v8;
        acquire();
    }

    public Thread getThread() {
        return this.thread;
    }

    public synchronized void acquire() {
        if (!(this.thread == null || this.thread == Thread.currentThread())) {
            throw new Error("Invalid V8 thread access: current thread is " + Thread.currentThread() + " while the locker has thread " + this.thread);
        }
        if (this.thread != Thread.currentThread()) {
            this.runtime.acquireLock(this.runtime.getV8RuntimePtr());
            this.thread = Thread.currentThread();
            this.released = false;
        }
    }

    public synchronized boolean tryAcquire() {
        if (this.thread != null && this.thread != Thread.currentThread()) {
            return false;
        }
        if (this.thread == Thread.currentThread()) {
            return true;
        }
        this.runtime.acquireLock(this.runtime.getV8RuntimePtr());
        this.thread = Thread.currentThread();
        this.released = false;
        return true;
    }

    public synchronized void release() {
        if ((!this.released || this.thread != null) && !this.runtime.isReleased()) {
            checkThread();
            this.runtime.releaseLock(this.runtime.getV8RuntimePtr());
            this.thread = null;
            this.released = true;
        }
    }

    public void checkThread() {
        if (this.released && this.thread == null) {
            throw new Error("Invalid V8 thread access: the locker has been released!");
        } else if (this.thread != Thread.currentThread()) {
            throw new Error("Invalid V8 thread access: current thread is " + Thread.currentThread() + " while the locker has thread " + this.thread);
        }
    }

    public boolean hasLock() {
        return this.thread == Thread.currentThread();
    }
}
