package com.gg.ssp.video.a;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
/* compiled from: ProxyCache */
public class t {
    public static final String b = "t";
    private final y a;
    protected volatile boolean c;
    private final a d;
    private final Object e = new Object();
    private final Object f = new Object();
    private final AtomicInteger g;
    private volatile Thread h;
    private volatile int i = -1;

    /* access modifiers changed from: protected */
    public void a(int i2) {
    }

    public t(y yVar, a aVar) {
        this.a = (y) s.a(yVar);
        this.d = (a) s.a(aVar);
        this.g = new AtomicInteger();
    }

    public int a(byte[] bArr, long j, int i2) {
        x.a(bArr, j, i2);
        while (!this.d.d() && this.d.a() < ((long) i2) + j && !this.c) {
            c();
            d();
            a();
        }
        int a2 = this.d.a(bArr, j, i2);
        if (this.d.d() && this.i != 100) {
            this.i = 100;
            a(100);
        }
        return a2;
    }

    private void a() {
        int i2 = this.g.get();
        if (i2 >= 1) {
            this.g.set(0);
            throw new w("Error reading source " + i2 + " times");
        }
    }

    public void a(boolean z) {
        this.c = z;
    }

    public void b() {
        synchronized (this.f) {
            String str = b;
            Log.i(str, "Shutdown proxy for " + this.a);
            try {
                this.c = true;
                if (this.h != null) {
                    this.h.interrupt();
                }
                this.d.b();
            } catch (w e2) {
                a(e2);
            }
        }
    }

    private synchronized void c() {
        boolean z = (this.h == null || this.h.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.c && !this.d.d() && !z) {
            v vVar = new v(this);
            this.h = new Thread(vVar, "Source reader for " + this.a);
            this.h.start();
        }
    }

    private void d() {
        synchronized (this.e) {
            try {
                this.e.wait(100);
            } catch (InterruptedException e2) {
                throw new w("Waiting source data is interrupted!", e2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b(long j, long j2) {
        a(j, j2);
        synchronized (this.e) {
            this.e.notifyAll();
        }
    }

    /* access modifiers changed from: protected */
    public void a(long j, long j2) {
        boolean z = true;
        int i2 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1)) == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.i;
        if (j2 < 0) {
            z = false;
        }
        if (z && z2) {
            a(i2);
        }
        this.i = i2;
    }

    /* access modifiers changed from: private */
    public void e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.d.a();
            this.a.a(j2);
            j = this.a.a();
            byte[] bArr = new byte[8192];
            while (true) {
                int a2 = this.a.a(bArr);
                if (a2 == -1) {
                    g();
                    f();
                    break;
                }
                synchronized (this.f) {
                    if (h()) {
                        i();
                        b(j2, j);
                        return;
                    }
                    this.d.a(bArr, a2);
                }
                j2 += (long) a2;
                b(j2, j);
            }
        } catch (Throwable th) {
            i();
            b(0, -1);
            throw th;
        }
        i();
        b(j2, j);
    }

    private void f() {
        this.i = 100;
        a(this.i);
    }

    private void g() {
        synchronized (this.f) {
            if (!h() && this.d.a() == this.a.a()) {
                this.d.c();
            }
        }
    }

    private boolean h() {
        return Thread.currentThread().isInterrupted() || this.c;
    }

    private void i() {
        try {
            Log.i(b, "close sources!");
            this.a.b();
        } catch (w e2) {
            a(new w("Error closing source " + this.a, e2));
        }
    }

    /* access modifiers changed from: protected */
    public final void a(Throwable th) {
        if (th instanceof o) {
            Log.i(b, "ProxyCache is interrupted");
        } else {
            Log.e(b, "ProxyCache error", th);
        }
    }
}
