package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2459q;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.RunnableC2450n;

/* renamed from: com.google.android.exoplayer2.video.m */
/* loaded from: classes.dex */
public final class C4594m extends Surface {

    /* renamed from: a */
    private static int f17693a;

    /* renamed from: b */
    private static boolean f17694b;

    /* renamed from: c */
    public final boolean f17695c;

    /* renamed from: d */
    private final HandlerThreadC4596b f17696d;

    /* renamed from: e */
    private boolean f17697e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.m$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC4596b extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        private RunnableC2450n f17698a;

        /* renamed from: b */
        private Handler f17699b;

        /* renamed from: c */
        private Error f17700c;

        /* renamed from: d */
        private RuntimeException f17701d;

        /* renamed from: e */
        private C4594m f17702e;

        public HandlerThreadC4596b() {
            super("ExoPlayer:DummySurface");
        }

        /* renamed from: b */
        private void m19871b(int i) {
            C2427f.m11766e(this.f17698a);
            this.f17698a.mo8964h(i);
            this.f17702e = new C4594m(this, this.f17698a.mo8963g(), i != 0);
        }

        /* renamed from: d */
        private void m19872d() {
            C2427f.m11766e(this.f17698a);
            this.f17698a.mo8965i();
        }

        /* renamed from: a */
        public C4594m mo15916a(int i) {
            boolean z;
            start();
            this.f17699b = new Handler(getLooper(), this);
            this.f17698a = new RunnableC2450n(this.f17699b);
            synchronized (this) {
                z = false;
                this.f17699b.obtainMessage(1, i, 0).sendToTarget();
                while (this.f17702e == null && this.f17701d == null && this.f17700c == null) {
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
            RuntimeException runtimeException = this.f17701d;
            if (runtimeException == null) {
                Error error = this.f17700c;
                if (error != null) {
                    throw error;
                }
                return (C4594m) C2427f.m11766e(this.f17702e);
            }
            throw runtimeException;
        }

        /* renamed from: c */
        public void mo15917c() {
            C2427f.m11766e(this.f17699b);
            this.f17699b.sendEmptyMessage(2);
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
                        m19872d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    m19871b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    C2467u.m12050d("DummySurface", "Failed to initialize dummy surface", e);
                    this.f17700c = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    C2467u.m12050d("DummySurface", "Failed to initialize dummy surface", e2);
                    this.f17701d = e2;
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

    private C4594m(HandlerThreadC4596b handlerThreadC4596b, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f17696d = handlerThreadC4596b;
        this.f17695c = z;
    }

    /* renamed from: C */
    public static synchronized boolean m19868C(Context context) {
        boolean z;
        synchronized (C4594m.class) {
            z = true;
            if (!f17694b) {
                f17693a = m19870l(context);
                f17694b = true;
            }
            if (f17693a == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: D */
    public static C4594m m19869D(Context context, boolean z) {
        int i = 0;
        C2427f.m11767f(!z || m19868C(context));
        HandlerThreadC4596b handlerThreadC4596b = new HandlerThreadC4596b();
        if (z) {
            i = f17693a;
        }
        return handlerThreadC4596b.mo15916a(i);
    }

    /* renamed from: l */
    private static int m19870l(Context context) {
        if (C2459q.m12005h(context)) {
            return C2459q.m12006i() ? 1 : 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f17696d) {
            if (!this.f17697e) {
                this.f17696d.mo15917c();
                this.f17697e = true;
            }
        }
    }
}
