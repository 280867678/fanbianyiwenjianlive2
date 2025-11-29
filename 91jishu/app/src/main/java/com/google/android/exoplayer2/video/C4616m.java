package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2477q;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.RunnableC2468n;

/* renamed from: com.google.android.exoplayer2.video.m */
/* loaded from: classes.dex */
public final class C4616m extends Surface {

    /* renamed from: a */
    private static int f17706a;

    /* renamed from: b */
    private static boolean f17707b;

    /* renamed from: c */
    public final boolean f17708c;

    /* renamed from: d */
    private final HandlerThreadC4618b f17709d;

    /* renamed from: e */
    private boolean f17710e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.m$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC4618b extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        private RunnableC2468n f17711a;

        /* renamed from: b */
        private Handler f17712b;

        /* renamed from: c */
        private Error f17713c;

        /* renamed from: d */
        private RuntimeException f17714d;

        /* renamed from: e */
        private C4616m f17715e;

        public HandlerThreadC4618b() {
            super("ExoPlayer:DummySurface");
        }

        /* renamed from: b */
        private void m10910b(int i) {
            C2445f.m17560e(this.f17711a);
            this.f17711a.m17470h(i);
            this.f17715e = new C4616m(this, this.f17711a.m17471g(), i != 0);
        }

        /* renamed from: d */
        private void m10908d() {
            C2445f.m17560e(this.f17711a);
            this.f17711a.m17469i();
        }

        /* renamed from: a */
        public C4616m m10911a(int i) {
            boolean z;
            start();
            this.f17712b = new Handler(getLooper(), this);
            this.f17711a = new RunnableC2468n(this.f17712b);
            synchronized (this) {
                z = false;
                this.f17712b.obtainMessage(1, i, 0).sendToTarget();
                while (this.f17715e == null && this.f17714d == null && this.f17713c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f17714d;
            if (runtimeException == null) {
                Error error = this.f17713c;
                if (error != null) {
                    throw error;
                }
                return (C4616m) C2445f.m17560e(this.f17715e);
            }
            throw runtimeException;
        }

        /* renamed from: c */
        public void m10909c() {
            C2445f.m17560e(this.f17712b);
            this.f17712b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        m10908d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    m10910b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    C2485u.m17300d("DummySurface", "Failed to initialize dummy surface", e);
                    this.f17713c = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    C2485u.m17300d("DummySurface", "Failed to initialize dummy surface", e2);
                    this.f17714d = e2;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    private C4616m(HandlerThreadC4618b handlerThreadC4618b, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f17709d = handlerThreadC4618b;
        this.f17708c = z;
    }

    /* renamed from: C */
    public static synchronized boolean m10914C(Context context) {
        boolean z;
        synchronized (C4616m.class) {
            z = true;
            if (!f17707b) {
                f17706a = m10912l(context);
                f17707b = true;
            }
            if (f17706a == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: D */
    public static C4616m m10913D(Context context, boolean z) {
        int i = 0;
        C2445f.m17559f(!z || m10914C(context));
        HandlerThreadC4618b handlerThreadC4618b = new HandlerThreadC4618b();
        if (z) {
            i = f17706a;
        }
        return handlerThreadC4618b.m10911a(i);
    }

    /* renamed from: l */
    private static int m10912l(Context context) {
        if (C2477q.m17344h(context)) {
            return C2477q.m17343i() ? 1 : 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f17709d) {
            if (!this.f17710e) {
                this.f17709d.m10909c();
                this.f17710e = true;
            }
        }
    }
}
