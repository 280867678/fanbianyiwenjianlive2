package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.z;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Loader implements r {

    /* renamed from: d  reason: collision with root package name */
    public static final int f5511d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f5512a;

    /* renamed from: b  reason: collision with root package name */
    private b<? extends c> f5513b;

    /* renamed from: c  reason: collision with root package name */
    private IOException f5514c;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RetryAction {
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    /* loaded from: classes.dex */
    public interface a<T extends c> {
        int a(T t, long j, long j2, IOException iOException);

        void a(T t, long j, long j2);

        void a(T t, long j, long j2, boolean z);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a() throws IOException, InterruptedException;

        void b();
    }

    /* loaded from: classes.dex */
    public interface d {
        void g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e implements Runnable {
        private final d o0;

        public e(d dVar) {
            this.o0 = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.g();
        }
    }

    public Loader(String str) {
        this.f5512a = b0.g(str);
    }

    public boolean c() {
        return this.f5513b != null;
    }

    public void d() {
        a((d) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public final class b<T extends c> extends Handler implements Runnable {
        private static final int A0 = 1;
        private static final int B0 = 2;
        private static final int C0 = 3;
        private static final int D0 = 4;
        private static final String y0 = "LoadTask";
        private static final int z0 = 0;
        public final int o0;
        private final T p0;
        private final long q0;
        @Nullable
        private a<T> r0;
        private IOException s0;
        private int t0;
        private volatile Thread u0;
        private volatile boolean v0;
        private volatile boolean w0;

        public b(Looper looper, T t, a<T> aVar, int i, long j) {
            super(looper);
            this.p0 = t;
            this.r0 = aVar;
            this.o0 = i;
            this.q0 = j;
        }

        private void b() {
            Loader.this.f5513b = null;
        }

        private long c() {
            return Math.min((this.t0 - 1) * 1000, 5000);
        }

        public void a(int i) throws IOException {
            IOException iOException = this.s0;
            if (iOException != null && this.t0 > i) {
                throw iOException;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.w0) {
                int i = message.what;
                if (i == 0) {
                    a();
                } else if (i != 4) {
                    b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - this.q0;
                    if (this.v0) {
                        this.r0.a((a<T>) this.p0, elapsedRealtime, j, false);
                        return;
                    }
                    int i2 = message.what;
                    int i3 = 1;
                    if (i2 == 1) {
                        this.r0.a((a<T>) this.p0, elapsedRealtime, j, false);
                    } else if (i2 == 2) {
                        try {
                            this.r0.a(this.p0, elapsedRealtime, j);
                        } catch (RuntimeException e) {
                            Log.e(y0, "Unexpected exception handling load completed", e);
                            Loader.this.f5514c = new UnexpectedLoaderException(e);
                        }
                    } else if (i2 == 3) {
                        this.s0 = (IOException) message.obj;
                        int a2 = this.r0.a((a<T>) this.p0, elapsedRealtime, j, this.s0);
                        if (a2 == 3) {
                            Loader.this.f5514c = this.s0;
                        } else if (a2 != 2) {
                            if (a2 != 1) {
                                i3 = 1 + this.t0;
                            }
                            this.t0 = i3;
                            a(c());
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
                this.u0 = Thread.currentThread();
                if (!this.v0) {
                    z.a("load:" + this.p0.getClass().getSimpleName());
                    try {
                        this.p0.a();
                        z.a();
                    } catch (Throwable th) {
                        z.a();
                        throw th;
                    }
                }
                if (!this.w0) {
                    sendEmptyMessage(2);
                }
            } catch (IOException e) {
                if (!this.w0) {
                    obtainMessage(3, e).sendToTarget();
                }
            } catch (OutOfMemoryError e2) {
                Log.e(y0, "OutOfMemory error loading stream", e2);
                if (!this.w0) {
                    obtainMessage(3, new UnexpectedLoaderException(e2)).sendToTarget();
                }
            } catch (Error e3) {
                Log.e(y0, "Unexpected error loading stream", e3);
                if (!this.w0) {
                    obtainMessage(4, e3).sendToTarget();
                }
                throw e3;
            } catch (InterruptedException unused) {
                com.google.android.exoplayer2.util.a.b(this.v0);
                if (!this.w0) {
                    sendEmptyMessage(2);
                }
            } catch (Exception e4) {
                Log.e(y0, "Unexpected exception loading stream", e4);
                if (!this.w0) {
                    obtainMessage(3, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }

        public void a(long j) {
            com.google.android.exoplayer2.util.a.b(Loader.this.f5513b == null);
            Loader.this.f5513b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                a();
            }
        }

        public void a(boolean z) {
            this.w0 = z;
            this.s0 = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.v0 = true;
                this.p0.b();
                if (this.u0 != null) {
                    this.u0.interrupt();
                }
            }
            if (z) {
                b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.r0.a((a<T>) this.p0, elapsedRealtime, elapsedRealtime - this.q0, true);
                this.r0 = null;
            }
        }

        private void a() {
            this.s0 = null;
            Loader.this.f5512a.execute(Loader.this.f5513b);
        }
    }

    public void b() {
        this.f5513b.a(false);
    }

    public <T extends c> long a(T t, a<T> aVar, int i) {
        Looper myLooper = Looper.myLooper();
        com.google.android.exoplayer2.util.a.b(myLooper != null);
        this.f5514c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new b(myLooper, t, aVar, i, elapsedRealtime).a(0L);
        return elapsedRealtime;
    }

    public void a(@Nullable d dVar) {
        b<? extends c> bVar = this.f5513b;
        if (bVar != null) {
            bVar.a(true);
        }
        if (dVar != null) {
            this.f5512a.execute(new e(dVar));
        }
        this.f5512a.shutdown();
    }

    @Override // com.google.android.exoplayer2.upstream.r
    public void a() throws IOException {
        a(Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.upstream.r
    public void a(int i) throws IOException {
        IOException iOException = this.f5514c;
        if (iOException == null) {
            b<? extends c> bVar = this.f5513b;
            if (bVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = bVar.o0;
                }
                bVar.a(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
