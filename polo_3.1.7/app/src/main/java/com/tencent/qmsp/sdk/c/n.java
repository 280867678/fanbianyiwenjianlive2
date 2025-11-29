package com.tencent.qmsp.sdk.c;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public AtomicInteger f6549a = new AtomicInteger(0);

    public boolean a() {
        int i2;
        do {
            i2 = this.f6549a.get();
            if ((i2 & 1) != 0) {
                return false;
            }
        } while (!this.f6549a.compareAndSet(i2, i2 + 2));
        return true;
    }

    public void b() {
        int i2;
        do {
            i2 = this.f6549a.get();
            if ((i2 & (-2)) != 0) {
                if ((i2 & 1) == 0) {
                } else if ((this.f6549a.addAndGet(-2) & (-2)) == 0) {
                    synchronized (this.f6549a) {
                        this.f6549a.notifyAll();
                    }
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f6549a.compareAndSet(i2, i2 - 2));
    }

    public void c() {
        int i2;
        if (!this.f6549a.compareAndSet(0, 1) && !this.f6549a.compareAndSet(1, 1)) {
            do {
                i2 = this.f6549a.get();
            } while (!this.f6549a.compareAndSet(i2, i2 | 1));
            synchronized (this.f6549a) {
                try {
                    this.f6549a.wait();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}
