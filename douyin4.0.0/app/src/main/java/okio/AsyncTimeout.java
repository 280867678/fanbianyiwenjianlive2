package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okio.a */
/* loaded from: classes2.dex */
public class AsyncTimeout extends C7608y {

    /* renamed from: a */
    private static final int f37426a = 65536;
    @Nullable

    /* renamed from: b */
    static AsyncTimeout f37427b;

    /* renamed from: d */
    private static final long f37428d = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: e */
    private static final long f37429e = TimeUnit.MILLISECONDS.toNanos(f37428d);

    /* renamed from: f */
    private boolean f37430f;
    @Nullable

    /* renamed from: g */
    private AsyncTimeout f37431g;

    /* renamed from: h */
    private long f37432h;

    /* renamed from: a */
    protected void mo701a() {
    }

    /* renamed from: c */
    public final void m815c() {
        if (!this.f37430f) {
            long ax_ = ax_();
            boolean av_ = av_();
            if (ax_ != 0 || av_) {
                this.f37430f = true;
                m821a(this, ax_, av_);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: a */
    private static synchronized void m821a(AsyncTimeout aVar, long j, boolean z) {
        synchronized (AsyncTimeout.class) {
            if (f37427b == null) {
                f37427b = new AsyncTimeout();
                new C7590a().start();
            }
            long nanoTime = System.nanoTime();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i != 0 && z) {
                aVar.f37432h = Math.min(j, aVar.mo610d() - nanoTime) + nanoTime;
            } else if (i != 0) {
                aVar.f37432h = j + nanoTime;
            } else if (z) {
                aVar.f37432h = aVar.mo610d();
            } else {
                throw new AssertionError();
            }
            long b = aVar.m817b(nanoTime);
            AsyncTimeout aVar2 = f37427b;
            while (aVar2.f37431g != null && b >= aVar2.f37431g.m817b(nanoTime)) {
                aVar2 = aVar2.f37431g;
            }
            aVar.f37431g = aVar2.f37431g;
            aVar2.f37431g = aVar;
            if (aVar2 == f37427b) {
                AsyncTimeout.class.notify();
            }
        }
    }

    public final boolean au_() {
        if (!this.f37430f) {
            return false;
        }
        this.f37430f = false;
        return m822a(this);
    }

    /* renamed from: a */
    private static synchronized boolean m822a(AsyncTimeout aVar) {
        synchronized (AsyncTimeout.class) {
            for (AsyncTimeout aVar2 = f37427b; aVar2 != null; aVar2 = aVar2.f37431g) {
                if (aVar2.f37431g == aVar) {
                    aVar2.f37431g = aVar.f37431g;
                    aVar.f37431g = null;
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: b */
    private long m817b(long j) {
        return this.f37432h - j;
    }

    /* renamed from: a */
    public final Sink m820a(final Sink wVar) {
        return new Sink() { // from class: okio.a.1
            @Override // okio.Sink
            /* renamed from: a_ */
            public void mo615a_(C7593c cVar, long j) throws IOException {
                C7591aa.m811a(cVar.f37443c, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j > 0) {
                        C7606t tVar = cVar.f37442b;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += tVar.f37515e - tVar.f37514d;
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            tVar = tVar.f37518h;
                        }
                        boolean z = false;
                        AsyncTimeout.this.m815c();
                        try {
                            try {
                                wVar.mo615a_(cVar, j2);
                                j -= j2;
                                z = true;
                            } catch (IOException e) {
                                throw AsyncTimeout.this.m816b(e);
                            }
                        } finally {
                            AsyncTimeout.this.m818a(z);
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // okio.Sink, java.io.Flushable
            public void flush() throws IOException {
                AsyncTimeout.this.m815c();
                try {
                    try {
                        wVar.flush();
                        AsyncTimeout.this.m818a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m816b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m818a(false);
                    throw th;
                }
            }

            @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                AsyncTimeout.this.m815c();
                try {
                    try {
                        wVar.close();
                        AsyncTimeout.this.m818a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m816b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m818a(false);
                    throw th;
                }
            }

            @Override // okio.Sink
            /* renamed from: a */
            public C7608y mo616a() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + wVar + ")";
            }
        };
    }

    /* renamed from: a */
    public final AbstractC7607x m819a(final AbstractC7607x xVar) {
        return new AbstractC7607x() { // from class: okio.a.2
            @Override // okio.AbstractC7607x
            /* renamed from: a */
            public long mo613a(C7593c cVar, long j) throws IOException {
                AsyncTimeout.this.m815c();
                try {
                    try {
                        long a = xVar.mo613a(cVar, j);
                        AsyncTimeout.this.m818a(true);
                        return a;
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m816b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m818a(false);
                    throw th;
                }
            }

            @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    try {
                        xVar.close();
                        AsyncTimeout.this.m818a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m816b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m818a(false);
                    throw th;
                }
            }

            @Override // okio.AbstractC7607x
            /* renamed from: a */
            public C7608y mo614a() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + xVar + ")";
            }
        };
    }

    /* renamed from: a */
    final void m818a(boolean z) throws IOException {
        if (au_() && z) {
            throw mo700a((IOException) null);
        }
    }

    /* renamed from: b */
    final IOException m816b(IOException iOException) throws IOException {
        return !au_() ? iOException : mo700a(iOException);
    }

    /* renamed from: a */
    protected IOException mo700a(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.java */
    /* renamed from: okio.a$a */
    /* loaded from: classes2.dex */
    public static final class C7590a extends Thread {
        C7590a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.mo701a();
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
                java.lang.Class<okio.a> r0 = okio.AsyncTimeout.class
                monitor-enter(r0)     // Catch: InterruptedException -> 0x0000
                okio.a r1 = okio.AsyncTimeout.m814e()     // Catch: all -> 0x0019
                if (r1 != 0) goto L_0x000b
                monitor-exit(r0)     // Catch: all -> 0x0019
                goto L_0x0000
            L_0x000b:
                okio.a r2 = okio.AsyncTimeout.f37427b     // Catch: all -> 0x0019
                if (r1 != r2) goto L_0x0014
                r1 = 0
                okio.AsyncTimeout.f37427b = r1     // Catch: all -> 0x0019
                monitor-exit(r0)     // Catch: all -> 0x0019
                return
            L_0x0014:
                monitor-exit(r0)     // Catch: all -> 0x0019
                r1.mo701a()     // Catch: InterruptedException -> 0x0000
                goto L_0x0000
            L_0x0019:
                r1 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x0019
                throw r1     // Catch: InterruptedException -> 0x0000
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout.C7590a.run():void");
        }
    }

    @Nullable
    /* renamed from: e */
    static AsyncTimeout m814e() throws InterruptedException {
        AsyncTimeout aVar = f37427b.f37431g;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            AsyncTimeout.class.wait(f37428d);
            if (f37427b.f37431g != null || System.nanoTime() - nanoTime < f37429e) {
                return null;
            }
            return f37427b;
        }
        long b = aVar.m817b(System.nanoTime());
        if (b > 0) {
            long j = b / 1000000;
            AsyncTimeout.class.wait(j, (int) (b - (1000000 * j)));
            return null;
        }
        f37427b.f37431g = aVar.f37431g;
        aVar.f37431g = null;
        return aVar;
    }
}
