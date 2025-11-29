package com.danikula.videocache;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ProxyCache {

    /* renamed from: a */
    public final Source f12596a;

    /* renamed from: b */
    public final Cache f12597b;

    /* renamed from: f */
    public volatile Thread f12601f;

    /* renamed from: g */
    public volatile boolean f12602g;

    /* renamed from: c */
    public final Object f12598c = new Object();

    /* renamed from: d */
    public final Object f12599d = new Object();

    /* renamed from: h */
    public volatile int f12603h = -1;

    /* renamed from: e */
    public final AtomicInteger f12600e = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class SourceReaderRunnable implements Runnable {
        public SourceReaderRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProxyCache.this.m31699e();
        }
    }

    public ProxyCache(Source source, Cache cache) {
        Preconditions.m31714a(source);
        this.f12596a = source;
        Preconditions.m31714a(cache);
        this.f12597b = cache;
    }

    /* renamed from: a */
    public void mo31708a(int i) {
    }

    /* renamed from: b */
    public void m31702b(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f12603h;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo31708a(i2);
        }
        this.f12603h = i2;
    }

    /* renamed from: c */
    public final boolean m31701c() {
        return Thread.currentThread().isInterrupted() || this.f12602g;
    }

    /* renamed from: d */
    public final void m31700d() {
        this.f12603h = 100;
        mo31708a(this.f12603h);
    }

    /* renamed from: e */
    public final void m31699e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f12597b.available();
            this.f12596a.mo31687a(j2);
            j = this.f12596a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = this.f12596a.read(bArr);
                if (read == -1) {
                    m31696h();
                    m31700d();
                    break;
                }
                synchronized (this.f12599d) {
                    if (!m31701c()) {
                        this.f12597b.mo31681a(bArr, read);
                    } else {
                        return;
                    }
                }
                j2 += read;
                m31707a(j2, j);
            }
        } catch (Throwable th) {
            try {
                this.f12600e.incrementAndGet();
                m31705a(th);
            } finally {
                m31703b();
                m31707a(0L, -1L);
            }
        }
    }

    /* renamed from: f */
    public final synchronized void m31698f() throws ProxyCacheException {
        boolean z = (this.f12601f == null || this.f12601f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f12602g && !this.f12597b.mo31683a() && !z) {
            SourceReaderRunnable sourceReaderRunnable = new SourceReaderRunnable();
            this.f12601f = new Thread(sourceReaderRunnable, "Source reader for " + this.f12596a);
            this.f12601f.start();
        }
    }

    /* renamed from: g */
    public void m31697g() {
        synchronized (this.f12599d) {
            try {
                this.f12602g = true;
                if (this.f12601f != null) {
                    this.f12601f.interrupt();
                }
                this.f12597b.close();
            } catch (ProxyCacheException e) {
                m31705a(e);
            }
        }
    }

    /* renamed from: h */
    public final void m31696h() throws ProxyCacheException {
        synchronized (this.f12599d) {
            if (!m31701c() && this.f12597b.available() == this.f12596a.length()) {
                this.f12597b.mo31679e();
            }
        }
    }

    /* renamed from: i */
    public final void m31695i() throws ProxyCacheException {
        synchronized (this.f12598c) {
            try {
                try {
                    this.f12598c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public int m31704a(byte[] bArr, long j, int i) throws ProxyCacheException {
        ProxyCacheUtils.m31691a(bArr, j, i);
        while (!this.f12597b.mo31683a() && this.f12597b.available() < i + j && !this.f12602g) {
            m31698f();
            m31695i();
            m31709a();
        }
        int a = this.f12597b.mo31680a(bArr, j, i);
        if (this.f12597b.mo31683a() && this.f12603h != 100) {
            this.f12603h = 100;
            mo31708a(100);
        }
        return a;
    }

    /* renamed from: b */
    public final void m31703b() {
        try {
            this.f12596a.close();
        } catch (ProxyCacheException e) {
            m31705a(new ProxyCacheException("Error closing source " + this.f12596a, e));
        }
    }

    /* renamed from: a */
    public final void m31709a() throws ProxyCacheException {
        int i = this.f12600e.get();
        if (i >= 1) {
            this.f12600e.set(0);
            throw new ProxyCacheException("Error reading source " + i + " times");
        }
    }

    /* renamed from: a */
    public final void m31707a(long j, long j2) {
        m31702b(j, j2);
        synchronized (this.f12598c) {
            this.f12598c.notifyAll();
        }
    }

    /* renamed from: a */
    public final void m31705a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            HttpProxyCacheDebuger.m31772b("ProxyCache is interrupted");
        } else {
            HttpProxyCacheDebuger.m31773a("ProxyCache error", th.getMessage());
        }
    }
}
