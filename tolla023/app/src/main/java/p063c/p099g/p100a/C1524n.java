package p063c.p099g.p100a;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c.g.a.n */
/* loaded from: classes.dex */
public class C1524n {

    /* renamed from: a */
    private final AbstractC1529q f6969a;

    /* renamed from: b */
    private final AbstractC1504a f6970b;

    /* renamed from: f */
    private volatile Thread f6974f;

    /* renamed from: g */
    private volatile boolean f6975g;

    /* renamed from: c */
    private final Object f6971c = new Object();

    /* renamed from: d */
    private final Object f6972d = new Object();

    /* renamed from: h */
    private volatile int f6976h = -1;

    /* renamed from: e */
    private final AtomicInteger f6973e = new AtomicInteger();

    /* renamed from: c.g.a.n$b */
    /* loaded from: classes.dex */
    public class RunnableC1526b implements Runnable {
        private RunnableC1526b() {
            C1524n.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1524n.this.m21520k();
        }
    }

    public C1524n(AbstractC1529q abstractC1529q, AbstractC1504a abstractC1504a) {
        this.f6969a = (AbstractC1529q) C1523m.m21532d(abstractC1529q);
        this.f6970b = (AbstractC1504a) C1523m.m21532d(abstractC1504a);
    }

    /* renamed from: b */
    private void m21529b() {
        int i = this.f6973e.get();
        if (i < 1) {
            return;
        }
        this.f6973e.set(0);
        throw new C1527o("Error reading source " + i + " times");
    }

    /* renamed from: c */
    private void m21528c() {
        try {
            this.f6969a.close();
        } catch (C1527o e) {
            m21523h(new C1527o("Error closing source " + this.f6969a, e));
        }
    }

    /* renamed from: d */
    private boolean m21527d() {
        return Thread.currentThread().isInterrupted() || this.f6975g;
    }

    /* renamed from: e */
    private void m21526e(long j, long j2) {
        m21525f(j, j2);
        synchronized (this.f6971c) {
            this.f6971c.notifyAll();
        }
    }

    /* renamed from: i */
    private void m21522i() {
        this.f6976h = 100;
        mo21524g(this.f6976h);
    }

    /* renamed from: k */
    public void m21520k() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f6970b.available();
            this.f6969a.mo21507b(j2);
            j = this.f6969a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int mo21508a = this.f6969a.mo21508a(bArr);
                if (mo21508a == -1) {
                    m21517n();
                    m21522i();
                    break;
                }
                synchronized (this.f6972d) {
                    if (m21527d()) {
                        return;
                    }
                    this.f6970b.mo21502b(bArr, mo21508a);
                }
                j2 += mo21508a;
                m21526e(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: l */
    private synchronized void m21519l() {
        boolean z = (this.f6974f == null || this.f6974f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f6975g && !this.f6970b.mo21501c() && !z) {
            RunnableC1526b runnableC1526b = new RunnableC1526b();
            this.f6974f = new Thread(runnableC1526b, "Source reader for " + this.f6969a);
            this.f6974f.start();
        }
    }

    /* renamed from: n */
    private void m21517n() {
        synchronized (this.f6972d) {
            if (!m21527d() && this.f6970b.available() == this.f6969a.length()) {
                this.f6970b.mo21503a();
            }
        }
    }

    /* renamed from: o */
    private void m21516o() {
        synchronized (this.f6971c) {
            try {
                try {
                    this.f6971c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new C1527o("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    protected void m21525f(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f6976h;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo21524g(i2);
        }
        this.f6976h = i2;
    }

    /* renamed from: g */
    protected void mo21524g(int i) {
        throw null;
    }

    /* renamed from: h */
    protected final void m21523h(Throwable th) {
        if (th instanceof C1519k) {
            C1509f.m21594d("ProxyCache is interrupted");
        } else {
            C1509f.m21595c("ProxyCache error", th.getMessage());
        }
    }

    /* renamed from: j */
    public int m21521j(byte[] bArr, long j, int i) {
        C1528p.m21515a(bArr, j, i);
        while (!this.f6970b.mo21501c() && this.f6970b.available() < i + j && !this.f6975g) {
            m21519l();
            m21516o();
            m21529b();
        }
        int mo21500d = this.f6970b.mo21500d(bArr, j, i);
        if (this.f6970b.mo21501c() && this.f6976h != 100) {
            this.f6976h = 100;
            mo21524g(100);
        }
        return mo21500d;
    }

    /* renamed from: m */
    public void m21518m() {
        synchronized (this.f6972d) {
            try {
                this.f6975g = true;
                if (this.f6974f != null) {
                    this.f6974f.interrupt();
                }
                this.f6970b.close();
            } catch (C1527o e) {
                m21523h(e);
            }
        }
    }
}
