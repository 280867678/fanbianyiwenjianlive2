package p446h.p447i0.p451f;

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
import p421f.C7088b;
import p421f.C7145r;
import p421f.p425s.C7175q;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7318e;
import p446h.AbstractC7322f;
import p446h.AbstractC7538s;
import p446h.C7291a;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7327g;
import p446h.C7534q;
import p446h.C7553w;
import p446h.p447i0.C7340b;
import p446h.p447i0.p449d.C7345a;
import p446h.p447i0.p452g.C7395a;
import p446h.p447i0.p452g.C7396b;
import p446h.p447i0.p452g.C7403g;
import p446h.p447i0.p452g.C7406j;
import p446h.p447i0.p456k.C7489h;
import p460i.C7575d;

/* renamed from: h.i0.f.e */
/* loaded from: classes2.dex */
public final class C7377e implements AbstractC7318e {

    /* renamed from: a */
    private final C7386h f29706a;

    /* renamed from: b */
    private final AbstractC7538s f29707b;

    /* renamed from: c */
    private final C7380c f29708c;

    /* renamed from: e */
    private Object f29710e;

    /* renamed from: f */
    private C7376d f29711f;

    /* renamed from: g */
    private C7381f f29712g;

    /* renamed from: h */
    private boolean f29713h;

    /* renamed from: i */
    private C7373c f29714i;

    /* renamed from: j */
    private boolean f29715j;

    /* renamed from: k */
    private boolean f29716k;

    /* renamed from: m */
    private volatile boolean f29718m;

    /* renamed from: n */
    private volatile C7373c f29719n;

    /* renamed from: o */
    private volatile C7381f f29720o;

    /* renamed from: p */
    private final C7292a0 f29721p;

    /* renamed from: q */
    private final C7308c0 f29722q;

    /* renamed from: r */
    private final boolean f29723r;

    /* renamed from: d */
    private final AtomicBoolean f29709d = new AtomicBoolean();

    /* renamed from: l */
    private boolean f29717l = true;

    /* renamed from: h.i0.f.e$a */
    /* loaded from: classes2.dex */
    public final class RunnableC7378a implements Runnable {

        /* renamed from: a */
        private volatile AtomicInteger f29724a = new AtomicInteger(0);

        /* renamed from: b */
        private final AbstractC7322f f29725b;

        /* renamed from: c */
        final /* synthetic */ C7377e f29726c;

        public RunnableC7378a(C7377e c7377e, AbstractC7322f abstractC7322f) {
            C7261l.m1863e(abstractC7322f, "responseCallback");
            this.f29726c = c7377e;
            this.f29725b = abstractC7322f;
        }

        /* renamed from: a */
        public final void m1310a(ExecutorService executorService) {
            C7261l.m1863e(executorService, "executorService");
            C7534q m1757o = this.f29726c.m1326j().m1757o();
            if (C7340b.f29560h && Thread.holdsLock(m1757o)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7261l.m1864d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(m1757o);
                throw new AssertionError(sb.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.f29726c.m1317t(interruptedIOException);
                    this.f29725b.mo322d(this.f29726c, interruptedIOException);
                    this.f29726c.m1326j().m1757o().m822g(this);
                }
            } catch (Throwable th) {
                this.f29726c.m1326j().m1757o().m822g(this);
                throw th;
            }
        }

        /* renamed from: b */
        public final C7377e m1309b() {
            return this.f29726c;
        }

        /* renamed from: c */
        public final AtomicInteger m1308c() {
            return this.f29724a;
        }

        /* renamed from: d */
        public final String m1307d() {
            return this.f29726c.m1321p().m1663k().m770i();
        }

        /* renamed from: e */
        public final void m1306e(RunnableC7378a runnableC7378a) {
            C7261l.m1863e(runnableC7378a, "other");
            this.f29724a = runnableC7378a.f29724a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z;
            IOException e;
            C7534q m1757o;
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName("OkHttp " + this.f29726c.m1316u());
            try {
                this.f29726c.f29708c.m669r();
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
                    this.f29725b.mo323c(this.f29726c, this.f29726c.m1320q());
                    m1757o = this.f29726c.m1326j().m1757o();
                } catch (IOException e3) {
                    e = e3;
                    if (z) {
                        C7489h.f30081c.m908g().m920k("Callback failure for " + this.f29726c.m1340A(), 4, e);
                    } else {
                        this.f29725b.mo322d(this.f29726c, e);
                    }
                    m1757o = this.f29726c.m1326j().m1757o();
                    m1757o.m822g(this);
                } catch (Throwable th3) {
                    th = th3;
                    this.f29726c.cancel();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        C7088b.m2224a(iOException, th);
                        this.f29725b.mo322d(this.f29726c, iOException);
                    }
                    throw th;
                }
                m1757o.m822g(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* renamed from: h.i0.f.e$b */
    /* loaded from: classes2.dex */
    public static final class C7379b extends WeakReference<C7377e> {

        /* renamed from: a */
        private final Object f29727a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7379b(C7377e c7377e, Object obj) {
            super(c7377e);
            C7261l.m1863e(c7377e, "referent");
            this.f29727a = obj;
        }

        /* renamed from: a */
        public final Object m1305a() {
            return this.f29727a;
        }
    }

    /* renamed from: h.i0.f.e$c */
    /* loaded from: classes2.dex */
    public static final class C7380c extends C7575d {
        C7380c() {
            C7377e.this = r1;
        }

        @Override // p460i.C7575d
        /* renamed from: x */
        protected void mo663x() {
            C7377e.this.cancel();
        }
    }

    public C7377e(C7292a0 c7292a0, C7308c0 c7308c0, boolean z) {
        C7261l.m1863e(c7292a0, "client");
        C7261l.m1863e(c7308c0, "originalRequest");
        this.f29721p = c7292a0;
        this.f29722q = c7308c0;
        this.f29723r = z;
        this.f29706a = c7292a0.m1760k().m863a();
        this.f29707b = c7292a0.m1755q().create(this);
        C7380c c7380c = new C7380c();
        c7380c.mo581g(c7292a0.m1764g(), TimeUnit.MILLISECONDS);
        C7145r c7145r = C7145r.f29143a;
        this.f29708c = c7380c;
    }

    /* renamed from: A */
    public final String m1340A() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo1338T() ? "canceled " : "");
        sb.append(this.f29723r ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m1316u());
        return sb.toString();
    }

    /* renamed from: d */
    private final <E extends IOException> E m1332d(E e) {
        Socket m1315v;
        boolean z = C7340b.f29560h;
        if (z && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7381f c7381f = this.f29712g;
        if (c7381f != null) {
            if (z && Thread.holdsLock(c7381f)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread2 = Thread.currentThread();
                C7261l.m1864d(currentThread2, "Thread.currentThread()");
                sb2.append(currentThread2.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c7381f);
                throw new AssertionError(sb2.toString());
            }
            synchronized (c7381f) {
                m1315v = m1315v();
            }
            if (this.f29712g == null) {
                if (m1315v != null) {
                    C7340b.m1505k(m1315v);
                }
                this.f29707b.connectionReleased(this, c7381f);
            } else {
                if (!(m1315v == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        E e2 = (E) m1311z(e);
        if (e != null) {
            AbstractC7538s abstractC7538s = this.f29707b;
            C7261l.m1865c(e2);
            abstractC7538s.callFailed(this, e2);
        } else {
            this.f29707b.callEnd(this);
        }
        return e2;
    }

    /* renamed from: e */
    private final void m1331e() {
        this.f29710e = C7489h.f30081c.m908g().mo922i("response.body().close()");
        this.f29707b.callStart(this);
    }

    /* renamed from: g */
    private final C7291a m1329g(C7553w c7553w) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C7327g c7327g;
        if (c7553w.m769j()) {
            SSLSocketFactory m1773H = this.f29721p.m1773H();
            hostnameVerifier = this.f29721p.m1751u();
            sSLSocketFactory = m1773H;
            c7327g = this.f29721p.m1762i();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            c7327g = null;
        }
        return new C7291a(c7553w.m770i(), c7553w.m765n(), this.f29721p.m1756p(), this.f29721p.m1774G(), sSLSocketFactory, hostnameVerifier, c7327g, this.f29721p.m1778C(), this.f29721p.m1779B(), this.f29721p.m1780A(), this.f29721p.m1759m(), this.f29721p.m1777D());
    }

    /* renamed from: z */
    private final <E extends IOException> E m1311z(E e) {
        if (!this.f29713h && this.f29708c.m668s()) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
            if (e != null) {
                interruptedIOException.initCause(e);
            }
            return interruptedIOException;
        }
        return e;
    }

    @Override // p446h.AbstractC7318e
    /* renamed from: S */
    public C7308c0 mo1339S() {
        return this.f29722q;
    }

    @Override // p446h.AbstractC7318e
    /* renamed from: T */
    public boolean mo1338T() {
        return this.f29718m;
    }

    @Override // p446h.AbstractC7318e
    /* renamed from: U */
    public C7320e0 mo1337U() {
        if (this.f29709d.compareAndSet(false, true)) {
            this.f29708c.m669r();
            m1331e();
            try {
                this.f29721p.m1757o().m826c(this);
                return m1320q();
            } finally {
                this.f29721p.m1757o().m821h(this);
            }
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    @Override // p446h.AbstractC7318e
    /* renamed from: V */
    public void mo1336V(AbstractC7322f abstractC7322f) {
        C7261l.m1863e(abstractC7322f, "responseCallback");
        if (this.f29709d.compareAndSet(false, true)) {
            m1331e();
            this.f29721p.m1757o().m827b(new RunnableC7378a(this, abstractC7322f));
            return;
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    /* renamed from: c */
    public final void m1333c(C7381f c7381f) {
        C7261l.m1863e(c7381f, "connection");
        if (!C7340b.f29560h || Thread.holdsLock(c7381f)) {
            if (!(this.f29712g == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f29712g = c7381f;
            c7381f.m1286n().add(new C7379b(this, this.f29710e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(c7381f);
        throw new AssertionError(sb.toString());
    }

    @Override // p446h.AbstractC7318e
    public void cancel() {
        if (this.f29718m) {
            return;
        }
        this.f29718m = true;
        C7373c c7373c = this.f29719n;
        if (c7373c != null) {
            c7373c.m1369b();
        }
        C7381f c7381f = this.f29720o;
        if (c7381f != null) {
            c7381f.m1296d();
        }
        this.f29707b.canceled(this);
    }

    /* renamed from: f */
    public C7377e clone() {
        return new C7377e(this.f29721p, this.f29722q, this.f29723r);
    }

    /* renamed from: h */
    public final void m1328h(C7308c0 c7308c0, boolean z) {
        C7261l.m1863e(c7308c0, "request");
        if (this.f29714i == null) {
            synchronized (this) {
                if (!(!this.f29716k)) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
                if (!(!this.f29715j)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                C7145r c7145r = C7145r.f29143a;
            }
            if (!z) {
                return;
            }
            this.f29711f = new C7376d(this.f29706a, m1329g(c7308c0.m1663k()), this, this.f29707b);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: i */
    public final void m1327i(boolean z) {
        C7373c c7373c;
        synchronized (this) {
            if (!this.f29717l) {
                throw new IllegalStateException("released".toString());
            }
            C7145r c7145r = C7145r.f29143a;
        }
        if (z && (c7373c = this.f29719n) != null) {
            c7373c.m1367d();
        }
        this.f29714i = null;
    }

    /* renamed from: j */
    public final C7292a0 m1326j() {
        return this.f29721p;
    }

    /* renamed from: k */
    public final C7381f m1325k() {
        return this.f29712g;
    }

    /* renamed from: m */
    public final AbstractC7538s m1324m() {
        return this.f29707b;
    }

    /* renamed from: n */
    public final boolean m1323n() {
        return this.f29723r;
    }

    /* renamed from: o */
    public final C7373c m1322o() {
        return this.f29714i;
    }

    /* renamed from: p */
    public final C7308c0 m1321p() {
        return this.f29722q;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7320e0 m1320q() {
        ArrayList arrayList = new ArrayList();
        C7175q.m1969r(arrayList, this.f29721p.m1750v());
        arrayList.add(new C7406j(this.f29721p));
        arrayList.add(new C7395a(this.f29721p.m1758n()));
        arrayList.add(new C7345a(this.f29721p.m1765f()));
        arrayList.add(C7371a.f29674a);
        if (!this.f29723r) {
            C7175q.m1969r(arrayList, this.f29721p.m1748x());
        }
        arrayList.add(new C7396b(this.f29723r));
        boolean z = false;
        try {
            C7320e0 mo713a = new C7403g(this, arrayList, 0, null, this.f29722q, this.f29721p.m1761j(), this.f29721p.m1776E(), this.f29721p.m1771J()).mo713a(this.f29722q);
            if (!mo1338T()) {
                m1317t(null);
                return mo713a;
            }
            C7340b.m1506j(mo713a);
            throw new IOException("Canceled");
        } catch (IOException e) {
            try {
                IOException m1317t = m1317t(e);
                if (m1317t != null) {
                    throw m1317t;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    m1317t(null);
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
    public final C7373c m1319r(C7403g c7403g) {
        C7261l.m1863e(c7403g, "chain");
        synchronized (this) {
            if (!this.f29717l) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.f29716k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.f29715j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            C7145r c7145r = C7145r.f29143a;
        }
        C7376d c7376d = this.f29711f;
        C7261l.m1865c(c7376d);
        C7373c c7373c = new C7373c(this, this.f29707b, c7376d, c7376d.m1348a(this.f29721p, c7403g));
        this.f29714i = c7373c;
        this.f29719n = c7373c;
        synchronized (this) {
            this.f29715j = true;
            this.f29716k = true;
        }
        if (!this.f29718m) {
            return c7373c;
        }
        throw new IOException("Canceled");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <E extends IOException> E m1318s(C7373c c7373c, boolean z, boolean z2, E e) {
        boolean z3;
        boolean z4;
        C7261l.m1863e(c7373c, "exchange");
        boolean z5 = true;
        if (!C7261l.m1867a(c7373c, this.f29719n)) {
            return e;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (!this.f29715j) {
                    }
                    if (z) {
                        this.f29715j = false;
                    }
                    if (z2) {
                        this.f29716k = false;
                    }
                    z4 = this.f29715j;
                    boolean z6 = z4 && !this.f29716k;
                    if (!z4 || this.f29716k || this.f29717l) {
                        z5 = false;
                    }
                    z3 = z6;
                    C7145r c7145r = C7145r.f29143a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2 || !this.f29716k) {
                z5 = false;
                C7145r c7145r2 = C7145r.f29143a;
            }
            if (z) {
            }
            if (z2) {
            }
            z4 = this.f29715j;
            if (z4) {
            }
            if (!z4) {
            }
            z5 = false;
            z3 = z6;
            C7145r c7145r22 = C7145r.f29143a;
        }
        if (z3) {
            this.f29719n = null;
            C7381f c7381f = this.f29712g;
            if (c7381f != null) {
                c7381f.m1281s();
            }
        }
        return z5 ? (E) m1332d(e) : e;
    }

    /* renamed from: t */
    public final IOException m1317t(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.f29717l) {
                this.f29717l = false;
                if (!this.f29715j && !this.f29716k) {
                    z = true;
                }
            }
            C7145r c7145r = C7145r.f29143a;
        }
        return z ? m1332d(iOException) : iOException;
    }

    /* renamed from: u */
    public final String m1316u() {
        return this.f29722q.m1663k().m763p();
    }

    /* renamed from: v */
    public final Socket m1315v() {
        C7381f c7381f = this.f29712g;
        C7261l.m1865c(c7381f);
        if (C7340b.f29560h && !Thread.holdsLock(c7381f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7381f);
            throw new AssertionError(sb.toString());
        }
        List<Reference<C7377e>> m1286n = c7381f.m1286n();
        Iterator<Reference<C7377e>> it = m1286n.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (C7261l.m1867a(it.next().get(), this)) {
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
        m1286n.remove(i);
        this.f29712g = null;
        if (m1286n.isEmpty()) {
            c7381f.m1303B(System.nanoTime());
            if (this.f29706a.m1269c(c7381f)) {
                return c7381f.m1301D();
            }
        }
        return null;
    }

    /* renamed from: w */
    public final boolean m1314w() {
        C7376d c7376d = this.f29711f;
        C7261l.m1865c(c7376d);
        return c7376d.m1344e();
    }

    /* renamed from: x */
    public final void m1313x(C7381f c7381f) {
        this.f29720o = c7381f;
    }

    /* renamed from: y */
    public final void m1312y() {
        if (!this.f29713h) {
            this.f29713h = true;
            this.f29708c.m668s();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
