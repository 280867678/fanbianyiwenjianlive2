package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2496n0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.upstream.f0 */
/* loaded from: classes.dex */
public final class C4585f0 implements AbstractC4596g0 {

    /* renamed from: a */
    public static final C4588c f17533a = m12138h(false, -9223372036854775807L);

    /* renamed from: b */
    public static final C4588c f17534b = m12138h(true, -9223372036854775807L);

    /* renamed from: c */
    public static final C4588c f17535c = new C4588c(2, -9223372036854775807L);

    /* renamed from: d */
    public static final C4588c f17536d = new C4588c(3, -9223372036854775807L);

    /* renamed from: e */
    private final ExecutorService f17537e;

    /* renamed from: f */
    private HandlerC4589d<? extends AbstractC4590e> f17538f;

    /* renamed from: g */
    private IOException f17539g;

    /* renamed from: com.google.android.exoplayer2.upstream.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4587b<T extends AbstractC4590e> {
        /* renamed from: k */
        void mo12131k(T t, long j, long j2, boolean z);

        /* renamed from: l */
        void mo12130l(T t, long j, long j2);

        /* renamed from: t */
        C4588c mo12129t(T t, long j, long j2, IOException iOException, int i);
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$c */
    /* loaded from: classes.dex */
    public static final class C4588c {

        /* renamed from: a */
        private final int f17540a;

        /* renamed from: b */
        private final long f17541b;

        private C4588c(int i, long j) {
            this.f17540a = i;
            this.f17541b = j;
        }

        /* renamed from: c */
        public boolean m12126c() {
            int i = this.f17540a;
            return i == 0 || i == 1;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.google.android.exoplayer2.upstream.f0$d */
    /* loaded from: classes.dex */
    public final class HandlerC4589d<T extends AbstractC4590e> extends Handler implements Runnable {

        /* renamed from: a */
        public final int f17542a;

        /* renamed from: b */
        private final T f17543b;

        /* renamed from: c */
        private final long f17544c;

        /* renamed from: d */
        private AbstractC4587b<T> f17545d;

        /* renamed from: e */
        private IOException f17546e;

        /* renamed from: f */
        private int f17547f;

        /* renamed from: g */
        private Thread f17548g;

        /* renamed from: h */
        private boolean f17549h;

        /* renamed from: i */
        private volatile boolean f17550i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC4589d(Looper looper, T t, AbstractC4587b<T> abstractC4587b, int i, long j) {
            super(looper);
            C4585f0.this = r1;
            this.f17543b = t;
            this.f17545d = abstractC4587b;
            this.f17542a = i;
            this.f17544c = j;
        }

        /* renamed from: b */
        private void m12124b() {
            this.f17546e = null;
            C4585f0.this.f17537e.execute((Runnable) C2469f.m18567e(C4585f0.this.f17538f));
        }

        /* renamed from: c */
        private void m12123c() {
            C4585f0.this.f17538f = null;
        }

        /* renamed from: d */
        private long m12122d() {
            return Math.min((this.f17547f - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
        }

        /* renamed from: a */
        public void m12125a(boolean z) {
            this.f17550i = z;
            this.f17546e = null;
            if (hasMessages(0)) {
                this.f17549h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f17549h = true;
                    this.f17543b.mo12107c();
                    Thread thread = this.f17548g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                m12123c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((AbstractC4587b) C2469f.m18567e(this.f17545d)).mo12131k(this.f17543b, elapsedRealtime, elapsedRealtime - this.f17544c, true);
                this.f17545d = null;
            }
        }

        /* renamed from: e */
        public void m12121e(int i) {
            IOException iOException = this.f17546e;
            if (iOException == null || this.f17547f <= i) {
                return;
            }
            throw iOException;
        }

        /* renamed from: f */
        public void m12120f(long j) {
            C2469f.m18566f(C4585f0.this.f17538f == null);
            C4585f0.this.f17538f = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                m12124b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f17550i) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                m12124b();
            } else if (i == 3) {
                throw ((Error) message.obj);
            } else {
                m12123c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.f17544c;
                AbstractC4587b abstractC4587b = (AbstractC4587b) C2469f.m18567e(this.f17545d);
                if (this.f17549h) {
                    abstractC4587b.mo12131k(this.f17543b, elapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 == 1) {
                    try {
                        abstractC4587b.mo12130l(this.f17543b, elapsedRealtime, j);
                    } catch (RuntimeException e) {
                        C2509u.m18307d("LoadTask", "Unexpected exception handling load completed", e);
                        C4585f0.this.f17539g = new C4593h(e);
                    }
                } else if (i2 != 2) {
                } else {
                    IOException iOException = (IOException) message.obj;
                    this.f17546e = iOException;
                    int i3 = this.f17547f + 1;
                    this.f17547f = i3;
                    C4588c mo12129t = abstractC4587b.mo12129t(this.f17543b, elapsedRealtime, j, iOException, i3);
                    if (mo12129t.f17540a == 3) {
                        C4585f0.this.f17539g = this.f17546e;
                    } else if (mo12129t.f17540a == 2) {
                    } else {
                        if (mo12129t.f17540a == 1) {
                            this.f17547f = 1;
                        }
                        m12120f(mo12129t.f17541b != -9223372036854775807L ? mo12129t.f17541b : m12122d());
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            C4593h c4593h;
            Message obtainMessage;
            boolean z;
            try {
                synchronized (this) {
                    z = !this.f17549h;
                    this.f17548g = Thread.currentThread();
                }
                if (z) {
                    String simpleName = this.f17543b.getClass().getSimpleName();
                    C2496n0.m18474a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f17543b.mo12109a();
                        C2496n0.m18472c();
                    } catch (Throwable th) {
                        C2496n0.m18472c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f17548g = null;
                    Thread.interrupted();
                }
                if (this.f17550i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.f17550i) {
                    return;
                }
                obtainMessage = obtainMessage(2, e);
                obtainMessage.sendToTarget();
            } catch (Error e2) {
                C2509u.m18307d("LoadTask", "Unexpected error loading stream", e2);
                if (!this.f17550i) {
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                C2509u.m18307d("LoadTask", "Unexpected exception loading stream", e3);
                if (this.f17550i) {
                    return;
                }
                c4593h = new C4593h(e3);
                obtainMessage = obtainMessage(2, c4593h);
                obtainMessage.sendToTarget();
            } catch (OutOfMemoryError e4) {
                C2509u.m18307d("LoadTask", "OutOfMemory error loading stream", e4);
                if (this.f17550i) {
                    return;
                }
                c4593h = new C4593h(e4);
                obtainMessage = obtainMessage(2, c4593h);
                obtainMessage.sendToTarget();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$e */
    /* loaded from: classes.dex */
    public interface AbstractC4590e {
        /* renamed from: a */
        void mo12109a();

        /* renamed from: c */
        void mo12107c();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$f */
    /* loaded from: classes.dex */
    public interface AbstractC4591f {
        /* renamed from: j */
        void mo12119j();
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$g */
    /* loaded from: classes.dex */
    public static final class RunnableC4592g implements Runnable {

        /* renamed from: a */
        private final AbstractC4591f f17552a;

        public RunnableC4592g(AbstractC4591f abstractC4591f) {
            this.f17552a = abstractC4591f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17552a.mo12119j();
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.f0$h */
    /* loaded from: classes.dex */
    public static final class C4593h extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C4593h(Throwable th) {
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

    public C4585f0(String str) {
        this.f17537e = C2500p0.m18363x0(str);
    }

    /* renamed from: h */
    public static C4588c m12138h(boolean z, long j) {
        return new C4588c(z ? 1 : 0, j);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4596g0
    /* renamed from: a */
    public void mo12118a() {
        m12135k(Integer.MIN_VALUE);
    }

    /* renamed from: f */
    public void m12140f() {
        ((HandlerC4589d) C2469f.m18564h(this.f17538f)).m12125a(false);
    }

    /* renamed from: g */
    public void m12139g() {
        this.f17539g = null;
    }

    /* renamed from: i */
    public boolean m12137i() {
        return this.f17539g != null;
    }

    /* renamed from: j */
    public boolean m12136j() {
        return this.f17538f != null;
    }

    /* renamed from: k */
    public void m12135k(int i) {
        IOException iOException = this.f17539g;
        if (iOException == null) {
            HandlerC4589d<? extends AbstractC4590e> handlerC4589d = this.f17538f;
            if (handlerC4589d == null) {
                return;
            }
            if (i == Integer.MIN_VALUE) {
                i = handlerC4589d.f17542a;
            }
            handlerC4589d.m12121e(i);
            return;
        }
        throw iOException;
    }

    /* renamed from: l */
    public void m12134l() {
        m12133m(null);
    }

    /* renamed from: m */
    public void m12133m(AbstractC4591f abstractC4591f) {
        HandlerC4589d<? extends AbstractC4590e> handlerC4589d = this.f17538f;
        if (handlerC4589d != null) {
            handlerC4589d.m12125a(true);
        }
        if (abstractC4591f != null) {
            this.f17537e.execute(new RunnableC4592g(abstractC4591f));
        }
        this.f17537e.shutdown();
    }

    /* renamed from: n */
    public <T extends AbstractC4590e> long m12132n(T t, AbstractC4587b<T> abstractC4587b, int i) {
        this.f17539g = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC4589d((Looper) C2469f.m18564h(Looper.myLooper()), t, abstractC4587b, i, elapsedRealtime).m12120f(0L);
        return elapsedRealtime;
    }
}
