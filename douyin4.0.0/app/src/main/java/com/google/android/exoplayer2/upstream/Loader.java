package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.TraceUtil;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Loader implements LoaderErrorThrower {

    /* renamed from: a */
    public static final int f20044a = 0;

    /* renamed from: b */
    public static final int f20045b = 1;

    /* renamed from: c */
    public static final int f20046c = 2;

    /* renamed from: d */
    public static final int f20047d = 3;

    /* renamed from: e */
    private final ExecutorService f20048e;

    /* renamed from: f */
    private HandlerC2837b<? extends AbstractC2838c> f20049f;

    /* renamed from: g */
    private IOException f20050g;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RetryAction {
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$a */
    /* loaded from: classes.dex */
    public interface AbstractC2836a<T extends AbstractC2838c> {
        /* renamed from: a */
        int mo23222a(T t, long j, long j2, IOException iOException);

        /* renamed from: a */
        void mo23223a(T t, long j, long j2);

        /* renamed from: a */
        void mo23221a(T t, long j, long j2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$c */
    /* loaded from: classes.dex */
    public interface AbstractC2838c {
        /* renamed from: a */
        void mo23021a();

        /* renamed from: b */
        void mo23019b() throws IOException, InterruptedException;
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$d */
    /* loaded from: classes.dex */
    public interface AbstractC2839d {
        /* renamed from: g */
        void mo23214g();
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public Loader(String str) {
        this.f20048e = C2855ab.m22954a(str);
    }

    /* renamed from: a */
    public <T extends AbstractC2838c> long m23232a(T t, AbstractC2836a<T> aVar, int i) {
        Looper myLooper = Looper.myLooper();
        Assertions.m22985b(myLooper != null);
        this.f20050g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC2837b(myLooper, t, aVar, i, elapsedRealtime).m23218a(0L);
        return elapsedRealtime;
    }

    /* renamed from: b */
    public boolean m23227b() {
        return this.f20049f != null;
    }

    /* renamed from: c */
    public void m23225c() {
        this.f20049f.m23217a(false);
    }

    /* renamed from: d */
    public void m23224d() {
        m23231a((AbstractC2839d) null);
    }

    /* renamed from: a */
    public void m23231a(@Nullable AbstractC2839d dVar) {
        HandlerC2837b<? extends AbstractC2838c> bVar = this.f20049f;
        if (bVar != null) {
            bVar.m23217a(true);
        }
        if (dVar != null) {
            this.f20048e.execute(new RunnableC2840e(dVar));
        }
        this.f20048e.shutdown();
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    /* renamed from: a */
    public void mo23023a() throws IOException {
        mo23022a(Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    /* renamed from: a */
    public void mo23022a(int i) throws IOException {
        IOException iOException = this.f20050g;
        if (iOException == null) {
            HandlerC2837b<? extends AbstractC2838c> bVar = this.f20049f;
            if (bVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = bVar.f20057a;
                }
                bVar.m23219a(i);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$b */
    /* loaded from: classes.dex */
    public final class HandlerC2837b<T extends AbstractC2838c> extends Handler implements Runnable {

        /* renamed from: c */
        private static final String f20051c = "LoadTask";

        /* renamed from: d */
        private static final int f20052d = 0;

        /* renamed from: e */
        private static final int f20053e = 1;

        /* renamed from: f */
        private static final int f20054f = 2;

        /* renamed from: g */
        private static final int f20055g = 3;

        /* renamed from: h */
        private static final int f20056h = 4;

        /* renamed from: a */
        public final int f20057a;

        /* renamed from: i */
        private final T f20059i;

        /* renamed from: j */
        private final long f20060j;
        @Nullable

        /* renamed from: k */
        private AbstractC2836a<T> f20061k;

        /* renamed from: l */
        private IOException f20062l;

        /* renamed from: m */
        private int f20063m;

        /* renamed from: n */
        private volatile Thread f20064n;

        /* renamed from: o */
        private volatile boolean f20065o;

        /* renamed from: p */
        private volatile boolean f20066p;

        public HandlerC2837b(Looper looper, T t, AbstractC2836a<T> aVar, int i, long j) {
            super(looper);
            this.f20059i = t;
            this.f20061k = aVar;
            this.f20057a = i;
            this.f20060j = j;
        }

        /* renamed from: a */
        public void m23219a(int i) throws IOException {
            IOException iOException = this.f20062l;
            if (iOException != null && this.f20063m > i) {
                throw iOException;
            }
        }

        /* renamed from: a */
        public void m23218a(long j) {
            Assertions.m22985b(Loader.this.f20049f == null);
            Loader.this.f20049f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m23220a();
            }
        }

        /* renamed from: a */
        public void m23217a(boolean z) {
            this.f20066p = z;
            this.f20062l = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.f20065o = true;
                this.f20059i.mo23021a();
                if (this.f20064n != null) {
                    this.f20064n.interrupt();
                }
            }
            if (z) {
                m23216b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f20061k.mo23221a((AbstractC2836a<T>) this.f20059i, elapsedRealtime, elapsedRealtime - this.f20060j, true);
                this.f20061k = null;
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20064n = Thread.currentThread();
                if (!this.f20065o) {
                    TraceUtil.m22696a("load:" + this.f20059i.getClass().getSimpleName());
                    try {
                        this.f20059i.mo23019b();
                        TraceUtil.m22697a();
                    } catch (Throwable th) {
                        TraceUtil.m22697a();
                        throw th;
                    }
                }
                if (!this.f20066p) {
                    sendEmptyMessage(2);
                }
            } catch (IOException e) {
                if (!this.f20066p) {
                    obtainMessage(3, e).sendToTarget();
                }
            } catch (Error e2) {
                Log.e(f20051c, "Unexpected error loading stream", e2);
                if (!this.f20066p) {
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (InterruptedException unused) {
                Assertions.m22985b(this.f20065o);
                if (!this.f20066p) {
                    sendEmptyMessage(2);
                }
            } catch (Exception e3) {
                Log.e(f20051c, "Unexpected exception loading stream", e3);
                if (!this.f20066p) {
                    obtainMessage(3, new UnexpectedLoaderException(e3)).sendToTarget();
                }
            } catch (OutOfMemoryError e4) {
                Log.e(f20051c, "OutOfMemory error loading stream", e4);
                if (!this.f20066p) {
                    obtainMessage(3, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f20066p) {
                if (message.what == 0) {
                    m23220a();
                } else if (message.what != 4) {
                    m23216b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - this.f20060j;
                    if (this.f20065o) {
                        this.f20061k.mo23221a((AbstractC2836a<T>) this.f20059i, elapsedRealtime, j, false);
                        return;
                    }
                    switch (message.what) {
                        case 1:
                            this.f20061k.mo23221a((AbstractC2836a<T>) this.f20059i, elapsedRealtime, j, false);
                            return;
                        case 2:
                            try {
                                this.f20061k.mo23223a(this.f20059i, elapsedRealtime, j);
                                return;
                            } catch (RuntimeException e) {
                                Log.e(f20051c, "Unexpected exception handling load completed", e);
                                Loader.this.f20050g = new UnexpectedLoaderException(e);
                                return;
                            }
                        case 3:
                            this.f20062l = (IOException) message.obj;
                            int a = this.f20061k.mo23222a((AbstractC2836a<T>) this.f20059i, elapsedRealtime, j, this.f20062l);
                            if (a == 3) {
                                Loader.this.f20050g = this.f20062l;
                                return;
                            } else if (a != 2) {
                                int i = 1;
                                if (a != 1) {
                                    i = 1 + this.f20063m;
                                }
                                this.f20063m = i;
                                m23218a(m23215c());
                                return;
                            } else {
                                return;
                            }
                        default:
                            return;
                    }
                } else {
                    throw ((Error) message.obj);
                }
            }
        }

        /* renamed from: a */
        private void m23220a() {
            this.f20062l = null;
            Loader.this.f20048e.execute(Loader.this.f20049f);
        }

        /* renamed from: b */
        private void m23216b() {
            Loader.this.f20049f = null;
        }

        /* renamed from: c */
        private long m23215c() {
            return Math.min((this.f20063m - 1) * 1000, 5000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$e */
    /* loaded from: classes.dex */
    public static final class RunnableC2840e implements Runnable {

        /* renamed from: a */
        private final AbstractC2839d f20067a;

        public RunnableC2840e(AbstractC2839d dVar) {
            this.f20067a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20067a.mo23214g();
        }
    }
}
