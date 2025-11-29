package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import e.j.a.a.v0.w;
import e.j.a.a.w0.g0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Loader implements w {

    /* renamed from: d  reason: collision with root package name */
    public static final c f2659d = a(false, -9223372036854775807L);

    /* renamed from: e  reason: collision with root package name */
    public static final c f2660e = new c(2, -9223372036854775807L);

    /* renamed from: f  reason: collision with root package name */
    public static final c f2661f = new c(3, -9223372036854775807L);

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f2662a;

    /* renamed from: b  reason: collision with root package name */
    public d<? extends e> f2663b;

    /* renamed from: c  reason: collision with root package name */
    public IOException f2664c;

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    /* loaded from: classes.dex */
    public interface b<T extends e> {
        c a(T t, long j, long j2, IOException iOException, int i2);

        void a(T t, long j, long j2);

        void a(T t, long j, long j2, boolean z);
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f2665a;

        /* renamed from: b  reason: collision with root package name */
        public final long f2666b;

        public c(int i2, long j) {
            this.f2665a = i2;
            this.f2666b = j;
        }

        public boolean a() {
            int i2 = this.f2665a;
            return i2 == 0 || i2 == 1;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a() throws IOException, InterruptedException;

        void b();
    }

    /* loaded from: classes.dex */
    public interface f {
        void g();
    }

    /* loaded from: classes.dex */
    public static final class g implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final f f2675b;

        public g(f fVar) {
            this.f2675b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2675b.g();
        }
    }

    static {
        a(true, -9223372036854775807L);
    }

    public Loader(String str) {
        this.f2662a = i0.e(str);
    }

    public boolean c() {
        return this.f2663b != null;
    }

    public void d() {
        a((f) null);
    }

    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public final class d<T extends e> extends Handler implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final int f2667b;

        /* renamed from: c  reason: collision with root package name */
        public final T f2668c;

        /* renamed from: d  reason: collision with root package name */
        public final long f2669d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public b<T> f2670e;

        /* renamed from: f  reason: collision with root package name */
        public IOException f2671f;

        /* renamed from: g  reason: collision with root package name */
        public int f2672g;

        /* renamed from: h  reason: collision with root package name */
        public volatile Thread f2673h;

        /* renamed from: i  reason: collision with root package name */
        public volatile boolean f2674i;
        public volatile boolean j;

        public d(Looper looper, T t, b<T> bVar, int i2, long j) {
            super(looper);
            this.f2668c = t;
            this.f2670e = bVar;
            this.f2667b = i2;
            this.f2669d = j;
        }

        public void a(int i2) throws IOException {
            IOException iOException = this.f2671f;
            if (iOException != null && this.f2672g > i2) {
                throw iOException;
            }
        }

        public final void b() {
            Loader.this.f2663b = null;
        }

        public final long c() {
            return Math.min((this.f2672g - 1) * 1000, 5000);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            if (!this.j) {
                int i2 = message.what;
                if (i2 == 0) {
                    a();
                } else if (i2 != 4) {
                    b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = elapsedRealtime - this.f2669d;
                    if (this.f2674i) {
                        this.f2670e.a(this.f2668c, elapsedRealtime, j2, false);
                        return;
                    }
                    int i3 = message.what;
                    if (i3 == 1) {
                        this.f2670e.a(this.f2668c, elapsedRealtime, j2, false);
                    } else if (i3 == 2) {
                        try {
                            this.f2670e.a(this.f2668c, elapsedRealtime, j2);
                        } catch (RuntimeException e2) {
                            o.a("LoadTask", "Unexpected exception handling load completed", e2);
                            Loader.this.f2664c = new UnexpectedLoaderException(e2);
                        }
                    } else if (i3 == 3) {
                        this.f2671f = (IOException) message.obj;
                        this.f2672g++;
                        c a2 = this.f2670e.a(this.f2668c, elapsedRealtime, j2, this.f2671f, this.f2672g);
                        if (a2.f2665a == 3) {
                            Loader.this.f2664c = this.f2671f;
                        } else if (a2.f2665a != 2) {
                            if (a2.f2665a == 1) {
                                this.f2672g = 1;
                            }
                            if (a2.f2666b != -9223372036854775807L) {
                                j = a2.f2666b;
                            } else {
                                j = c();
                            }
                            a(j);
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
                this.f2673h = Thread.currentThread();
                if (!this.f2674i) {
                    g0.a("load:" + this.f2668c.getClass().getSimpleName());
                    try {
                        this.f2668c.a();
                        g0.a();
                    } catch (Throwable th) {
                        g0.a();
                        throw th;
                    }
                }
                if (!this.j) {
                    sendEmptyMessage(2);
                }
            } catch (IOException e2) {
                if (!this.j) {
                    obtainMessage(3, e2).sendToTarget();
                }
            } catch (OutOfMemoryError e3) {
                o.a("LoadTask", "OutOfMemory error loading stream", e3);
                if (!this.j) {
                    obtainMessage(3, new UnexpectedLoaderException(e3)).sendToTarget();
                }
            } catch (Error e4) {
                o.a("LoadTask", "Unexpected error loading stream", e4);
                if (!this.j) {
                    obtainMessage(4, e4).sendToTarget();
                }
                throw e4;
            } catch (InterruptedException unused) {
                e.j.a.a.w0.e.b(this.f2674i);
                if (!this.j) {
                    sendEmptyMessage(2);
                }
            } catch (Exception e5) {
                o.a("LoadTask", "Unexpected exception loading stream", e5);
                if (!this.j) {
                    obtainMessage(3, new UnexpectedLoaderException(e5)).sendToTarget();
                }
            }
        }

        public void a(long j) {
            e.j.a.a.w0.e.b(Loader.this.f2663b == null);
            Loader.this.f2663b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                a();
            }
        }

        public void a(boolean z) {
            this.j = z;
            this.f2671f = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.f2674i = true;
                this.f2668c.b();
                if (this.f2673h != null) {
                    this.f2673h.interrupt();
                }
            }
            if (z) {
                b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f2670e.a(this.f2668c, elapsedRealtime, elapsedRealtime - this.f2669d, true);
                this.f2670e = null;
            }
        }

        public final void a() {
            this.f2671f = null;
            Loader.this.f2662a.execute(Loader.this.f2663b);
        }
    }

    public void b() {
        this.f2663b.a(false);
    }

    public static c a(boolean z, long j) {
        return new c(z ? 1 : 0, j);
    }

    public <T extends e> long a(T t, b<T> bVar, int i2) {
        Looper myLooper = Looper.myLooper();
        e.j.a.a.w0.e.b(myLooper != null);
        this.f2664c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new d(myLooper, t, bVar, i2, elapsedRealtime).a(0L);
        return elapsedRealtime;
    }

    public void a(@Nullable f fVar) {
        d<? extends e> dVar = this.f2663b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f2662a.execute(new g(fVar));
        }
        this.f2662a.shutdown();
    }

    @Override // e.j.a.a.v0.w
    public void a() throws IOException {
        a(Integer.MIN_VALUE);
    }

    public void a(int i2) throws IOException {
        IOException iOException = this.f2664c;
        if (iOException == null) {
            d<? extends e> dVar = this.f2663b;
            if (dVar != null) {
                if (i2 == Integer.MIN_VALUE) {
                    i2 = dVar.f2667b;
                }
                dVar.a(i2);
                return;
            }
            return;
        }
        throw iOException;
    }
}
