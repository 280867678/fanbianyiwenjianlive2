package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2472n0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.upstream.f0 */
/* loaded from: classes.dex */
public final class C4512f0 implements AbstractC4523g0 {

    /* renamed from: a */
    public static final C4515c f17360a = m11228h(false, -9223372036854775807L);

    /* renamed from: b */
    public static final C4515c f17361b = m11228h(true, -9223372036854775807L);

    /* renamed from: c */
    public static final C4515c f17362c = new C4515c(2, -9223372036854775807L);

    /* renamed from: d */
    public static final C4515c f17363d = new C4515c(3, -9223372036854775807L);

    /* renamed from: e */
    private final ExecutorService f17364e;

    /* renamed from: f */
    private HandlerC4516d<? extends AbstractC4517e> f17365f;

    /* renamed from: g */
    private IOException f17366g;

    /* renamed from: com.google.android.exoplayer2.upstream.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4514b<T extends AbstractC4517e> {
        /* renamed from: k */
        void mo11221k(T t, long j, long j2, boolean z);

        /* renamed from: l */
        void mo11220l(T t, long j, long j2);

        /* renamed from: t */
        C4515c mo11219t(T t, long j, long j2, IOException iOException, int i);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$c */
    /* loaded from: classes.dex */
    public static final class C4515c {

        /* renamed from: a */
        private final int f17367a;

        /* renamed from: b */
        private final long f17368b;

        private C4515c(int i, long j) {
            this.f17367a = i;
            this.f17368b = j;
        }

        /* renamed from: c */
        public boolean m11216c() {
            int i = this.f17367a;
            return i == 0 || i == 1;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.upstream.f0$d */
    /* loaded from: classes.dex */
    public final class HandlerC4516d<T extends AbstractC4517e> extends Handler implements Runnable {

        /* renamed from: a */
        public final int f17369a;

        /* renamed from: b */
        private final T f17370b;

        /* renamed from: c */
        private final long f17371c;

        /* renamed from: d */
        private AbstractC4514b<T> f17372d;

        /* renamed from: e */
        private IOException f17373e;

        /* renamed from: f */
        private int f17374f;

        /* renamed from: g */
        private Thread f17375g;

        /* renamed from: h */
        private boolean f17376h;

        /* renamed from: i */
        private volatile boolean f17377i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC4516d(Looper looper, T t, AbstractC4514b<T> abstractC4514b, int i, long j) {
            super(looper);
            C4512f0.this = r1;
            this.f17370b = t;
            this.f17372d = abstractC4514b;
            this.f17369a = i;
            this.f17371c = j;
        }

        /* renamed from: b */
        private void m11214b() {
            this.f17373e = null;
            C4512f0.this.f17364e.execute((Runnable) C2445f.m17560e(C4512f0.this.f17365f));
        }

        /* renamed from: c */
        private void m11213c() {
            C4512f0.this.f17365f = null;
        }

        /* renamed from: d */
        private long m11212d() {
            return Math.min((this.f17374f - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
        }

        /* renamed from: a */
        public void m11215a(boolean z) {
            this.f17377i = z;
            this.f17373e = null;
            if (hasMessages(0)) {
                this.f17376h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f17376h = true;
                    this.f17370b.mo11197c();
                    Thread thread = this.f17375g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                m11213c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((AbstractC4514b) C2445f.m17560e(this.f17372d)).mo11221k(this.f17370b, elapsedRealtime, elapsedRealtime - this.f17371c, true);
                this.f17372d = null;
            }
        }

        /* renamed from: e */
        public void m11211e(int i) {
            IOException iOException = this.f17373e;
            if (iOException == null || this.f17374f <= i) {
                return;
            }
            throw iOException;
        }

        /* renamed from: f */
        public void m11210f(long j) {
            C2445f.m17559f(C4512f0.this.f17365f == null);
            C4512f0.this.f17365f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m11214b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f17377i) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                m11214b();
            } else if (i == 3) {
                throw ((Error) message.obj);
            } else {
                m11213c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.f17371c;
                AbstractC4514b abstractC4514b = (AbstractC4514b) C2445f.m17560e(this.f17372d);
                if (this.f17376h) {
                    abstractC4514b.mo11221k(this.f17370b, elapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 == 1) {
                    try {
                        abstractC4514b.mo11220l(this.f17370b, elapsedRealtime, j);
                    } catch (RuntimeException e) {
                        C2485u.m17300d("LoadTask", "Unexpected exception handling load completed", e);
                        C4512f0.this.f17366g = new C4520h(e);
                    }
                } else if (i2 != 2) {
                } else {
                    IOException iOException = (IOException) message.obj;
                    this.f17373e = iOException;
                    int i3 = this.f17374f + 1;
                    this.f17374f = i3;
                    C4515c mo11219t = abstractC4514b.mo11219t(this.f17370b, elapsedRealtime, j, iOException, i3);
                    if (mo11219t.f17367a == 3) {
                        C4512f0.this.f17366g = this.f17373e;
                    } else if (mo11219t.f17367a == 2) {
                    } else {
                        if (mo11219t.f17367a == 1) {
                            this.f17374f = 1;
                        }
                        m11210f(mo11219t.f17368b != -9223372036854775807L ? mo11219t.f17368b : m11212d());
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            C4520h c4520h;
            Message obtainMessage;
            boolean z;
            try {
                synchronized (this) {
                    z = !this.f17376h;
                    this.f17375g = Thread.currentThread();
                }
                if (z) {
                    String simpleName = this.f17370b.getClass().getSimpleName();
                    C2472n0.m17467a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f17370b.mo11199a();
                        C2472n0.m17465c();
                    } catch (Throwable th) {
                        C2472n0.m17465c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f17375g = null;
                    Thread.interrupted();
                }
                if (this.f17377i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.f17377i) {
                    return;
                }
                obtainMessage = obtainMessage(2, e);
                obtainMessage.sendToTarget();
            } catch (Error e2) {
                C2485u.m17300d("LoadTask", "Unexpected error loading stream", e2);
                if (!this.f17377i) {
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                C2485u.m17300d("LoadTask", "Unexpected exception loading stream", e3);
                if (this.f17377i) {
                    return;
                }
                c4520h = new C4520h(e3);
                obtainMessage = obtainMessage(2, c4520h);
                obtainMessage.sendToTarget();
            } catch (OutOfMemoryError e4) {
                C2485u.m17300d("LoadTask", "OutOfMemory error loading stream", e4);
                if (this.f17377i) {
                    return;
                }
                c4520h = new C4520h(e4);
                obtainMessage = obtainMessage(2, c4520h);
                obtainMessage.sendToTarget();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$e */
    /* loaded from: classes.dex */
    public interface AbstractC4517e {
        /* renamed from: a */
        void mo11199a();

        /* renamed from: c */
        void mo11197c();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$f */
    /* loaded from: classes.dex */
    public interface AbstractC4518f {
        /* renamed from: j */
        void mo11209j();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$g */
    /* loaded from: classes.dex */
    public static final class RunnableC4519g implements Runnable {

        /* renamed from: a */
        private final AbstractC4518f f17379a;

        public RunnableC4519g(AbstractC4518f abstractC4518f) {
            this.f17379a = abstractC4518f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17379a.mo11209j();
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$h */
    /* loaded from: classes.dex */
    public static final class C4520h extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4520h(Throwable th) {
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

    public C4512f0(String str) {
        this.f17364e = C2476p0.m17356x0(str);
    }

    /* renamed from: h */
    public static C4515c m11228h(boolean z, long j) {
        return new C4515c(z ? 1 : 0, j);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4523g0
    /* renamed from: a */
    public void mo11208a() {
        m11225k(Integer.MIN_VALUE);
    }

    /* renamed from: f */
    public void m11230f() {
        ((HandlerC4516d) C2445f.m17557h(this.f17365f)).m11215a(false);
    }

    /* renamed from: g */
    public void m11229g() {
        this.f17366g = null;
    }

    /* renamed from: i */
    public boolean m11227i() {
        return this.f17366g != null;
    }

    /* renamed from: j */
    public boolean m11226j() {
        return this.f17365f != null;
    }

    /* renamed from: k */
    public void m11225k(int i) {
        IOException iOException = this.f17366g;
        if (iOException == null) {
            HandlerC4516d<? extends AbstractC4517e> handlerC4516d = this.f17365f;
            if (handlerC4516d == null) {
                return;
            }
            if (i == Integer.MIN_VALUE) {
                i = handlerC4516d.f17369a;
            }
            handlerC4516d.m11211e(i);
            return;
        }
        throw iOException;
    }

    /* renamed from: l */
    public void m11224l() {
        m11223m(null);
    }

    /* renamed from: m */
    public void m11223m(AbstractC4518f abstractC4518f) {
        HandlerC4516d<? extends AbstractC4517e> handlerC4516d = this.f17365f;
        if (handlerC4516d != null) {
            handlerC4516d.m11215a(true);
        }
        if (abstractC4518f != null) {
            this.f17364e.execute(new RunnableC4519g(abstractC4518f));
        }
        this.f17364e.shutdown();
    }

    /* renamed from: n */
    public <T extends AbstractC4517e> long m11222n(T t, AbstractC4514b<T> abstractC4514b, int i) {
        this.f17366g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC4516d((Looper) C2445f.m17557h(Looper.myLooper()), t, abstractC4514b, i, elapsedRealtime).m11210f(0L);
        return elapsedRealtime;
    }
}
