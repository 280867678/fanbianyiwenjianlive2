package com.danikula.videocache;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.danikula.videocache.o */
/* loaded from: classes.dex */
class ProxyCache {

    /* renamed from: a */
    private static final int f14738a = 1;

    /* renamed from: b */
    private final Source f14739b;

    /* renamed from: c */
    private final AbstractC2372c f14740c;

    /* renamed from: g */
    private volatile Thread f14744g;

    /* renamed from: h */
    private volatile boolean f14745h;

    /* renamed from: d */
    private final Object f14741d = new Object();

    /* renamed from: e */
    private final Object f14742e = new Object();

    /* renamed from: i */
    private volatile int f14746i = -1;

    /* renamed from: f */
    private final AtomicInteger f14743f = new AtomicInteger();

    /* renamed from: a */
    protected void mo26639a(int i) {
    }

    public ProxyCache(Source qVar, AbstractC2372c cVar) {
        this.f14739b = (Source) C2380n.m26645a(qVar);
        this.f14740c = (AbstractC2372c) C2380n.m26645a(cVar);
    }

    /* renamed from: a */
    public int m26635a(byte[] bArr, long j, int i) throws ProxyCacheException {
        ProxyCacheUtils.m26621a(bArr, j, i);
        while (!this.f14740c.mo26731d() && this.f14740c.mo26736a() < i + j && !this.f14745h) {
            m26632c();
            m26631d();
            m26634b();
        }
        int a = this.f14740c.mo26734a(bArr, j, i);
        if (this.f14740c.mo26731d() && this.f14746i != 100) {
            this.f14746i = 100;
            mo26639a(100);
        }
        return a;
    }

    /* renamed from: b */
    private void m26634b() throws ProxyCacheException {
        int i = this.f14743f.get();
        if (i >= 1) {
            this.f14743f.set(0);
            throw new ProxyCacheException("Error reading source " + i + " times");
        }
    }

    /* renamed from: a */
    public void m26640a() {
        synchronized (this.f14742e) {
            try {
                this.f14745h = true;
                if (this.f14744g != null) {
                    this.f14744g.interrupt();
                }
                this.f14740c.mo26733b();
            } catch (ProxyCacheException e) {
                m26636a(e);
            }
        }
    }

    /* renamed from: c */
    private synchronized void m26632c() throws ProxyCacheException {
        boolean z = (this.f14744g == null || this.f14744g.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f14745h && !this.f14740c.mo26731d() && !z) {
            RunnableC2382a aVar = new RunnableC2382a();
            this.f14744g = new Thread(aVar, "Source reader for " + this.f14739b);
            this.f14744g.start();
        }
    }

    /* renamed from: d */
    private void m26631d() throws ProxyCacheException {
        synchronized (this.f14741d) {
            try {
                try {
                    this.f14741d.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private void m26633b(long j, long j2) {
        m26638a(j, j2);
        synchronized (this.f14741d) {
            this.f14741d.notifyAll();
        }
    }

    /* renamed from: a */
    protected void m26638a(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f14746i;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo26639a(i2);
        }
        this.f14746i = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m26630e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f14740c.mo26736a();
            this.f14739b.mo26616a(j2);
            j = this.f14739b.mo26617a();
            byte[] bArr = new byte[8192];
            while (true) {
                int a = this.f14739b.mo26615a(bArr);
                if (a == -1) {
                    m26628g();
                    m26629f();
                    break;
                }
                synchronized (this.f14742e) {
                    if (!m26627h()) {
                        this.f14740c.mo26735a(bArr, a);
                    } else {
                        return;
                    }
                }
                j2 += a;
                m26633b(j2, j);
            }
        } catch (Throwable th) {
            try {
                this.f14743f.incrementAndGet();
                m26636a(th);
            } finally {
                m26626i();
                m26633b(0L, -1L);
            }
        }
    }

    /* renamed from: f */
    private void m26629f() {
        this.f14746i = 100;
        mo26639a(this.f14746i);
    }

    /* renamed from: g */
    private void m26628g() throws ProxyCacheException {
        synchronized (this.f14742e) {
            if (!m26627h() && this.f14740c.mo26736a() == this.f14739b.mo26617a()) {
                this.f14740c.mo26732c();
            }
        }
    }

    /* renamed from: h */
    private boolean m26627h() {
        return Thread.currentThread().isInterrupted() || this.f14745h;
    }

    /* renamed from: i */
    private void m26626i() {
        try {
            this.f14739b.mo26614b();
        } catch (ProxyCacheException e) {
            m26636a(new ProxyCacheException("Error closing source " + this.f14739b, e));
        }
    }

    /* renamed from: a */
    protected final void m26636a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            HttpProxyCacheDebuger.m26710a("ProxyCache is interrupted");
        } else {
            HttpProxyCacheDebuger.m26702c("ProxyCache error", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProxyCache.java */
    /* renamed from: com.danikula.videocache.o$a */
    /* loaded from: classes.dex */
    public class RunnableC2382a implements Runnable {
        private RunnableC2382a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProxyCache.this.m26630e();
        }
    }
}
