package p067e.p157g.p158a;

import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: e.g.a.m */
/* loaded from: classes.dex */
public class ProxyCache {

    /* renamed from: a */
    public final Source f13316a;

    /* renamed from: b */
    public final Cache f13317b;

    /* renamed from: f */
    public volatile Thread f13321f;

    /* renamed from: g */
    public volatile boolean f13322g;

    /* renamed from: c */
    public final Object f13318c = new Object();

    /* renamed from: d */
    public final Object f13319d = new Object();

    /* renamed from: h */
    public volatile int f13323h = -1;

    /* renamed from: e */
    public final AtomicInteger f13320e = new AtomicInteger();

    /* compiled from: ProxyCache.java */
    /* renamed from: e.g.a.m$b */
    /* loaded from: classes.dex */
    public class RunnableC4344b implements Runnable {
        public RunnableC4344b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ProxyCache.this.m8890e();
        }
    }

    public ProxyCache(Source oVar, Cache aVar) {
        Preconditions.m8905a(oVar);
        this.f13316a = oVar;
        Preconditions.m8905a(aVar);
        this.f13317b = aVar;
    }

    /* renamed from: a */
    public void mo8899a(int i) {
        throw null;
    }

    /* renamed from: b */
    public void m8893b(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i != this.f13323h;
        if (j2 < 0) {
            z = false;
        }
        if (z && z2) {
            mo8899a(i);
        }
        this.f13323h = i;
    }

    /* renamed from: c */
    public final boolean m8892c() {
        return Thread.currentThread().isInterrupted() || this.f13322g;
    }

    /* renamed from: d */
    public final void m8891d() {
        this.f13323h = 100;
        mo8899a(this.f13323h);
    }

    /* renamed from: e */
    public final void m8890e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f13317b.available();
            this.f13316a.mo8878a(j2);
            j = this.f13316a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = this.f13316a.read(bArr);
                if (read == -1) {
                    m8887h();
                    m8891d();
                    break;
                }
                synchronized (this.f13319d) {
                    if (!m8892c()) {
                        this.f13317b.mo8872a(bArr, read);
                    } else {
                        return;
                    }
                }
                j2 += read;
                m8898a(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: f */
    public final synchronized void m8889f() throws ProxyCacheException {
        boolean z = (this.f13321f == null || this.f13321f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f13322g && !this.f13317b.mo8874a() && !z) {
            RunnableC4344b bVar = new RunnableC4344b();
            this.f13321f = new Thread(bVar, "Source reader for " + this.f13316a);
            this.f13321f.start();
        }
    }

    /* renamed from: g */
    public void m8888g() {
        synchronized (this.f13319d) {
            try {
                this.f13322g = true;
                if (this.f13321f != null) {
                    this.f13321f.interrupt();
                }
                this.f13317b.close();
            } catch (ProxyCacheException e) {
                m8896a(e);
            }
        }
    }

    /* renamed from: h */
    public final void m8887h() throws ProxyCacheException {
        synchronized (this.f13319d) {
            if (!m8892c() && this.f13317b.available() == this.f13316a.length()) {
                this.f13317b.complete();
            }
        }
    }

    /* renamed from: i */
    public final void m8886i() throws ProxyCacheException {
        synchronized (this.f13318c) {
            try {
                try {
                    this.f13318c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public int m8895a(byte[] bArr, long j, int i) throws ProxyCacheException {
        ProxyCacheUtils.m8882a(bArr, j, i);
        while (!this.f13317b.mo8874a() && this.f13317b.available() < i + j && !this.f13322g) {
            m8889f();
            m8886i();
            m8900a();
        }
        int a = this.f13317b.mo8871a(bArr, j, i);
        if (this.f13317b.mo8874a() && this.f13323h != 100) {
            this.f13323h = 100;
            mo8899a(100);
        }
        return a;
    }

    /* renamed from: b */
    public final void m8894b() {
        try {
            this.f13316a.close();
        } catch (ProxyCacheException e) {
            m8896a(new ProxyCacheException("Error closing source " + this.f13316a, e));
        }
    }

    /* renamed from: a */
    public final void m8900a() throws ProxyCacheException {
        int i = this.f13320e.get();
        if (i >= 1) {
            this.f13320e.set(0);
            throw new ProxyCacheException("Error reading source " + i + " times");
        }
    }

    /* renamed from: a */
    public final void m8898a(long j, long j2) {
        m8893b(j, j2);
        synchronized (this.f13318c) {
            this.f13318c.notifyAll();
        }
    }

    /* renamed from: a */
    public final void m8896a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            HttpProxyCacheDebuger.m8958b("ProxyCache is interrupted");
        } else {
            HttpProxyCacheDebuger.m8959a("ProxyCache error", th.getMessage());
        }
    }
}
