package com.tencent.liteav.beauty.p369b;

/* renamed from: com.tencent.liteav.beauty.b.a */
/* loaded from: classes5.dex */
public class C12487a {

    /* renamed from: a */
    private boolean f42899a = false;

    public synchronized void a() {
        this.f42899a = true;
        notify();
    }

    public synchronized void b() throws InterruptedException {
        while (!this.f42899a) {
            wait();
        }
        this.f42899a = false;
    }
}
