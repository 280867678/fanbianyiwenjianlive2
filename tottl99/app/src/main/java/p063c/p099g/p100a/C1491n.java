package p063c.p099g.p100a;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: c.g.a.n */
/* loaded from: classes.dex */
public class C1491n {

    /* renamed from: a */
    private final AbstractC1496q f6958a;

    /* renamed from: b */
    private final AbstractC1471a f6959b;

    /* renamed from: f */
    private volatile Thread f6963f;

    /* renamed from: g */
    private volatile boolean f6964g;

    /* renamed from: c */
    private final Object f6960c = new Object();

    /* renamed from: d */
    private final Object f6961d = new Object();

    /* renamed from: h */
    private volatile int f6965h = -1;

    /* renamed from: e */
    private final AtomicInteger f6962e = new AtomicInteger();

    /* renamed from: c.g.a.n$b */
    /* loaded from: classes.dex */
    public class RunnableC1493b implements Runnable {
        private RunnableC1493b() {
            C1491n.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1491n.this.m7560k();
        }
    }

    public C1491n(AbstractC1496q abstractC1496q, AbstractC1471a abstractC1471a) {
        this.f6958a = (AbstractC1496q) C1490m.m7552d(abstractC1496q);
        this.f6959b = (AbstractC1471a) C1490m.m7552d(abstractC1471a);
    }

    /* renamed from: b */
    private void m7555b() {
        int i = this.f6962e.get();
        if (i < 1) {
            return;
        }
        this.f6962e.set(0);
        throw new C1494o("Error reading source " + i + " times");
    }

    /* renamed from: c */
    private void m7556c() {
        try {
            this.f6958a.close();
        } catch (C1494o e) {
            mo6845h(new C1494o("Error closing source " + this.f6958a, e));
        }
    }

    /* renamed from: d */
    private boolean m7557d() {
        return Thread.currentThread().isInterrupted() || this.f6964g;
    }

    /* renamed from: e */
    private void m7558e(long j, long j2) {
        mo6844f(j, j2);
        synchronized (this.f6960c) {
            this.f6960c.notifyAll();
        }
    }

    /* renamed from: i */
    private void m7559i() {
        this.f6965h = 100;
        mo6805g(this.f6965h);
    }

    /* renamed from: k */
    public void m7560k() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f6959b.available();
            this.f6958a.mo6831b(j2);
            j = this.f6958a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int mo6830a = this.f6958a.mo6830a(bArr);
                if (mo6830a == -1) {
                    m7562n();
                    m7559i();
                    break;
                }
                synchronized (this.f6961d) {
                    if (m7557d()) {
                        return;
                    }
                    this.f6959b.mo6798b(bArr, mo6830a);
                }
                j2 += mo6830a;
                m7558e(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: l */
    private synchronized void m7561l() {
        boolean z = (this.f6963f == null || this.f6963f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f6964g && !this.f6959b.mo6799c() && !z) {
            RunnableC1493b runnableC1493b = new RunnableC1493b();
            this.f6963f = new Thread(runnableC1493b, "Source reader for " + this.f6958a);
            this.f6963f.start();
        }
    }

    /* renamed from: n */
    private void m7562n() {
        synchronized (this.f6961d) {
            if (!m7557d() && this.f6959b.available() == this.f6958a.length()) {
                this.f6959b.mo6796a();
            }
        }
    }

    /* renamed from: o */
    private void m7563o() {
        synchronized (this.f6960c) {
            try {
                try {
                    this.f6960c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new C1494o("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    protected void mo6844f(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f6965h;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo6805g(i2);
        }
        this.f6965h = i2;
    }

    /* renamed from: g */
    protected void mo6805g(int i) {
        throw null;
    }

    /* renamed from: h */
    protected final void mo6845h(Throwable th) {
        if (th instanceof C1486k) {
            C1476f.m7487d("ProxyCache is interrupted");
        } else {
            C1476f.m7486c("ProxyCache error", th.getMessage());
        }
    }

    /* renamed from: j */
    public int mo6846j(byte[] bArr, long j, int i) {
        C1495p.m7569a(bArr, j, i);
        while (!this.f6959b.mo6799c() && this.f6959b.available() < i + j && !this.f6964g) {
            m7561l();
            m7563o();
            m7555b();
        }
        int mo6801d = this.f6959b.mo6801d(bArr, j, i);
        if (this.f6959b.mo6799c() && this.f6965h != 100) {
            this.f6965h = 100;
            mo6805g(100);
        }
        return mo6801d;
    }

    /* renamed from: m */
    public void mo6847m() {
        synchronized (this.f6961d) {
            try {
                this.f6964g = true;
                if (this.f6963f != null) {
                    this.f6963f.interrupt();
                }
                this.f6959b.close();
            } catch (C1494o e) {
                mo6845h(e);
            }
        }
    }
}
