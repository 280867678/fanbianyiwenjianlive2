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
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

@TargetApi(17)
/* loaded from: classes.dex */
public final class DummySurface extends Surface {

    /* renamed from: b */
    private static final String f18522b = "DummySurface";

    /* renamed from: c */
    private static final String f18523c = "EGL_EXT_protected_content";

    /* renamed from: d */
    private static final String f18524d = "EGL_KHR_surfaceless_context";

    /* renamed from: e */
    private static int f18525e;

    /* renamed from: f */
    private static boolean f18526f;

    /* renamed from: a */
    public final boolean f18527a;

    /* renamed from: g */
    private final HandlerThreadC2505a f18528g;

    /* renamed from: h */
    private boolean f18529h;

    /* renamed from: a */
    public static synchronized boolean m20104a(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f18526f) {
                f18525e = C2493ab.f18334a < 24 ? 0 : m20102b(context);
                f18526f = true;
            }
            if (f18525e == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static DummySurface m20103a(Context context, boolean z) {
        m20105a();
        int i = 0;
        Assertions.m20400b(!z || m20104a(context));
        HandlerThreadC2505a aVar = new HandlerThreadC2505a();
        if (z) {
            i = f18525e;
        }
        return aVar.m20100a(i);
    }

    private DummySurface(HandlerThreadC2505a aVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f18528g = aVar;
        this.f18527a = z;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f18528g) {
            if (!this.f18529h) {
                this.f18528g.m20101a();
                this.f18529h = true;
            }
        }
    }

    /* renamed from: a */
    private static void m20105a() {
        if (C2493ab.f18334a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    @TargetApi(24)
    /* renamed from: b */
    private static int m20102b(Context context) {
        String eglQueryString;
        if (C2493ab.f18334a < 26 && ("samsung".equals(C2493ab.f18336c) || "XT1650".equals(C2493ab.f18337d))) {
            return 0;
        }
        if ((C2493ab.f18334a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains(f18523c)) {
            return eglQueryString.contains(f18524d) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: com.google.android.exoplayer2.video.DummySurface$a */
    /* loaded from: classes.dex */
    private static class HandlerThreadC2505a extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        private static final int f18530a = 1;

        /* renamed from: b */
        private static final int f18531b = 2;
        @MonotonicNonNull

        /* renamed from: c */
        private EGLSurfaceTexture f18532c;
        @MonotonicNonNull

        /* renamed from: d */
        private Handler f18533d;
        @Nullable

        /* renamed from: e */
        private Error f18534e;
        @Nullable

        /* renamed from: f */
        private RuntimeException f18535f;
        @Nullable

        /* renamed from: g */
        private DummySurface f18536g;

        public HandlerThreadC2505a() {
            super("dummySurface");
        }

        /* renamed from: a */
        public DummySurface m20100a(int i) {
            boolean z;
            start();
            this.f18533d = new Handler(getLooper(), this);
            this.f18532c = new EGLSurfaceTexture(this.f18533d);
            synchronized (this) {
                z = false;
                this.f18533d.obtainMessage(1, i, 0).sendToTarget();
                while (this.f18536g == null && this.f18535f == null && this.f18534e == null) {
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
            RuntimeException runtimeException = this.f18535f;
            if (runtimeException == null) {
                Error error = this.f18534e;
                if (error == null) {
                    return (DummySurface) Assertions.m20406a(this.f18536g);
                }
                throw error;
            }
            throw runtimeException;
        }

        /* renamed from: a */
        public void m20101a() {
            Assertions.m20406a(this.f18533d);
            this.f18533d.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        try {
                            m20098b(message.arg1);
                            synchronized (this) {
                                notify();
                            }
                        } catch (Error e) {
                            Log.e(DummySurface.f18522b, "Failed to initialize dummy surface", e);
                            this.f18534e = e;
                            synchronized (this) {
                                notify();
                            }
                        } catch (RuntimeException e2) {
                            Log.e(DummySurface.f18522b, "Failed to initialize dummy surface", e2);
                            this.f18535f = e2;
                            synchronized (this) {
                                notify();
                            }
                        }
                        return true;
                    case 2:
                        try {
                            m20099b();
                        } catch (Throwable th) {
                            try {
                                Log.e(DummySurface.f18522b, "Failed to release dummy surface", th);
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
        private void m20098b(int i) {
            Assertions.m20406a(this.f18532c);
            this.f18532c.m20424a(i);
            this.f18536g = new DummySurface(this, this.f18532c.m20419b(), i != 0);
        }

        /* renamed from: b */
        private void m20099b() {
            Assertions.m20406a(this.f18532c);
            this.f18532c.m20425a();
        }
    }
}
