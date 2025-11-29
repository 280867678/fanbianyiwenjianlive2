package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: okio.a */
/* loaded from: classes2.dex */
public class AsyncTimeout extends C6540y {

    /* renamed from: a */
    private static final int f33908a = 65536;
    @Nullable

    /* renamed from: b */
    static AsyncTimeout f33909b;

    /* renamed from: d */
    private static final long f33910d = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: e */
    private static final long f33911e = TimeUnit.MILLISECONDS.toNanos(f33910d);

    /* renamed from: f */
    private boolean f33912f;
    @Nullable

    /* renamed from: g */
    private AsyncTimeout f33913g;

    /* renamed from: h */
    private long f33914h;

    /* renamed from: a */
    protected void mo701a() {
    }

    /* renamed from: c */
    public final void m815c() {
        if (!this.f33912f) {
            long av_ = av_();
            boolean at_ = at_();
            if (av_ != 0 || at_) {
                this.f33912f = true;
                m821a(this, av_, at_);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: a */
    private static synchronized void m821a(AsyncTimeout aVar, long j, boolean z) {
        synchronized (AsyncTimeout.class) {
            if (f33909b == null) {
                f33909b = new AsyncTimeout();
                new C6522a().start();
            }
            long nanoTime = System.nanoTime();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i != 0 && z) {
                aVar.f33914h = Math.min(j, aVar.mo610d() - nanoTime) + nanoTime;
            } else if (i != 0) {
                aVar.f33914h = j + nanoTime;
            } else if (z) {
                aVar.f33914h = aVar.mo610d();
            } else {
                throw new AssertionError();
            }
            long b = aVar.m817b(nanoTime);
            AsyncTimeout aVar2 = f33909b;
            while (aVar2.f33913g != null && b >= aVar2.f33913g.m817b(nanoTime)) {
                aVar2 = aVar2.f33913g;
            }
            aVar.f33913g = aVar2.f33913g;
            aVar2.f33913g = aVar;
            if (aVar2 == f33909b) {
                AsyncTimeout.class.notify();
            }
        }
    }

    public final boolean as_() {
        if (!this.f33912f) {
            return false;
        }
        this.f33912f = false;
        return m822a(this);
    }

    /* renamed from: a */
    private static synchronized boolean m822a(AsyncTimeout aVar) {
        synchronized (AsyncTimeout.class) {
            for (AsyncTimeout aVar2 = f33909b; aVar2 != null; aVar2 = aVar2.f33913g) {
                if (aVar2.f33913g == aVar) {
                    aVar2.f33913g = aVar.f33913g;
                    aVar.f33913g = null;
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: b */
    private long m817b(long j) {
        return this.f33914h - j;
    }

    /* renamed from: a */
    public final Sink m820a(final Sink wVar) {
        return new Sink() { // from class: okio.a.1
            @Override // okio.Sink
            /* renamed from: a_ */
            public void mo615a_(C6525c cVar, long j) throws IOException {
                C6523aa.m811a(cVar.f33925c, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j > 0) {
                        C6538t tVar = cVar.f33924b;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += tVar.f33997e - tVar.f33996d;
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            tVar = tVar.f34000h;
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
            public C6540y mo616a() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + wVar + ")";
            }
        };
    }

    /* renamed from: a */
    public final AbstractC6539x m819a(final AbstractC6539x xVar) {
        return new AbstractC6539x() { // from class: okio.a.2
            @Override // okio.AbstractC6539x
            /* renamed from: a */
            public long mo613a(C6525c cVar, long j) throws IOException {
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

            @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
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

            @Override // okio.AbstractC6539x
            /* renamed from: a */
            public C6540y mo614a() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + xVar + ")";
            }
        };
    }

    /* renamed from: a */
    final void m818a(boolean z) throws IOException {
        if (as_() && z) {
            throw mo700a((IOException) null);
        }
    }

    /* renamed from: b */
    final IOException m816b(IOException iOException) throws IOException {
        return !as_() ? iOException : mo700a(iOException);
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
    public static final class C6522a extends Thread {
        C6522a() {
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
                okio.a r2 = okio.AsyncTimeout.f33909b     // Catch: all -> 0x0019
                if (r1 != r2) goto L_0x0014
                r1 = 0
                okio.AsyncTimeout.f33909b = r1     // Catch: all -> 0x0019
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
            throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout.C6522a.run():void");
        }
    }

    @Nullable
    /* renamed from: e */
    static AsyncTimeout m814e() throws InterruptedException {
        AsyncTimeout aVar = f33909b.f33913g;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            AsyncTimeout.class.wait(f33910d);
            if (f33909b.f33913g != null || System.nanoTime() - nanoTime < f33911e) {
                return null;
            }
            return f33909b;
        }
        long b = aVar.m817b(System.nanoTime());
        if (b > 0) {
            long j = b / 1000000;
            AsyncTimeout.class.wait(j, (int) (b - (1000000 * j)));
            return null;
        }
        f33909b.f33913g = aVar.f33913g;
        aVar.f33913g = null;
        return aVar;
    }
}
