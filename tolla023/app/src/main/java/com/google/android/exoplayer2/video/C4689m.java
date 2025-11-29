package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2501q;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.RunnableC2492n;

/* renamed from: com.google.android.exoplayer2.video.m */
/* loaded from: classes.dex */
public final class C4689m extends Surface {

    /* renamed from: a */
    private static int f17879a;

    /* renamed from: b */
    private static boolean f17880b;

    /* renamed from: c */
    public final boolean f17881c;

    /* renamed from: d */
    private final HandlerThreadC4691b f17882d;

    /* renamed from: e */
    private boolean f17883e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.m$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC4691b extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        private RunnableC2492n f17884a;

        /* renamed from: b */
        private Handler f17885b;

        /* renamed from: c */
        private Error f17886c;

        /* renamed from: d */
        private RuntimeException f17887d;

        /* renamed from: e */
        private C4689m f17888e;

        public HandlerThreadC4691b() {
            super("ExoPlayer:DummySurface");
        }

        /* renamed from: b */
        private void m11820b(int i) {
            C2469f.m18567e(this.f17884a);
            this.f17884a.m18477h(i);
            this.f17888e = new C4689m(this, this.f17884a.m18478g(), i != 0);
        }

        /* renamed from: d */
        private void m11818d() {
            C2469f.m18567e(this.f17884a);
            this.f17884a.m18476i();
        }

        /* renamed from: a */
        public C4689m m11821a(int i) {
            boolean z;
            start();
            this.f17885b = new Handler(getLooper(), this);
            this.f17884a = new RunnableC2492n(this.f17885b);
            synchronized (this) {
                z = false;
                this.f17885b.obtainMessage(1, i, 0).sendToTarget();
                while (this.f17888e == null && this.f17887d == null && this.f17886c == null) {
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
            RuntimeException runtimeException = this.f17887d;
            if (runtimeException == null) {
                Error error = this.f17886c;
                if (error != null) {
                    throw error;
                }
                return (C4689m) C2469f.m18567e(this.f17888e);
            }
            throw runtimeException;
        }

        /* renamed from: c */
        public void m11819c() {
            C2469f.m18567e(this.f17885b);
            this.f17885b.sendEmptyMessage(2);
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
                        m11818d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    m11820b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    C2509u.m18307d("DummySurface", "Failed to initialize dummy surface", e);
                    this.f17886c = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    C2509u.m18307d("DummySurface", "Failed to initialize dummy surface", e2);
                    this.f17887d = e2;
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

    private C4689m(HandlerThreadC4691b handlerThreadC4691b, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f17882d = handlerThreadC4691b;
        this.f17881c = z;
    }

    /* renamed from: C */
    public static synchronized boolean m11824C(Context context) {
        boolean z;
        synchronized (C4689m.class) {
            z = true;
            if (!f17880b) {
                f17879a = m11822n(context);
                f17880b = true;
            }
            if (f17879a == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: D */
    public static C4689m m11823D(Context context, boolean z) {
        int i = 0;
        C2469f.m18566f(!z || m11824C(context));
        HandlerThreadC4691b handlerThreadC4691b = new HandlerThreadC4691b();
        if (z) {
            i = f17879a;
        }
        return handlerThreadC4691b.m11821a(i);
    }

    /* renamed from: n */
    private static int m11822n(Context context) {
        if (C2501q.m18351h(context)) {
            return C2501q.m18350i() ? 1 : 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f17882d) {
            if (!this.f17883e) {
                this.f17882d.m11819c();
                this.f17883e = true;
            }
        }
    }
}
