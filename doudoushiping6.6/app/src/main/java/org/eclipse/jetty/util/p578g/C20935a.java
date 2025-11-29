package org.eclipse.jetty.util.p578g;

import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.util.C20883b;

/* renamed from: org.eclipse.jetty.util.g.a */
/* loaded from: classes.dex */
public class C20935a {

    /* renamed from: a */
    protected final AtomicLong f65226a = new AtomicLong();

    /* renamed from: b */
    protected final AtomicLong f65227b = new AtomicLong();

    /* renamed from: c */
    protected final AtomicLong f65228c = new AtomicLong();

    /* renamed from: a */
    public void m3204a() {
        m3203a(0L);
    }

    /* renamed from: a */
    public void m3203a(long j) {
        this.f65226a.set(j);
        this.f65227b.set(j);
        this.f65228c.set(0L);
    }

    /* renamed from: b */
    public void m3201b(long j) {
        long addAndGet = this.f65227b.addAndGet(j);
        if (j > 0) {
            this.f65228c.addAndGet(j);
        }
        C20883b.m3496b(this.f65226a, addAndGet);
    }

    /* renamed from: c */
    public void m3199c(long j) {
        m3201b(-j);
    }

    /* renamed from: b */
    public void m3202b() {
        m3201b(1L);
    }

    /* renamed from: c */
    public void m3200c() {
        m3201b(-1L);
    }

    /* renamed from: d */
    public long m3198d() {
        return this.f65226a.get();
    }

    /* renamed from: e */
    public long m3197e() {
        return this.f65227b.get();
    }

    /* renamed from: f */
    public long m3196f() {
        return this.f65228c.get();
    }
}
