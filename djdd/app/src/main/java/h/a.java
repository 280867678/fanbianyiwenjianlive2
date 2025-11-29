package h;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: AsyncTimeout.java */
/* loaded from: classes.dex */
public class a extends z {

    /* renamed from: g  reason: collision with root package name */
    private static final int f12452g = 65536;

    /* renamed from: h  reason: collision with root package name */
    private static final long f12453h = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: i  reason: collision with root package name */
    private static final long f12454i = TimeUnit.MILLISECONDS.toNanos(f12453h);
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    static a f12455j;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12456d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private a f12457e;

    /* renamed from: f  reason: collision with root package name */
    private long f12458f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTimeout.java */
    /* renamed from: h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0339a implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f12459a;

        C0339a(x xVar) {
            this.f12459a = xVar;
        }

        @Override // h.x
        public z U() {
            return a.this;
        }

        @Override // h.x
        public void b(h.c cVar, long j2) throws IOException {
            b0.a(cVar.f12468b, 0L, j2);
            while (true) {
                long j3 = 0;
                if (j2 > 0) {
                    u uVar = cVar.f12467a;
                    while (true) {
                        if (j3 >= 65536) {
                            break;
                        }
                        j3 += uVar.f12543c - uVar.f12542b;
                        if (j3 >= j2) {
                            j3 = j2;
                            break;
                        }
                        uVar = uVar.f12546f;
                    }
                    boolean z = false;
                    a.this.g();
                    try {
                        try {
                            this.f12459a.b(cVar, j3);
                            j2 -= j3;
                            z = true;
                        } catch (IOException e2) {
                            throw a.this.a(e2);
                        }
                    } finally {
                        a.this.a(z);
                    }
                } else {
                    return;
                }
            }
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.g();
            try {
                try {
                    this.f12459a.close();
                    a.this.a(true);
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
            a.this.g();
            try {
                try {
                    this.f12459a.flush();
                    a.this.a(true);
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f12459a + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AsyncTimeout.java */
    /* loaded from: classes.dex */
    public class b implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y f12461a;

        b(y yVar) {
            this.f12461a = yVar;
        }

        @Override // h.y
        public z U() {
            return a.this;
        }

        @Override // h.y
        public long c(h.c cVar, long j2) throws IOException {
            a.this.g();
            try {
                try {
                    long c2 = this.f12461a.c(cVar, j2);
                    a.this.a(true);
                    return c2;
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                try {
                    this.f12461a.close();
                    a.this.a(true);
                } catch (IOException e2) {
                    throw a.this.a(e2);
                }
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f12461a + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.java */
    /* loaded from: classes.dex */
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
                java.lang.Class<h.a> r0 = h.a.class
                monitor-enter(r0)     // Catch: InterruptedException -> 0x0000
                h.a r1 = h.a.j()     // Catch: all -> 0x0019
                if (r1 != 0) goto L_0x000b
                monitor-exit(r0)     // Catch: all -> 0x0019
                goto L_0x0000
            L_0x000b:
                h.a r2 = h.a.f12455j     // Catch: all -> 0x0019
                if (r1 != r2) goto L_0x0014
                r1 = 0
                h.a.f12455j = r1     // Catch: all -> 0x0019
                monitor-exit(r0)     // Catch: all -> 0x0019
                return
            L_0x0014:
                monitor-exit(r0)     // Catch: all -> 0x0019
                r1.i()     // Catch: InterruptedException -> 0x0000
                goto L_0x0000
            L_0x0019:
                r1 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x0019
                goto L_0x001d
            L_0x001c:
                throw r1
            L_0x001d:
                goto L_0x001c
            */
            throw new UnsupportedOperationException("Method not decompiled: h.a.c.run():void");
        }
    }

    private static synchronized void a(a aVar, long j2, boolean z) {
        synchronized (a.class) {
            if (f12455j == null) {
                f12455j = new a();
                new c().start();
            }
            long nanoTime = System.nanoTime();
            if (j2 != 0 && z) {
                aVar.f12458f = Math.min(j2, aVar.c() - nanoTime) + nanoTime;
            } else if (j2 != 0) {
                aVar.f12458f = j2 + nanoTime;
            } else if (z) {
                aVar.f12458f = aVar.c();
            } else {
                throw new AssertionError();
            }
            long b2 = aVar.b(nanoTime);
            a aVar2 = f12455j;
            while (aVar2.f12457e != null && b2 >= aVar2.f12457e.b(nanoTime)) {
                aVar2 = aVar2.f12457e;
            }
            aVar.f12457e = aVar2.f12457e;
            aVar2.f12457e = aVar;
            if (aVar2 == f12455j) {
                a.class.notify();
            }
        }
    }

    private long b(long j2) {
        return this.f12458f - j2;
    }

    @Nullable
    static a j() throws InterruptedException {
        a aVar = f12455j.f12457e;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            a.class.wait(f12453h);
            if (f12455j.f12457e != null || System.nanoTime() - nanoTime < f12454i) {
                return null;
            }
            return f12455j;
        }
        long b2 = aVar.b(System.nanoTime());
        if (b2 > 0) {
            long j2 = b2 / 1000000;
            a.class.wait(j2, (int) (b2 - (1000000 * j2)));
            return null;
        }
        f12455j.f12457e = aVar.f12457e;
        aVar.f12457e = null;
        return aVar;
    }

    public final void g() {
        if (!this.f12456d) {
            long f2 = f();
            boolean d2 = d();
            if (f2 != 0 || d2) {
                this.f12456d = true;
                a(this, f2, d2);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final boolean h() {
        if (!this.f12456d) {
            return false;
        }
        this.f12456d = false;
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
            for (a aVar2 = f12455j; aVar2 != null; aVar2 = aVar2.f12457e) {
                if (aVar2.f12457e == aVar) {
                    aVar2.f12457e = aVar.f12457e;
                    aVar.f12457e = null;
                    return false;
                }
            }
            return true;
        }
    }

    public final x a(x xVar) {
        return new C0339a(xVar);
    }

    public final y a(y yVar) {
        return new b(yVar);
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
