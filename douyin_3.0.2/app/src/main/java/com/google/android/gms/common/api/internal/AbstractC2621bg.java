package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bg */
/* loaded from: classes.dex */
public abstract class AbstractC2621bg {

    /* renamed from: a */
    private final AbstractC2619be f19024a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2621bg(AbstractC2619be beVar) {
        this.f19024a = beVar;
    }

    /* renamed from: a */
    protected abstract void mo19652a();

    /* renamed from: a */
    public final void m19651a(C2620bf bfVar) {
        Lock lock;
        Lock lock2;
        AbstractC2619be beVar;
        lock = bfVar.f19014h;
        lock.lock();
        try {
            beVar = bfVar.f19022p;
            if (beVar == this.f19024a) {
                mo19652a();
            }
        } finally {
            lock2 = bfVar.f19014h;
            lock2.unlock();
        }
    }
}
