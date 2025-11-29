package com.p037io.liquidlink;

import com.p054pm.liquidlink.p055a.C3578a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.io.liquidlink.a */
/* loaded from: classes6.dex */
public class C3039a {

    /* renamed from: a */
    private volatile C3578a f1238a = null;

    /* renamed from: b */
    private CountDownLatch f1239b = new CountDownLatch(1);

    /* renamed from: c */
    private LinkedBlockingQueue f1240c = new LinkedBlockingQueue(1);

    /* renamed from: d */
    private Object f1241d = new Object();

    /* renamed from: a */
    public void m1651a(C3578a aVar) {
        this.f1238a = aVar;
    }

    /* renamed from: a */
    public boolean m1653a() {
        return m1652a(10L);
    }

    /* renamed from: a */
    public boolean m1652a(long j) {
        if (this.f1238a == null || this.f1238a == C3578a.f1468a || this.f1238a == C3578a.f1469b) {
            this.f1240c.offer(this.f1241d);
            try {
                this.f1239b.await(j + 1, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
        }
        return this.f1238a == C3578a.f1470c;
    }

    /* renamed from: b */
    public C3578a m1650b() {
        return this.f1238a;
    }

    /* renamed from: b */
    public Object m1649b(long j) {
        return this.f1240c.poll(j, TimeUnit.SECONDS);
    }

    /* renamed from: c */
    public void m1648c() {
        this.f1239b.countDown();
    }
}
