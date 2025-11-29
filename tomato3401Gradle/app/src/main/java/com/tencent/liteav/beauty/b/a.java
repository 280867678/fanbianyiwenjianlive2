package com.tencent.liteav.beauty.b;

/* compiled from: SemaphoreHandle.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f905a = false;

    public synchronized void a() {
        this.f905a = true;
        notify();
    }

    public synchronized void b() throws InterruptedException {
        while (!this.f905a) {
            wait();
        }
        this.f905a = false;
    }
}
