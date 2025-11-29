package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6810ab;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public final class Loader implements AbstractC6798s {

    /* renamed from: a */
    public static final int f22158a = 0;

    /* renamed from: b */
    public static final int f22159b = 1;

    /* renamed from: c */
    public static final int f22160c = 2;

    /* renamed from: d */
    public static final int f22161d = 3;

    /* renamed from: e */
    private final ExecutorService f22162e;

    /* renamed from: f */
    private HandlerC6740b<? extends AbstractC6741c> f22163f;

    /* renamed from: g */
    private IOException f22164g;

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6739a<T extends AbstractC6741c> {
        /* renamed from: a */
        int mo48068a(T t, long j, long j2, IOException iOException);

        /* renamed from: a */
        void mo48069a(T t, long j, long j2);

        /* renamed from: a */
        void mo48067a(T t, long j, long j2, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6741c {
        /* renamed from: a */
        void mo47858a();

        /* renamed from: b */
        void mo47856b() throws IOException, InterruptedException;
    }

    /* renamed from: com.google.android.exoplayer2.upstream.Loader$d */
    /* loaded from: classes4.dex */
    public interface AbstractC6742d {
        /* renamed from: g */
        void mo48060g();
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$f */
    /* loaded from: classes3.dex */
    public @interface AbstractC6744f {
    }

    /* loaded from: classes4.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public Loader(String str) {
        this.f22162e = C6812ad.m47777a(str);
    }

    /* renamed from: a */
    public <T extends AbstractC6741c> long m48078a(T t, AbstractC6739a<T> aVar, int i) {
        Looper myLooper = Looper.myLooper();
        C6808a.m47822b(myLooper != null);
        this.f22164g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC6740b(myLooper, t, aVar, i, elapsedRealtime).m48064a(0L);
        return elapsedRealtime;
    }

    /* renamed from: b */
    public boolean m48073b() {
        return this.f22163f != null;
    }

    /* renamed from: c */
    public void m48071c() {
        this.f22163f.m48063a(false);
    }

    /* renamed from: d */
    public void m48070d() {
        m48077a((AbstractC6742d) null);
    }

    /* renamed from: a */
    public void m48077a(@AbstractC0209ag AbstractC6742d dVar) {
        HandlerC6740b<? extends AbstractC6741c> bVar = this.f22163f;
        if (bVar != null) {
            bVar.m48063a(true);
        }
        if (dVar != null) {
            this.f22162e.execute(new RunnableC6743e(dVar));
        }
        this.f22162e.shutdown();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6798s
    /* renamed from: a */
    public void mo47860a() throws IOException {
        mo47859a(Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6798s
    /* renamed from: a */
    public void mo47859a(int i) throws IOException {
        IOException iOException = this.f22164g;
        if (iOException == null) {
            HandlerC6740b<? extends AbstractC6741c> bVar = this.f22163f;
            if (bVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = bVar.f22171a;
                }
                bVar.m48065a(i);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$b */
    /* loaded from: classes4.dex */
    public final class HandlerC6740b<T extends AbstractC6741c> extends Handler implements Runnable {

        /* renamed from: c */
        private static final String f22165c = "LoadTask";

        /* renamed from: d */
        private static final int f22166d = 0;

        /* renamed from: e */
        private static final int f22167e = 1;

        /* renamed from: f */
        private static final int f22168f = 2;

        /* renamed from: g */
        private static final int f22169g = 3;

        /* renamed from: h */
        private static final int f22170h = 4;

        /* renamed from: a */
        public final int f22171a;

        /* renamed from: i */
        private final T f22173i;

        /* renamed from: j */
        private final long f22174j;
        @AbstractC0209ag

        /* renamed from: k */
        private AbstractC6739a<T> f22175k;

        /* renamed from: l */
        private IOException f22176l;

        /* renamed from: m */
        private int f22177m;

        /* renamed from: n */
        private volatile Thread f22178n;

        /* renamed from: o */
        private volatile boolean f22179o;

        /* renamed from: p */
        private volatile boolean f22180p;

        public HandlerC6740b(Looper looper, T t, AbstractC6739a<T> aVar, int i, long j) {
            super(looper);
            this.f22173i = t;
            this.f22175k = aVar;
            this.f22171a = i;
            this.f22174j = j;
        }

        /* renamed from: a */
        public void m48065a(int i) throws IOException {
            IOException iOException = this.f22176l;
            if (iOException != null && this.f22177m > i) {
                throw iOException;
            }
        }

        /* renamed from: a */
        public void m48064a(long j) {
            C6808a.m47822b(Loader.this.f22163f == null);
            Loader.this.f22163f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m48066a();
            }
        }

        /* renamed from: a */
        public void m48063a(boolean z) {
            this.f22180p = z;
            this.f22176l = null;
            if (hasMessages(0)) {
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                this.f22179o = true;
                this.f22173i.mo47858a();
                if (this.f22178n != null) {
                    this.f22178n.interrupt();
                }
            }
            if (z) {
                m48062b();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.f22175k.mo48067a((AbstractC6739a<T>) this.f22173i, elapsedRealtime, elapsedRealtime - this.f22174j, true);
                this.f22175k = null;
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f22178n = Thread.currentThread();
                if (!this.f22179o) {
                    C6810ab.m47809a("load:" + this.f22173i.getClass().getSimpleName());
                    try {
                        this.f22173i.mo47856b();
                        C6810ab.m47810a();
                    } catch (Throwable th) {
                        C6810ab.m47810a();
                        throw th;
                    }
                }
                if (!this.f22180p) {
                    sendEmptyMessage(2);
                }
            } catch (IOException e) {
                if (!this.f22180p) {
                    obtainMessage(3, e).sendToTarget();
                }
            } catch (OutOfMemoryError e2) {
                Log.e(f22165c, "OutOfMemory error loading stream", e2);
                if (!this.f22180p) {
                    obtainMessage(3, new UnexpectedLoaderException(e2)).sendToTarget();
                }
            } catch (Error e3) {
                Log.e(f22165c, "Unexpected error loading stream", e3);
                if (!this.f22180p) {
                    obtainMessage(4, e3).sendToTarget();
                }
                throw e3;
            } catch (InterruptedException unused) {
                C6808a.m47822b(this.f22179o);
                if (!this.f22180p) {
                    sendEmptyMessage(2);
                }
            } catch (Exception e4) {
                Log.e(f22165c, "Unexpected exception loading stream", e4);
                if (!this.f22180p) {
                    obtainMessage(3, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f22180p) {
                if (message.what == 0) {
                    m48066a();
                } else if (message.what != 4) {
                    m48062b();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = elapsedRealtime - this.f22174j;
                    if (this.f22179o) {
                        this.f22175k.mo48067a((AbstractC6739a<T>) this.f22173i, elapsedRealtime, j, false);
                        return;
                    }
                    int i = message.what;
                    int i2 = 1;
                    if (i == 1) {
                        this.f22175k.mo48067a((AbstractC6739a<T>) this.f22173i, elapsedRealtime, j, false);
                    } else if (i == 2) {
                        try {
                            this.f22175k.mo48069a(this.f22173i, elapsedRealtime, j);
                        } catch (RuntimeException e) {
                            Log.e(f22165c, "Unexpected exception handling load completed", e);
                            Loader.this.f22164g = new UnexpectedLoaderException(e);
                        }
                    } else if (i == 3) {
                        this.f22176l = (IOException) message.obj;
                        int a = this.f22175k.mo48068a((AbstractC6739a<T>) this.f22173i, elapsedRealtime, j, this.f22176l);
                        if (a == 3) {
                            Loader.this.f22164g = this.f22176l;
                        } else if (a != 2) {
                            if (a != 1) {
                                i2 = 1 + this.f22177m;
                            }
                            this.f22177m = i2;
                            m48064a(m48061c());
                        }
                    }
                } else {
                    throw ((Error) message.obj);
                }
            }
        }

        /* renamed from: a */
        private void m48066a() {
            this.f22176l = null;
            Loader.this.f22162e.execute(Loader.this.f22163f);
        }

        /* renamed from: b */
        private void m48062b() {
            Loader.this.f22163f = null;
        }

        /* renamed from: c */
        private long m48061c() {
            return Math.min((this.f22177m - 1) * 1000, 5000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.Loader$e */
    /* loaded from: classes4.dex */
    public static final class RunnableC6743e implements Runnable {

        /* renamed from: a */
        private final AbstractC6742d f22181a;

        public RunnableC6743e(AbstractC6742d dVar) {
            this.f22181a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f22181a.mo48060g();
        }
    }
}
