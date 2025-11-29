package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.dk */
/* loaded from: classes.dex */
public final class RunnableC2683dk implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C2682dj f19139a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2683dk(C2682dj djVar) {
        this.f19139a = djVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lock lock;
        Lock lock2;
        lock = this.f19139a.f19137m;
        lock.lock();
        try {
            this.f19139a.m19554d();
        } finally {
            lock2 = this.f19139a.f19137m;
            lock2.unlock();
        }
    }
}
