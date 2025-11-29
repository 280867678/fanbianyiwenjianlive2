package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.continuation.AbstractC20516a;
import org.eclipse.jetty.continuation.AbstractC20519c;
import org.eclipse.jetty.server.C20681c;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20808v;
import org.eclipse.jetty.util.p578g.C20935a;
import org.eclipse.jetty.util.p578g.C20936b;

/* renamed from: org.eclipse.jetty.server.handler.u */
/* loaded from: classes.dex */
public class C20783u extends C20769l {

    /* renamed from: a */
    private final AtomicLong f64622a = new AtomicLong();

    /* renamed from: b */
    private final C20935a f64623b = new C20935a();

    /* renamed from: c */
    private final C20936b f64624c = new C20936b();

    /* renamed from: d */
    private final C20935a f64625d = new C20935a();

    /* renamed from: e */
    private final C20936b f64626e = new C20936b();

    /* renamed from: g */
    private final C20935a f64627g = new C20935a();

    /* renamed from: h */
    private final AtomicInteger f64628h = new AtomicInteger();

    /* renamed from: i */
    private final AtomicInteger f64629i = new AtomicInteger();

    /* renamed from: j */
    private final AtomicInteger f64630j = new AtomicInteger();

    /* renamed from: k */
    private final AtomicInteger f64631k = new AtomicInteger();

    /* renamed from: l */
    private final AtomicInteger f64632l = new AtomicInteger();

    /* renamed from: m */
    private final AtomicInteger f64633m = new AtomicInteger();

    /* renamed from: n */
    private final AtomicInteger f64634n = new AtomicInteger();

    /* renamed from: o */
    private final AtomicLong f64635o = new AtomicLong();

    /* renamed from: p */
    private final AbstractC20519c f64636p = new AbstractC20519c() { // from class: org.eclipse.jetty.server.handler.u.1
        @Override // org.eclipse.jetty.continuation.AbstractC20519c
        /* renamed from: a */
        public void mo4272a(AbstractC20516a aVar) {
            C20801s H = ((C20681c) aVar).m5012H();
            long currentTimeMillis = System.currentTimeMillis() - H.m4156al();
            C20783u.this.f64623b.m3200c();
            C20783u.this.f64624c.m3194a(currentTimeMillis);
            C20783u.this.m4297a(H);
            if (!aVar.mo4984j()) {
                C20783u.this.f64627g.m3200c();
            }
        }

        @Override // org.eclipse.jetty.continuation.AbstractC20519c
        /* renamed from: b */
        public void mo4271b(AbstractC20516a aVar) {
            C20783u.this.f64629i.incrementAndGet();
        }
    };

    /* renamed from: a */
    public void m4300a() {
        this.f64622a.set(System.currentTimeMillis());
        this.f64623b.m3204a();
        this.f64624c.m3195a();
        this.f64625d.m3204a();
        this.f64626e.m3195a();
        this.f64627g.m3204a();
        this.f64628h.set(0);
        this.f64629i.set(0);
        this.f64630j.set(0);
        this.f64631k.set(0);
        this.f64632l.set(0);
        this.f64633m.set(0);
        this.f64634n.set(0);
        this.f64635o.set(0L);
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        long j;
        this.f64625d.m3202b();
        C20681c X = sVar.m4190X();
        if (X.mo4982l()) {
            this.f64623b.m3202b();
            j = sVar.m4156al();
        } else {
            j = System.currentTimeMillis();
            this.f64627g.m3200c();
            if (X.mo4984j()) {
                this.f64628h.incrementAndGet();
            }
        }
        try {
            super.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
            long currentTimeMillis = System.currentTimeMillis() - j;
            this.f64625d.m3200c();
            this.f64626e.m3194a(currentTimeMillis);
            if (X.mo4985i()) {
                if (X.mo4982l()) {
                    X.mo4997a(this.f64636p);
                }
                this.f64627g.m3202b();
            } else if (X.mo4982l()) {
                this.f64623b.m3200c();
                this.f64624c.m3194a(currentTimeMillis);
                m4297a(sVar);
            }
        } catch (Throwable th) {
            long currentTimeMillis2 = System.currentTimeMillis() - j;
            this.f64625d.m3200c();
            this.f64626e.m3194a(currentTimeMillis2);
            if (X.mo4985i()) {
                if (X.mo4982l()) {
                    X.mo4997a(this.f64636p);
                }
                this.f64627g.m3202b();
            } else if (X.mo4982l()) {
                this.f64623b.m3200c();
                this.f64624c.m3194a(currentTimeMillis2);
                m4297a(sVar);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4297a(C20801s sVar) {
        C20808v ag = sVar.m4161ag();
        int T_ = ag.mo3964T_() / 100;
        if (T_ == 1) {
            this.f64630j.incrementAndGet();
        } else if (T_ == 2) {
            this.f64631k.incrementAndGet();
        } else if (T_ == 3) {
            this.f64632l.incrementAndGet();
        } else if (T_ == 4) {
            this.f64633m.incrementAndGet();
        } else if (T_ == 5) {
            this.f64634n.incrementAndGet();
        }
        this.f64635o.addAndGet(ag.m4029u());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        m4300a();
    }

    /* renamed from: b */
    public int m4296b() {
        return (int) this.f64623b.m3196f();
    }

    /* renamed from: c */
    public int m4294c() {
        return (int) this.f64623b.m3197e();
    }

    /* renamed from: d */
    public int m4292d() {
        return (int) this.f64623b.m3198d();
    }

    /* renamed from: e */
    public long m4290e() {
        return this.f64624c.m3193b();
    }

    /* renamed from: f */
    public long m4289f() {
        return this.f64624c.m3192c();
    }

    /* renamed from: g */
    public double m4288g() {
        return this.f64624c.m3190e();
    }

    /* renamed from: h */
    public double m4287h() {
        return this.f64624c.m3188g();
    }

    /* renamed from: i */
    public int m4286i() {
        return (int) this.f64625d.m3196f();
    }

    /* renamed from: j */
    public int m4285j() {
        return (int) this.f64625d.m3197e();
    }

    /* renamed from: k */
    public int m4284k() {
        return (int) this.f64625d.m3198d();
    }

    /* renamed from: l */
    public long m4283l() {
        return this.f64626e.m3193b();
    }

    /* renamed from: n */
    public long m4282n() {
        return this.f64626e.m3192c();
    }

    /* renamed from: o */
    public double m4281o() {
        return this.f64626e.m3190e();
    }

    /* renamed from: s */
    public double m4280s() {
        return this.f64626e.m3188g();
    }

    /* renamed from: t */
    public int m4279t() {
        return (int) this.f64627g.m3196f();
    }

    /* renamed from: u */
    public int m4278u() {
        return (int) this.f64627g.m3197e();
    }

    /* renamed from: v */
    public int m4277v() {
        return (int) this.f64627g.m3198d();
    }

    /* renamed from: w */
    public int m4276w() {
        return this.f64628h.get();
    }

    /* renamed from: x */
    public int m4275x() {
        return this.f64629i.get();
    }

    /* renamed from: y */
    public int m4274y() {
        return this.f64630j.get();
    }

    /* renamed from: z */
    public int m4273z() {
        return this.f64631k.get();
    }

    /* renamed from: A */
    public int m4306A() {
        return this.f64632l.get();
    }

    /* renamed from: B */
    public int m4305B() {
        return this.f64633m.get();
    }

    /* renamed from: C */
    public int m4304C() {
        return this.f64634n.get();
    }

    /* renamed from: D */
    public long m4303D() {
        return System.currentTimeMillis() - this.f64622a.get();
    }

    /* renamed from: E */
    public long m4302E() {
        return this.f64635o.get();
    }

    /* renamed from: F */
    public String m4301F() {
        return "<h1>Statistics:</h1>\nStatistics gathering started " + m4303D() + "ms ago<br />\n<h2>Requests:</h2>\nTotal requests: " + m4296b() + "<br />\nActive requests: " + m4294c() + "<br />\nMax active requests: " + m4292d() + "<br />\nTotal requests time: " + m4289f() + "<br />\nMean request time: " + m4288g() + "<br />\nMax request time: " + m4290e() + "<br />\nRequest time standard deviation: " + m4287h() + "<br />\n<h2>Dispatches:</h2>\nTotal dispatched: " + m4286i() + "<br />\nActive dispatched: " + m4285j() + "<br />\nMax active dispatched: " + m4284k() + "<br />\nTotal dispatched time: " + m4282n() + "<br />\nMean dispatched time: " + m4281o() + "<br />\nMax dispatched time: " + m4283l() + "<br />\nDispatched time standard deviation: " + m4280s() + "<br />\nTotal requests suspended: " + m4279t() + "<br />\nTotal requests expired: " + m4275x() + "<br />\nTotal requests resumed: " + m4276w() + "<br />\n<h2>Responses:</h2>\n1xx responses: " + m4274y() + "<br />\n2xx responses: " + m4273z() + "<br />\n3xx responses: " + m4306A() + "<br />\n4xx responses: " + m4305B() + "<br />\n5xx responses: " + m4304C() + "<br />\nBytes sent total: " + m4302E() + "<br />\n";
    }
}
