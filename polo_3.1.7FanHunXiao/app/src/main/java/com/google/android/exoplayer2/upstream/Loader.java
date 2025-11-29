package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.TraceUtil;

/* loaded from: classes.dex */
public final class Loader implements LoaderErrorThrower {

    /* renamed from: d */
    public static final C1511c f3770d = m18891a(false, -9223372036854775807L);

    /* renamed from: e */
    public static final C1511c f3771e = new C1511c(2, -9223372036854775807L);

    /* renamed from: f */
    public static final C1511c f3772f = new C1511c(3, -9223372036854775807L);

    /* renamed from: a */
    public final ExecutorService f3773a;

    /* renamed from: b */
    public HandlerC1512d<? extends AbstractC1513e> f3774b;

    /* renamed from: c */
    public IOException f3775c;

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$b */
    /* loaded from: classes.dex */
    public interface AbstractC1510b<T extends AbstractC1513e> {
        /* renamed from: a */
        C1511c mo7093a(T t, long j, long j2, IOException iOException, int i);

        /* renamed from: a */
        void mo7094a(T t, long j, long j2);

        /* renamed from: a */
        void mo7092a(T t, long j, long j2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$c */
    /* loaded from: classes.dex */
    public static final class C1511c {

        /* renamed from: a */
        public final int f3776a;

        /* renamed from: b */
        public final long f3777b;

        public C1511c(int i, long j) {
            this.f3776a = i;
            this.f3777b = j;
        }

        /* renamed from: a */
        public boolean m18886a() {
            int i = this.f3776a;
            return i == 0 || i == 1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$e */
    /* loaded from: classes.dex */
    public interface AbstractC1513e {
        /* renamed from: a */
        void mo6411a() throws IOException, InterruptedException;

        /* renamed from: b */
        void mo6410b();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$f */
    /* loaded from: classes.dex */
    public interface AbstractC1514f {
        /* renamed from: g */
        void mo7078g();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$g */
    /* loaded from: classes.dex */
    public static final class RunnableC1515g implements Runnable {

        /* renamed from: b */
        public final AbstractC1514f f3788b;

        public RunnableC1515g(AbstractC1514f fVar) {
            this.f3788b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3788b.mo7078g();
        }
    }

    static {
        m18891a(true, -9223372036854775807L);
    }

    public Loader(String str) {
        this.f3773a = C4643i0.m6226e(str);
    }

    /* renamed from: c */
    public boolean m18888c() {
        return this.f3774b != null;
    }

    /* renamed from: d */
    public void m18887d() {
        m18895a((AbstractC1514f) null);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$d */
    /* loaded from: classes.dex */
    public final class HandlerC1512d<T extends AbstractC1513e> extends Handler implements Runnable {

        /* renamed from: b */
        public final int f3778b;

        /* renamed from: c */
        public final T f3779c;

        /* renamed from: d */
        public final long f3780d;
        @Nullable

        /* renamed from: e */
        public AbstractC1510b<T> f3781e;

        /* renamed from: f */
        public IOException f3782f;

        /* renamed from: g */
        public int f3783g;

        /* renamed from: h */
        public volatile Thread f3784h;

        /* renamed from: i */
        public volatile boolean f3785i;

        /* renamed from: j */
        public volatile boolean f3786j;

        public HandlerC1512d(Looper looper, T t, AbstractC1510b<T> bVar, int i, long j) {
            super(looper);
            this.f3779c = t;
            this.f3781e = bVar;
            this.f3778b = i;
            this.f3780d = j;
        }

        /* renamed from: a */
        public void m18882a(int i) throws IOException {
            IOException iOException = this.f3782f;
            if (iOException != null && this.f3783g > i) {
                throw iOException;
            }
        }

        /* renamed from: b */
        public final void m18879b() {
            Loader.this.f3774b = null;
        }

        /* renamed from: c */
        public final long m18878c() {
            return Math.min((this.f3783g - 1) * 1000, 5000);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            if (!this.f3786j) {
                int i = message.what;
                if (i == 0) {
                    m18883a();
                } else if (i != 4) {
                    m18879b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = elapsedRealtime - this.f3780d;
                    if (this.f3785i) {
                        this.f3781e.mo7092a(this.f3779c, elapsedRealtime, j2, false);
                        return;
                    }
                    int i2 = message.what;
                    if (i2 == 1) {
                        this.f3781e.mo7092a(this.f3779c, elapsedRealtime, j2, false);
                    } else if (i2 == 2) {
                        try {
                            this.f3781e.mo7094a(this.f3779c, elapsedRealtime, j2);
                        } catch (RuntimeException e) {
                            C4646o.m6187a("LoadTask", "Unexpected exception handling load completed", e);
                            Loader.this.f3775c = new UnexpectedLoaderException(e);
                        }
                    } else if (i2 == 3) {
                        this.f3782f = (IOException) message.obj;
                        this.f3783g++;
                        C1511c a = this.f3781e.mo7093a(this.f3779c, elapsedRealtime, j2, this.f3782f, this.f3783g);
                        if (a.f3776a == 3) {
                            Loader.this.f3775c = this.f3782f;
                        } else if (a.f3776a != 2) {
                            if (a.f3776a == 1) {
                                this.f3783g = 1;
                            }
                            if (a.f3777b != -9223372036854775807L) {
                                j = a.f3777b;
                            } else {
                                j = m18878c();
                            }
                            m18881a(j);
                        }
                    }
                } else {
                    throw ((Error) message.obj);
                }
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3784h = Thread.currentThread();
                if (!this.f3785i) {
                    TraceUtil.m6311a("load:" + this.f3779c.getClass().getSimpleName());
                    try {
                        this.f3779c.mo6411a();
                        TraceUtil.m6312a();
                    } catch (Throwable th) {
                        TraceUtil.m6312a();
                        throw th;
                    }
                }
                if (!this.f3786j) {
                    sendEmptyMessage(2);
                }
            } catch (IOException e) {
                if (!this.f3786j) {
                    obtainMessage(3, e).sendToTarget();
                }
            } catch (OutOfMemoryError e2) {
                C4646o.m6187a("LoadTask", "OutOfMemory error loading stream", e2);
                if (!this.f3786j) {
                    obtainMessage(3, new UnexpectedLoaderException(e2)).sendToTarget();
                }
            } catch (Error e3) {
                C4646o.m6187a("LoadTask", "Unexpected error loading stream", e3);
                if (!this.f3786j) {
                    obtainMessage(4, e3).sendToTarget();
                }
                throw e3;
            } catch (InterruptedException unused) {
                Assertions.m6341b(this.f3785i);
                if (!this.f3786j) {
                    sendEmptyMessage(2);
                }
            } catch (Exception e4) {
                C4646o.m6187a("LoadTask", "Unexpected exception loading stream", e4);
                if (!this.f3786j) {
                    obtainMessage(3, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }

        /* renamed from: a */
        public void m18881a(long j) {
            Assertions.m6341b(Loader.this.f3774b == null);
            Loader.this.f3774b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m18883a();
            }
        }

        /* renamed from: a */
        public void m18880a(boolean z) {
            this.f3786j = z;
            this.f3782f = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.f3785i = true;
                this.f3779c.mo6410b();
                if (this.f3784h != null) {
                    this.f3784h.interrupt();
                }
            }
            if (z) {
                m18879b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f3781e.mo7092a(this.f3779c, elapsedRealtime, elapsedRealtime - this.f3780d, true);
                this.f3781e = null;
            }
        }

        /* renamed from: a */
        public final void m18883a() {
            this.f3782f = null;
            Loader.this.f3773a.execute(Loader.this.f3774b);
        }
    }

    /* renamed from: b */
    public void m18890b() {
        this.f3774b.m18880a(false);
    }

    /* renamed from: a */
    public static C1511c m18891a(boolean z, long j) {
        return new C1511c(z ? 1 : 0, j);
    }

    /* renamed from: a */
    public <T extends AbstractC1513e> long m18896a(T t, AbstractC1510b<T> bVar, int i) {
        Looper myLooper = Looper.myLooper();
        Assertions.m6341b(myLooper != null);
        this.f3775c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC1512d(myLooper, t, bVar, i, elapsedRealtime).m18881a(0L);
        return elapsedRealtime;
    }

    /* renamed from: a */
    public void m18895a(@Nullable AbstractC1514f fVar) {
        HandlerC1512d<? extends AbstractC1513e> dVar = this.f3774b;
        if (dVar != null) {
            dVar.m18880a(true);
        }
        if (fVar != null) {
            this.f3773a.execute(new RunnableC1515g(fVar));
        }
        this.f3773a.shutdown();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower
    /* renamed from: a */
    public void mo6412a() throws IOException {
        m18897a(Integer.MIN_VALUE);
    }

    /* renamed from: a */
    public void m18897a(int i) throws IOException {
        IOException iOException = this.f3775c;
        if (iOException == null) {
            HandlerC1512d<? extends AbstractC1513e> dVar = this.f3774b;
            if (dVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = dVar.f3778b;
                }
                dVar.m18882a(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
