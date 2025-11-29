package com.tencent.qmsp.sdk.p042c;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.qmsp.sdk.c.n */
/* loaded from: classes2.dex */
public class C3544n {

    /* renamed from: a */
    public AtomicInteger f10550a = new AtomicInteger(0);

    /* renamed from: a */
    public boolean m12199a() {
        int i;
        do {
            i = this.f10550a.get();
            if ((i & 1) != 0) {
                return false;
            }
        } while (!this.f10550a.compareAndSet(i, i + 2));
        return true;
    }

    /* renamed from: b */
    public void m12198b() {
        int i;
        do {
            i = this.f10550a.get();
            if ((i & (-2)) != 0) {
                if ((i & 1) == 0) {
                } else if ((this.f10550a.addAndGet(-2) & (-2)) == 0) {
                    synchronized (this.f10550a) {
                        this.f10550a.notifyAll();
                    }
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f10550a.compareAndSet(i, i - 2));
    }

    /* renamed from: c */
    public void m12197c() {
        int i;
        if (!this.f10550a.compareAndSet(0, 1) && !this.f10550a.compareAndSet(1, 1)) {
            do {
                i = this.f10550a.get();
            } while (!this.f10550a.compareAndSet(i, i | 1));
            synchronized (this.f10550a) {
                try {
                    this.f10550a.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
