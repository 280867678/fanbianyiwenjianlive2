package org.eclipse.jetty.util.p578g;

import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.util.C20883b;

/* renamed from: org.eclipse.jetty.util.g.b */
/* loaded from: classes.dex */
public class C20936b {

    /* renamed from: a */
    protected final AtomicLong f65229a = new AtomicLong();

    /* renamed from: b */
    protected final AtomicLong f65230b = new AtomicLong();

    /* renamed from: c */
    protected final AtomicLong f65231c = new AtomicLong();

    /* renamed from: d */
    protected final AtomicLong f65232d = new AtomicLong();

    /* renamed from: a */
    public void m3195a() {
        this.f65229a.set(0L);
        this.f65230b.set(0L);
        this.f65231c.set(0L);
        this.f65232d.set(0L);
    }

    /* renamed from: a */
    public void m3194a(long j) {
        long addAndGet = this.f65230b.addAndGet(j);
        long incrementAndGet = this.f65231c.incrementAndGet();
        if (incrementAndGet > 1) {
            long j2 = (10 * j) - ((addAndGet * 10) / incrementAndGet);
            this.f65232d.addAndGet(j2 * j2);
        }
        C20883b.m3496b(this.f65229a, j);
    }

    /* renamed from: b */
    public long m3193b() {
        return this.f65229a.get();
    }

    /* renamed from: c */
    public long m3192c() {
        return this.f65230b.get();
    }

    /* renamed from: d */
    public long m3191d() {
        return this.f65231c.get();
    }

    /* renamed from: e */
    public double m3190e() {
        double d = this.f65230b.get();
        double d2 = this.f65231c.get();
        Double.isNaN(d);
        Double.isNaN(d2);
        return d / d2;
    }

    /* renamed from: f */
    public double m3189f() {
        long j = this.f65232d.get();
        long j2 = this.f65231c.get();
        if (j2 <= 1) {
            return 0.0d;
        }
        double d = j;
        Double.isNaN(d);
        double d2 = j2 - 1;
        Double.isNaN(d2);
        return (d / 100.0d) / d2;
    }

    /* renamed from: g */
    public double m3188g() {
        return Math.sqrt(m3189f());
    }
}
