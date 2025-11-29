package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import com.google.android.exoplayer2.util.b0;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

@TargetApi(17)
/* loaded from: classes.dex */
public final class DummySurface extends Surface {
    private static final String r0 = "DummySurface";
    private static final String s0 = "EGL_EXT_protected_content";
    private static final String t0 = "EGL_KHR_surfaceless_context";
    private static int u0;
    private static boolean v0;
    public final boolean o0;
    private final b p0;
    private boolean q0;

    public static DummySurface a(Context context, boolean z) {
        a();
        int i = 0;
        com.google.android.exoplayer2.util.a.b(!z || b(context));
        b bVar = new b();
        if (z) {
            i = u0;
        }
        return bVar.a(i);
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!v0) {
                u0 = b0.f5637a < 24 ? 0 : a(context);
                v0 = true;
            }
            if (u0 == 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.p0) {
            if (!this.q0) {
                this.p0.a();
                this.q0 = true;
            }
        }
    }

    private DummySurface(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.p0 = bVar;
        this.o0 = z;
    }

    /* loaded from: classes.dex */
    private static class b extends HandlerThread implements Handler.Callback {
        private static final int t0 = 1;
        private static final int u0 = 2;
        @MonotonicNonNull
        private EGLSurfaceTexture o0;
        @MonotonicNonNull
        private Handler p0;
        @Nullable
        private Error q0;
        @Nullable
        private RuntimeException r0;
        @Nullable
        private DummySurface s0;

        public b() {
            super("dummySurface");
        }

        private void b(int i) {
            com.google.android.exoplayer2.util.a.a(this.o0);
            this.o0.a(i);
            this.s0 = new DummySurface(this, this.o0.a(), i != 0);
        }

        public DummySurface a(int i) {
            boolean z;
            start();
            this.p0 = new Handler(getLooper(), this);
            this.o0 = new EGLSurfaceTexture(this.p0);
            synchronized (this) {
                z = false;
                this.p0.obtainMessage(1, i, 0).sendToTarget();
                while (this.s0 == null && this.r0 == null && this.q0 == null) {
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
            RuntimeException runtimeException = this.r0;
            if (runtimeException == null) {
                Error error = this.q0;
                if (error == null) {
                    return (DummySurface) com.google.android.exoplayer2.util.a.a(this.s0);
                }
                throw error;
            }
            throw runtimeException;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i == 1) {
                    try {
                        b(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e) {
                        Log.e(DummySurface.r0, "Failed to initialize dummy surface", e);
                        this.q0 = e;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e2) {
                        Log.e(DummySurface.r0, "Failed to initialize dummy surface", e2);
                        this.r0 = e2;
                        synchronized (this) {
                            notify();
                        }
                    }
                    return true;
                } else if (i != 2) {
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

        private void b() {
            com.google.android.exoplayer2.util.a.a(this.o0);
            this.o0.b();
        }

        public void a() {
            com.google.android.exoplayer2.util.a.a(this.p0);
            this.p0.sendEmptyMessage(2);
        }
    }

    private static void a() {
        if (b0.f5637a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    @TargetApi(24)
    private static int a(Context context) {
        String eglQueryString;
        if (b0.f5637a < 26 && ("samsung".equals(b0.f5639c) || "XT1650".equals(b0.f5640d))) {
            return 0;
        }
        if ((b0.f5637a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains(s0)) {
            return eglQueryString.contains(t0) ? 1 : 2;
        }
        return 0;
    }
}
