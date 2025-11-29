package com.io.liquidlink;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private volatile com.pm.liquidlink.a.a f508a = null;

    /* renamed from: b  reason: collision with root package name */
    private CountDownLatch f509b = new CountDownLatch(1);
    private LinkedBlockingQueue c = new LinkedBlockingQueue(1);
    private Object d = new Object();

    public void a(com.pm.liquidlink.a.a aVar) {
        this.f508a = aVar;
    }

    public boolean a() {
        return a(10L);
    }

    public boolean a(long j) {
        if (this.f508a == null || this.f508a == com.pm.liquidlink.a.a.f631a || this.f508a == com.pm.liquidlink.a.a.f632b) {
            this.c.offer(this.d);
            try {
                this.f509b.await(j + 1, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
        }
        return this.f508a == com.pm.liquidlink.a.a.c;
    }

    public com.pm.liquidlink.a.a b() {
        return this.f508a;
    }

    public Object b(long j) {
        return this.c.poll(j, TimeUnit.SECONDS);
    }

    public void c() {
        this.f509b.countDown();
    }
}
