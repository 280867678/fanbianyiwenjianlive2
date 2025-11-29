package com.kwad.sdk.core.videocache;

import com.kwad.sdk.utils.aj;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final l f3492a;

    /* renamed from: b  reason: collision with root package name */
    private final com.kwad.sdk.core.videocache.a f3493b;
    private volatile Thread f;
    private volatile boolean g;
    private final Object c = new Object();
    private final Object d = new Object();
    private volatile int h = -1;
    private final AtomicInteger e = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(j jVar, byte b2) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            j.this.e();
        }
    }

    public j(l lVar, com.kwad.sdk.core.videocache.a aVar) {
        this.f3492a = (l) aj.a(lVar);
        this.f3493b = (com.kwad.sdk.core.videocache.a) aj.a(aVar);
    }

    private void a(long j, long j2) {
        b(j, j2);
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    private static void a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            com.kwad.sdk.core.d.b.a("ProxyCache", "ProxyCache is interrupted");
        } else {
            com.kwad.sdk.core.d.b.e("ProxyCache", "ProxyCache error");
        }
    }

    private void b() {
        int i = this.e.get();
        if (i <= 0) {
            return;
        }
        this.e.set(0);
        throw new ProxyCacheException("Error reading source " + i + " times");
    }

    private void b(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.h;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            a(i2);
        }
        this.h = i2;
    }

    private synchronized void c() {
        boolean z = (this.f == null || this.f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.g && !this.f3493b.d() && !z) {
            a aVar = new a(this, (byte) 0);
            this.f = new Thread(aVar, "Source reader for " + this.f3492a);
            this.f.start();
        }
    }

    private void d() {
        synchronized (this.c) {
            try {
                try {
                    this.c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
        r2 = r2 + r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.f3493b.a();
            this.f3492a.a(j2);
            j = this.f3492a.a();
            byte[] bArr = new byte[8192];
            while (true) {
                int a2 = this.f3492a.a(bArr);
                if (a2 == -1) {
                    g();
                    f();
                    break;
                }
                synchronized (this.d) {
                    if (!h()) {
                        this.f3493b.a(bArr, a2);
                    }
                }
                break;
                a(j2, j);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private void f() {
        this.h = 100;
        a(this.h);
    }

    private void g() {
        synchronized (this.d) {
            if (!h() && this.f3493b.a() == this.f3492a.a()) {
                this.f3493b.c();
            }
        }
    }

    private boolean h() {
        return Thread.currentThread().isInterrupted() || this.g;
    }

    private void i() {
        try {
            this.f3492a.b();
        } catch (ProxyCacheException e) {
            a(new ProxyCacheException("Error closing source " + this.f3492a, e));
        }
    }

    public final int a(byte[] bArr, long j, int i) {
        k.a(bArr, j, 8192);
        while (!this.f3493b.d() && this.f3493b.a() < 8192 + j && !this.g) {
            c();
            d();
            b();
        }
        int a2 = this.f3493b.a(bArr, j, 8192);
        if (this.f3493b.d() && this.h != 100) {
            this.h = 100;
            a(100);
        }
        return a2;
    }

    public final void a() {
        synchronized (this.d) {
            com.kwad.sdk.core.d.b.a("ProxyCache", "Shutdown proxy for " + this.f3492a);
            try {
                this.g = true;
                if (this.f != null) {
                    this.f.interrupt();
                }
                this.f3493b.b();
            } catch (ProxyCacheException e) {
                a(e);
            }
        }
    }

    protected void a(int i) {
    }
}
