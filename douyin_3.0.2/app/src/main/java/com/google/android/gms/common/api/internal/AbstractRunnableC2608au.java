package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import java.util.concurrent.locks.Lock;

/* renamed from: com.google.android.gms.common.api.internal.au */
/* loaded from: classes.dex */
abstract class AbstractRunnableC2608au implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C2598ak f18970a;

    private AbstractRunnableC2608au(C2598ak akVar) {
        this.f18970a = akVar;
    }

    @WorkerThread
    /* renamed from: a */
    protected abstract void mo19708a();

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        Lock lock;
        C2620bf bfVar;
        Lock lock2;
        lock = this.f18970a.f18935b;
        lock.lock();
        try {
            if (!Thread.interrupted()) {
                mo19708a();
            }
        } catch (RuntimeException e) {
            bfVar = this.f18970a.f18934a;
            bfVar.m19656a(e);
        } finally {
            lock2 = this.f18970a.f18935b;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ AbstractRunnableC2608au(C2598ak akVar, RunnableC2599al alVar) {
        this(akVar);
    }
}
