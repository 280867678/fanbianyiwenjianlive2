package p448h.p449i0.p452e;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;

/* renamed from: h.i0.e.e */
/* loaded from: classes2.dex */
public final class C7339e {

    /* renamed from: b */
    private static final Logger f26814b;

    /* renamed from: e */
    private boolean f26817e;

    /* renamed from: f */
    private long f26818f;

    /* renamed from: j */
    private final AbstractC7340a f26822j;

    /* renamed from: c */
    public static final C7341b f26815c = new C7341b(null);

    /* renamed from: a */
    public static final C7339e f26813a = new C7339e(new C7342c(C7313b.m30986J(C7313b.f26712i + " TaskRunner", true)));

    /* renamed from: d */
    private int f26816d = 10000;

    /* renamed from: g */
    private final List<C7338d> f26819g = new ArrayList();

    /* renamed from: h */
    private final List<C7338d> f26820h = new ArrayList();

    /* renamed from: i */
    private final Runnable f26821i = new RunnableC7343d();

    /* renamed from: h.i0.e.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7340a {
        /* renamed from: a */
        void mo25411a(C7339e c7339e);

        /* renamed from: b */
        void mo25412b(C7339e c7339e, long j);

        /* renamed from: c */
        long mo25413c();

        void execute(Runnable runnable);
    }

    /* renamed from: h.i0.e.e$b */
    /* loaded from: classes2.dex */
    public static final class C7341b {
        private C7341b() {
        }

        public /* synthetic */ C7341b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final Logger mo25415a() {
            return C7339e.f26814b;
        }
    }

    /* renamed from: h.i0.e.e$c */
    /* loaded from: classes2.dex */
    public static final class C7342c implements AbstractC7340a {

        /* renamed from: a */
        private final ThreadPoolExecutor f26823a;

        public C7342c(ThreadFactory threadFactory) {
            C7234l.m30617e(threadFactory, "threadFactory");
            this.f26823a = new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p448h.p449i0.p452e.C7339e.AbstractC7340a
        /* renamed from: a */
        public void mo25411a(C7339e c7339e) {
            C7234l.m30617e(c7339e, "taskRunner");
            c7339e.notify();
        }

        @Override // p448h.p449i0.p452e.C7339e.AbstractC7340a
        /* renamed from: b */
        public void mo25412b(C7339e c7339e, long j) {
            C7234l.m30617e(c7339e, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                c7339e.wait(j2, (int) j3);
            }
        }

        @Override // p448h.p449i0.p452e.C7339e.AbstractC7340a
        /* renamed from: c */
        public long mo25413c() {
            return System.nanoTime();
        }

        @Override // p448h.p449i0.p452e.C7339e.AbstractC7340a
        public void execute(Runnable runnable) {
            C7234l.m30617e(runnable, "runnable");
            this.f26823a.execute(runnable);
        }
    }

    /* renamed from: h.i0.e.e$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC7343d implements Runnable {
        RunnableC7343d() {
            C7339e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7335a mo25406d;
            while (true) {
                synchronized (C7339e.this) {
                    mo25406d = C7339e.this.mo25406d();
                }
                if (mo25406d != null) {
                    C7338d mo25388d = mo25406d.mo25388d();
                    C7234l.m30615c(mo25388d);
                    long j = -1;
                    boolean isLoggable = C7339e.f26815c.mo25415a().isLoggable(Level.FINE);
                    if (isLoggable) {
                        j = mo25388d.mo25399h().mo25408g().mo25413c();
                        C7336b.m31119c(mo25406d, mo25388d, "starting");
                    }
                    try {
                        C7339e.this.m31139j(mo25406d);
                        C7118r c7118r = C7118r.f26294a;
                        if (isLoggable) {
                            long mo25413c = mo25388d.mo25399h().mo25408g().mo25413c() - j;
                            C7336b.m31119c(mo25406d, mo25388d, "finished run in " + C7336b.m31118b(mo25413c));
                        }
                    } catch (Throwable th) {
                        if (isLoggable) {
                            long mo25413c2 = mo25388d.mo25399h().mo25408g().mo25413c() - j;
                            C7336b.m31119c(mo25406d, mo25388d, "failed a run in " + C7336b.m31118b(mo25413c2));
                        }
                        throw th;
                    }
                } else {
                    return;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(C7339e.class.getName());
        C7234l.m30616d(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f26814b = logger;
    }

    public C7339e(AbstractC7340a abstractC7340a) {
        C7234l.m30617e(abstractC7340a, "backend");
        this.f26822j = abstractC7340a;
    }

    /* renamed from: c */
    private final void m31137c(AbstractC7335a abstractC7335a, long j) {
        if (C7313b.f26711h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7338d mo25388d = abstractC7335a.mo25388d();
        C7234l.m30615c(mo25388d);
        if (!(mo25388d.mo25394c() == abstractC7335a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean mo25395d = mo25388d.mo25395d();
        mo25388d.mo25403m(false);
        mo25388d.mo25402l(null);
        this.f26819g.remove(mo25388d);
        if (j != -1 && !mo25395d && !mo25388d.mo25398g()) {
            mo25388d.mo25401k(abstractC7335a, j, true);
        }
        if (!(!mo25388d.mo25396e().isEmpty())) {
            return;
        }
        this.f26820h.add(mo25388d);
    }

    /* renamed from: e */
    private final void m31138e(AbstractC7335a abstractC7335a) {
        if (!C7313b.f26711h || Thread.holdsLock(this)) {
            abstractC7335a.mo25390g(-1L);
            C7338d mo25388d = abstractC7335a.mo25388d();
            C7234l.m30615c(mo25388d);
            mo25388d.mo25396e().remove(abstractC7335a);
            this.f26820h.remove(mo25388d);
            mo25388d.mo25402l(abstractC7335a);
            this.f26819g.add(mo25388d);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: j */
    public final void m31139j(AbstractC7335a abstractC7335a) {
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        Thread currentThread2 = Thread.currentThread();
        C7234l.m30616d(currentThread2, "currentThread");
        String name = currentThread2.getName();
        currentThread2.setName(abstractC7335a.mo25386b());
        try {
            long mo25381f = abstractC7335a.mo25381f();
            synchronized (this) {
                m31137c(abstractC7335a, mo25381f);
                C7118r c7118r = C7118r.f26294a;
            }
            currentThread2.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                m31137c(abstractC7335a, -1L);
                C7118r c7118r2 = C7118r.f26294a;
                currentThread2.setName(name);
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final AbstractC7335a mo25406d() {
        boolean z;
        if (C7313b.f26711h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        while (!this.f26820h.isEmpty()) {
            long mo25413c = this.f26822j.mo25413c();
            long j = Long.MAX_VALUE;
            Iterator<C7338d> it = this.f26820h.iterator();
            AbstractC7335a abstractC7335a = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC7335a abstractC7335a2 = it.next().mo25396e().get(0);
                long max = Math.max(0L, abstractC7335a2.mo25387c() - mo25413c);
                if (max > 0) {
                    j = Math.min(max, j);
                } else if (abstractC7335a != null) {
                    z = true;
                    break;
                } else {
                    abstractC7335a = abstractC7335a2;
                }
            }
            if (abstractC7335a != null) {
                m31138e(abstractC7335a);
                if (z || (!this.f26817e && (!this.f26820h.isEmpty()))) {
                    this.f26822j.execute(this.f26821i);
                }
                return abstractC7335a;
            } else if (this.f26817e) {
                if (j < this.f26818f - mo25413c) {
                    this.f26822j.mo25411a(this);
                }
                return null;
            } else {
                this.f26817e = true;
                this.f26818f = mo25413c + j;
                try {
                    try {
                        this.f26822j.mo25412b(this, j);
                    } catch (InterruptedException unused) {
                        mo25407f();
                    }
                } finally {
                    this.f26817e = false;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public final void mo25407f() {
        for (int size = this.f26819g.size() - 1; size >= 0; size--) {
            this.f26819g.get(size).mo25393b();
        }
        for (int size2 = this.f26820h.size() - 1; size2 >= 0; size2--) {
            C7338d c7338d = this.f26820h.get(size2);
            c7338d.mo25393b();
            if (c7338d.mo25396e().isEmpty()) {
                this.f26820h.remove(size2);
            }
        }
    }

    /* renamed from: g */
    public final AbstractC7340a mo25408g() {
        return this.f26822j;
    }

    /* renamed from: h */
    public final void mo25409h(C7338d c7338d) {
        C7234l.m30617e(c7338d, "taskQueue");
        if (C7313b.f26711h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (c7338d.mo25394c() == null) {
            if (!c7338d.mo25396e().isEmpty()) {
                C7313b.m30999a(this.f26820h, c7338d);
            } else {
                this.f26820h.remove(c7338d);
            }
        }
        if (this.f26817e) {
            this.f26822j.mo25411a(this);
        } else {
            this.f26822j.execute(this.f26821i);
        }
    }

    /* renamed from: i */
    public final C7338d mo25410i() {
        int i;
        synchronized (this) {
            i = this.f26816d;
            this.f26816d = i + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i);
        return new C7338d(this, sb.toString());
    }
}
