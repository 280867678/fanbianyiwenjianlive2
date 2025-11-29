package p063c.p099g.p100a;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c.g.a.n */
/* loaded from: classes.dex */
public class C1509n {

    /* renamed from: a */
    private final AbstractC1514q f6964a;

    /* renamed from: b */
    private final AbstractC1489a f6965b;

    /* renamed from: f */
    private volatile Thread f6969f;

    /* renamed from: g */
    private volatile boolean f6970g;

    /* renamed from: c */
    private final Object f6966c = new Object();

    /* renamed from: d */
    private final Object f6967d = new Object();

    /* renamed from: h */
    private volatile int f6971h = -1;

    /* renamed from: e */
    private final AtomicInteger f6968e = new AtomicInteger();

    /* renamed from: c.g.a.n$b */
    /* loaded from: classes.dex */
    public class RunnableC1511b implements Runnable {
        private RunnableC1511b() {
            C1509n.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1509n.this.m20490k();
        }
    }

    public C1509n(AbstractC1514q abstractC1514q, AbstractC1489a abstractC1489a) {
        this.f6964a = (AbstractC1514q) C1508m.m20502d(abstractC1514q);
        this.f6965b = (AbstractC1489a) C1508m.m20502d(abstractC1489a);
    }

    /* renamed from: b */
    private void m20499b() {
        int i = this.f6968e.get();
        if (i < 1) {
            return;
        }
        this.f6968e.set(0);
        throw new C1512o("Error reading source " + i + " times");
    }

    /* renamed from: c */
    private void m20498c() {
        try {
            this.f6964a.close();
        } catch (C1512o e) {
            m20493h(new C1512o("Error closing source " + this.f6964a, e));
        }
    }

    /* renamed from: d */
    private boolean m20497d() {
        return Thread.currentThread().isInterrupted() || this.f6970g;
    }

    /* renamed from: e */
    private void m20496e(long j, long j2) {
        m20495f(j, j2);
        synchronized (this.f6966c) {
            this.f6966c.notifyAll();
        }
    }

    /* renamed from: i */
    private void m20492i() {
        this.f6971h = 100;
        mo20494g(this.f6971h);
    }

    /* renamed from: k */
    public void m20490k() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f6965b.available();
            this.f6964a.mo20477b(j2);
            j = this.f6964a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int mo20478a = this.f6964a.mo20478a(bArr);
                if (mo20478a == -1) {
                    m20487n();
                    m20492i();
                    break;
                }
                synchronized (this.f6967d) {
                    if (m20497d()) {
                        return;
                    }
                    this.f6965b.mo20472b(bArr, mo20478a);
                }
                j2 += mo20478a;
                m20496e(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: l */
    private synchronized void m20489l() {
        boolean z = (this.f6969f == null || this.f6969f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f6970g && !this.f6965b.mo20471c() && !z) {
            RunnableC1511b runnableC1511b = new RunnableC1511b();
            this.f6969f = new Thread(runnableC1511b, "Source reader for " + this.f6964a);
            this.f6969f.start();
        }
    }

    /* renamed from: n */
    private void m20487n() {
        synchronized (this.f6967d) {
            if (!m20497d() && this.f6965b.available() == this.f6964a.length()) {
                this.f6965b.mo20473a();
            }
        }
    }

    /* renamed from: o */
    private void m20486o() {
        synchronized (this.f6966c) {
            try {
                try {
                    this.f6966c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new C1512o("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    protected void m20495f(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f6971h;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo20494g(i2);
        }
        this.f6971h = i2;
    }

    /* renamed from: g */
    protected void mo20494g(int i) {
        throw null;
    }

    /* renamed from: h */
    protected final void m20493h(Throwable th) {
        if (th instanceof C1504k) {
            C1494f.m20564d("ProxyCache is interrupted");
        } else {
            C1494f.m20565c("ProxyCache error", th.getMessage());
        }
    }

    /* renamed from: j */
    public int m20491j(byte[] bArr, long j, int i) {
        C1513p.m20485a(bArr, j, i);
        while (!this.f6965b.mo20471c() && this.f6965b.available() < i + j && !this.f6970g) {
            m20489l();
            m20486o();
            m20499b();
        }
        int mo20470d = this.f6965b.mo20470d(bArr, j, i);
        if (this.f6965b.mo20471c() && this.f6971h != 100) {
            this.f6971h = 100;
            mo20494g(100);
        }
        return mo20470d;
    }

    /* renamed from: m */
    public void m20488m() {
        synchronized (this.f6967d) {
            try {
                this.f6970g = true;
                if (this.f6969f != null) {
                    this.f6969f.interrupt();
                }
                this.f6965b.close();
            } catch (C1512o e) {
                m20493h(e);
            }
        }
    }
}
