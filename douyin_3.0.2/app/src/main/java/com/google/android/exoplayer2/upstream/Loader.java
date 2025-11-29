package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.TraceUtil;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Loader implements LoaderErrorThrower {

    /* renamed from: a */
    public static final int f18018a = 0;

    /* renamed from: b */
    public static final int f18019b = 1;

    /* renamed from: c */
    public static final int f18020c = 2;

    /* renamed from: d */
    public static final int f18021d = 3;

    /* renamed from: e */
    private final ExecutorService f18022e;

    /* renamed from: f */
    private HandlerC2475b<? extends AbstractC2476c> f18023f;

    /* renamed from: g */
    private IOException f18024g;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RetryAction {
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$a */
    /* loaded from: classes.dex */
    public interface AbstractC2474a<T extends AbstractC2476c> {
        /* renamed from: a */
        int mo20637a(T t, long j, long j2, IOException iOException);

        /* renamed from: a */
        void mo20638a(T t, long j, long j2);

        /* renamed from: a */
        void mo20636a(T t, long j, long j2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$c */
    /* loaded from: classes.dex */
    public interface AbstractC2476c {
        /* renamed from: a */
        void mo20436a();

        /* renamed from: b */
        void mo20434b() throws IOException, InterruptedException;
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$d */
    /* loaded from: classes.dex */
    public interface AbstractC2477d {
        /* renamed from: g */
        void mo20629g();
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public Loader(String str) {
        this.f18022e = C2493ab.m20369a(str);
    }

    /* renamed from: a */
    public <T extends AbstractC2476c> long m20647a(T t, AbstractC2474a<T> aVar, int i) {
        Looper myLooper = Looper.myLooper();
        Assertions.m20400b(myLooper != null);
        this.f18024g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC2475b(myLooper, t, aVar, i, elapsedRealtime).m20633a(0L);
        return elapsedRealtime;
    }

    /* renamed from: b */
    public boolean m20642b() {
        return this.f18023f != null;
    }

    /* renamed from: c */
    public void m20640c() {
        this.f18023f.m20632a(false);
    }

    /* renamed from: d */
    public void m20639d() {
        m20646a((AbstractC2477d) null);
    }

    /* renamed from: a */
    public void m20646a(@Nullable AbstractC2477d dVar) {
        HandlerC2475b<? extends AbstractC2476c> bVar = this.f18023f;
        if (bVar != null) {
            bVar.m20632a(true);
        }
        if (dVar != null) {
            this.f18022e.execute(new RunnableC2478e(dVar));
        }
        this.f18022e.shutdown();
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    /* renamed from: a */
    public void mo20438a() throws IOException {
        mo20437a(Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    /* renamed from: a */
    public void mo20437a(int i) throws IOException {
        IOException iOException = this.f18024g;
        if (iOException == null) {
            HandlerC2475b<? extends AbstractC2476c> bVar = this.f18023f;
            if (bVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = bVar.f18031a;
                }
                bVar.m20634a(i);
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
    public final class HandlerC2475b<T extends AbstractC2476c> extends Handler implements Runnable {

        /* renamed from: c */
        private static final String f18025c = "LoadTask";

        /* renamed from: d */
        private static final int f18026d = 0;

        /* renamed from: e */
        private static final int f18027e = 1;

        /* renamed from: f */
        private static final int f18028f = 2;

        /* renamed from: g */
        private static final int f18029g = 3;

        /* renamed from: h */
        private static final int f18030h = 4;

        /* renamed from: a */
        public final int f18031a;

        /* renamed from: i */
        private final T f18033i;

        /* renamed from: j */
        private final long f18034j;
        @Nullable

        /* renamed from: k */
        private AbstractC2474a<T> f18035k;

        /* renamed from: l */
        private IOException f18036l;

        /* renamed from: m */
        private int f18037m;

        /* renamed from: n */
        private volatile Thread f18038n;

        /* renamed from: o */
        private volatile boolean f18039o;

        /* renamed from: p */
        private volatile boolean f18040p;

        public HandlerC2475b(Looper looper, T t, AbstractC2474a<T> aVar, int i, long j) {
            super(looper);
            this.f18033i = t;
            this.f18035k = aVar;
            this.f18031a = i;
            this.f18034j = j;
        }

        /* renamed from: a */
        public void m20634a(int i) throws IOException {
            IOException iOException = this.f18036l;
            if (iOException != null && this.f18037m > i) {
                throw iOException;
            }
        }

        /* renamed from: a */
        public void m20633a(long j) {
            Assertions.m20400b(Loader.this.f18023f == null);
            Loader.this.f18023f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m20635a();
            }
        }

        /* renamed from: a */
        public void m20632a(boolean z) {
            this.f18040p = z;
            this.f18036l = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.f18039o = true;
                this.f18033i.mo20436a();
                if (this.f18038n != null) {
                    this.f18038n.interrupt();
                }
            }
            if (z) {
                m20631b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f18035k.mo20636a((AbstractC2474a<T>) this.f18033i, elapsedRealtime, elapsedRealtime - this.f18034j, true);
                this.f18035k = null;
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f18038n = Thread.currentThread();
                if (!this.f18039o) {
                    TraceUtil.m20111a("load:" + this.f18033i.getClass().getSimpleName());
                    try {
                        this.f18033i.mo20434b();
                        TraceUtil.m20112a();
                    } catch (Throwable th) {
                        TraceUtil.m20112a();
                        throw th;
                    }
                }
                if (!this.f18040p) {
                    sendEmptyMessage(2);
                }
            } catch (IOException e) {
                if (!this.f18040p) {
                    obtainMessage(3, e).sendToTarget();
                }
            } catch (Error e2) {
                Log.e(f18025c, "Unexpected error loading stream", e2);
                if (!this.f18040p) {
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (InterruptedException unused) {
                Assertions.m20400b(this.f18039o);
                if (!this.f18040p) {
                    sendEmptyMessage(2);
                }
            } catch (Exception e3) {
                Log.e(f18025c, "Unexpected exception loading stream", e3);
                if (!this.f18040p) {
                    obtainMessage(3, new UnexpectedLoaderException(e3)).sendToTarget();
                }
            } catch (OutOfMemoryError e4) {
                Log.e(f18025c, "OutOfMemory error loading stream", e4);
                if (!this.f18040p) {
                    obtainMessage(3, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f18040p) {
                if (message.what == 0) {
                    m20635a();
                } else if (message.what != 4) {
                    m20631b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - this.f18034j;
                    if (this.f18039o) {
                        this.f18035k.mo20636a((AbstractC2474a<T>) this.f18033i, elapsedRealtime, j, false);
                        return;
                    }
                    switch (message.what) {
                        case 1:
                            this.f18035k.mo20636a((AbstractC2474a<T>) this.f18033i, elapsedRealtime, j, false);
                            return;
                        case 2:
                            try {
                                this.f18035k.mo20638a(this.f18033i, elapsedRealtime, j);
                                return;
                            } catch (RuntimeException e) {
                                Log.e(f18025c, "Unexpected exception handling load completed", e);
                                Loader.this.f18024g = new UnexpectedLoaderException(e);
                                return;
                            }
                        case 3:
                            this.f18036l = (IOException) message.obj;
                            int a = this.f18035k.mo20637a((AbstractC2474a<T>) this.f18033i, elapsedRealtime, j, this.f18036l);
                            if (a == 3) {
                                Loader.this.f18024g = this.f18036l;
                                return;
                            } else if (a != 2) {
                                int i = 1;
                                if (a != 1) {
                                    i = 1 + this.f18037m;
                                }
                                this.f18037m = i;
                                m20633a(m20630c());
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
        private void m20635a() {
            this.f18036l = null;
            Loader.this.f18022e.execute(Loader.this.f18023f);
        }

        /* renamed from: b */
        private void m20631b() {
            Loader.this.f18023f = null;
        }

        /* renamed from: c */
        private long m20630c() {
            return Math.min((this.f18037m - 1) * 1000, 5000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$e */
    /* loaded from: classes.dex */
    public static final class RunnableC2478e implements Runnable {

        /* renamed from: a */
        private final AbstractC2477d f18041a;

        public RunnableC2478e(AbstractC2477d dVar) {
            this.f18041a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18041a.mo20629g();
        }
    }
}
