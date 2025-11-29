package com.danikula.videocache;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProxyCache.java */
/* loaded from: classes.dex */
class o {
    private static final int i = 1;

    /* renamed from: a  reason: collision with root package name */
    private final q f4365a;

    /* renamed from: b  reason: collision with root package name */
    private final c f4366b;
    private volatile Thread f;
    private volatile boolean g;

    /* renamed from: c  reason: collision with root package name */
    private final Object f4367c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final Object f4368d = new Object();
    private volatile int h = -1;
    private final AtomicInteger e = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProxyCache.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f();
        }
    }

    public o(q qVar, c cVar) {
        this.f4365a = (q) n.a(qVar);
        this.f4366b = (c) n.a(cVar);
    }

    private void b() throws ProxyCacheException {
        int i2 = this.e.get();
        if (i2 >= 1) {
            this.e.set(0);
            throw new ProxyCacheException("Error reading source " + i2 + " times");
        }
    }

    private void c() {
        try {
            this.f4365a.close();
        } catch (ProxyCacheException e) {
            a(new ProxyCacheException("Error closing source " + this.f4365a, e));
        }
    }

    private boolean d() {
        return Thread.currentThread().isInterrupted() || this.g;
    }

    private void e() {
        this.h = 100;
        a(this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f4366b.available();
            this.f4365a.a(j2);
            j = this.f4365a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = this.f4365a.read(bArr);
                if (read == -1) {
                    h();
                    e();
                    break;
                }
                synchronized (this.f4368d) {
                    if (!d()) {
                        this.f4366b.a(bArr, read);
                    } else {
                        return;
                    }
                }
                j2 += read;
                b(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private synchronized void g() throws ProxyCacheException {
        boolean z = (this.f == null || this.f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.g && !this.f4366b.Q() && !z) {
            b bVar = new b();
            this.f = new Thread(bVar, "Source reader for " + this.f4365a);
            this.f.start();
        }
    }

    private void h() throws ProxyCacheException {
        synchronized (this.f4368d) {
            if (!d() && this.f4366b.available() == this.f4365a.length()) {
                this.f4366b.S();
            }
        }
    }

    private void i() throws ProxyCacheException {
        synchronized (this.f4367c) {
            try {
                try {
                    this.f4367c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void a(int i2) {
    }

    public int a(byte[] bArr, long j, int i2) throws ProxyCacheException {
        p.a(bArr, j, i2);
        while (!this.f4366b.Q() && this.f4366b.available() < i2 + j && !this.g) {
            g();
            i();
            b();
        }
        int a2 = this.f4366b.a(bArr, j, i2);
        if (this.f4366b.Q() && this.h != 100) {
            this.h = 100;
            a(100);
        }
        return a2;
    }

    private void b(long j, long j2) {
        a(j, j2);
        synchronized (this.f4367c) {
            this.f4367c.notifyAll();
        }
    }

    public void a() {
        synchronized (this.f4368d) {
            try {
                this.g = true;
                if (this.f != null) {
                    this.f.interrupt();
                }
                this.f4366b.close();
            } catch (ProxyCacheException e) {
                a(e);
            }
        }
    }

    protected void a(long j, long j2) {
        boolean z = true;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i3 = i2 == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i3 != this.h;
        if (i2 < 0) {
            z = false;
        }
        if (z && z2) {
            a(i3);
        }
        this.h = i3;
    }

    protected final void a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            h.b("ProxyCache is interrupted");
        } else {
            h.a("ProxyCache error", th.getMessage());
        }
    }
}
