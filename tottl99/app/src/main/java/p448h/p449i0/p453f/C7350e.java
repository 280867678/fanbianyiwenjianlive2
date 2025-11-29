package p448h.p449i0.p453f;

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
import p423f.C7061b;
import p423f.C7118r;
import p423f.p427s.C7148q;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7291e;
import p448h.AbstractC7295f;
import p448h.AbstractC7511s;
import p448h.C7264a;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7300g;
import p448h.C7507q;
import p448h.C7526w;
import p448h.p449i0.C7313b;
import p448h.p449i0.p451d.C7318a;
import p448h.p449i0.p454g.C7368a;
import p448h.p449i0.p454g.C7369b;
import p448h.p449i0.p454g.C7376g;
import p448h.p449i0.p454g.C7379j;
import p448h.p449i0.p458k.C7462h;
import p462i.C7548d;

/* renamed from: h.i0.f.e */
/* loaded from: classes2.dex */
public final class C7350e implements AbstractC7291e {

    /* renamed from: a */
    private final C7359h f26857a;

    /* renamed from: b */
    private final AbstractC7511s f26858b;

    /* renamed from: c */
    private final C7353c f26859c;

    /* renamed from: e */
    private Object f26861e;

    /* renamed from: f */
    private C7349d f26862f;

    /* renamed from: g */
    private C7354f f26863g;

    /* renamed from: h */
    private boolean f26864h;

    /* renamed from: i */
    private C7346c f26865i;

    /* renamed from: j */
    private boolean f26866j;

    /* renamed from: k */
    private boolean f26867k;

    /* renamed from: m */
    private volatile boolean f26869m;

    /* renamed from: n */
    private volatile C7346c f26870n;

    /* renamed from: o */
    private volatile C7354f f26871o;

    /* renamed from: p */
    private final C7265a0 f26872p;

    /* renamed from: q */
    private final C7281c0 f26873q;

    /* renamed from: r */
    private final boolean f26874r;

    /* renamed from: d */
    private final AtomicBoolean f26860d = new AtomicBoolean();

    /* renamed from: l */
    private boolean f26868l = true;

    /* renamed from: h.i0.f.e$a */
    /* loaded from: classes2.dex */
    public final class RunnableC7351a implements Runnable {

        /* renamed from: a */
        private volatile AtomicInteger f26875a = new AtomicInteger(0);

        /* renamed from: b */
        private final AbstractC7295f f26876b;

        /* renamed from: c */
        final /* synthetic */ C7350e f26877c;

        public RunnableC7351a(C7350e c7350e, AbstractC7295f abstractC7295f) {
            C7234l.m30617e(abstractC7295f, "responseCallback");
            this.f26877c = c7350e;
            this.f26876b = abstractC7295f;
        }

        /* renamed from: a */
        public final void mo25464a(ExecutorService executorService) {
            C7234l.m30617e(executorService, "executorService");
            C7507q mo25098o = this.f26877c.mo25449j().mo25098o();
            if (C7313b.f26711h && Thread.holdsLock(mo25098o)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7234l.m30616d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(mo25098o);
                throw new AssertionError(sb.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.f26877c.mo25458t(interruptedIOException);
                    this.f26876b.mo20818d(this.f26877c, interruptedIOException);
                    this.f26877c.mo25449j().mo25098o().mo25834g(this);
                }
            } catch (Throwable th) {
                this.f26877c.mo25449j().mo25098o().mo25834g(this);
                throw th;
            }
        }

        /* renamed from: b */
        public final C7350e mo25465b() {
            return this.f26877c;
        }

        /* renamed from: c */
        public final AtomicInteger mo25466c() {
            return this.f26875a;
        }

        /* renamed from: d */
        public final String mo25467d() {
            return this.f26877c.mo25454p().mo25193k().mo25893i();
        }

        /* renamed from: e */
        public final void mo25468e(RunnableC7351a runnableC7351a) {
            C7234l.m30617e(runnableC7351a, "other");
            this.f26875a = runnableC7351a.f26875a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z;
            IOException e;
            C7507q mo25098o;
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName("OkHttp " + this.f26877c.mo25459u());
            try {
                this.f26877c.f26859c.mo25959r();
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
                    this.f26876b.mo20817c(this.f26877c, this.f26877c.mo25455q());
                    mo25098o = this.f26877c.mo25449j().mo25098o();
                } catch (IOException e3) {
                    e = e3;
                    if (z) {
                        C7462h.f27232c.mo25766g().mo25762k("Callback failure for " + this.f26877c.m31187A(), 4, e);
                    } else {
                        this.f26876b.mo20818d(this.f26877c, e);
                    }
                    mo25098o = this.f26877c.mo25449j().mo25098o();
                    mo25098o.mo25834g(this);
                } catch (Throwable th3) {
                    th = th3;
                    this.f26877c.cancel();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        C7061b.m30233a(iOException, th);
                        this.f26876b.mo20818d(this.f26877c, iOException);
                    }
                    throw th;
                }
                mo25098o.mo25834g(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* renamed from: h.i0.f.e$b */
    /* loaded from: classes2.dex */
    public static final class C7352b extends WeakReference<C7350e> {

        /* renamed from: a */
        private final Object f26878a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7352b(C7350e c7350e, Object obj) {
            super(c7350e);
            C7234l.m30617e(c7350e, "referent");
            this.f26878a = obj;
        }

        /* renamed from: a */
        public final Object mo25470a() {
            return this.f26878a;
        }
    }

    /* renamed from: h.i0.f.e$c */
    /* loaded from: classes2.dex */
    public static final class C7353c extends C7548d {
        C7353c() {
            C7350e.this = r1;
        }

        @Override // p462i.C7548d
        /* renamed from: x */
        protected void mo25471x() {
            C7350e.this.cancel();
        }
    }

    public C7350e(C7265a0 c7265a0, C7281c0 c7281c0, boolean z) {
        C7234l.m30617e(c7265a0, "client");
        C7234l.m30617e(c7281c0, "originalRequest");
        this.f26872p = c7265a0;
        this.f26873q = c7281c0;
        this.f26874r = z;
        this.f26857a = c7265a0.mo25095k().mo25803a();
        this.f26858b = c7265a0.mo25100q().create(this);
        C7353c c7353c = new C7353c();
        c7353c.mo25956g(c7265a0.mo25091g(), TimeUnit.MILLISECONDS);
        C7118r c7118r = C7118r.f26294a;
        this.f26859c = c7353c;
    }

    /* renamed from: A */
    public final String m31187A() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo25233T() ? "canceled " : "");
        sb.append(this.f26874r ? "web socket" : "call");
        sb.append(" to ");
        sb.append(mo25459u());
        return sb.toString();
    }

    /* renamed from: d */
    private final <E extends IOException> E m31190d(E e) {
        Socket mo25460v;
        boolean z = C7313b.f26711h;
        if (z && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7354f c7354f = this.f26863g;
        if (c7354f != null) {
            if (z && Thread.holdsLock(c7354f)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread2 = Thread.currentThread();
                C7234l.m30616d(currentThread2, "Thread.currentThread()");
                sb2.append(currentThread2.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(c7354f);
                throw new AssertionError(sb2.toString());
            }
            synchronized (c7354f) {
                mo25460v = mo25460v();
            }
            if (this.f26863g == null) {
                if (mo25460v != null) {
                    C7313b.m31009k(mo25460v);
                }
                this.f26858b.connectionReleased(this, c7354f);
            } else {
                if (!(mo25460v == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        E e2 = (E) m31193z(e);
        if (e != null) {
            AbstractC7511s abstractC7511s = this.f26858b;
            C7234l.m30615c(e2);
            abstractC7511s.callFailed(this, e2);
        } else {
            this.f26858b.callEnd(this);
        }
        return e2;
    }

    /* renamed from: e */
    private final void m31191e() {
        this.f26861e = C7462h.f27232c.mo25766g().mo25736i("response.body().close()");
        this.f26858b.callStart(this);
    }

    /* renamed from: g */
    private final C7264a m31192g(C7526w c7526w) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C7300g c7300g;
        if (c7526w.mo25894j()) {
            SSLSocketFactory mo25084H = this.f26872p.mo25084H();
            hostnameVerifier = this.f26872p.mo25104u();
            sSLSocketFactory = mo25084H;
            c7300g = this.f26872p.mo25093i();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            c7300g = null;
        }
        return new C7264a(c7526w.mo25893i(), c7526w.mo25898n(), this.f26872p.mo25099p(), this.f26872p.mo25083G(), sSLSocketFactory, hostnameVerifier, c7300g, this.f26872p.mo25079C(), this.f26872p.mo25078B(), this.f26872p.mo25077A(), this.f26872p.mo25096m(), this.f26872p.mo25080D());
    }

    /* renamed from: z */
    private final <E extends IOException> E m31193z(E e) {
        if (!this.f26864h && this.f26859c.mo25960s()) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
            if (e != null) {
                interruptedIOException.initCause(e);
            }
            return interruptedIOException;
        }
        return e;
    }

    @Override // p448h.AbstractC7291e
    /* renamed from: S */
    public C7281c0 mo25232S() {
        return this.f26873q;
    }

    @Override // p448h.AbstractC7291e
    /* renamed from: T */
    public boolean mo25233T() {
        return this.f26869m;
    }

    @Override // p448h.AbstractC7291e
    /* renamed from: U */
    public C7293e0 mo25234U() {
        if (this.f26860d.compareAndSet(false, true)) {
            this.f26859c.mo25959r();
            m31191e();
            try {
                this.f26872p.mo25098o().mo25832c(this);
                return mo25455q();
            } finally {
                this.f26872p.mo25098o().mo25835h(this);
            }
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    @Override // p448h.AbstractC7291e
    /* renamed from: V */
    public void mo25235V(AbstractC7295f abstractC7295f) {
        C7234l.m30617e(abstractC7295f, "responseCallback");
        if (this.f26860d.compareAndSet(false, true)) {
            m31191e();
            this.f26872p.mo25098o().mo25831b(new RunnableC7351a(this, abstractC7295f));
            return;
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    /* renamed from: c */
    public final void mo25444c(C7354f c7354f) {
        C7234l.m30617e(c7354f, "connection");
        if (!C7313b.f26711h || Thread.holdsLock(c7354f)) {
            if (!(this.f26863g == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f26863g = c7354f;
            c7354f.mo25481n().add(new C7352b(this, this.f26861e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(c7354f);
        throw new AssertionError(sb.toString());
    }

    @Override // p448h.AbstractC7291e
    public void cancel() {
        if (this.f26869m) {
            return;
        }
        this.f26869m = true;
        C7346c c7346c = this.f26870n;
        if (c7346c != null) {
            c7346c.mo25420b();
        }
        C7354f c7354f = this.f26871o;
        if (c7354f != null) {
            c7354f.mo25478d();
        }
        this.f26858b.canceled(this);
    }

    /* renamed from: f */
    public C7350e clone() {
        return new C7350e(this.f26872p, this.f26873q, this.f26874r);
    }

    /* renamed from: h */
    public final void mo25447h(C7281c0 c7281c0, boolean z) {
        C7234l.m30617e(c7281c0, "request");
        if (this.f26865i == null) {
            synchronized (this) {
                if (!(!this.f26867k)) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
                if (!(!this.f26866j)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                C7118r c7118r = C7118r.f26294a;
            }
            if (!z) {
                return;
            }
            this.f26862f = new C7349d(this.f26857a, m31192g(c7281c0.mo25193k()), this, this.f26858b);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: i */
    public final void mo25448i(boolean z) {
        C7346c c7346c;
        synchronized (this) {
            if (!this.f26868l) {
                throw new IllegalStateException("released".toString());
            }
            C7118r c7118r = C7118r.f26294a;
        }
        if (z && (c7346c = this.f26870n) != null) {
            c7346c.mo25422d();
        }
        this.f26865i = null;
    }

    /* renamed from: j */
    public final C7265a0 mo25449j() {
        return this.f26872p;
    }

    /* renamed from: k */
    public final C7354f mo25450k() {
        return this.f26863g;
    }

    /* renamed from: m */
    public final AbstractC7511s mo25451m() {
        return this.f26858b;
    }

    /* renamed from: n */
    public final boolean mo25452n() {
        return this.f26874r;
    }

    /* renamed from: o */
    public final C7346c mo25453o() {
        return this.f26865i;
    }

    /* renamed from: p */
    public final C7281c0 mo25454p() {
        return this.f26873q;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7293e0 mo25455q() {
        ArrayList arrayList = new ArrayList();
        C7148q.m30497r(arrayList, this.f26872p.mo25105v());
        arrayList.add(new C7379j(this.f26872p));
        arrayList.add(new C7368a(this.f26872p.mo25097n()));
        arrayList.add(new C7318a(this.f26872p.mo25090f()));
        arrayList.add(C7344a.f26825a);
        if (!this.f26874r) {
            C7148q.m30497r(arrayList, this.f26872p.mo25107x());
        }
        arrayList.add(new C7369b(this.f26874r));
        boolean z = false;
        try {
            C7293e0 mo25529a = new C7376g(this, arrayList, 0, null, this.f26873q, this.f26872p.mo25094j(), this.f26872p.mo25081E(), this.f26872p.mo25085J()).mo25529a(this.f26873q);
            if (!mo25233T()) {
                mo25458t(null);
                return mo25529a;
            }
            C7313b.m31008j(mo25529a);
            throw new IOException("Canceled");
        } catch (IOException e) {
            try {
                IOException mo25458t = mo25458t(e);
                if (mo25458t != null) {
                    throw mo25458t;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    mo25458t(null);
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
    public final C7346c mo25456r(C7376g c7376g) {
        C7234l.m30617e(c7376g, "chain");
        synchronized (this) {
            if (!this.f26868l) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.f26867k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.f26866j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            C7118r c7118r = C7118r.f26294a;
        }
        C7349d c7349d = this.f26862f;
        C7234l.m30615c(c7349d);
        C7346c c7346c = new C7346c(this, this.f26858b, c7349d, c7349d.mo25439a(this.f26872p, c7376g));
        this.f26865i = c7346c;
        this.f26870n = c7346c;
        synchronized (this) {
            this.f26866j = true;
            this.f26867k = true;
        }
        if (!this.f26869m) {
            return c7346c;
        }
        throw new IOException("Canceled");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <E extends IOException> E mo25457s(C7346c c7346c, boolean z, boolean z2, E e) {
        boolean z3;
        boolean z4;
        C7234l.m30617e(c7346c, "exchange");
        boolean z5 = true;
        if (!C7234l.m30613a(c7346c, this.f26870n)) {
            return e;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (!this.f26866j) {
                    }
                    if (z) {
                        this.f26866j = false;
                    }
                    if (z2) {
                        this.f26867k = false;
                    }
                    z4 = this.f26866j;
                    boolean z6 = z4 && !this.f26867k;
                    if (!z4 || this.f26867k || this.f26868l) {
                        z5 = false;
                    }
                    z3 = z6;
                    C7118r c7118r = C7118r.f26294a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2 || !this.f26867k) {
                z5 = false;
                C7118r c7118r2 = C7118r.f26294a;
            }
            if (z) {
            }
            if (z2) {
            }
            z4 = this.f26866j;
            if (z4) {
            }
            if (!z4) {
            }
            z5 = false;
            z3 = z6;
            C7118r c7118r22 = C7118r.f26294a;
        }
        if (z3) {
            this.f26870n = null;
            C7354f c7354f = this.f26863g;
            if (c7354f != null) {
                c7354f.mo25486s();
            }
        }
        return z5 ? (E) m31190d(e) : e;
    }

    /* renamed from: t */
    public final IOException mo25458t(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.f26868l) {
                this.f26868l = false;
                if (!this.f26866j && !this.f26867k) {
                    z = true;
                }
            }
            C7118r c7118r = C7118r.f26294a;
        }
        return z ? m31190d(iOException) : iOException;
    }

    /* renamed from: u */
    public final String mo25459u() {
        return this.f26873q.mo25193k().mo25900p();
    }

    /* renamed from: v */
    public final Socket mo25460v() {
        C7354f c7354f = this.f26863g;
        C7234l.m30615c(c7354f);
        if (C7313b.f26711h && !Thread.holdsLock(c7354f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7354f);
            throw new AssertionError(sb.toString());
        }
        List<Reference<C7350e>> mo25481n = c7354f.mo25481n();
        Iterator<Reference<C7350e>> it = mo25481n.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (C7234l.m30613a(it.next().get(), this)) {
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
        mo25481n.remove(i);
        this.f26863g = null;
        if (mo25481n.isEmpty()) {
            c7354f.mo25472B(System.nanoTime());
            if (this.f26857a.mo25499c(c7354f)) {
                return c7354f.mo25474D();
            }
        }
        return null;
    }

    /* renamed from: w */
    public final boolean mo25461w() {
        C7349d c7349d = this.f26862f;
        C7234l.m30615c(c7349d);
        return c7349d.mo25441e();
    }

    /* renamed from: x */
    public final void mo25462x(C7354f c7354f) {
        this.f26871o = c7354f;
    }

    /* renamed from: y */
    public final void mo25463y() {
        if (!this.f26864h) {
            this.f26864h = true;
            this.f26859c.mo25960s();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
