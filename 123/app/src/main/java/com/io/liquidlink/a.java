package com.io.liquidlink;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class a {
    private volatile com.pm.liquidlink.a.a a = null;
    private CountDownLatch b = new CountDownLatch(1);
    private LinkedBlockingQueue c = new LinkedBlockingQueue(1);
    private Object d = new Object();

    public void a(com.pm.liquidlink.a.a aVar) {
        this.a = aVar;
    }

    public boolean a() {
        return a(10L);
    }

    public boolean a(long j) {
        if (this.a == null || this.a == com.pm.liquidlink.a.a.a || this.a == com.pm.liquidlink.a.a.b) {
            this.c.offer(this.d);
            try {
                this.b.await(j + 1, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
        }
        return this.a == com.pm.liquidlink.a.a.c;
    }

    public com.pm.liquidlink.a.a b() {
        return this.a;
    }

    public Object b(long j) {
        return this.c.poll(j, TimeUnit.SECONDS);
    }

    public void c() {
        this.b.countDown();
    }
}
