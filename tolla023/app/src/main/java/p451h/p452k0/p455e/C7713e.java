package p451h.p452k0.p455e;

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
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;

/* renamed from: h.k0.e.e */
/* loaded from: classes2.dex */
public final class C7713e {

    /* renamed from: b */
    private static final Logger f30423b;

    /* renamed from: e */
    private boolean f30426e;

    /* renamed from: f */
    private long f30427f;

    /* renamed from: j */
    private final AbstractC7714a f30431j;

    /* renamed from: c */
    public static final C7715b f30424c = new C7715b(null);

    /* renamed from: a */
    public static final C7713e f30422a = new C7713e(new C7716c(C7687b.m1632J(C7687b.f30321i + " TaskRunner", true)));

    /* renamed from: d */
    private int f30425d = 10000;

    /* renamed from: g */
    private final List<C7712d> f30428g = new ArrayList();

    /* renamed from: h */
    private final List<C7712d> f30429h = new ArrayList();

    /* renamed from: i */
    private final Runnable f30430i = new RunnableC7717d();

    /* renamed from: h.k0.e.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7714a {
        /* renamed from: a */
        void mo1478a(C7713e c7713e);

        /* renamed from: b */
        void mo1477b(C7713e c7713e, long j);

        /* renamed from: c */
        long mo1476c();

        void execute(Runnable runnable);
    }

    /* renamed from: h.k0.e.e$b */
    /* loaded from: classes2.dex */
    public static final class C7715b {
        private C7715b() {
        }

        public /* synthetic */ C7715b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final Logger m1479a() {
            return C7713e.f30423b;
        }
    }

    /* renamed from: h.k0.e.e$c */
    /* loaded from: classes2.dex */
    public static final class C7716c implements AbstractC7714a {

        /* renamed from: a */
        private final ThreadPoolExecutor f30432a;

        public C7716c(ThreadFactory threadFactory) {
            C7603l.m1980e(threadFactory, "threadFactory");
            this.f30432a = new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p451h.p452k0.p455e.C7713e.AbstractC7714a
        /* renamed from: a */
        public void mo1478a(C7713e c7713e) {
            C7603l.m1980e(c7713e, "taskRunner");
            c7713e.notify();
        }

        @Override // p451h.p452k0.p455e.C7713e.AbstractC7714a
        /* renamed from: b */
        public void mo1477b(C7713e c7713e, long j) {
            C7603l.m1980e(c7713e, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                c7713e.wait(j2, (int) j3);
            }
        }

        @Override // p451h.p452k0.p455e.C7713e.AbstractC7714a
        /* renamed from: c */
        public long mo1476c() {
            return System.nanoTime();
        }

        @Override // p451h.p452k0.p455e.C7713e.AbstractC7714a
        public void execute(Runnable runnable) {
            C7603l.m1980e(runnable, "runnable");
            this.f30432a.execute(runnable);
        }
    }

    /* renamed from: h.k0.e.e$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC7717d implements Runnable {
        RunnableC7717d() {
            C7713e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7709a m1486d;
            while (true) {
                synchronized (C7713e.this) {
                    m1486d = C7713e.this.m1486d();
                }
                if (m1486d != null) {
                    C7712d m1509d = m1486d.m1509d();
                    C7603l.m1982c(m1509d);
                    long j = -1;
                    boolean isLoggable = C7713e.f30424c.m1479a().isLoggable(Level.FINE);
                    if (isLoggable) {
                        j = m1509d.m1496h().m1483g().mo1476c();
                        C7710b.m1504c(m1486d, m1509d, "starting");
                    }
                    try {
                        C7713e.this.m1480j(m1486d);
                        C7487r c7487r = C7487r.f29901a;
                        if (isLoggable) {
                            long mo1476c = m1509d.m1496h().m1483g().mo1476c() - j;
                            C7710b.m1504c(m1486d, m1509d, "finished run in " + C7710b.m1505b(mo1476c));
                        }
                    } catch (Throwable th) {
                        if (isLoggable) {
                            long mo1476c2 = m1509d.m1496h().m1483g().mo1476c() - j;
                            C7710b.m1504c(m1486d, m1509d, "failed a run in " + C7710b.m1505b(mo1476c2));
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
        Logger logger = Logger.getLogger(C7713e.class.getName());
        C7603l.m1981d(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f30423b = logger;
    }

    public C7713e(AbstractC7714a abstractC7714a) {
        C7603l.m1980e(abstractC7714a, "backend");
        this.f30431j = abstractC7714a;
    }

    /* renamed from: c */
    private final void m1487c(AbstractC7709a abstractC7709a, long j) {
        if (C7687b.f30320h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7712d m1509d = abstractC7709a.m1509d();
        C7603l.m1982c(m1509d);
        if (!(m1509d.m1501c() == abstractC7709a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean m1500d = m1509d.m1500d();
        m1509d.m1491m(false);
        m1509d.m1492l(null);
        this.f30428g.remove(m1509d);
        if (j != -1 && !m1500d && !m1509d.m1497g()) {
            m1509d.m1493k(abstractC7709a, j, true);
        }
        if (!(!m1509d.m1499e().isEmpty())) {
            return;
        }
        this.f30429h.add(m1509d);
    }

    /* renamed from: e */
    private final void m1485e(AbstractC7709a abstractC7709a) {
        if (!C7687b.f30320h || Thread.holdsLock(this)) {
            abstractC7709a.m1507g(-1L);
            C7712d m1509d = abstractC7709a.m1509d();
            C7603l.m1982c(m1509d);
            m1509d.m1499e().remove(abstractC7709a);
            this.f30429h.remove(m1509d);
            m1509d.m1492l(abstractC7709a);
            this.f30428g.add(m1509d);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: j */
    public final void m1480j(AbstractC7709a abstractC7709a) {
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        Thread currentThread2 = Thread.currentThread();
        C7603l.m1981d(currentThread2, "currentThread");
        String name = currentThread2.getName();
        currentThread2.setName(abstractC7709a.m1511b());
        try {
            long mo932f = abstractC7709a.mo932f();
            synchronized (this) {
                m1487c(abstractC7709a, mo932f);
                C7487r c7487r = C7487r.f29901a;
            }
            currentThread2.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                m1487c(abstractC7709a, -1L);
                C7487r c7487r2 = C7487r.f29901a;
                currentThread2.setName(name);
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final AbstractC7709a m1486d() {
        boolean z;
        if (C7687b.f30320h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        while (!this.f30429h.isEmpty()) {
            long mo1476c = this.f30431j.mo1476c();
            long j = Long.MAX_VALUE;
            Iterator<C7712d> it = this.f30429h.iterator();
            AbstractC7709a abstractC7709a = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC7709a abstractC7709a2 = it.next().m1499e().get(0);
                long max = Math.max(0L, abstractC7709a2.m1510c() - mo1476c);
                if (max > 0) {
                    j = Math.min(max, j);
                } else if (abstractC7709a != null) {
                    z = true;
                    break;
                } else {
                    abstractC7709a = abstractC7709a2;
                }
            }
            if (abstractC7709a != null) {
                m1485e(abstractC7709a);
                if (z || (!this.f30426e && (!this.f30429h.isEmpty()))) {
                    this.f30431j.execute(this.f30430i);
                }
                return abstractC7709a;
            } else if (this.f30426e) {
                if (j < this.f30427f - mo1476c) {
                    this.f30431j.mo1478a(this);
                }
                return null;
            } else {
                this.f30426e = true;
                this.f30427f = mo1476c + j;
                try {
                    try {
                        this.f30431j.mo1477b(this, j);
                    } catch (InterruptedException unused) {
                        m1484f();
                    }
                } finally {
                    this.f30426e = false;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public final void m1484f() {
        for (int size = this.f30428g.size() - 1; size >= 0; size--) {
            this.f30428g.get(size).m1502b();
        }
        for (int size2 = this.f30429h.size() - 1; size2 >= 0; size2--) {
            C7712d c7712d = this.f30429h.get(size2);
            c7712d.m1502b();
            if (c7712d.m1499e().isEmpty()) {
                this.f30429h.remove(size2);
            }
        }
    }

    /* renamed from: g */
    public final AbstractC7714a m1483g() {
        return this.f30431j;
    }

    /* renamed from: h */
    public final void m1482h(C7712d c7712d) {
        C7603l.m1980e(c7712d, "taskQueue");
        if (C7687b.f30320h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (c7712d.m1501c() == null) {
            if (!c7712d.m1499e().isEmpty()) {
                C7687b.m1617a(this.f30429h, c7712d);
            } else {
                this.f30429h.remove(c7712d);
            }
        }
        if (this.f30426e) {
            this.f30431j.mo1478a(this);
        } else {
            this.f30431j.execute(this.f30430i);
        }
    }

    /* renamed from: i */
    public final C7712d m1481i() {
        int i;
        synchronized (this) {
            i = this.f30425d;
            this.f30425d = i + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i);
        return new C7712d(this, sb.toString());
    }
}
