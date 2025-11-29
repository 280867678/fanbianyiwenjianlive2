package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import java.util.concurrent.locks.Lock;

/* renamed from: com.google.android.gms.common.api.internal.au */
/* loaded from: classes.dex */
abstract class AbstractRunnableC2971au implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C2961ak f20996a;

    private AbstractRunnableC2971au(C2961ak akVar) {
        this.f20996a = akVar;
    }

    @WorkerThread
    /* renamed from: a */
    protected abstract void mo22293a();

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        Lock lock;
        C2983bf bfVar;
        Lock lock2;
        lock = this.f20996a.f20961b;
        lock.lock();
        try {
            if (!Thread.interrupted()) {
                mo22293a();
            }
        } catch (RuntimeException e) {
            bfVar = this.f20996a.f20960a;
            bfVar.m22241a(e);
        } finally {
            lock2 = this.f20996a.f20961b;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ AbstractRunnableC2971au(C2961ak akVar, RunnableC2962al alVar) {
        this(akVar);
    }
}
