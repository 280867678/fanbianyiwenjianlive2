package com.p037io.liquidlink;

import com.p054pm.liquidlink.p055a.C3566a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.io.liquidlink.a */
/* loaded from: classes7.dex */
public class C3037a {

    /* renamed from: a */
    private volatile C3566a f1238a = null;

    /* renamed from: b */
    private CountDownLatch f1239b = new CountDownLatch(1);

    /* renamed from: c */
    private LinkedBlockingQueue f1240c = new LinkedBlockingQueue(1);

    /* renamed from: d */
    private Object f1241d = new Object();

    /* renamed from: a */
    public void m1524a(C3566a aVar) {
        this.f1238a = aVar;
    }

    /* renamed from: a */
    public boolean m1526a() {
        return m1525a(10L);
    }

    /* renamed from: a */
    public boolean m1525a(long j) {
        if (this.f1238a == null || this.f1238a == C3566a.f1467a || this.f1238a == C3566a.f1468b) {
            this.f1240c.offer(this.f1241d);
            try {
                this.f1239b.await(j + 1, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
        }
        return this.f1238a == C3566a.f1469c;
    }

    /* renamed from: b */
    public C3566a m1523b() {
        return this.f1238a;
    }

    /* renamed from: b */
    public Object m1522b(long j) {
        return this.f1240c.poll(j, TimeUnit.SECONDS);
    }

    /* renamed from: c */
    public void m1521c() {
        this.f1239b.countDown();
    }
}
