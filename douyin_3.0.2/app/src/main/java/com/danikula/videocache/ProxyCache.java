package com.danikula.videocache;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.danikula.videocache.o */
/* loaded from: classes.dex */
class ProxyCache {

    /* renamed from: a */
    private static final int f12800a = 1;

    /* renamed from: b */
    private final Source f12801b;

    /* renamed from: c */
    private final AbstractC2024c f12802c;

    /* renamed from: g */
    private volatile Thread f12806g;

    /* renamed from: h */
    private volatile boolean f12807h;

    /* renamed from: d */
    private final Object f12803d = new Object();

    /* renamed from: e */
    private final Object f12804e = new Object();

    /* renamed from: i */
    private volatile int f12808i = -1;

    /* renamed from: f */
    private final AtomicInteger f12805f = new AtomicInteger();

    /* renamed from: a */
    protected void mo23956a(int i) {
    }

    public ProxyCache(Source qVar, AbstractC2024c cVar) {
        this.f12801b = (Source) C2032n.m23962a(qVar);
        this.f12802c = (AbstractC2024c) C2032n.m23962a(cVar);
    }

    /* renamed from: a */
    public int m23952a(byte[] bArr, long j, int i) throws ProxyCacheException {
        ProxyCacheUtils.m23938a(bArr, j, i);
        while (!this.f12802c.mo24048d() && this.f12802c.mo24053a() < i + j && !this.f12807h) {
            m23949c();
            m23948d();
            m23951b();
        }
        int a = this.f12802c.mo24051a(bArr, j, i);
        if (this.f12802c.mo24048d() && this.f12808i != 100) {
            this.f12808i = 100;
            mo23956a(100);
        }
        return a;
    }

    /* renamed from: b */
    private void m23951b() throws ProxyCacheException {
        int i = this.f12805f.get();
        if (i >= 1) {
            this.f12805f.set(0);
            throw new ProxyCacheException("Error reading source " + i + " times");
        }
    }

    /* renamed from: a */
    public void m23957a() {
        synchronized (this.f12804e) {
            try {
                this.f12807h = true;
                if (this.f12806g != null) {
                    this.f12806g.interrupt();
                }
                this.f12802c.mo24050b();
            } catch (ProxyCacheException e) {
                m23953a(e);
            }
        }
    }

    /* renamed from: c */
    private synchronized void m23949c() throws ProxyCacheException {
        boolean z = (this.f12806g == null || this.f12806g.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f12807h && !this.f12802c.mo24048d() && !z) {
            RunnableC2034a aVar = new RunnableC2034a();
            this.f12806g = new Thread(aVar, "Source reader for " + this.f12801b);
            this.f12806g.start();
        }
    }

    /* renamed from: d */
    private void m23948d() throws ProxyCacheException {
        synchronized (this.f12803d) {
            try {
                try {
                    this.f12803d.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private void m23950b(long j, long j2) {
        m23955a(j, j2);
        synchronized (this.f12803d) {
            this.f12803d.notifyAll();
        }
    }

    /* renamed from: a */
    protected void m23955a(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f12808i;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo23956a(i2);
        }
        this.f12808i = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m23947e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f12802c.mo24053a();
            this.f12801b.mo23933a(j2);
            j = this.f12801b.mo23934a();
            byte[] bArr = new byte[8192];
            while (true) {
                int a = this.f12801b.mo23932a(bArr);
                if (a == -1) {
                    m23945g();
                    m23946f();
                    break;
                }
                synchronized (this.f12804e) {
                    if (!m23944h()) {
                        this.f12802c.mo24052a(bArr, a);
                    } else {
                        return;
                    }
                }
                j2 += a;
                m23950b(j2, j);
            }
        } catch (Throwable th) {
            try {
                this.f12805f.incrementAndGet();
                m23953a(th);
            } finally {
                m23943i();
                m23950b(0L, -1L);
            }
        }
    }

    /* renamed from: f */
    private void m23946f() {
        this.f12808i = 100;
        mo23956a(this.f12808i);
    }

    /* renamed from: g */
    private void m23945g() throws ProxyCacheException {
        synchronized (this.f12804e) {
            if (!m23944h() && this.f12802c.mo24053a() == this.f12801b.mo23934a()) {
                this.f12802c.mo24049c();
            }
        }
    }

    /* renamed from: h */
    private boolean m23944h() {
        return Thread.currentThread().isInterrupted() || this.f12807h;
    }

    /* renamed from: i */
    private void m23943i() {
        try {
            this.f12801b.mo23931b();
        } catch (ProxyCacheException e) {
            m23953a(new ProxyCacheException("Error closing source " + this.f12801b, e));
        }
    }

    /* renamed from: a */
    protected final void m23953a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            HttpProxyCacheDebuger.m24027a("ProxyCache is interrupted");
        } else {
            HttpProxyCacheDebuger.m24019c("ProxyCache error", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProxyCache.java */
    /* renamed from: com.danikula.videocache.o$a */
    /* loaded from: classes.dex */
    public class RunnableC2034a implements Runnable {
        private RunnableC2034a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProxyCache.this.m23947e();
        }
    }
}
