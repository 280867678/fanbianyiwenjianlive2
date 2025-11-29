package org.eclipse.jetty.server;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.continuation.AbstractC20516a;
import org.eclipse.jetty.continuation.AbstractC20519c;
import org.eclipse.jetty.continuation.ContinuationThrowable;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.C20946e;

/* renamed from: org.eclipse.jetty.server.c */
/* loaded from: classes.dex */
public class C20681c implements AsyncContext, AbstractC20516a {

    /* renamed from: h */
    private static final long f64260h = 30000;

    /* renamed from: j */
    private static final int f64262j = 0;

    /* renamed from: k */
    private static final int f64263k = 1;

    /* renamed from: l */
    private static final int f64264l = 2;

    /* renamed from: m */
    private static final int f64265m = 3;

    /* renamed from: n */
    private static final int f64266n = 4;

    /* renamed from: o */
    private static final int f64267o = 5;

    /* renamed from: p */
    private static final int f64268p = 6;

    /* renamed from: q */
    private static final int f64269q = 7;

    /* renamed from: r */
    private static final int f64270r = 8;

    /* renamed from: s */
    private static final int f64271s = 9;

    /* renamed from: A */
    private volatile boolean f64272A;

    /* renamed from: C */
    private C20683a f64274C;

    /* renamed from: D */
    private volatile long f64275D;

    /* renamed from: E */
    private volatile boolean f64276E;

    /* renamed from: f */
    protected AbstractC20675b f64277f;

    /* renamed from: t */
    private List<AsyncListener> f64278t;

    /* renamed from: u */
    private List<AsyncListener> f64279u;

    /* renamed from: v */
    private List<AbstractC20519c> f64280v;

    /* renamed from: y */
    private boolean f64283y;

    /* renamed from: z */
    private boolean f64284z;

    /* renamed from: g */
    private static final AbstractC20904e f64259g = C20902d.m3444a(C20681c.class);

    /* renamed from: i */
    private static final ContinuationThrowable f64261i = new ContinuationThrowable();

    /* renamed from: B */
    private long f64273B = 30000;

    /* renamed from: w */
    private int f64281w = 0;

    /* renamed from: x */
    private boolean f64282x = true;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4996a(AbstractC20675b bVar) {
        synchronized (this) {
            this.f64277f = bVar;
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public void mo5002a(AsyncListener asyncListener) {
        synchronized (this) {
            if (this.f64279u == null) {
                this.f64279u = new ArrayList();
            }
            this.f64279u.add(asyncListener);
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public void mo5001a(AsyncListener asyncListener, ServletRequest servletRequest, ServletResponse servletResponse) {
        synchronized (this) {
            if (this.f64279u == null) {
                this.f64279u = new ArrayList();
            }
            this.f64279u.add(asyncListener);
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4997a(AbstractC20519c cVar) {
        synchronized (this) {
            if (this.f64280v == null) {
                this.f64280v = new ArrayList();
            }
            this.f64280v.add(cVar);
        }
    }

    @Override // javax.servlet.AsyncContext, org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5008a(long j) {
        synchronized (this) {
            this.f64273B = j;
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: f */
    public long mo4988f() {
        long j;
        synchronized (this) {
            j = this.f64273B;
        }
        return j;
    }

    /* renamed from: p */
    public C20683a m4978p() {
        C20683a aVar;
        synchronized (this) {
            aVar = this.f64274C;
        }
        return aVar;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: m */
    public boolean mo4981m() {
        return this.f64272A;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: l */
    public boolean mo4982l() {
        boolean z;
        synchronized (this) {
            z = this.f64282x;
        }
        return z;
    }

    /* renamed from: q */
    public boolean m4977q() {
        return this.f64276E;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: i */
    public boolean mo4985i() {
        synchronized (this) {
            int i = this.f64281w;
            return i == 2 || i == 3 || i == 4 || i == 7;
        }
    }

    /* renamed from: r */
    public boolean m4976r() {
        synchronized (this) {
            int i = this.f64281w;
            return i == 2 || i == 4;
        }
    }

    /* renamed from: s */
    public boolean m4975s() {
        synchronized (this) {
            int i = this.f64281w;
            return i == 3 || i == 5 || i == 6 || i == 7;
        }
    }

    public String toString() {
        String str;
        synchronized (this) {
            str = super.toString() + "@" + m4974t();
        }
        return str;
    }

    /* renamed from: t */
    public String m4974t() {
        String str;
        String sb;
        synchronized (this) {
            StringBuilder sb2 = new StringBuilder();
            if (this.f64281w == 0) {
                str = "IDLE";
            } else if (this.f64281w == 1) {
                str = "DISPATCHED";
            } else if (this.f64281w == 2) {
                str = "ASYNCSTARTED";
            } else if (this.f64281w == 4) {
                str = "ASYNCWAIT";
            } else if (this.f64281w == 3) {
                str = "REDISPATCHING";
            } else if (this.f64281w == 5) {
                str = "REDISPATCH";
            } else if (this.f64281w == 6) {
                str = "REDISPATCHED";
            } else if (this.f64281w == 7) {
                str = "COMPLETING";
            } else if (this.f64281w == 8) {
                str = "UNCOMPLETED";
            } else if (this.f64281w == 9) {
                str = "COMPLETE";
            } else {
                str = "UNKNOWN?" + this.f64281w;
            }
            sb2.append(str);
            sb2.append(this.f64282x ? ",initial" : "");
            sb2.append(this.f64283y ? ",resumed" : "");
            sb2.append(this.f64284z ? ",expired" : "");
            sb = sb2.toString();
        }
        return sb;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public boolean m4973u() {
        synchronized (this) {
            this.f64276E = false;
            this.f64272A = false;
            int i = this.f64281w;
            if (i == 0) {
                this.f64282x = true;
                this.f64281w = 1;
                if (this.f64278t != null) {
                    this.f64278t.clear();
                }
                if (this.f64279u != null) {
                    this.f64279u.clear();
                } else {
                    this.f64279u = this.f64278t;
                    this.f64278t = null;
                }
                return true;
            } else if (i == 7) {
                this.f64281w = 8;
                return false;
            } else if (i == 4) {
                return false;
            } else {
                if (i == 5) {
                    this.f64281w = 6;
                    return true;
                }
                throw new IllegalStateException(m4974t());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[Catch: all -> 0x0080, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:9:0x0013, B:10:0x0014, B:12:0x001d, B:14:0x0025, B:16:0x002d, B:19:0x0036, B:20:0x0042, B:21:0x0049, B:23:0x0058, B:24:0x005d), top: B:38:0x0001 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m4993b(javax.servlet.ServletContext r3, javax.servlet.ServletRequest r4, javax.servlet.ServletResponse r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f64281w     // Catch: java.lang.Throwable -> L80
            r1 = 1
            if (r0 == r1) goto L14
            r1 = 6
            if (r0 != r1) goto La
            goto L14
        La:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L80
            java.lang.String r4 = r2.m4974t()     // Catch: java.lang.Throwable -> L80
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L80
            throw r3     // Catch: java.lang.Throwable -> L80
        L14:
            r0 = 0
            r2.f64283y = r0     // Catch: java.lang.Throwable -> L80
            r2.f64284z = r0     // Catch: java.lang.Throwable -> L80
            org.eclipse.jetty.server.c$a r0 = r2.f64274C     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L42
            org.eclipse.jetty.server.c$a r0 = r2.f64274C     // Catch: java.lang.Throwable -> L80
            javax.servlet.ServletRequest r0 = r0.m14989b()     // Catch: java.lang.Throwable -> L80
            if (r4 != r0) goto L42
            org.eclipse.jetty.server.c$a r0 = r2.f64274C     // Catch: java.lang.Throwable -> L80
            javax.servlet.ServletResponse r0 = r0.m14988c()     // Catch: java.lang.Throwable -> L80
            if (r5 != r0) goto L42
            org.eclipse.jetty.server.c$a r0 = r2.f64274C     // Catch: java.lang.Throwable -> L80
            javax.servlet.ServletContext r0 = r0.m4961g()     // Catch: java.lang.Throwable -> L80
            if (r3 == r0) goto L36
            goto L42
        L36:
            org.eclipse.jetty.server.c$a r3 = r2.f64274C     // Catch: java.lang.Throwable -> L80
            r4 = 0
            org.eclipse.jetty.server.C20681c.C20683a.m4965a(r3, r4)     // Catch: java.lang.Throwable -> L80
            org.eclipse.jetty.server.c$a r3 = r2.f64274C     // Catch: java.lang.Throwable -> L80
            org.eclipse.jetty.server.C20681c.C20683a.m4966a(r3, r4)     // Catch: java.lang.Throwable -> L80
            goto L49
        L42:
            org.eclipse.jetty.server.c$a r0 = new org.eclipse.jetty.server.c$a     // Catch: java.lang.Throwable -> L80
            r0.<init>(r3, r4, r5)     // Catch: java.lang.Throwable -> L80
            r2.f64274C = r0     // Catch: java.lang.Throwable -> L80
        L49:
            r3 = 2
            r2.f64281w = r3     // Catch: java.lang.Throwable -> L80
            java.util.List<javax.servlet.AsyncListener> r3 = r2.f64278t     // Catch: java.lang.Throwable -> L80
            java.util.List<javax.servlet.AsyncListener> r4 = r2.f64279u     // Catch: java.lang.Throwable -> L80
            r2.f64278t = r4     // Catch: java.lang.Throwable -> L80
            r2.f64279u = r3     // Catch: java.lang.Throwable -> L80
            java.util.List<javax.servlet.AsyncListener> r3 = r2.f64279u     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L5d
            java.util.List<javax.servlet.AsyncListener> r3 = r2.f64279u     // Catch: java.lang.Throwable -> L80
            r3.clear()     // Catch: java.lang.Throwable -> L80
        L5d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L80
            java.util.List<javax.servlet.AsyncListener> r3 = r2.f64278t
            if (r3 == 0) goto L7f
            java.util.Iterator r3 = r3.iterator()
        L66:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L7f
            java.lang.Object r4 = r3.next()
            javax.servlet.AsyncListener r4 = (javax.servlet.AsyncListener) r4
            org.eclipse.jetty.server.c$a r5 = r2.f64274C     // Catch: java.lang.Exception -> L78
            r4.onStartAsync(r5)     // Catch: java.lang.Exception -> L78
            goto L66
        L78:
            r4 = move-exception
            org.eclipse.jetty.util.c.e r5 = org.eclipse.jetty.server.C20681c.f64259g
            r5.mo3407a(r4)
            goto L66
        L7f:
            return
        L80:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L80
            goto L84
        L83:
            throw r3
        L84:
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20681c.m4993b(javax.servlet.ServletContext, javax.servlet.ServletRequest, javax.servlet.ServletResponse):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public boolean m4972v() {
        synchronized (this) {
            int i = this.f64281w;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        this.f64282x = false;
                        this.f64281w = 4;
                        m5019A();
                        if (this.f64281w == 4) {
                            return true;
                        }
                        if (this.f64281w == 7) {
                            this.f64281w = 8;
                            return true;
                        }
                        this.f64282x = false;
                        this.f64281w = 6;
                        return false;
                    } else if (i == 3) {
                        this.f64282x = false;
                        this.f64281w = 6;
                        return false;
                    } else if (i != 6) {
                        if (i == 7) {
                            this.f64282x = false;
                            this.f64281w = 8;
                            return true;
                        }
                        throw new IllegalStateException(m4974t());
                    }
                }
                this.f64281w = 8;
                return true;
            }
            throw new IllegalStateException(m4974t());
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: d */
    public void mo4990d() {
        synchronized (this) {
            int i = this.f64281w;
            if (i == 2) {
                this.f64281w = 3;
                this.f64283y = true;
            } else if (i == 4) {
                boolean z = !this.f64284z;
                this.f64281w = 5;
                this.f64283y = true;
                if (z) {
                    m5018B();
                    m4968z();
                }
            } else if (i != 5) {
                throw new IllegalStateException(m4974t());
            }
        }
    }

    /* renamed from: w */
    protected void m4971w() {
        synchronized (this) {
            int i = this.f64281w;
            if (i == 2 || i == 4) {
                List<AbstractC20519c> list = this.f64280v;
                List<AsyncListener> list2 = this.f64279u;
                this.f64284z = true;
                if (list2 != null) {
                    for (AsyncListener asyncListener : list2) {
                        try {
                            asyncListener.onTimeout(this.f64274C);
                        } catch (Exception e) {
                            f64259g.mo3407a(e);
                        }
                    }
                }
                if (list != null) {
                    for (AbstractC20519c cVar : list) {
                        try {
                            cVar.mo4271b(this);
                        } catch (Exception e2) {
                            f64259g.mo3407a(e2);
                        }
                    }
                }
                synchronized (this) {
                    int i2 = this.f64281w;
                    if (i2 == 2 || i2 == 4) {
                        mo4990d();
                    } else if (!this.f64276E) {
                        this.f64284z = false;
                    }
                }
                m4968z();
            }
        }
    }

    @Override // javax.servlet.AsyncContext, org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: e */
    public void mo4989e() {
        synchronized (this) {
            int i = this.f64281w;
            if (i != 1) {
                if (i == 2) {
                    this.f64281w = 7;
                    return;
                } else if (i == 4) {
                    this.f64281w = 7;
                    boolean z = !this.f64284z;
                    if (z) {
                        m5018B();
                        m4968z();
                        return;
                    }
                    return;
                } else if (i != 6) {
                    throw new IllegalStateException(m4974t());
                }
            }
            throw new IllegalStateException(m4974t());
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public <T extends AsyncListener> T mo5007a(Class<T> cls) throws ServletException {
        try {
            return cls.newInstance();
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5003a(Throwable th) {
        List<AbstractC20519c> list;
        List<AsyncListener> list2;
        synchronized (this) {
            if (this.f64281w == 8) {
                this.f64281w = 9;
                list = this.f64280v;
                list2 = this.f64279u;
            } else {
                throw new IllegalStateException(m4974t());
            }
        }
        if (list2 != null) {
            for (AsyncListener asyncListener : list2) {
                if (th != null) {
                    try {
                        this.f64274C.m14989b().mo4182a(RequestDispatcher.f59336k, th);
                        this.f64274C.m14989b().mo4182a(RequestDispatcher.f59338m, th.getMessage());
                        asyncListener.onError(this.f64274C);
                    } catch (Exception e) {
                        f64259g.mo3407a(e);
                    }
                } else {
                    asyncListener.onComplete(this.f64274C);
                }
            }
        }
        if (list != null) {
            for (AbstractC20519c cVar : list) {
                try {
                    cVar.mo4272a(this);
                } catch (Exception e2) {
                    f64259g.mo3407a(e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public void m4970x() {
        synchronized (this) {
            int i = this.f64281w;
            if (i == 1 || i == 6) {
                throw new IllegalStateException(m4974t());
            }
            this.f64281w = 0;
            this.f64282x = true;
            this.f64283y = false;
            this.f64284z = false;
            this.f64272A = false;
            m5018B();
            this.f64273B = 30000L;
            this.f64280v = null;
        }
    }

    /* renamed from: y */
    public void m4969y() {
        synchronized (this) {
            m5018B();
            this.f64280v = null;
        }
    }

    /* renamed from: z */
    protected void m4968z() {
        AbstractC20604n q = this.f64277f.m5474q();
        if (!q.mo5382s()) {
            ((AbstractC20591d) q).mo5468e();
        }
    }

    /* renamed from: A */
    protected void m5019A() {
        AbstractC20604n q = this.f64277f.m5474q();
        if (this.f64273B <= 0) {
            return;
        }
        if (q.mo5382s()) {
            synchronized (this) {
                this.f64275D = System.currentTimeMillis() + this.f64273B;
                long j = this.f64273B;
                while (this.f64275D > 0 && j > 0 && this.f64277f.m5044h().isRunning()) {
                    try {
                        wait(j);
                    } catch (InterruptedException e) {
                        f64259g.mo3390d(e);
                    }
                    j = this.f64275D - System.currentTimeMillis();
                }
                if (this.f64275D > 0 && j <= 0 && this.f64277f.m5044h().isRunning()) {
                    m4971w();
                }
            }
            return;
        }
        ((AbstractC20591d) q).mo5472a(this.f64274C.f64292e, this.f64273B);
    }

    /* renamed from: B */
    protected void m5018B() {
        AbstractC20604n q = this.f64277f.m5474q();
        if (q.mo5382s()) {
            synchronized (this) {
                this.f64275D = 0L;
                notifyAll();
            }
            return;
        }
        C20683a aVar = this.f64274C;
        if (aVar != null) {
            ((AbstractC20591d) q).mo5473a(aVar.f64292e);
        }
    }

    /* renamed from: C */
    public boolean m5017C() {
        boolean z;
        synchronized (this) {
            z = this.f64281w == 7;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public boolean m5016D() {
        boolean z;
        synchronized (this) {
            z = this.f64281w == 8;
        }
        return z;
    }

    /* renamed from: E */
    public boolean m5015E() {
        boolean z;
        synchronized (this) {
            z = this.f64281w == 9;
        }
        return z;
    }

    /* renamed from: F */
    public boolean m5014F() {
        synchronized (this) {
            int i = this.f64281w;
            return i == 2 || i == 3 || i == 4 || i == 5;
        }
    }

    /* renamed from: G */
    public boolean m5013G() {
        synchronized (this) {
            int i = this.f64281w;
            return (i == 0 || i == 1 || i == 8 || i == 9) ? false : true;
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public void mo5000a(ServletContext servletContext, String str) {
        this.f64274C.f64290c = servletContext;
        this.f64274C.f64291d = str;
        mo4990d();
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public void mo5005a(String str) {
        this.f64274C.f64291d = str;
        mo4990d();
    }

    /* renamed from: H */
    public C20801s m5012H() {
        return this.f64277f.m5038n();
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public ServletRequest mo5009a() {
        C20683a aVar = this.f64274C;
        if (aVar != null) {
            return aVar.m14989b();
        }
        return this.f64277f.m5038n();
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: b */
    public ServletResponse mo4995b() {
        C20683a aVar;
        if (!this.f64272A || (aVar = this.f64274C) == null || aVar.m14988c() == null) {
            return this.f64277f.m5037r();
        }
        return this.f64274C.m14988c();
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: a */
    public void mo5006a(final Runnable runnable) {
        final C20683a aVar = this.f64274C;
        if (aVar != null) {
            this.f64277f.m5044h().m4003g().dispatch(new Runnable() { // from class: org.eclipse.jetty.server.c.1
                @Override // java.lang.Runnable
                public void run() {
                    ((C20751d.C20757f) aVar.m4961g()).m4416s().m4510a(runnable);
                }
            });
        }
    }

    @Override // javax.servlet.AsyncContext
    /* renamed from: c */
    public boolean mo4992c() {
        boolean z;
        synchronized (this) {
            z = this.f64274C != null && this.f64274C.m14989b() == this.f64277f.f64236f && this.f64274C.m14988c() == this.f64277f.f64240k;
        }
        return z;
    }

    /* renamed from: I */
    public C20751d m5011I() {
        C20683a aVar = this.f64274C;
        if (aVar != null) {
            return ((C20751d.C20757f) aVar.m4961g()).m4416s();
        }
        return null;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: j */
    public boolean mo4984j() {
        boolean z;
        synchronized (this) {
            z = this.f64283y;
        }
        return z;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: k */
    public boolean mo4983k() {
        boolean z;
        synchronized (this) {
            z = this.f64284z;
        }
        return z;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: h */
    public void mo4986h() {
        mo4990d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4999a(ServletContext servletContext, ServletRequest servletRequest, ServletResponse servletResponse) {
        synchronized (this) {
            this.f64272A = !(servletResponse instanceof C20808v);
            m4993b(servletContext, servletRequest, servletResponse);
            if (servletRequest instanceof HttpServletRequest) {
                this.f64274C.f64291d = C20977w.m2928a(((HttpServletRequest) servletRequest).mo3908O(), ((HttpServletRequest) servletRequest).mo3909F());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: J */
    public void m5010J() {
        this.f64272A = false;
        this.f64276E = false;
        m4993b(this.f64277f.m5038n().mo4107v(), this.f64277f.m5038n(), this.f64277f.m5037r());
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4998a(ServletResponse servletResponse) {
        boolean z = true;
        this.f64276E = true;
        if (servletResponse instanceof C20808v) {
            z = false;
        }
        this.f64272A = z;
        m4993b(this.f64277f.m5038n().mo4107v(), this.f64277f.m5038n(), servletResponse);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: g */
    public void mo4987g() {
        this.f64272A = false;
        this.f64276E = true;
        m4993b(this.f64277f.m5038n().mo4107v(), this.f64277f.m5038n(), this.f64277f.m5037r());
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: n */
    public ServletResponse mo4980n() {
        C20683a aVar;
        if (!this.f64272A || (aVar = this.f64274C) == null || aVar.m14988c() == null) {
            return this.f64277f.m5037r();
        }
        return this.f64274C.m14988c();
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: b */
    public Object mo4994b(String str) {
        return this.f64277f.m5038n().mo3907a(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: c */
    public void mo4991c(String str) {
        this.f64277f.m5038n().mo4134e(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5004a(String str, Object obj) {
        this.f64277f.m5038n().mo4182a(str, obj);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: o */
    public void mo4979o() {
        if (!mo4985i()) {
            throw new IllegalStateException("!suspended");
        } else if (f64259g.mo3403b()) {
            throw new ContinuationThrowable();
        } else {
            throw f64261i;
        }
    }

    /* renamed from: org.eclipse.jetty.server.c$b */
    /* loaded from: classes.dex */
    public class RunnableC20684b extends C20946e.C20947a implements Runnable {
        public RunnableC20684b() {
        }

        @Override // org.eclipse.jetty.util.p579h.C20946e.C20947a
        /* renamed from: a */
        public void mo3124a() {
            C20681c.this.m4971w();
        }

        @Override // java.lang.Runnable
        public void run() {
            C20681c.this.m4971w();
        }
    }

    /* renamed from: org.eclipse.jetty.server.c$a */
    /* loaded from: classes.dex */
    public class C20683a extends AsyncEvent {

        /* renamed from: b */
        private final ServletContext f64289b;

        /* renamed from: c */
        private ServletContext f64290c;

        /* renamed from: d */
        private String f64291d;

        /* renamed from: e */
        private C20946e.C20947a f64292e;

        public C20683a(ServletContext servletContext, ServletRequest servletRequest, ServletResponse servletResponse) {
            super(C20681c.this, servletRequest, servletResponse);
            this.f64292e = new RunnableC20684b();
            this.f64289b = servletContext;
            C20801s n = C20681c.this.f64277f.m5038n();
            if (n.mo3907a(AsyncContext.f59308a) == null) {
                String str = (String) n.mo3907a(RequestDispatcher.f59326a);
                if (str != null) {
                    n.mo4182a(AsyncContext.f59308a, (Object) str);
                    n.mo4182a(AsyncContext.f59309b, n.mo3907a(RequestDispatcher.f59327b));
                    n.mo4182a(AsyncContext.f59311d, n.mo3907a(RequestDispatcher.f59329d));
                    n.mo4182a(AsyncContext.f59310c, n.mo3907a(RequestDispatcher.f59328c));
                    n.mo4182a(AsyncContext.f59312e, n.mo3907a(RequestDispatcher.f59330e));
                    return;
                }
                n.mo4182a(AsyncContext.f59308a, (Object) n.mo3982M());
                n.mo4182a(AsyncContext.f59309b, (Object) n.mo3987H());
                n.mo4182a(AsyncContext.f59311d, (Object) n.mo3908O());
                n.mo4182a(AsyncContext.f59310c, (Object) n.mo3909F());
                n.mo4182a(AsyncContext.f59312e, (Object) n.mo3986I());
            }
        }

        /* renamed from: e */
        public ServletContext m4964e() {
            return this.f64289b;
        }

        /* renamed from: f */
        public ServletContext m4962f() {
            return this.f64290c;
        }

        /* renamed from: g */
        public ServletContext m4961g() {
            ServletContext servletContext = this.f64290c;
            return servletContext == null ? this.f64289b : servletContext;
        }

        /* renamed from: h */
        public String m4960h() {
            return this.f64291d;
        }
    }
}
