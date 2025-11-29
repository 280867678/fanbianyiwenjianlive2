package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

@TargetApi(17)
/* loaded from: classes.dex */
public final class DummySurface extends Surface {

    /* renamed from: d */
    public static int f3819d;

    /* renamed from: e */
    public static boolean f3820e;

    /* renamed from: b */
    public final HandlerThreadC1521b f3821b;

    /* renamed from: c */
    public boolean f3822c;

    /* renamed from: a */
    public static DummySurface m18862a(Context context, boolean z) {
        m18860n();
        int i = 0;
        Assertions.m6341b(!z || m18861b(context));
        HandlerThreadC1521b bVar = new HandlerThreadC1521b();
        if (z) {
            i = f3819d;
        }
        return bVar.m18858a(i);
    }

    /* renamed from: b */
    public static synchronized boolean m18861b(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f3820e) {
                f3819d = C4643i0.f16423a < 24 ? 0 : m18863a(context);
                f3820e = true;
            }
            if (f3819d == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: n */
    public static void m18860n() {
        if (C4643i0.f16423a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f3821b) {
            if (!this.f3822c) {
                this.f3821b.m18859a();
                this.f3822c = true;
            }
        }
    }

    public DummySurface(HandlerThreadC1521b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f3821b = bVar;
    }

    /* renamed from: com.google.android.exoplayer2.video.DummySurface$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC1521b extends HandlerThread implements Handler.Callback {

        /* renamed from: b */
        public EGLSurfaceTexture f3823b;

        /* renamed from: c */
        public Handler f3824c;
        @Nullable

        /* renamed from: d */
        public Error f3825d;
        @Nullable

        /* renamed from: e */
        public RuntimeException f3826e;
        @Nullable

        /* renamed from: f */
        public DummySurface f3827f;

        public HandlerThreadC1521b() {
            super("dummySurface");
        }

        /* renamed from: a */
        public DummySurface m18858a(int i) {
            boolean z;
            start();
            this.f3824c = new Handler(getLooper(), this);
            this.f3823b = new EGLSurfaceTexture(this.f3824c);
            synchronized (this) {
                z = false;
                this.f3824c.obtainMessage(1, i, 0).sendToTarget();
                while (this.f3827f == null && this.f3826e == null && this.f3825d == null) {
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
            RuntimeException runtimeException = this.f3826e;
            if (runtimeException == null) {
                Error error = this.f3825d;
                if (error == null) {
                    DummySurface dummySurface = this.f3827f;
                    Assertions.m6345a(dummySurface);
                    return dummySurface;
                }
                throw error;
            }
            throw runtimeException;
        }

        /* renamed from: b */
        public final void m18856b(int i) {
            Assertions.m6345a(this.f3823b);
            this.f3823b.m18874a(i);
            this.f3827f = new DummySurface(this, this.f3823b.m18869b(), i != 0);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i == 1) {
                    try {
                        m18856b(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e) {
                        C4646o.m6187a("DummySurface", "Failed to initialize dummy surface", e);
                        this.f3825d = e;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e2) {
                        C4646o.m6187a("DummySurface", "Failed to initialize dummy surface", e2);
                        this.f3826e = e2;
                        synchronized (this) {
                            notify();
                        }
                    }
                    return true;
                } else if (i != 2) {
                    return true;
                } else {
                    try {
                        m18857b();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }

        /* renamed from: b */
        public final void m18857b() {
            Assertions.m6345a(this.f3823b);
            this.f3823b.m18868c();
        }

        /* renamed from: a */
        public void m18859a() {
            Assertions.m6345a(this.f3824c);
            this.f3824c.sendEmptyMessage(2);
        }
    }

    @TargetApi(24)
    /* renamed from: a */
    public static int m18863a(Context context) {
        String eglQueryString;
        if (C4643i0.f16423a < 26 && ("samsung".equals(C4643i0.f16425c) || "XT1650".equals(C4643i0.f16426d))) {
            return 0;
        }
        if ((C4643i0.f16423a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content")) {
            return eglQueryString.contains("EGL_KHR_surfaceless_context") ? 1 : 2;
        }
        return 0;
    }
}
