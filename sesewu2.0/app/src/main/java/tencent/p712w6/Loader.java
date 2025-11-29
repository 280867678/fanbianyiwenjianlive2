package tencent.p712w6;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.w6.x */
/* loaded from: classes.dex */
public final class Loader implements LoaderErrorThrower {

    /* renamed from: d */
    public static final C6144c f23551d = m1852c(false, -9223372036854775807L);

    /* renamed from: e */
    public static final C6144c f23552e = new C6144c(2, -9223372036854775807L, null);

    /* renamed from: f */
    public static final C6144c f23553f = new C6144c(3, -9223372036854775807L, null);

    /* renamed from: a */
    public final ExecutorService f23554a;

    /* renamed from: b */
    public HandlerC6145d<? extends AbstractC6146e> f23555b;

    /* renamed from: c */
    public IOException f23556c;

    /* compiled from: Loader.java */
    /* renamed from: tencent.w6.x$b */
    /* loaded from: classes.dex */
    public interface AbstractC6143b<T extends AbstractC6146e> {
        /* renamed from: k */
        void mo330k(T t, long j, long j2, boolean z);

        /* renamed from: p */
        C6144c mo329p(T t, long j, long j2, IOException iOException, int i);

        /* renamed from: r */
        void mo327r(T t, long j, long j2);
    }

    /* compiled from: Loader.java */
    /* renamed from: tencent.w6.x$c */
    /* loaded from: classes.dex */
    public static final class C6144c {

        /* renamed from: a */
        public final int f23557a;

        /* renamed from: b */
        public final long f23558b;

        public C6144c(int i, long j, C6142a aVar) {
            this.f23557a = i;
            this.f23558b = j;
        }

        /* renamed from: a */
        public boolean m1846a() {
            int i = this.f23557a;
            return i == 0 || i == 1;
        }
    }

    /* compiled from: Loader.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: tencent.w6.x$d */
    /* loaded from: classes.dex */
    public final class HandlerC6145d<T extends AbstractC6146e> extends Handler implements Runnable {

        /* renamed from: a */
        public final int f23559a;

        /* renamed from: b */
        public final T f23560b;

        /* renamed from: c */
        public final long f23561c;

        /* renamed from: d */
        public AbstractC6143b<T> f23562d;

        /* renamed from: e */
        public IOException f23563e;

        /* renamed from: f */
        public int f23564f;

        /* renamed from: g */
        public Thread f23565g;

        /* renamed from: h */
        public boolean f23566h;

        /* renamed from: i */
        public volatile boolean f23567i;

        public HandlerC6145d(Looper looper, T t, AbstractC6143b<T> bVar, int i, long j) {
            super(looper);
            this.f23560b = t;
            this.f23562d = bVar;
            this.f23559a = i;
            this.f23561c = j;
        }

        /* renamed from: a */
        public void m1845a(boolean z) {
            this.f23567i = z;
            this.f23563e = null;
            if (hasMessages(0)) {
                this.f23566h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f23566h = true;
                    this.f23560b.mo320b();
                    Thread thread = this.f23565g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                Loader.this.f23555b = null;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                AbstractC6143b<T> bVar = this.f23562d;
                Objects.requireNonNull(bVar);
                bVar.mo330k(this.f23560b, elapsedRealtime, elapsedRealtime - this.f23561c, true);
                this.f23562d = null;
            }
        }

        /* renamed from: b */
        public void m1844b(long j) {
            C5817h0.m2426r(Loader.this.f23555b == null);
            Loader xVar = Loader.this;
            xVar.f23555b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
                return;
            }
            this.f23563e = null;
            xVar.f23554a.execute(this);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f23567i) {
                int i = message.what;
                if (i == 0) {
                    this.f23563e = null;
                    Loader xVar = Loader.this;
                    ExecutorService executorService = xVar.f23554a;
                    HandlerC6145d<? extends AbstractC6146e> dVar = xVar.f23555b;
                    Objects.requireNonNull(dVar);
                    executorService.execute(dVar);
                } else if (i != 3) {
                    Loader.this.f23555b = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - this.f23561c;
                    AbstractC6143b<T> bVar = this.f23562d;
                    Objects.requireNonNull(bVar);
                    if (this.f23566h) {
                        bVar.mo330k(this.f23560b, elapsedRealtime, j, false);
                        return;
                    }
                    int i2 = message.what;
                    if (i2 == 1) {
                        try {
                            bVar.mo327r(this.f23560b, elapsedRealtime, j);
                        } catch (RuntimeException e) {
                            Log.m585b("LoadTask", "Unexpected exception handling load completed", e);
                            Loader.this.f23556c = new C6149h(e);
                        }
                    } else if (i2 == 2) {
                        IOException iOException = (IOException) message.obj;
                        this.f23563e = iOException;
                        int i3 = this.f23564f + 1;
                        this.f23564f = i3;
                        C6144c p = bVar.mo329p(this.f23560b, elapsedRealtime, j, iOException, i3);
                        int i4 = p.f23557a;
                        if (i4 == 3) {
                            Loader.this.f23556c = this.f23563e;
                        } else if (i4 != 2) {
                            if (i4 == 1) {
                                this.f23564f = 1;
                            }
                            long j2 = p.f23558b;
                            if (j2 == -9223372036854775807L) {
                                j2 = outline.m3615m(this.f23564f, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
                            }
                            m1844b(j2);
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
            boolean z;
            try {
                synchronized (this) {
                    z = !this.f23566h;
                    this.f23565g = Thread.currentThread();
                }
                if (z) {
                    String simpleName = this.f23560b.getClass().getSimpleName();
                    C5817h0.m2466d(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f23560b.mo321a();
                        C5817h0.m2519E();
                    } catch (Throwable th) {
                        C5817h0.m2519E();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f23565g = null;
                    Thread.interrupted();
                }
                if (!this.f23567i) {
                    sendEmptyMessage(1);
                }
            } catch (IOException e) {
                if (!this.f23567i) {
                    obtainMessage(2, e).sendToTarget();
                }
            } catch (Error e2) {
                if (!this.f23567i) {
                    Log.m585b("LoadTask", "Unexpected error loading stream", e2);
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                if (!this.f23567i) {
                    Log.m585b("LoadTask", "Unexpected exception loading stream", e3);
                    obtainMessage(2, new C6149h(e3)).sendToTarget();
                }
            } catch (OutOfMemoryError e4) {
                if (!this.f23567i) {
                    Log.m585b("LoadTask", "OutOfMemory error loading stream", e4);
                    obtainMessage(2, new C6149h(e4)).sendToTarget();
                }
            }
        }
    }

    /* compiled from: Loader.java */
    /* renamed from: tencent.w6.x$e */
    /* loaded from: classes.dex */
    public interface AbstractC6146e {
        /* renamed from: a */
        void mo321a();

        /* renamed from: b */
        void mo320b();
    }

    /* compiled from: Loader.java */
    /* renamed from: tencent.w6.x$f */
    /* loaded from: classes.dex */
    public interface AbstractC6147f {
        /* renamed from: j */
        void mo331j();
    }

    /* compiled from: Loader.java */
    /* renamed from: tencent.w6.x$g */
    /* loaded from: classes.dex */
    public static final class RunnableC6148g implements Runnable {

        /* renamed from: a */
        public final AbstractC6147f f23568a;

        public RunnableC6148g(AbstractC6147f fVar) {
            this.f23568a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23568a.mo331j();
        }
    }

    /* compiled from: Loader.java */
    /* renamed from: tencent.w6.x$h */
    /* loaded from: classes.dex */
    public static final class C6149h extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C6149h(java.lang.Throwable r5) {
            /*
                r4 = this;
                java.lang.Class r0 = r5.getClass()
                java.lang.String r0 = r0.getSimpleName()
                java.lang.String r1 = r5.getMessage()
                int r2 = r0.length()
                int r2 = r2 + 13
                java.lang.String r3 = java.lang.String.valueOf(r1)
                int r3 = r3.length()
                int r3 = r3 + r2
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r3)
                java.lang.String r3 = "Unexpected "
                r2.append(r3)
                r2.append(r0)
                java.lang.String r0 = ": "
                r2.append(r0)
                r2.append(r1)
                java.lang.String r0 = r2.toString()
                r4.<init>(r0, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p712w6.Loader.C6149h.<init>(java.lang.Throwable):void");
        }
    }

    public Loader(String str) {
        String valueOf = String.valueOf(str);
        final String concat = valueOf.length() != 0 ? "ExoPlayer:Loader:".concat(valueOf) : new String("ExoPlayer:Loader:");
        int i = C6958m0.f26345a;
        this.f23554a = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: tencent.y6.f
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, concat);
            }
        });
    }

    /* renamed from: c */
    public static C6144c m1852c(boolean z, long j) {
        return new C6144c(z ? 1 : 0, j, null);
    }

    @Override // tencent.p712w6.LoaderErrorThrower
    /* renamed from: a */
    public void mo1843a() {
        m1849f(Integer.MIN_VALUE);
    }

    /* renamed from: b */
    public void m1853b() {
        HandlerC6145d<? extends AbstractC6146e> dVar = this.f23555b;
        C5817h0.m2418v(dVar);
        dVar.m1845a(false);
    }

    /* renamed from: d */
    public boolean m1851d() {
        return this.f23556c != null;
    }

    /* renamed from: e */
    public boolean m1850e() {
        return this.f23555b != null;
    }

    /* renamed from: f */
    public void m1849f(int i) {
        IOException iOException = this.f23556c;
        if (iOException == null) {
            HandlerC6145d<? extends AbstractC6146e> dVar = this.f23555b;
            if (dVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = dVar.f23559a;
                }
                IOException iOException2 = dVar.f23563e;
                if (iOException2 != null && dVar.f23564f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: g */
    public void m1848g(AbstractC6147f fVar) {
        HandlerC6145d<? extends AbstractC6146e> dVar = this.f23555b;
        if (dVar != null) {
            dVar.m1845a(true);
        }
        if (fVar != null) {
            this.f23554a.execute(new RunnableC6148g(fVar));
        }
        this.f23554a.shutdown();
    }

    /* renamed from: h */
    public <T extends AbstractC6146e> long m1847h(T t, AbstractC6143b<T> bVar, int i) {
        Looper myLooper = Looper.myLooper();
        C5817h0.m2418v(myLooper);
        this.f23556c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC6145d(myLooper, t, bVar, i, elapsedRealtime).m1844b(0L);
        return elapsedRealtime;
    }
}
