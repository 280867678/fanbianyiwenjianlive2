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
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

@TargetApi(17)
/* loaded from: classes.dex */
public final class DummySurface extends Surface {

    /* renamed from: b */
    private static final String f20548b = "DummySurface";

    /* renamed from: c */
    private static final String f20549c = "EGL_EXT_protected_content";

    /* renamed from: d */
    private static final String f20550d = "EGL_KHR_surfaceless_context";

    /* renamed from: e */
    private static int f20551e;

    /* renamed from: f */
    private static boolean f20552f;

    /* renamed from: a */
    public final boolean f20553a;

    /* renamed from: g */
    private final HandlerThreadC2868a f20554g;

    /* renamed from: h */
    private boolean f20555h;

    /* renamed from: a */
    public static synchronized boolean m22689a(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f20552f) {
                f20551e = C2855ab.f20360a < 24 ? 0 : m22687b(context);
                f20552f = true;
            }
            if (f20551e == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static DummySurface m22688a(Context context, boolean z) {
        m22690a();
        int i = 0;
        Assertions.m22985b(!z || m22689a(context));
        HandlerThreadC2868a aVar = new HandlerThreadC2868a();
        if (z) {
            i = f20551e;
        }
        return aVar.m22685a(i);
    }

    private DummySurface(HandlerThreadC2868a aVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f20554g = aVar;
        this.f20553a = z;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f20554g) {
            if (!this.f20555h) {
                this.f20554g.m22686a();
                this.f20555h = true;
            }
        }
    }

    /* renamed from: a */
    private static void m22690a() {
        if (C2855ab.f20360a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    @TargetApi(24)
    /* renamed from: b */
    private static int m22687b(Context context) {
        String eglQueryString;
        if (C2855ab.f20360a < 26 && ("samsung".equals(C2855ab.f20362c) || "XT1650".equals(C2855ab.f20363d))) {
            return 0;
        }
        if ((C2855ab.f20360a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains(f20549c)) {
            return eglQueryString.contains(f20550d) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: com.google.android.exoplayer2.video.DummySurface$a */
    /* loaded from: classes.dex */
    private static class HandlerThreadC2868a extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        private static final int f20556a = 1;

        /* renamed from: b */
        private static final int f20557b = 2;
        @MonotonicNonNull

        /* renamed from: c */
        private EGLSurfaceTexture f20558c;
        @MonotonicNonNull

        /* renamed from: d */
        private Handler f20559d;
        @Nullable

        /* renamed from: e */
        private Error f20560e;
        @Nullable

        /* renamed from: f */
        private RuntimeException f20561f;
        @Nullable

        /* renamed from: g */
        private DummySurface f20562g;

        public HandlerThreadC2868a() {
            super("dummySurface");
        }

        /* renamed from: a */
        public DummySurface m22685a(int i) {
            boolean z;
            start();
            this.f20559d = new Handler(getLooper(), this);
            this.f20558c = new EGLSurfaceTexture(this.f20559d);
            synchronized (this) {
                z = false;
                this.f20559d.obtainMessage(1, i, 0).sendToTarget();
                while (this.f20562g == null && this.f20561f == null && this.f20560e == null) {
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
            RuntimeException runtimeException = this.f20561f;
            if (runtimeException == null) {
                Error error = this.f20560e;
                if (error == null) {
                    return (DummySurface) Assertions.m22991a(this.f20562g);
                }
                throw error;
            }
            throw runtimeException;
        }

        /* renamed from: a */
        public void m22686a() {
            Assertions.m22991a(this.f20559d);
            this.f20559d.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        try {
                            m22683b(message.arg1);
                            synchronized (this) {
                                notify();
                            }
                        } catch (Error e) {
                            Log.e(DummySurface.f20548b, "Failed to initialize dummy surface", e);
                            this.f20560e = e;
                            synchronized (this) {
                                notify();
                            }
                        } catch (RuntimeException e2) {
                            Log.e(DummySurface.f20548b, "Failed to initialize dummy surface", e2);
                            this.f20561f = e2;
                            synchronized (this) {
                                notify();
                            }
                        }
                        return true;
                    case 2:
                        try {
                            m22684b();
                        } catch (Throwable th) {
                            try {
                                Log.e(DummySurface.f20548b, "Failed to release dummy surface", th);
                            } finally {
                                quit();
                            }
                        }
                        return true;
                    default:
                        return true;
                }
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        private void m22683b(int i) {
            Assertions.m22991a(this.f20558c);
            this.f20558c.m23009a(i);
            this.f20562g = new DummySurface(this, this.f20558c.m23004b(), i != 0);
        }

        /* renamed from: b */
        private void m22684b() {
            Assertions.m22991a(this.f20558c);
            this.f20558c.m23010a();
        }
    }
}
