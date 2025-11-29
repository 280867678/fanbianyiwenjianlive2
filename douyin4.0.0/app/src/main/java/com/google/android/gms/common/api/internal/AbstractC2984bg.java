package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bg */
/* loaded from: classes.dex */
public abstract class AbstractC2984bg {

    /* renamed from: a */
    private final AbstractC2982be f21050a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2984bg(AbstractC2982be beVar) {
        this.f21050a = beVar;
    }

    /* renamed from: a */
    protected abstract void mo22237a();

    /* renamed from: a */
    public final void m22236a(C2983bf bfVar) {
        Lock lock;
        Lock lock2;
        AbstractC2982be beVar;
        lock = bfVar.f21040h;
        lock.lock();
        try {
            beVar = bfVar.f21048p;
            if (beVar == this.f21050a) {
                mo22237a();
            }
        } finally {
            lock2 = bfVar.f21040h;
            lock2.unlock();
        }
    }
}
