package p446h.p447i0.p450e;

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
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;

/* renamed from: h.i0.e.e */
/* loaded from: classes2.dex */
public final class C7366e {

    /* renamed from: b */
    private static final Logger f29663b;

    /* renamed from: e */
    private boolean f29666e;

    /* renamed from: f */
    private long f29667f;

    /* renamed from: j */
    private final AbstractC7367a f29671j;

    /* renamed from: c */
    public static final C7368b f29664c = new C7368b(null);

    /* renamed from: a */
    public static final C7366e f29662a = new C7366e(new C7369c(C7340b.m1528J(C7340b.f29561i + " TaskRunner", true)));

    /* renamed from: d */
    private int f29665d = 10000;

    /* renamed from: g */
    private final List<C7365d> f29668g = new ArrayList();

    /* renamed from: h */
    private final List<C7365d> f29669h = new ArrayList();

    /* renamed from: i */
    private final Runnable f29670i = new RunnableC7370d();

    /* renamed from: h.i0.e.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7367a {
        /* renamed from: a */
        void mo1376a(C7366e c7366e);

        /* renamed from: b */
        void mo1375b(C7366e c7366e, long j);

        /* renamed from: c */
        long mo1374c();

        void execute(Runnable runnable);
    }

    /* renamed from: h.i0.e.e$b */
    /* loaded from: classes2.dex */
    public static final class C7368b {
        private C7368b() {
        }

        public /* synthetic */ C7368b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final Logger m1377a() {
            return C7366e.f29663b;
        }
    }

    /* renamed from: h.i0.e.e$c */
    /* loaded from: classes2.dex */
    public static final class C7369c implements AbstractC7367a {

        /* renamed from: a */
        private final ThreadPoolExecutor f29672a;

        public C7369c(ThreadFactory threadFactory) {
            C7261l.m1863e(threadFactory, "threadFactory");
            this.f29672a = new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p446h.p447i0.p450e.C7366e.AbstractC7367a
        /* renamed from: a */
        public void mo1376a(C7366e c7366e) {
            C7261l.m1863e(c7366e, "taskRunner");
            c7366e.notify();
        }

        @Override // p446h.p447i0.p450e.C7366e.AbstractC7367a
        /* renamed from: b */
        public void mo1375b(C7366e c7366e, long j) {
            C7261l.m1863e(c7366e, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                c7366e.wait(j2, (int) j3);
            }
        }

        @Override // p446h.p447i0.p450e.C7366e.AbstractC7367a
        /* renamed from: c */
        public long mo1374c() {
            return System.nanoTime();
        }

        @Override // p446h.p447i0.p450e.C7366e.AbstractC7367a
        public void execute(Runnable runnable) {
            C7261l.m1863e(runnable, "runnable");
            this.f29672a.execute(runnable);
        }
    }

    /* renamed from: h.i0.e.e$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC7370d implements Runnable {
        RunnableC7370d() {
            C7366e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7362a m1384d;
            while (true) {
                synchronized (C7366e.this) {
                    m1384d = C7366e.this.m1384d();
                }
                if (m1384d != null) {
                    C7365d m1407d = m1384d.m1407d();
                    C7261l.m1865c(m1407d);
                    long j = -1;
                    boolean isLoggable = C7366e.f29664c.m1377a().isLoggable(Level.FINE);
                    if (isLoggable) {
                        j = m1407d.m1394h().m1381g().mo1374c();
                        C7363b.m1402c(m1384d, m1407d, "starting");
                    }
                    try {
                        C7366e.this.m1378j(m1384d);
                        C7145r c7145r = C7145r.f29143a;
                        if (isLoggable) {
                            long mo1374c = m1407d.m1394h().m1381g().mo1374c() - j;
                            C7363b.m1402c(m1384d, m1407d, "finished run in " + C7363b.m1403b(mo1374c));
                        }
                    } catch (Throwable th) {
                        if (isLoggable) {
                            long mo1374c2 = m1407d.m1394h().m1381g().mo1374c() - j;
                            C7363b.m1402c(m1384d, m1407d, "failed a run in " + C7363b.m1403b(mo1374c2));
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
        Logger logger = Logger.getLogger(C7366e.class.getName());
        C7261l.m1864d(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f29663b = logger;
    }

    public C7366e(AbstractC7367a abstractC7367a) {
        C7261l.m1863e(abstractC7367a, "backend");
        this.f29671j = abstractC7367a;
    }

    /* renamed from: c */
    private final void m1385c(AbstractC7362a abstractC7362a, long j) {
        if (C7340b.f29560h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7365d m1407d = abstractC7362a.m1407d();
        C7261l.m1865c(m1407d);
        if (!(m1407d.m1399c() == abstractC7362a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean m1398d = m1407d.m1398d();
        m1407d.m1389m(false);
        m1407d.m1390l(null);
        this.f29668g.remove(m1407d);
        if (j != -1 && !m1398d && !m1407d.m1395g()) {
            m1407d.m1391k(abstractC7362a, j, true);
        }
        if (!(!m1407d.m1397e().isEmpty())) {
            return;
        }
        this.f29669h.add(m1407d);
    }

    /* renamed from: e */
    private final void m1383e(AbstractC7362a abstractC7362a) {
        if (!C7340b.f29560h || Thread.holdsLock(this)) {
            abstractC7362a.m1405g(-1L);
            C7365d m1407d = abstractC7362a.m1407d();
            C7261l.m1865c(m1407d);
            m1407d.m1397e().remove(abstractC7362a);
            this.f29669h.remove(m1407d);
            m1407d.m1390l(abstractC7362a);
            this.f29668g.add(m1407d);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: j */
    public final void m1378j(AbstractC7362a abstractC7362a) {
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        Thread currentThread2 = Thread.currentThread();
        C7261l.m1864d(currentThread2, "currentThread");
        String name = currentThread2.getName();
        currentThread2.setName(abstractC7362a.m1409b());
        try {
            long mo1081f = abstractC7362a.mo1081f();
            synchronized (this) {
                m1385c(abstractC7362a, mo1081f);
                C7145r c7145r = C7145r.f29143a;
            }
            currentThread2.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                m1385c(abstractC7362a, -1L);
                C7145r c7145r2 = C7145r.f29143a;
                currentThread2.setName(name);
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final AbstractC7362a m1384d() {
        boolean z;
        if (C7340b.f29560h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        while (!this.f29669h.isEmpty()) {
            long mo1374c = this.f29671j.mo1374c();
            long j = Long.MAX_VALUE;
            Iterator<C7365d> it = this.f29669h.iterator();
            AbstractC7362a abstractC7362a = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC7362a abstractC7362a2 = it.next().m1397e().get(0);
                long max = Math.max(0L, abstractC7362a2.m1408c() - mo1374c);
                if (max > 0) {
                    j = Math.min(max, j);
                } else if (abstractC7362a != null) {
                    z = true;
                    break;
                } else {
                    abstractC7362a = abstractC7362a2;
                }
            }
            if (abstractC7362a != null) {
                m1383e(abstractC7362a);
                if (z || (!this.f29666e && (!this.f29669h.isEmpty()))) {
                    this.f29671j.execute(this.f29670i);
                }
                return abstractC7362a;
            } else if (this.f29666e) {
                if (j < this.f29667f - mo1374c) {
                    this.f29671j.mo1376a(this);
                }
                return null;
            } else {
                this.f29666e = true;
                this.f29667f = mo1374c + j;
                try {
                    try {
                        this.f29671j.mo1375b(this, j);
                    } catch (InterruptedException unused) {
                        m1382f();
                    }
                } finally {
                    this.f29666e = false;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public final void m1382f() {
        for (int size = this.f29668g.size() - 1; size >= 0; size--) {
            this.f29668g.get(size).m1400b();
        }
        for (int size2 = this.f29669h.size() - 1; size2 >= 0; size2--) {
            C7365d c7365d = this.f29669h.get(size2);
            c7365d.m1400b();
            if (c7365d.m1397e().isEmpty()) {
                this.f29669h.remove(size2);
            }
        }
    }

    /* renamed from: g */
    public final AbstractC7367a m1381g() {
        return this.f29671j;
    }

    /* renamed from: h */
    public final void m1380h(C7365d c7365d) {
        C7261l.m1863e(c7365d, "taskQueue");
        if (C7340b.f29560h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (c7365d.m1399c() == null) {
            if (!c7365d.m1397e().isEmpty()) {
                C7340b.m1515a(this.f29669h, c7365d);
            } else {
                this.f29669h.remove(c7365d);
            }
        }
        if (this.f29666e) {
            this.f29671j.mo1376a(this);
        } else {
            this.f29671j.execute(this.f29670i);
        }
    }

    /* renamed from: i */
    public final C7365d m1379i() {
        int i;
        synchronized (this) {
            i = this.f29665d;
            this.f29665d = i + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i);
        return new C7365d(this, sb.toString());
    }
}
