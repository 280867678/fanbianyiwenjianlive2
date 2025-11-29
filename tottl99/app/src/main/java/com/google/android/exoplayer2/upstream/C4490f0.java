package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2454n0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.upstream.f0 */
/* loaded from: classes.dex */
public final class C4490f0 implements AbstractC4501g0 {

    /* renamed from: a */
    public static final C4493c f17347a = m19458h(false, -9223372036854775807L);

    /* renamed from: b */
    public static final C4493c f17348b = m19458h(true, -9223372036854775807L);

    /* renamed from: c */
    public static final C4493c f17349c = new C4493c(2, -9223372036854775807L);

    /* renamed from: d */
    public static final C4493c f17350d = new C4493c(3, -9223372036854775807L);

    /* renamed from: e */
    private final ExecutorService f17351e;

    /* renamed from: f */
    private HandlerC4494d<? extends AbstractC4495e> f17352f;

    /* renamed from: g */
    private IOException f17353g;

    /* renamed from: com.google.android.exoplayer2.upstream.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4492b<T extends AbstractC4495e> {
        /* renamed from: k */
        void mo8364k(T t, long j, long j2, boolean z);

        /* renamed from: l */
        void mo8365l(T t, long j, long j2);

        /* renamed from: t */
        C4493c mo8366t(T t, long j, long j2, IOException iOException, int i);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$c */
    /* loaded from: classes.dex */
    public static final class C4493c {

        /* renamed from: a */
        private final int f17354a;

        /* renamed from: b */
        private final long f17355b;

        private C4493c(int i, long j) {
            this.f17354a = i;
            this.f17355b = j;
        }

        /* renamed from: c */
        public boolean mo15734c() {
            int i = this.f17354a;
            return i == 0 || i == 1;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.upstream.f0$d */
    /* loaded from: classes.dex */
    public final class HandlerC4494d<T extends AbstractC4495e> extends Handler implements Runnable {

        /* renamed from: a */
        public final int f17356a;

        /* renamed from: b */
        private final T f17357b;

        /* renamed from: c */
        private final long f17358c;

        /* renamed from: d */
        private AbstractC4492b<T> f17359d;

        /* renamed from: e */
        private IOException f17360e;

        /* renamed from: f */
        private int f17361f;

        /* renamed from: g */
        private Thread f17362g;

        /* renamed from: h */
        private boolean f17363h;

        /* renamed from: i */
        private volatile boolean f17364i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC4494d(Looper looper, T t, AbstractC4492b<T> abstractC4492b, int i, long j) {
            super(looper);
            C4490f0.this = r1;
            this.f17357b = t;
            this.f17359d = abstractC4492b;
            this.f17356a = i;
            this.f17358c = j;
        }

        /* renamed from: b */
        private void m19474b() {
            this.f17360e = null;
            C4490f0.this.f17351e.execute((Runnable) C2427f.m11766e(C4490f0.this.f17352f));
        }

        /* renamed from: c */
        private void m19475c() {
            C4490f0.this.f17352f = null;
        }

        /* renamed from: d */
        private long m19476d() {
            return Math.min((this.f17361f - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
        }

        /* renamed from: a */
        public void mo15735a(boolean z) {
            this.f17364i = z;
            this.f17360e = null;
            if (hasMessages(0)) {
                this.f17363h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f17363h = true;
                    this.f17357b.mo8369c();
                    Thread thread = this.f17362g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                m19475c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((AbstractC4492b) C2427f.m11766e(this.f17359d)).mo8364k(this.f17357b, elapsedRealtime, elapsedRealtime - this.f17358c, true);
                this.f17359d = null;
            }
        }

        /* renamed from: e */
        public void mo15736e(int i) {
            IOException iOException = this.f17360e;
            if (iOException == null || this.f17361f <= i) {
                return;
            }
            throw iOException;
        }

        /* renamed from: f */
        public void mo15737f(long j) {
            C2427f.m11767f(C4490f0.this.f17352f == null);
            C4490f0.this.f17352f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m19474b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f17364i) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                m19474b();
            } else if (i == 3) {
                throw ((Error) message.obj);
            } else {
                m19475c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.f17358c;
                AbstractC4492b abstractC4492b = (AbstractC4492b) C2427f.m11766e(this.f17359d);
                if (this.f17363h) {
                    abstractC4492b.mo8364k(this.f17357b, elapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 == 1) {
                    try {
                        abstractC4492b.mo8365l(this.f17357b, elapsedRealtime, j);
                    } catch (RuntimeException e) {
                        C2467u.m12050d("LoadTask", "Unexpected exception handling load completed", e);
                        C4490f0.this.f17353g = new C4498h(e);
                    }
                } else if (i2 != 2) {
                } else {
                    IOException iOException = (IOException) message.obj;
                    this.f17360e = iOException;
                    int i3 = this.f17361f + 1;
                    this.f17361f = i3;
                    C4493c mo8366t = abstractC4492b.mo8366t(this.f17357b, elapsedRealtime, j, iOException, i3);
                    if (mo8366t.f17354a == 3) {
                        C4490f0.this.f17353g = this.f17360e;
                    } else if (mo8366t.f17354a == 2) {
                    } else {
                        if (mo8366t.f17354a == 1) {
                            this.f17361f = 1;
                        }
                        mo15737f(mo8366t.f17355b != -9223372036854775807L ? mo8366t.f17355b : m19476d());
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            C4498h c4498h;
            Message obtainMessage;
            boolean z;
            try {
                synchronized (this) {
                    z = !this.f17363h;
                    this.f17362g = Thread.currentThread();
                }
                if (z) {
                    String simpleName = this.f17357b.getClass().getSimpleName();
                    C2454n0.m11882a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f17357b.mo8367a();
                        C2454n0.m11884c();
                    } catch (Throwable th) {
                        C2454n0.m11884c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f17362g = null;
                    Thread.interrupted();
                }
                if (this.f17364i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.f17364i) {
                    return;
                }
                obtainMessage = obtainMessage(2, e);
                obtainMessage.sendToTarget();
            } catch (Error e2) {
                C2467u.m12050d("LoadTask", "Unexpected error loading stream", e2);
                if (!this.f17364i) {
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                C2467u.m12050d("LoadTask", "Unexpected exception loading stream", e3);
                if (this.f17364i) {
                    return;
                }
                c4498h = new C4498h(e3);
                obtainMessage = obtainMessage(2, c4498h);
                obtainMessage.sendToTarget();
            } catch (OutOfMemoryError e4) {
                C2467u.m12050d("LoadTask", "OutOfMemory error loading stream", e4);
                if (this.f17364i) {
                    return;
                }
                c4498h = new C4498h(e4);
                obtainMessage = obtainMessage(2, c4498h);
                obtainMessage.sendToTarget();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$e */
    /* loaded from: classes.dex */
    public interface AbstractC4495e {
        /* renamed from: a */
        void mo8367a();

        /* renamed from: c */
        void mo8369c();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$f */
    /* loaded from: classes.dex */
    public interface AbstractC4496f {
        /* renamed from: j */
        void mo8363j();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$g */
    /* loaded from: classes.dex */
    public static final class RunnableC4497g implements Runnable {

        /* renamed from: a */
        private final AbstractC4496f f17366a;

        public RunnableC4497g(AbstractC4496f abstractC4496f) {
            this.f17366a = abstractC4496f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17366a.mo8363j();
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$h */
    /* loaded from: classes.dex */
    public static final class C4498h extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4498h(Throwable th) {
            super(r3.toString(), th);
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            StringBuilder sb = new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length());
            sb.append("Unexpected ");
            sb.append(simpleName);
            sb.append(": ");
            sb.append(message);
        }
    }

    public C4490f0(String str) {
        this.f17351e = C2458p0.m11993x0(str);
    }

    /* renamed from: h */
    public static C4493c m19458h(boolean z, long j) {
        return new C4493c(z ? 1 : 0, j);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4501g0
    /* renamed from: a */
    public void mo15042a() {
        mo15730k(Integer.MIN_VALUE);
    }

    /* renamed from: f */
    public void mo15726f() {
        ((HandlerC4494d) C2427f.m11769h(this.f17352f)).mo15735a(false);
    }

    /* renamed from: g */
    public void mo15727g() {
        this.f17353g = null;
    }

    /* renamed from: i */
    public boolean mo15728i() {
        return this.f17353g != null;
    }

    /* renamed from: j */
    public boolean mo15729j() {
        return this.f17352f != null;
    }

    /* renamed from: k */
    public void mo15730k(int i) {
        IOException iOException = this.f17353g;
        if (iOException == null) {
            HandlerC4494d<? extends AbstractC4495e> handlerC4494d = this.f17352f;
            if (handlerC4494d == null) {
                return;
            }
            if (i == Integer.MIN_VALUE) {
                i = handlerC4494d.f17356a;
            }
            handlerC4494d.mo15736e(i);
            return;
        }
        throw iOException;
    }

    /* renamed from: l */
    public void mo15731l() {
        mo15732m(null);
    }

    /* renamed from: m */
    public void mo15732m(AbstractC4496f abstractC4496f) {
        HandlerC4494d<? extends AbstractC4495e> handlerC4494d = this.f17352f;
        if (handlerC4494d != null) {
            handlerC4494d.mo15735a(true);
        }
        if (abstractC4496f != null) {
            this.f17351e.execute(new RunnableC4497g(abstractC4496f));
        }
        this.f17351e.shutdown();
    }

    /* renamed from: n */
    public <T extends AbstractC4495e> long mo15733n(T t, AbstractC4492b<T> abstractC4492b, int i) {
        this.f17353g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC4494d((Looper) C2427f.m11769h(Looper.myLooper()), t, abstractC4492b, i, elapsedRealtime).mo15737f(0L);
        return elapsedRealtime;
    }
}
