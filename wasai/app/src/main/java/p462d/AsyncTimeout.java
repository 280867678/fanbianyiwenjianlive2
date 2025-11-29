package p462d;

import com.pili.pldroid.player.AVOptions;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* renamed from: d.a */
/* loaded from: classes2.dex */
public class AsyncTimeout extends Timeout {
    @Nullable

    /* renamed from: b */
    static AsyncTimeout f26214b;

    /* renamed from: e */
    private boolean f26216e;
    @Nullable

    /* renamed from: f */
    private AsyncTimeout f26217f;

    /* renamed from: g */
    private long f26218g;

    /* renamed from: a */
    private static final long f26213a = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: d */
    private static final long f26215d = TimeUnit.MILLISECONDS.toNanos(f26213a);

    /* renamed from: a */
    protected void mo248a() {
    }

    /* renamed from: c */
    public final void m317c() {
        if (!this.f26216e) {
            long s_ = mo181s_();
            boolean t_ = mo180t_();
            if (s_ != 0 || t_) {
                this.f26216e = true;
                m323a(this, s_, t_);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: a */
    private static synchronized void m323a(AsyncTimeout aVar, long j, boolean z) {
        synchronized (AsyncTimeout.class) {
            if (f26214b == null) {
                f26214b = new AsyncTimeout();
                new C6827a().start();
            }
            long nanoTime = System.nanoTime();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i != 0 && z) {
                aVar.f26218g = Math.min(j, aVar.mo183d() - nanoTime) + nanoTime;
            } else if (i != 0) {
                aVar.f26218g = j + nanoTime;
            } else if (z) {
                aVar.f26218g = aVar.mo183d();
            } else {
                throw new AssertionError();
            }
            long b = aVar.m319b(nanoTime);
            AsyncTimeout aVar2 = f26214b;
            while (aVar2.f26217f != null && b >= aVar2.f26217f.m319b(nanoTime)) {
                aVar2 = aVar2.f26217f;
            }
            aVar.f26217f = aVar2.f26217f;
            aVar2.f26217f = aVar;
            if (aVar2 == f26214b) {
                AsyncTimeout.class.notify();
            }
        }
    }

    /* renamed from: r_ */
    public final boolean m315r_() {
        if (!this.f26216e) {
            return false;
        }
        this.f26216e = false;
        return m324a(this);
    }

    /* renamed from: a */
    private static synchronized boolean m324a(AsyncTimeout aVar) {
        synchronized (AsyncTimeout.class) {
            for (AsyncTimeout aVar2 = f26214b; aVar2 != null; aVar2 = aVar2.f26217f) {
                if (aVar2.f26217f == aVar) {
                    aVar2.f26217f = aVar.f26217f;
                    aVar.f26217f = null;
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: b */
    private long m319b(long j) {
        return this.f26218g - j;
    }

    /* renamed from: a */
    public final Sink m322a(final Sink rVar) {
        return new Sink() { // from class: d.a.1
            @Override // p462d.Sink
            public void write(Buffer cVar, long j) throws IOException {
                C6835u.m173a(cVar.f26227b, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j > 0) {
                        Segment oVar = cVar.f26226a;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += cVar.f26226a.f26260c - cVar.f26226a.f26259b;
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            oVar = oVar.f26263f;
                        }
                        boolean z = false;
                        AsyncTimeout.this.m317c();
                        try {
                            try {
                                rVar.write(cVar, j2);
                                j -= j2;
                                z = true;
                            } catch (IOException e) {
                                throw AsyncTimeout.this.m318b(e);
                            }
                        } finally {
                            AsyncTimeout.this.m320a(z);
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // p462d.Sink, java.io.Flushable
            public void flush() throws IOException {
                AsyncTimeout.this.m317c();
                try {
                    try {
                        rVar.flush();
                        AsyncTimeout.this.m320a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m318b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m320a(false);
                    throw th;
                }
            }

            @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                AsyncTimeout.this.m317c();
                try {
                    try {
                        rVar.close();
                        AsyncTimeout.this.m320a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m318b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m320a(false);
                    throw th;
                }
            }

            @Override // p462d.Sink
            public Timeout timeout() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + rVar + ")";
            }
        };
    }

    /* renamed from: a */
    public final Source m321a(final Source sVar) {
        return new Source() { // from class: d.a.2
            @Override // p462d.Source
            /* renamed from: a */
            public long mo184a(Buffer cVar, long j) throws IOException {
                AsyncTimeout.this.m317c();
                try {
                    try {
                        long a = sVar.mo184a(cVar, j);
                        AsyncTimeout.this.m320a(true);
                        return a;
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m318b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m320a(false);
                    throw th;
                }
            }

            @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    try {
                        sVar.close();
                        AsyncTimeout.this.m320a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.m318b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.m320a(false);
                    throw th;
                }
            }

            @Override // p462d.Source
            public Timeout timeout() {
                return AsyncTimeout.this;
            }

            public String toString() {
                return "AsyncTimeout.source(" + sVar + ")";
            }
        };
    }

    /* renamed from: a */
    final void m320a(boolean z) throws IOException {
        if (m315r_() && z) {
            throw mo247a((IOException) null);
        }
    }

    /* renamed from: b */
    final IOException m318b(IOException iOException) throws IOException {
        return !m315r_() ? iOException : mo247a(iOException);
    }

    /* renamed from: a */
    protected IOException mo247a(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(AVOptions.KEY_PREPARE_TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.java */
    /* renamed from: d.a$a */
    /* loaded from: classes2.dex */
    public static final class C6827a extends Thread {
        C6827a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.mo248a();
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
                java.lang.Class<d.a> r0 = p462d.AsyncTimeout.class
                monitor-enter(r0)     // Catch: InterruptedException -> 0x0000
                d.a r1 = p462d.AsyncTimeout.m316e()     // Catch: all -> 0x0019
                if (r1 != 0) goto L_0x000b
                monitor-exit(r0)     // Catch: all -> 0x0019
                goto L_0x0000
            L_0x000b:
                d.a r2 = p462d.AsyncTimeout.f26214b     // Catch: all -> 0x0019
                if (r1 != r2) goto L_0x0014
                r1 = 0
                p462d.AsyncTimeout.f26214b = r1     // Catch: all -> 0x0019
                monitor-exit(r0)     // Catch: all -> 0x0019
                return
            L_0x0014:
                monitor-exit(r0)     // Catch: all -> 0x0019
                r1.mo248a()     // Catch: InterruptedException -> 0x0000
                goto L_0x0000
            L_0x0019:
                r1 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x0019
                throw r1     // Catch: InterruptedException -> 0x0000
            */
            throw new UnsupportedOperationException("Method not decompiled: p462d.AsyncTimeout.C6827a.run():void");
        }
    }

    @Nullable
    /* renamed from: e */
    static AsyncTimeout m316e() throws InterruptedException {
        AsyncTimeout aVar = f26214b.f26217f;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            AsyncTimeout.class.wait(f26213a);
            if (f26214b.f26217f != null || System.nanoTime() - nanoTime < f26215d) {
                return null;
            }
            return f26214b;
        }
        long b = aVar.m319b(System.nanoTime());
        if (b > 0) {
            long j = b / 1000000;
            AsyncTimeout.class.wait(j, (int) (b - (1000000 * j)));
            return null;
        }
        f26214b.f26217f = aVar.f26217f;
        aVar.f26217f = null;
        return aVar;
    }
}
