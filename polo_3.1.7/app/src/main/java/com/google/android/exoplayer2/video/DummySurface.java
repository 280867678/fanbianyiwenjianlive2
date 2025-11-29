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
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;

@TargetApi(17)
/* loaded from: classes.dex */
public final class DummySurface extends Surface {

    /* renamed from: d  reason: collision with root package name */
    public static int f2703d;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f2704e;

    /* renamed from: b  reason: collision with root package name */
    public final b f2705b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2706c;

    public static DummySurface a(Context context, boolean z) {
        n();
        int i2 = 0;
        e.b(!z || b(context));
        b bVar = new b();
        if (z) {
            i2 = f2703d;
        }
        return bVar.a(i2);
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f2704e) {
                f2703d = i0.f10860a < 24 ? 0 : a(context);
                f2704e = true;
            }
            if (f2703d == 0) {
                z = false;
            }
        }
        return z;
    }

    public static void n() {
        if (i0.f10860a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f2705b) {
            if (!this.f2706c) {
                this.f2705b.a();
                this.f2706c = true;
            }
        }
    }

    public DummySurface(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f2705b = bVar;
    }

    /* loaded from: classes.dex */
    public static class b extends HandlerThread implements Handler.Callback {

        /* renamed from: b  reason: collision with root package name */
        public EGLSurfaceTexture f2707b;

        /* renamed from: c  reason: collision with root package name */
        public Handler f2708c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public Error f2709d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public RuntimeException f2710e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        public DummySurface f2711f;

        public b() {
            super("dummySurface");
        }

        public DummySurface a(int i2) {
            boolean z;
            start();
            this.f2708c = new Handler(getLooper(), this);
            this.f2707b = new EGLSurfaceTexture(this.f2708c);
            synchronized (this) {
                z = false;
                this.f2708c.obtainMessage(1, i2, 0).sendToTarget();
                while (this.f2711f == null && this.f2710e == null && this.f2709d == null) {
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
            RuntimeException runtimeException = this.f2710e;
            if (runtimeException == null) {
                Error error = this.f2709d;
                if (error == null) {
                    DummySurface dummySurface = this.f2711f;
                    e.a(dummySurface);
                    return dummySurface;
                }
                throw error;
            }
            throw runtimeException;
        }

        public final void b(int i2) {
            e.a(this.f2707b);
            this.f2707b.a(i2);
            this.f2711f = new DummySurface(this, this.f2707b.b(), i2 != 0);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            try {
                if (i2 == 1) {
                    try {
                        b(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e2) {
                        o.a("DummySurface", "Failed to initialize dummy surface", e2);
                        this.f2709d = e2;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e3) {
                        o.a("DummySurface", "Failed to initialize dummy surface", e3);
                        this.f2710e = e3;
                        synchronized (this) {
                            notify();
                        }
                    }
                    return true;
                } else if (i2 != 2) {
                    return true;
                } else {
                    try {
                        b();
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

        public final void b() {
            e.a(this.f2707b);
            this.f2707b.c();
        }

        public void a() {
            e.a(this.f2708c);
            this.f2708c.sendEmptyMessage(2);
        }
    }

    @TargetApi(24)
    public static int a(Context context) {
        String eglQueryString;
        if (i0.f10860a < 26 && ("samsung".equals(i0.f10862c) || "XT1650".equals(i0.f10863d))) {
            return 0;
        }
        if ((i0.f10860a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content")) {
            return eglQueryString.contains("EGL_KHR_surfaceless_context") ? 1 : 2;
        }
        return 0;
    }
}
