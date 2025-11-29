package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
abstract class u0 implements Runnable {
    private final /* synthetic */ k0 o0;

    private u0(k0 k0Var) {
        this.o0 = k0Var;
    }

    @WorkerThread
    protected abstract void a();

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        Lock lock;
        f1 f1Var;
        Lock lock2;
        lock = this.o0.f5837b;
        lock.lock();
        try {
            if (!Thread.interrupted()) {
                a();
            }
        } catch (RuntimeException e) {
            f1Var = this.o0.f5836a;
            f1Var.a(e);
        } finally {
            lock2 = this.o0.f5837b;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ u0(k0 k0Var, l0 l0Var) {
        this(k0Var);
    }
}
