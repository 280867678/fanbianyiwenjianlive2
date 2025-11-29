package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class AsyncTimeout extends Timeout {

    /* renamed from: e */
    public static final long f42163e = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: f */
    public static final long f42164f = TimeUnit.MILLISECONDS.toNanos(f42163e);

    /* renamed from: g */
    public static AsyncTimeout f42165g;

    /* renamed from: h */
    public boolean f42166h;

    /* renamed from: i */
    public AsyncTimeout f42167i;

    /* renamed from: j */
    public long f42168j;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class Watchdog extends Thread {
        public Watchdog() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.mo2492j();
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
                java.lang.Class<okio.AsyncTimeout> r0 = okio.AsyncTimeout.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                okio.AsyncTimeout r1 = okio.AsyncTimeout.m2559g()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                okio.AsyncTimeout r2 = okio.AsyncTimeout.f42165g     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                okio.AsyncTimeout.f42165g = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.mo2492j()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout.Watchdog.run():void");
        }
    }

    /* renamed from: a */
    public static synchronized void m2564a(AsyncTimeout asyncTimeout, long j, boolean z) {
        synchronized (AsyncTimeout.class) {
            if (f42165g == null) {
                f42165g = new AsyncTimeout();
                new Watchdog().start();
            }
            long nanoTime = System.nanoTime();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i != 0 && z) {
                asyncTimeout.f42168j = Math.min(j, asyncTimeout.mo2423c() - nanoTime) + nanoTime;
            } else if (i != 0) {
                asyncTimeout.f42168j = j + nanoTime;
            } else if (z) {
                asyncTimeout.f42168j = asyncTimeout.mo2423c();
            } else {
                throw new AssertionError();
            }
            long b = asyncTimeout.m2560b(nanoTime);
            AsyncTimeout asyncTimeout2 = f42165g;
            while (asyncTimeout2.f42167i != null && b >= asyncTimeout2.f42167i.m2560b(nanoTime)) {
                asyncTimeout2 = asyncTimeout2.f42167i;
            }
            asyncTimeout.f42167i = asyncTimeout2.f42167i;
            asyncTimeout2.f42167i = asyncTimeout;
            if (asyncTimeout2 == f42165g) {
                AsyncTimeout.class.notify();
            }
        }
    }

    /* renamed from: g */
    public static AsyncTimeout m2559g() throws InterruptedException {
        AsyncTimeout asyncTimeout = f42165g.f42167i;
        if (asyncTimeout == null) {
            long nanoTime = System.nanoTime();
            AsyncTimeout.class.wait(f42163e);
            if (f42165g.f42167i != null || System.nanoTime() - nanoTime < f42164f) {
                return null;
            }
            return f42165g;
        }
        long b = asyncTimeout.m2560b(System.nanoTime());
        if (b > 0) {
            long j = b / 1000000;
            AsyncTimeout.class.wait(j, (int) (b - (1000000 * j)));
            return null;
        }
        f42165g.f42167i = asyncTimeout.f42167i;
        asyncTimeout.f42167i = null;
        return asyncTimeout;
    }

    /* renamed from: b */
    public final long m2560b(long j) {
        return this.f42168j - j;
    }

    /* renamed from: h */
    public final void m2558h() {
        if (!this.f42166h) {
            long f = mo2421f();
            boolean d = mo2422d();
            if (f != 0 || d) {
                this.f42166h = true;
                m2564a(this, f, d);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: i */
    public final boolean m2557i() {
        if (!this.f42166h) {
            return false;
        }
        this.f42166h = false;
        return m2565a(this);
    }

    /* renamed from: j */
    public void mo2492j() {
    }

    /* renamed from: b */
    public IOException mo2493b(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: a */
    public static synchronized boolean m2565a(AsyncTimeout asyncTimeout) {
        synchronized (AsyncTimeout.class) {
            for (AsyncTimeout asyncTimeout2 = f42165g; asyncTimeout2 != null; asyncTimeout2 = asyncTimeout2.f42167i) {
                if (asyncTimeout2.f42167i == asyncTimeout) {
                    asyncTimeout2.f42167i = asyncTimeout.f42167i;
                    asyncTimeout.f42167i = null;
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    public final Sink m2563a(final Sink sink) {
        return new Sink() { // from class: okio.AsyncTimeout.1
            @Override // okio.Sink
            /* renamed from: b */
            public void mo2430b(Buffer buffer, long j) throws IOException {
                Util.m2416a(buffer.f42175c, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j > 0) {
                        Segment segment = buffer.f42174b;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += segment.f42245c - segment.f42244b;
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            segment = segment.f42248f;
                        }
                        boolean z = false;
                        AsyncTimeout.this.m2558h();
                        try {
                            try {
                                sink.mo2430b(buffer, j2);
                                j -= j2;
                                z = true;
                            } catch (IOException e) {
                                throw AsyncTimeout.this.m2566a(e);
                            }
                        } finally {
                            AsyncTimeout.this.m2561a(z);
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                AsyncTimeout.this.m2558h();
                try {
                    try {
                        sink.close();
                        AsyncTimeout.this.m2561a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m2566a(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m2561a(false);
                    throw th;
                }
            }

            @Override // okio.Sink, java.io.Flushable
            public void flush() throws IOException {
                AsyncTimeout.this.m2558h();
                try {
                    try {
                        sink.flush();
                        AsyncTimeout.this.m2561a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m2566a(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m2561a(false);
                    throw th;
                }
            }

            @Override // okio.Sink
            /* renamed from: l */
            public Timeout mo2429l() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + sink + ")";
            }
        };
    }

    /* renamed from: a */
    public final Source m2562a(final Source source) {
        return new Source() { // from class: okio.AsyncTimeout.2
            @Override // okio.Source
            /* renamed from: c */
            public long mo225c(Buffer buffer, long j) throws IOException {
                AsyncTimeout.this.m2558h();
                try {
                    try {
                        long c = source.mo225c(buffer, j);
                        AsyncTimeout.this.m2561a(true);
                        return c;
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m2566a(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m2561a(false);
                    throw th;
                }
            }

            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                AsyncTimeout.this.m2558h();
                try {
                    try {
                        source.close();
                        AsyncTimeout.this.m2561a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m2566a(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m2561a(false);
                    throw th;
                }
            }

            @Override // okio.Source
            /* renamed from: l */
            public Timeout mo2428l() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + source + ")";
            }
        };
    }

    /* renamed from: a */
    public final void m2561a(boolean z) throws IOException {
        if (m2557i() && z) {
            throw mo2493b((IOException) null);
        }
    }

    /* renamed from: a */
    public final IOException m2566a(IOException iOException) throws IOException {
        return !m2557i() ? iOException : mo2493b(iOException);
    }
}
