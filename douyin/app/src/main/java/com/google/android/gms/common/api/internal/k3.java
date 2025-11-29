package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k3 implements Runnable {
    private final /* synthetic */ j3 o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k3(j3 j3Var) {
        this.o0 = j3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lock lock;
        Lock lock2;
        lock = this.o0.o;
        lock.lock();
        try {
            this.o0.f();
        } finally {
            lock2 = this.o0.o;
            lock2.unlock();
        }
    }
}
