package com.io.liquidlink;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private volatile com.pm.liquidlink.a.a f479a = null;

    /* renamed from: b  reason: collision with root package name */
    private CountDownLatch f480b = new CountDownLatch(1);
    private LinkedBlockingQueue c = new LinkedBlockingQueue(1);
    private Object d = new Object();

    public void a(com.pm.liquidlink.a.a aVar) {
        this.f479a = aVar;
    }

    public boolean a() {
        return a(10L);
    }

    public boolean a(long j) {
        if (this.f479a == null || this.f479a == com.pm.liquidlink.a.a.f587a || this.f479a == com.pm.liquidlink.a.a.f588b) {
            this.c.offer(this.d);
            try {
                this.f480b.await(j + 1, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
        }
        return this.f479a == com.pm.liquidlink.a.a.c;
    }

    public com.pm.liquidlink.a.a b() {
        return this.f479a;
    }

    public Object b(long j) {
        return this.c.poll(j, TimeUnit.SECONDS);
    }

    public void c() {
        this.f480b.countDown();
    }
}
