package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: AsyncTimeout.java */
/* loaded from: classes2.dex */
public class a extends y {
    private static final int h = 65536;
    private static final long i = TimeUnit.SECONDS.toMillis(60);
    private static final long j = TimeUnit.MILLISECONDS.toNanos(i);
    @Nullable
    static a k;
    private boolean e;
    @Nullable
    private a f;
    private long g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTimeout.java */
    /* renamed from: okio.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0396a implements w {
        final /* synthetic */ w o0;

        C0396a(w wVar) {
            this.o0 = wVar;
        }

        @Override // okio.w
        public y a() {
            return a.this;
        }

        @Override // okio.w
        public void b(okio.c cVar, long j) throws IOException {
            a0.a(cVar.p0, 0L, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    t tVar = cVar.o0;
                    while (true) {
                        if (j2 >= 65536) {
                            break;
                        }
                        j2 += tVar.f10585c - tVar.f10584b;
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        tVar = tVar.f;
                    }
                    boolean z = false;
                    a.this.g();
                    try {
                        try {
                            this.o0.b(cVar, j2);
                            j -= j2;
                            z = true;
                        } catch (IOException e) {
                            throw a.this.a(e);
                        }
                    } finally {
                        a.this.a(z);
                    }
                } else {
                    return;
                }
            }
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.g();
            try {
                try {
                    this.o0.close();
                    a.this.a(true);
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
            a.this.g();
            try {
                try {
                    this.o0.flush();
                    a.this.a(true);
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.o0 + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTimeout.java */
    /* loaded from: classes2.dex */
    public class b implements x {
        final /* synthetic */ x o0;

        b(x xVar) {
            this.o0 = xVar;
        }

        @Override // okio.x
        public y a() {
            return a.this;
        }

        @Override // okio.x
        public long c(okio.c cVar, long j) throws IOException {
            a.this.g();
            try {
                try {
                    long c2 = this.o0.c(cVar, j);
                    a.this.a(true);
                    return c2;
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                try {
                    this.o0.close();
                    a.this.a(true);
                } catch (IOException e) {
                    throw a.this.a(e);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.o0 + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.java */
    /* loaded from: classes2.dex */
    public static final class c extends Thread {
        c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.i();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L_0x0000:
                java.lang.Class<okio.a> r0 = okio.a.class
                monitor-enter(r0)     // Catch: InterruptedException -> 0x0000
                okio.a r1 = okio.a.j()     // Catch: all -> 0x0019
                if (r1 != 0) goto L_0x000b
                monitor-exit(r0)     // Catch: all -> 0x0019
                goto L_0x0000
            L_0x000b:
                okio.a r2 = okio.a.k     // Catch: all -> 0x0019
                if (r1 != r2) goto L_0x0014
                r1 = 0
                okio.a.k = r1     // Catch: all -> 0x0019
                monitor-exit(r0)     // Catch: all -> 0x0019
                return
            L_0x0014:
                monitor-exit(r0)     // Catch: all -> 0x0019
                r1.i()     // Catch: InterruptedException -> 0x0000
                goto L_0x0000
            L_0x0019:
                r1 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x0019
                throw r1     // Catch: InterruptedException -> 0x0000
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.a.c.run():void");
        }
    }

    private static synchronized void a(a aVar, long j2, boolean z) {
        synchronized (a.class) {
            if (k == null) {
                k = new a();
                new c().start();
            }
            long nanoTime = System.nanoTime();
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0 && z) {
                aVar.g = Math.min(j2, aVar.c() - nanoTime) + nanoTime;
            } else if (i2 != 0) {
                aVar.g = j2 + nanoTime;
            } else if (z) {
                aVar.g = aVar.c();
            } else {
                throw new AssertionError();
            }
            long b2 = aVar.b(nanoTime);
            a aVar2 = k;
            while (aVar2.f != null && b2 >= aVar2.f.b(nanoTime)) {
                aVar2 = aVar2.f;
            }
            aVar.f = aVar2.f;
            aVar2.f = aVar;
            if (aVar2 == k) {
                a.class.notify();
            }
        }
    }

    private long b(long j2) {
        return this.g - j2;
    }

    @Nullable
    static a j() throws InterruptedException {
        a aVar = k.f;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            a.class.wait(i);
            if (k.f != null || System.nanoTime() - nanoTime < j) {
                return null;
            }
            return k;
        }
        long b2 = aVar.b(System.nanoTime());
        if (b2 > 0) {
            long j2 = b2 / 1000000;
            a.class.wait(j2, (int) (b2 - (1000000 * j2)));
            return null;
        }
        k.f = aVar.f;
        aVar.f = null;
        return aVar;
    }

    public final void g() {
        if (!this.e) {
            long f = f();
            boolean d2 = d();
            if (f != 0 || d2) {
                this.e = true;
                a(this, f, d2);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final boolean h() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }

    protected void i() {
    }

    protected IOException b(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private static synchronized boolean a(a aVar) {
        synchronized (a.class) {
            for (a aVar2 = k; aVar2 != null; aVar2 = aVar2.f) {
                if (aVar2.f == aVar) {
                    aVar2.f = aVar.f;
                    aVar.f = null;
                    return false;
                }
            }
            return true;
        }
    }

    public final w a(w wVar) {
        return new C0396a(wVar);
    }

    public final x a(x xVar) {
        return new b(xVar);
    }

    final void a(boolean z) throws IOException {
        if (h() && z) {
            throw b((IOException) null);
        }
    }

    final IOException a(IOException iOException) throws IOException {
        return !h() ? iOException : b(iOException);
    }
}
