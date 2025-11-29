package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.dk */
/* loaded from: classes.dex */
public final class RunnableC3046dk implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3045dj f21165a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3046dk(C3045dj djVar) {
        this.f21165a = djVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lock lock;
        Lock lock2;
        lock = this.f21165a.f21163m;
        lock.lock();
        try {
            this.f21165a.m22139d();
        } finally {
            lock2 = this.f21165a.f21163m;
            lock2.unlock();
        }
    }
}
