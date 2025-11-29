package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okio.a */
/* loaded from: classes3.dex */
public class C20167a extends C20205x {

    /* renamed from: a */
    private static final int f62377a = 65536;
    @Nullable

    /* renamed from: b */
    static C20167a f62378b;

    /* renamed from: d */
    private static final long f62379d = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: e */
    private static final long f62380e = TimeUnit.MILLISECONDS.toNanos(f62379d);

    /* renamed from: f */
    private boolean f62381f;
    @Nullable

    /* renamed from: g */
    private C20167a f62382g;

    /* renamed from: h */
    private long f62383h;

    /* renamed from: a */
    protected void mo7395a() {
    }

    /* renamed from: c */
    public final void m7501c() {
        if (!this.f62381f) {
            long D_ = mo7314D_();
            boolean E_ = mo7313E_();
            if (D_ != 0 || E_) {
                this.f62381f = true;
                m7507a(this, D_, E_);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: a */
    private static synchronized void m7507a(C20167a aVar, long j, boolean z) {
        synchronized (C20167a.class) {
            if (f62378b == null) {
                f62378b = new C20167a();
                new C20170a().start();
            }
            long nanoTime = System.nanoTime();
            if (j != 0 && z) {
                aVar.f62383h = Math.min(j, aVar.mo7309d() - nanoTime) + nanoTime;
            } else if (j != 0) {
                aVar.f62383h = j + nanoTime;
            } else if (z) {
                aVar.f62383h = aVar.mo7309d();
            } else {
                throw new AssertionError();
            }
            long b = aVar.m7503b(nanoTime);
            C20167a aVar2 = f62378b;
            while (aVar2.f62382g != null && b >= aVar2.f62382g.m7503b(nanoTime)) {
                aVar2 = aVar2.f62382g;
            }
            aVar.f62382g = aVar2.f62382g;
            aVar2.f62382g = aVar;
            if (aVar2 == f62378b) {
                C20167a.class.notify();
            }
        }
    }

    /* renamed from: C_ */
    public final boolean m7509C_() {
        if (!this.f62381f) {
            return false;
        }
        this.f62381f = false;
        return m7508a(this);
    }

    /* renamed from: a */
    private static synchronized boolean m7508a(C20167a aVar) {
        synchronized (C20167a.class) {
            for (C20167a aVar2 = f62378b; aVar2 != null; aVar2 = aVar2.f62382g) {
                if (aVar2.f62382g == aVar) {
                    aVar2.f62382g = aVar.f62382g;
                    aVar.f62382g = null;
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: b */
    private long m7503b(long j) {
        return this.f62383h - j;
    }

    /* renamed from: a */
    public final AbstractC20203v m7506a(final AbstractC20203v vVar) {
        return new AbstractC20203v() { // from class: okio.a.1
            @Override // okio.AbstractC20203v
            public void write(C20173c cVar, long j) throws IOException {
                C20208z.m7300a(cVar.f62393c, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j > 0) {
                        C20201t tVar = cVar.f62392b;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += tVar.f62464e - tVar.f62463d;
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            tVar = tVar.f62467h;
                        }
                        boolean z = false;
                        C20167a.this.m7501c();
                        try {
                            try {
                                vVar.write(cVar, j2);
                                j -= j2;
                                z = true;
                            } catch (IOException e) {
                                throw C20167a.this.m7502b(e);
                            }
                        } finally {
                            C20167a.this.m7504a(z);
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // okio.AbstractC20203v, java.io.Flushable
            public void flush() throws IOException {
                C20167a.this.m7501c();
                try {
                    try {
                        vVar.flush();
                        C20167a.this.m7504a(true);
                    } catch (IOException e) {
                        throw C20167a.this.m7502b(e);
                    }
                } catch (Throwable th) {
                    C20167a.this.m7504a(false);
                    throw th;
                }
            }

            @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C20167a.this.m7501c();
                try {
                    try {
                        vVar.close();
                        C20167a.this.m7504a(true);
                    } catch (IOException e) {
                        throw C20167a.this.m7502b(e);
                    }
                } catch (Throwable th) {
                    C20167a.this.m7504a(false);
                    throw th;
                }
            }

            @Override // okio.AbstractC20203v
            public C20205x timeout() {
                return C20167a.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + vVar + ")";
            }
        };
    }

    /* renamed from: a */
    public final AbstractC20204w m7505a(final AbstractC20204w wVar) {
        return new AbstractC20204w() { // from class: okio.a.2
            @Override // okio.AbstractC20204w
            /* renamed from: b */
            public long mo345b(C20173c cVar, long j) throws IOException {
                C20167a.this.m7501c();
                try {
                    try {
                        long b = wVar.mo345b(cVar, j);
                        C20167a.this.m7504a(true);
                        return b;
                    } catch (IOException e) {
                        throw C20167a.this.m7502b(e);
                    }
                } catch (Throwable th) {
                    C20167a.this.m7504a(false);
                    throw th;
                }
            }

            @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    try {
                        wVar.close();
                        C20167a.this.m7504a(true);
                    } catch (IOException e) {
                        throw C20167a.this.m7502b(e);
                    }
                } catch (Throwable th) {
                    C20167a.this.m7504a(false);
                    throw th;
                }
            }

            @Override // okio.AbstractC20204w
            public C20205x timeout() {
                return C20167a.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + wVar + ")";
            }
        };
    }

    /* renamed from: a */
    final void m7504a(boolean z) throws IOException {
        if (m7509C_() && z) {
            throw mo7394a((IOException) null);
        }
    }

    /* renamed from: b */
    final IOException m7502b(IOException iOException) throws IOException {
        return !m7509C_() ? iOException : mo7394a(iOException);
    }

    /* renamed from: a */
    protected IOException mo7394a(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okio.a$a */
    /* loaded from: classes.dex */
    public static final class C20170a extends Thread {
        C20170a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.mo7395a();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<okio.a> r0 = okio.C20167a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                okio.a r1 = okio.C20167a.m7500e()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                okio.a r2 = okio.C20167a.f62378b     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                okio.C20167a.f62378b = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.mo7395a()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L1d
            L1c:
                throw r1
            L1d:
                goto L1c
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.C20167a.C20170a.run():void");
        }
    }

    @Nullable
    /* renamed from: e */
    static C20167a m7500e() throws InterruptedException {
        C20167a aVar = f62378b.f62382g;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            C20167a.class.wait(f62379d);
            if (f62378b.f62382g != null || System.nanoTime() - nanoTime < f62380e) {
                return null;
            }
            return f62378b;
        }
        long b = aVar.m7503b(System.nanoTime());
        if (b > 0) {
            long j = b / 1000000;
            C20167a.class.wait(j, (int) (b - (1000000 * j)));
            return null;
        }
        f62378b.f62382g = aVar.f62382g;
        aVar.f62382g = null;
        return aVar;
    }
}
