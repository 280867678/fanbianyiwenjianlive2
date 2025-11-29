package e.g.a;

import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProxyCache.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public final o f8835a;

    /* renamed from: b  reason: collision with root package name */
    public final e.g.a.a f8836b;

    /* renamed from: f  reason: collision with root package name */
    public volatile Thread f8840f;

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f8841g;

    /* renamed from: c  reason: collision with root package name */
    public final Object f8837c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final Object f8838d = new Object();

    /* renamed from: h  reason: collision with root package name */
    public volatile int f8842h = -1;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicInteger f8839e = new AtomicInteger();

    /* compiled from: ProxyCache.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.e();
        }
    }

    public m(o oVar, e.g.a.a aVar) {
        l.a(oVar);
        this.f8835a = oVar;
        l.a(aVar);
        this.f8836b = aVar;
    }

    public void a(int i2) {
        throw null;
    }

    public void b(long j, long j2) {
        boolean z = true;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f8842h;
        if (j2 < 0) {
            z = false;
        }
        if (z && z2) {
            a(i2);
        }
        this.f8842h = i2;
    }

    public final boolean c() {
        return Thread.currentThread().isInterrupted() || this.f8841g;
    }

    public final void d() {
        this.f8842h = 100;
        a(this.f8842h);
    }

    public final void e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f8836b.available();
            this.f8835a.a(j2);
            j = this.f8835a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = this.f8835a.read(bArr);
                if (read == -1) {
                    h();
                    d();
                    break;
                }
                synchronized (this.f8838d) {
                    if (!c()) {
                        this.f8836b.a(bArr, read);
                    } else {
                        return;
                    }
                }
                j2 += read;
                a(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final synchronized void f() throws ProxyCacheException {
        boolean z = (this.f8840f == null || this.f8840f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f8841g && !this.f8836b.a() && !z) {
            b bVar = new b();
            this.f8840f = new Thread(bVar, "Source reader for " + this.f8835a);
            this.f8840f.start();
        }
    }

    public void g() {
        synchronized (this.f8838d) {
            try {
                this.f8841g = true;
                if (this.f8840f != null) {
                    this.f8840f.interrupt();
                }
                this.f8836b.close();
            } catch (ProxyCacheException e2) {
                a(e2);
            }
        }
    }

    public final void h() throws ProxyCacheException {
        synchronized (this.f8838d) {
            if (!c() && this.f8836b.available() == this.f8835a.length()) {
                this.f8836b.complete();
            }
        }
    }

    public final void i() throws ProxyCacheException {
        synchronized (this.f8837c) {
            try {
                try {
                    this.f8837c.wait(1000L);
                } catch (InterruptedException e2) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a(byte[] bArr, long j, int i2) throws ProxyCacheException {
        n.a(bArr, j, i2);
        while (!this.f8836b.a() && this.f8836b.available() < i2 + j && !this.f8841g) {
            f();
            i();
            a();
        }
        int a2 = this.f8836b.a(bArr, j, i2);
        if (this.f8836b.a() && this.f8842h != 100) {
            this.f8842h = 100;
            a(100);
        }
        return a2;
    }

    public final void b() {
        try {
            this.f8835a.close();
        } catch (ProxyCacheException e2) {
            a(new ProxyCacheException("Error closing source " + this.f8835a, e2));
        }
    }

    public final void a() throws ProxyCacheException {
        int i2 = this.f8839e.get();
        if (i2 >= 1) {
            this.f8839e.set(0);
            throw new ProxyCacheException("Error reading source " + i2 + " times");
        }
    }

    public final void a(long j, long j2) {
        b(j, j2);
        synchronized (this.f8837c) {
            this.f8837c.notifyAll();
        }
    }

    public final void a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            f.b("ProxyCache is interrupted");
        } else {
            f.a("ProxyCache error", th.getMessage());
        }
    }
}
