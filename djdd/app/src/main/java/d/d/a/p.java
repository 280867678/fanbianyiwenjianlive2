package d.d.a;

import i.c.c;
import i.c.d;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProxyCache.java */
/* loaded from: classes.dex */
class p {

    /* renamed from: i  reason: collision with root package name */
    private static final c f7722i = d.a("ProxyCache");

    /* renamed from: j  reason: collision with root package name */
    private static final int f7723j = 1;

    /* renamed from: a  reason: collision with root package name */
    private final t f7724a;

    /* renamed from: b  reason: collision with root package name */
    private final d f7725b;

    /* renamed from: f  reason: collision with root package name */
    private volatile Thread f7729f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f7730g;

    /* renamed from: c  reason: collision with root package name */
    private final Object f7726c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final Object f7727d = new Object();

    /* renamed from: h  reason: collision with root package name */
    private volatile int f7731h = -1;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicInteger f7728e = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProxyCache.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f();
        }
    }

    public p(t tVar, d dVar) {
        this.f7724a = (t) o.a(tVar);
        this.f7725b = (d) o.a(dVar);
    }

    private void b() throws q {
        int i2 = this.f7728e.get();
        if (i2 >= 1) {
            this.f7728e.set(0);
            throw new q("Error reading source " + i2 + " times");
        }
    }

    private void c() {
        try {
            this.f7724a.close();
        } catch (q e2) {
            a(new q("Error closing source " + this.f7724a, e2));
        }
    }

    private boolean d() {
        return Thread.currentThread().isInterrupted() || this.f7730g;
    }

    private void e() {
        this.f7731h = 100;
        a(this.f7731h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        long j2 = -1;
        long j3 = 0;
        try {
            j3 = this.f7725b.available();
            this.f7724a.a(j3);
            j2 = this.f7724a.length();
            byte[] bArr = new byte[d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE];
            while (true) {
                int read = this.f7724a.read(bArr);
                if (read == -1) {
                    h();
                    e();
                    break;
                }
                synchronized (this.f7727d) {
                    if (!d()) {
                        this.f7725b.a(bArr, read);
                    } else {
                        return;
                    }
                }
                j3 += read;
                b(j3, j2);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private synchronized void g() throws q {
        boolean z = (this.f7729f == null || this.f7729f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f7730g && !this.f7725b.b() && !z) {
            b bVar = new b();
            this.f7729f = new Thread(bVar, "Source reader for " + this.f7724a);
            this.f7729f.start();
        }
    }

    private void h() throws q {
        synchronized (this.f7727d) {
            if (!d() && this.f7725b.available() == this.f7724a.length()) {
                this.f7725b.a();
            }
        }
    }

    private void i() throws q {
        synchronized (this.f7726c) {
            try {
                try {
                    this.f7726c.wait(1000L);
                } catch (InterruptedException e2) {
                    throw new q("Waiting source data is interrupted!", e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void a(int i2) {
    }

    public int a(byte[] bArr, long j2, int i2) throws q {
        r.a(bArr, j2, i2);
        while (!this.f7725b.b() && this.f7725b.available() < i2 + j2 && !this.f7730g) {
            g();
            i();
            b();
        }
        int a2 = this.f7725b.a(bArr, j2, i2);
        if (this.f7725b.b() && this.f7731h != 100) {
            this.f7731h = 100;
            a(100);
        }
        return a2;
    }

    private void b(long j2, long j3) {
        a(j2, j3);
        synchronized (this.f7726c) {
            this.f7726c.notifyAll();
        }
    }

    public void a() {
        synchronized (this.f7727d) {
            c cVar = f7722i;
            cVar.b("Shutdown proxy for " + this.f7724a);
            try {
                this.f7730g = true;
                if (this.f7729f != null) {
                    this.f7729f.interrupt();
                }
                this.f7725b.close();
            } catch (q e2) {
                a(e2);
            }
        }
    }

    protected void a(long j2, long j3) {
        boolean z = true;
        int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((((float) j2) / ((float) j3)) * 100.0f);
        boolean z2 = i2 != this.f7731h;
        if (j3 < 0) {
            z = false;
        }
        if (z && z2) {
            a(i2);
        }
        this.f7731h = i2;
    }

    protected final void a(Throwable th) {
        if (th instanceof m) {
            f7722i.b("ProxyCache is interrupted");
        } else {
            f7722i.a("ProxyCache error", th);
        }
    }
}
