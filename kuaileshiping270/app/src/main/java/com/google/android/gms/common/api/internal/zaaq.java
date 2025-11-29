package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import java.util.concurrent.locks.Lock;

/* loaded from: classes6.dex */
public abstract class zaaq implements Runnable {
    public final /* synthetic */ zaar zab;

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        Lock lock;
        zabd zabdVar;
        Lock lock2;
        Lock lock3;
        lock = this.zab.zab;
        lock.lock();
        try {
            try {
                if (Thread.interrupted()) {
                    lock2 = this.zab.zab;
                } else {
                    zaa();
                    lock2 = this.zab.zab;
                }
            } catch (RuntimeException e) {
                zabdVar = this.zab.zaa;
                zabdVar.zas(e);
                lock2 = this.zab.zab;
            }
            lock2.unlock();
        } catch (Throwable th) {
            lock3 = this.zab.zab;
            lock3.unlock();
            throw th;
        }
    }

    @WorkerThread
    public abstract void zaa();
}
