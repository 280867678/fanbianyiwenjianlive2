package p451h.p452k0.p456f;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p426f.C7430b;
import p426f.C7487r;
import p426f.p430s.C7517q;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7661e;
import p451h.AbstractC7665f;
import p451h.AbstractC7902s;
import p451h.C7634a;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7670g;
import p451h.C7898q;
import p451h.C7917w;
import p451h.p452k0.C7687b;
import p451h.p452k0.p454d.C7692a;
import p451h.p452k0.p457g.C7743a;
import p451h.p452k0.p457g.C7744b;
import p451h.p452k0.p457g.C7751g;
import p451h.p452k0.p457g.C7754j;
import p451h.p452k0.p461k.C7837h;
import p466i.C7937d;

/* renamed from: h.k0.f.e */
/* loaded from: classes2.dex */
public final class C7724e implements AbstractC7661e {

    /* renamed from: a */
    private final C7734h f30466a;

    /* renamed from: b */
    private final AbstractC7902s f30467b;

    /* renamed from: c */
    private final C7727c f30468c;

    /* renamed from: e */
    private Object f30470e;

    /* renamed from: f */
    private C7723d f30471f;

    /* renamed from: g */
    private C7728f f30472g;

    /* renamed from: h */
    private boolean f30473h;

    /* renamed from: i */
    private C7720c f30474i;

    /* renamed from: j */
    private boolean f30475j;

    /* renamed from: k */
    private boolean f30476k;

    /* renamed from: m */
    private volatile boolean f30478m;

    /* renamed from: n */
    private volatile C7720c f30479n;

    /* renamed from: o */
    private volatile C7728f f30480o;

    /* renamed from: p */
    private final C7635a0 f30481p;

    /* renamed from: q */
    private final C7651c0 f30482q;

    /* renamed from: r */
    private final boolean f30483r;

    /* renamed from: d */
    private final AtomicBoolean f30469d = new AtomicBoolean();

    /* renamed from: l */
    private boolean f30477l = true;

    /* renamed from: h.k0.f.e$a */
    /* loaded from: classes2.dex */
    public final class RunnableC7725a implements Runnable {

        /* renamed from: a */
        private volatile AtomicInteger f30484a = new AtomicInteger(0);

        /* renamed from: b */
        private final AbstractC7665f f30485b;

        /* renamed from: c */
        final /* synthetic */ C7724e f30486c;

        public RunnableC7725a(C7724e c7724e, AbstractC7665f abstractC7665f) {
            C7603l.m1980e(abstractC7665f, "responseCallback");
            this.f30486c = c7724e;
            this.f30485b = abstractC7665f;
        }

        /* renamed from: a */
        public final void m1410a(ExecutorService executorService) {
            C7603l.m1980e(executorService, "executorService");
            C7898q m1873o = this.f30486c.m1426j().m1873o();
            if (C7687b.f30320h && Thread.holdsLock(m1873o)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7603l.m1981d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(m1873o);
                throw new AssertionError(sb.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.f30486c.m1417t(interruptedIOException);
                    this.f30485b.mo354d(this.f30486c, interruptedIOException);
                    this.f30486c.m1426j().m1873o().m870g(this);
                }
            } catch (Throwable th) {
                this.f30486c.m1426j().m1873o().m870g(this);
                throw th;
            }
        }

        /* renamed from: b */
        public final C7724e m1409b() {
            return this.f30486c;
        }

        /* renamed from: c */
        public final AtomicInteger m1408c() {
            return this.f30484a;
        }

        /* renamed from: d */
        public final String m1407d() {
            return this.f30486c.m1421p().m1777k().m818i();
        }

        /* renamed from: e */
        public final void m1406e(RunnableC7725a runnableC7725a) {
            C7603l.m1980e(runnableC7725a, "other");
            this.f30484a = runnableC7725a.f30484a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z;
            IOException e;
            C7898q m1873o;
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName("OkHttp " + this.f30486c.m1416u());
            try {
                this.f30486c.f30468c.m715r();
                try {
                    z = true;
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
                try {
                    this.f30485b.mo355c(this.f30486c, this.f30486c.m1420q());
                    m1873o = this.f30486c.m1426j().m1873o();
                } catch (IOException e3) {
                    e = e3;
                    if (z) {
                        C7837h.f30844c.m1008g().m1020k("Callback failure for " + this.f30486c.m1440A(), 4, e);
                    } else {
                        this.f30485b.mo354d(this.f30486c, e);
                    }
                    m1873o = this.f30486c.m1426j().m1873o();
                    m1873o.m870g(this);
                } catch (Throwable th3) {
                    th = th3;
                    this.f30486c.cancel();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        C7430b.m2353a(iOException, th);
                        this.f30485b.mo354d(this.f30486c, iOException);
                    }
                    throw th;
                }
                m1873o.m870g(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* renamed from: h.k0.f.e$b */
    /* loaded from: classes2.dex */
    public static final class C7726b extends WeakReference<C7724e> {

        /* renamed from: a */
        private final Object f30487a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7726b(C7724e c7724e, Object obj) {
            super(c7724e);
            C7603l.m1980e(c7724e, "referent");
            this.f30487a = obj;
        }

        /* renamed from: a */
        public final Object m1405a() {
            return this.f30487a;
        }
    }

    /* renamed from: h.k0.f.e$c */
    /* loaded from: classes2.dex */
    public static final class C7727c extends C7937d {
        C7727c() {
            C7724e.this = r1;
        }

        @Override // p466i.C7937d
        /* renamed from: x */
        protected void mo709x() {
            C7724e.this.cancel();
        }
    }

    public C7724e(C7635a0 c7635a0, C7651c0 c7651c0, boolean z) {
        C7603l.m1980e(c7635a0, "client");
        C7603l.m1980e(c7651c0, "originalRequest");
        this.f30481p = c7635a0;
        this.f30482q = c7651c0;
        this.f30483r = z;
        this.f30466a = c7635a0.m1876k().m1647a();
        this.f30467b = c7635a0.m1871q().create(this);
        C7727c c7727c = new C7727c();
        c7727c.mo617g(c7635a0.m1880g(), TimeUnit.MILLISECONDS);
        C7487r c7487r = C7487r.f29901a;
        this.f30468c = c7727c;
    }

    /* renamed from: A */
    public final String m1440A() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo1438T() ? "canceled " : "");
        sb.append(this.f30483r ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m1416u());
        return sb.toString();
    }

    /* renamed from: d */
    private final <E extends IOException> E m1432d(E e) {
        Socket m1415v;
        boolean z = C7687b.f30320h;
        if (z && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7728f c7728f = this.f30472g;
        if (c7728f != null) {
            if (z && Thread.holdsLock(c7728f)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread2 = Thread.currentThread();
                C7603l.m1981d(currentThread2, "Thread.currentThread()");
                sb2.append(currentThread2.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c7728f);
                throw new AssertionError(sb2.toString());
            }
            synchronized (c7728f) {
                m1415v = m1415v();
            }
            if (this.f30472g == null) {
                if (m1415v != null) {
                    C7687b.m1607k(m1415v);
                }
                this.f30467b.connectionReleased(this, c7728f);
            } else {
                if (!(m1415v == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        E e2 = (E) m1411z(e);
        if (e != null) {
            AbstractC7902s abstractC7902s = this.f30467b;
            C7603l.m1982c(e2);
            abstractC7902s.callFailed(this, e2);
        } else {
            this.f30467b.callEnd(this);
        }
        return e2;
    }

    /* renamed from: e */
    private final void m1431e() {
        this.f30470e = C7837h.f30844c.m1008g().mo1022i("response.body().close()");
        this.f30467b.callStart(this);
    }

    /* renamed from: g */
    private final C7634a m1429g(C7917w c7917w) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C7670g c7670g;
        if (c7917w.m817j()) {
            SSLSocketFactory m1889I = this.f30481p.m1889I();
            hostnameVerifier = this.f30481p.m1867u();
            sSLSocketFactory = m1889I;
            c7670g = this.f30481p.m1878i();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            c7670g = null;
        }
        return new C7634a(c7917w.m818i(), c7917w.m813n(), this.f30481p.m1872p(), this.f30481p.m1890H(), sSLSocketFactory, hostnameVerifier, c7670g, this.f30481p.m1894D(), this.f30481p.m1895C(), this.f30481p.m1896B(), this.f30481p.m1875l(), this.f30481p.m1893E());
    }

    /* renamed from: z */
    private final <E extends IOException> E m1411z(E e) {
        if (!this.f30473h && this.f30468c.m714s()) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
            if (e != null) {
                interruptedIOException.initCause(e);
            }
            return interruptedIOException;
        }
        return e;
    }

    @Override // p451h.AbstractC7661e
    /* renamed from: S */
    public C7651c0 mo1439S() {
        return this.f30482q;
    }

    @Override // p451h.AbstractC7661e
    /* renamed from: T */
    public boolean mo1438T() {
        return this.f30478m;
    }

    @Override // p451h.AbstractC7661e
    /* renamed from: U */
    public C7663e0 mo1437U() {
        if (this.f30469d.compareAndSet(false, true)) {
            this.f30468c.m715r();
            m1431e();
            try {
                this.f30481p.m1873o().m874c(this);
                return m1420q();
            } finally {
                this.f30481p.m1873o().m869h(this);
            }
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    @Override // p451h.AbstractC7661e
    /* renamed from: V */
    public void mo1436V(AbstractC7665f abstractC7665f) {
        C7603l.m1980e(abstractC7665f, "responseCallback");
        if (this.f30469d.compareAndSet(false, true)) {
            m1431e();
            this.f30481p.m1873o().m875b(new RunnableC7725a(this, abstractC7665f));
            return;
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    /* renamed from: c */
    public final void m1433c(C7728f c7728f) {
        C7603l.m1980e(c7728f, "connection");
        if (!C7687b.f30320h || Thread.holdsLock(c7728f)) {
            if (!(this.f30472g == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f30472g = c7728f;
            c7728f.m1385n().add(new C7726b(this, this.f30470e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(c7728f);
        throw new AssertionError(sb.toString());
    }

    @Override // p451h.AbstractC7661e
    public void cancel() {
        if (this.f30478m) {
            return;
        }
        this.f30478m = true;
        C7720c c7720c = this.f30479n;
        if (c7720c != null) {
            c7720c.m1471b();
        }
        C7728f c7728f = this.f30480o;
        if (c7728f != null) {
            c7728f.m1395d();
        }
        this.f30467b.canceled(this);
    }

    /* renamed from: f */
    public C7724e clone() {
        return new C7724e(this.f30481p, this.f30482q, this.f30483r);
    }

    /* renamed from: h */
    public final void m1428h(C7651c0 c7651c0, boolean z) {
        C7603l.m1980e(c7651c0, "request");
        if (this.f30474i == null) {
            synchronized (this) {
                if (!(!this.f30476k)) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
                if (!(!this.f30475j)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                C7487r c7487r = C7487r.f29901a;
            }
            if (!z) {
                return;
            }
            this.f30471f = new C7723d(this.f30466a, m1429g(c7651c0.m1777k()), this, this.f30467b);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: i */
    public final void m1427i(boolean z) {
        C7720c c7720c;
        synchronized (this) {
            if (!this.f30477l) {
                throw new IllegalStateException("released".toString());
            }
            C7487r c7487r = C7487r.f29901a;
        }
        if (z && (c7720c = this.f30479n) != null) {
            c7720c.m1469d();
        }
        this.f30474i = null;
    }

    /* renamed from: j */
    public final C7635a0 m1426j() {
        return this.f30481p;
    }

    /* renamed from: k */
    public final C7728f m1425k() {
        return this.f30472g;
    }

    /* renamed from: l */
    public final AbstractC7902s m1424l() {
        return this.f30467b;
    }

    /* renamed from: m */
    public final boolean m1423m() {
        return this.f30483r;
    }

    /* renamed from: o */
    public final C7720c m1422o() {
        return this.f30474i;
    }

    /* renamed from: p */
    public final C7651c0 m1421p() {
        return this.f30482q;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7663e0 m1420q() {
        ArrayList arrayList = new ArrayList();
        C7517q.m2087t(arrayList, this.f30481p.m1866v());
        arrayList.add(new C7754j(this.f30481p));
        arrayList.add(new C7743a(this.f30481p.m1874m()));
        arrayList.add(new C7692a(this.f30481p.m1881f()));
        arrayList.add(C7718a.f30434a);
        if (!this.f30483r) {
            C7517q.m2087t(arrayList, this.f30481p.m1864x());
        }
        arrayList.add(new C7744b(this.f30483r));
        boolean z = false;
        try {
            C7663e0 mo761a = new C7751g(this, arrayList, 0, null, this.f30482q, this.f30481p.m1877j(), this.f30481p.m1892F(), this.f30481p.m1887K()).mo761a(this.f30482q);
            if (!mo1438T()) {
                m1417t(null);
                return mo761a;
            }
            C7687b.m1608j(mo761a);
            throw new IOException("Canceled");
        } catch (IOException e) {
            try {
                IOException m1417t = m1417t(e);
                if (m1417t != null) {
                    throw m1417t;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    m1417t(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
            }
            throw th;
        }
    }

    /* renamed from: r */
    public final C7720c m1419r(C7751g c7751g) {
        C7603l.m1980e(c7751g, "chain");
        synchronized (this) {
            if (!this.f30477l) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.f30476k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.f30475j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            C7487r c7487r = C7487r.f29901a;
        }
        C7723d c7723d = this.f30471f;
        C7603l.m1982c(c7723d);
        C7720c c7720c = new C7720c(this, this.f30467b, c7723d, c7723d.m1448a(this.f30481p, c7751g));
        this.f30474i = c7720c;
        this.f30479n = c7720c;
        synchronized (this) {
            this.f30475j = true;
            this.f30476k = true;
        }
        if (!this.f30478m) {
            return c7720c;
        }
        throw new IOException("Canceled");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <E extends IOException> E m1418s(C7720c c7720c, boolean z, boolean z2, E e) {
        boolean z3;
        boolean z4;
        C7603l.m1980e(c7720c, "exchange");
        boolean z5 = true;
        if (!C7603l.m1984a(c7720c, this.f30479n)) {
            return e;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (!this.f30475j) {
                    }
                    if (z) {
                        this.f30475j = false;
                    }
                    if (z2) {
                        this.f30476k = false;
                    }
                    z4 = this.f30475j;
                    boolean z6 = z4 && !this.f30476k;
                    if (!z4 || this.f30476k || this.f30477l) {
                        z5 = false;
                    }
                    z3 = z6;
                    C7487r c7487r = C7487r.f29901a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2 || !this.f30476k) {
                z5 = false;
                C7487r c7487r2 = C7487r.f29901a;
            }
            if (z) {
            }
            if (z2) {
            }
            z4 = this.f30475j;
            if (z4) {
            }
            if (!z4) {
            }
            z5 = false;
            z3 = z6;
            C7487r c7487r22 = C7487r.f29901a;
        }
        if (z3) {
            this.f30479n = null;
            C7728f c7728f = this.f30472g;
            if (c7728f != null) {
                c7728f.m1380s();
            }
        }
        return z5 ? (E) m1432d(e) : e;
    }

    /* renamed from: t */
    public final IOException m1417t(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.f30477l) {
                this.f30477l = false;
                if (!this.f30475j && !this.f30476k) {
                    z = true;
                }
            }
            C7487r c7487r = C7487r.f29901a;
        }
        return z ? m1432d(iOException) : iOException;
    }

    /* renamed from: u */
    public final String m1416u() {
        return this.f30482q.m1777k().m811p();
    }

    /* renamed from: v */
    public final Socket m1415v() {
        C7728f c7728f = this.f30472g;
        C7603l.m1982c(c7728f);
        if (C7687b.f30320h && !Thread.holdsLock(c7728f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7728f);
            throw new AssertionError(sb.toString());
        }
        List<Reference<C7724e>> m1385n = c7728f.m1385n();
        Iterator<Reference<C7724e>> it = m1385n.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (C7603l.m1984a(it.next().get(), this)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            z = true;
        }
        if (!z) {
            throw new IllegalStateException("Check failed.".toString());
        }
        m1385n.remove(i);
        this.f30472g = null;
        if (m1385n.isEmpty()) {
            c7728f.m1402C(System.nanoTime());
            if (this.f30466a.m1368c(c7728f)) {
                return c7728f.m1400E();
            }
        }
        return null;
    }

    /* renamed from: w */
    public final boolean m1414w() {
        C7723d c7723d = this.f30471f;
        C7603l.m1982c(c7723d);
        return c7723d.m1444e();
    }

    /* renamed from: x */
    public final void m1413x(C7728f c7728f) {
        this.f30480o = c7728f;
    }

    /* renamed from: y */
    public final void m1412y() {
        if (!this.f30473h) {
            this.f30473h = true;
            this.f30468c.m714s();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
