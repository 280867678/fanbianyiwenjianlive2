package com.io.liquidlink;

import com.pm.liquidlink.p087a.C2706a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.io.liquidlink.a */
public class C2055a {

    /* renamed from: a */
    private volatile C2706a f1417a = null;

    /* renamed from: b */
    private CountDownLatch f1418b = new CountDownLatch(1);

    /* renamed from: c */
    private LinkedBlockingQueue f1419c = new LinkedBlockingQueue(1);

    /* renamed from: d */
    private Object f1420d = new Object();

    /* renamed from: a */
    public void mo33343a(C2706a aVar) {
        this.f1417a = aVar;
    }

    /* renamed from: a */
    public boolean mo33344a() {
        return mo33345a(10);
    }

    /* renamed from: a */
    public boolean mo33345a(long j) {
        if (this.f1417a == null || this.f1417a == C2706a.f1779a || this.f1417a == C2706a.f1780b) {
            this.f1419c.offer(this.f1420d);
            try {
                this.f1418b.await(j + 1, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
        }
        return this.f1417a == C2706a.f1781c;
    }

    /* renamed from: b */
    public C2706a mo33346b() {
        return this.f1417a;
    }

    /* renamed from: b */
    public Object mo33347b(long j) {
        return this.f1419c.poll(j, TimeUnit.SECONDS);
    }

    /* renamed from: c */
    public void mo33348c() {
        this.f1418b.countDown();
    }
}
