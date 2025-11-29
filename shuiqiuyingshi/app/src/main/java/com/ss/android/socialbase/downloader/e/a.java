package com.ss.android.socialbase.downloader.e;

import android.os.Process;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.f.p;
import com.ss.android.socialbase.downloader.i.f;
import java.io.InputStream;
import java.util.concurrent.Future;

/* compiled from: AsyncStreamReader.java */
/* loaded from: classes6.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f4651a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4652b;
    private final int c;
    private com.ss.android.socialbase.downloader.f.a f;
    private com.ss.android.socialbase.downloader.f.a g;
    private com.ss.android.socialbase.downloader.f.a h;
    private com.ss.android.socialbase.downloader.f.a i;
    private com.ss.android.socialbase.downloader.f.a j;
    private com.ss.android.socialbase.downloader.f.a k;
    private volatile boolean l;
    private volatile boolean m;
    private volatile Throwable n;
    private volatile Future o;
    private int p;
    private final Object d = new Object();
    private final Object e = new Object();
    private final Runnable q = new Runnable() { // from class: com.ss.android.socialbase.downloader.e.a.1
        @Override // java.lang.Runnable
        public void run() {
            com.ss.android.socialbase.downloader.f.a d;
            Process.setThreadPriority(10);
            do {
                try {
                    d = a.this.d();
                    d.c = a.this.f4651a.read(d.f4663a);
                    a.this.c(d);
                } catch (Throwable th) {
                    try {
                        a.this.n = th;
                        th.printStackTrace();
                        synchronized (a.this.e) {
                            a.this.m = true;
                            a.this.e.notify();
                            f.a(a.this.f4651a);
                            return;
                        }
                    } catch (Throwable th2) {
                        synchronized (a.this.e) {
                            a.this.m = true;
                            a.this.e.notify();
                            f.a(a.this.f4651a);
                            throw th2;
                        }
                    }
                }
            } while (d.c != -1);
            synchronized (a.this.e) {
                a.this.m = true;
                a.this.e.notify();
            }
            f.a(a.this.f4651a);
        }
    };

    public a(InputStream inputStream, int i, int i2) throws Throwable {
        this.f4651a = inputStream;
        this.f4652b = i;
        if (i2 < 1) {
            i2 = 1;
        } else if (i2 > 64) {
            i2 = 64;
        }
        this.c = i2;
        c();
    }

    @Override // com.ss.android.socialbase.downloader.e.b
    public com.ss.android.socialbase.downloader.f.a a() throws BaseException, InterruptedException {
        return e();
    }

    @Override // com.ss.android.socialbase.downloader.e.b
    public void a(com.ss.android.socialbase.downloader.f.a aVar) {
        b(aVar);
    }

    @Override // com.ss.android.socialbase.downloader.e.b
    public void b() {
        synchronized (this.d) {
            this.l = true;
            this.d.notify();
        }
        Future future = this.o;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable unused) {
            }
            this.o = null;
        }
    }

    private void c() throws Throwable {
        this.o = com.ss.android.socialbase.downloader.downloader.c.q().submit(this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ss.android.socialbase.downloader.f.a d() throws p, InterruptedException {
        int i;
        com.ss.android.socialbase.downloader.f.a aVar = this.h;
        if (aVar != null) {
            if (this.l) {
                throw new p("");
            }
            this.h = aVar.d;
            aVar.d = null;
            return aVar;
        }
        synchronized (this.d) {
            if (this.l) {
                throw new p("");
            }
            com.ss.android.socialbase.downloader.f.a aVar2 = this.f;
            if (aVar2 == null && (i = this.p) < this.c) {
                this.p = i + 1;
                return new com.ss.android.socialbase.downloader.f.a(this.f4652b);
            }
            while (aVar2 == null) {
                this.d.wait();
                if (this.l) {
                    throw new p("");
                }
                aVar2 = this.f;
            }
            this.h = aVar2.d;
            this.g = null;
            this.f = null;
            aVar2.d = null;
            return aVar2;
        }
    }

    private void b(com.ss.android.socialbase.downloader.f.a aVar) {
        synchronized (this.d) {
            com.ss.android.socialbase.downloader.f.a aVar2 = this.g;
            if (aVar2 == null) {
                this.g = aVar;
                this.f = aVar;
                this.d.notify();
            } else {
                aVar2.d = aVar;
                this.g = aVar;
            }
        }
    }

    private com.ss.android.socialbase.downloader.f.a e() throws BaseException, InterruptedException {
        com.ss.android.socialbase.downloader.f.a aVar;
        com.ss.android.socialbase.downloader.f.a aVar2 = this.k;
        if (aVar2 != null) {
            this.k = aVar2.d;
            aVar2.d = null;
            return aVar2;
        }
        synchronized (this.e) {
            aVar = this.i;
            if (aVar == null) {
                do {
                    if (this.m) {
                        f();
                    }
                    this.e.wait();
                    aVar = this.i;
                } while (aVar == null);
                this.k = aVar.d;
                this.j = null;
                this.i = null;
                aVar.d = null;
            } else {
                this.k = aVar.d;
                this.j = null;
                this.i = null;
                aVar.d = null;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.ss.android.socialbase.downloader.f.a aVar) {
        synchronized (this.e) {
            com.ss.android.socialbase.downloader.f.a aVar2 = this.j;
            if (aVar2 == null) {
                this.j = aVar;
                this.i = aVar;
                this.e.notify();
            } else {
                aVar2.d = aVar;
                this.j = aVar;
            }
        }
    }

    private void f() throws BaseException {
        Throwable th = this.n;
        if (th != null) {
            if (th instanceof p) {
                throw new BaseException(1068, "async reader closed!");
            }
            f.a(th, "async_read");
        }
        throw new BaseException(1069, "async reader terminated!");
    }
}
