package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* loaded from: classes6.dex */
public abstract class zabb {
    public final zaba zaa;

    public zabb(zaba zabaVar) {
        this.zaa = zabaVar;
    }

    public abstract void zaa();

    public final void zab(zabd zabdVar) {
        Lock lock;
        Lock lock2;
        zaba zabaVar;
        Lock lock3;
        lock = zabdVar.zai;
        lock.lock();
        try {
            zabaVar = zabdVar.zan;
            if (zabaVar != this.zaa) {
                lock3 = zabdVar.zai;
            } else {
                zaa();
                lock3 = zabdVar.zai;
            }
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = zabdVar.zai;
            lock2.unlock();
            throw th;
        }
    }
}
