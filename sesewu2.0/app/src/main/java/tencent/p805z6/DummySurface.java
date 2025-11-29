package tencent.p805z6;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import java.util.Objects;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.EGLSurfaceTexture;
import tencent.p774y6.Log;

/* renamed from: tencent.z6.o */
/* loaded from: classes.dex */
public final class DummySurface extends Surface {

    /* renamed from: d */
    public static int f27283d;

    /* renamed from: e */
    public static boolean f27284e;

    /* renamed from: a */
    public final boolean f27285a;

    /* renamed from: b */
    public final HandlerThreadC7183b f27286b;

    /* renamed from: c */
    public boolean f27287c;

    /* compiled from: DummySurface.java */
    /* renamed from: tencent.z6.o$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC7183b extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        public EGLSurfaceTexture f27288a;

        /* renamed from: b */
        public Handler f27289b;

        /* renamed from: c */
        public Error f27290c;

        /* renamed from: d */
        public RuntimeException f27291d;

        /* renamed from: e */
        public DummySurface f27292e;

        public HandlerThreadC7183b() {
            super("ExoPlayer:DummySurface");
        }

        /* renamed from: a */
        public final void m183a(int i) {
            EGLSurface eGLSurface;
            Objects.requireNonNull(this.f27288a);
            EGLSurfaceTexture nVar = this.f27288a;
            Objects.requireNonNull(nVar);
            boolean z = false;
            EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
            if (eglGetDisplay != null) {
                int[] iArr = new int[2];
                if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                    nVar.f26363c = eglGetDisplay;
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    int[] iArr2 = new int[1];
                    boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, EGLSurfaceTexture.f26360g, 0, eGLConfigArr, 0, 1, iArr2, 0);
                    if (!eglChooseConfig || iArr2[0] <= 0 || eGLConfigArr[0] == null) {
                        throw new EGLSurfaceTexture.C6960b(C6958m0.m615n("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]), null);
                    }
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    EGLContext eglCreateContext = EGL14.eglCreateContext(nVar.f26363c, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
                    if (eglCreateContext != null) {
                        nVar.f26364d = eglCreateContext;
                        EGLDisplay eGLDisplay = nVar.f26363c;
                        if (i == 1) {
                            eGLSurface = EGL14.EGL_NO_SURFACE;
                        } else {
                            eGLSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
                            if (eGLSurface == null) {
                                throw new EGLSurfaceTexture.C6960b("eglCreatePbufferSurface failed", null);
                            }
                        }
                        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eglCreateContext)) {
                            nVar.f26365e = eGLSurface;
                            GLES20.glGenTextures(1, nVar.f26362b, 0);
                            C5817h0.m2448j();
                            SurfaceTexture surfaceTexture = new SurfaceTexture(nVar.f26362b[0]);
                            nVar.f26366f = surfaceTexture;
                            surfaceTexture.setOnFrameAvailableListener(nVar);
                            SurfaceTexture surfaceTexture2 = this.f27288a.f26366f;
                            Objects.requireNonNull(surfaceTexture2);
                            if (i != 0) {
                                z = true;
                            }
                            this.f27292e = new DummySurface(this, surfaceTexture2, z, null);
                            return;
                        }
                        throw new EGLSurfaceTexture.C6960b("eglMakeCurrent failed", null);
                    }
                    throw new EGLSurfaceTexture.C6960b("eglCreateContext failed", null);
                }
                throw new EGLSurfaceTexture.C6960b("eglInitialize failed", null);
            }
            throw new EGLSurfaceTexture.C6960b("eglGetDisplay failed", null);
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: b */
        public final void m182b() {
            Objects.requireNonNull(this.f27288a);
            EGLSurfaceTexture nVar = this.f27288a;
            nVar.f26361a.removeCallbacks(nVar);
            try {
                SurfaceTexture surfaceTexture = nVar.f26366f;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    GLES20.glDeleteTextures(1, nVar.f26362b, 0);
                }
                EGLDisplay eGLDisplay = nVar.f26363c;
                if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay2 = nVar.f26363c;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface2 = nVar.f26365e;
                if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(nVar.f26363c, nVar.f26365e);
                }
                EGLContext eGLContext = nVar.f26364d;
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(nVar.f26363c, eGLContext);
                }
                if (C6958m0.f26345a >= 19) {
                    EGL14.eglReleaseThread();
                }
                EGLDisplay eGLDisplay3 = nVar.f26363c;
                if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(nVar.f26363c);
                }
                nVar.f26363c = null;
                nVar.f26364d = null;
                nVar.f26365e = null;
                nVar.f26366f = null;
            } catch (Throwable th) {
                EGLDisplay eGLDisplay4 = nVar.f26363c;
                if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay5 = nVar.f26363c;
                    EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface4 = nVar.f26365e;
                if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(nVar.f26363c, nVar.f26365e);
                }
                EGLContext eGLContext2 = nVar.f26364d;
                if (eGLContext2 != null) {
                    EGL14.eglDestroyContext(nVar.f26363c, eGLContext2);
                }
                if (C6958m0.f26345a >= 19) {
                    EGL14.eglReleaseThread();
                }
                EGLDisplay eGLDisplay6 = nVar.f26363c;
                if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(nVar.f26363c);
                }
                nVar.f26363c = null;
                nVar.f26364d = null;
                nVar.f26365e = null;
                nVar.f26366f = null;
                throw th;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i == 1) {
                    try {
                        m183a(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e) {
                        Log.m585b("DummySurface", "Failed to initialize dummy surface", e);
                        this.f27290c = e;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e2) {
                        Log.m585b("DummySurface", "Failed to initialize dummy surface", e2);
                        this.f27291d = e2;
                        synchronized (this) {
                            notify();
                        }
                    }
                    return true;
                } else if (i != 2) {
                    return true;
                } else {
                    try {
                        m182b();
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
    }

    public DummySurface(HandlerThreadC7183b bVar, SurfaceTexture surfaceTexture, boolean z, C7182a aVar) {
        super(surfaceTexture);
        this.f27286b = bVar;
        this.f27285a = z;
    }

    /* renamed from: a */
    public static int m186a(Context context) {
        String eglQueryString;
        String eglQueryString2;
        int i = C6958m0.f26345a;
        boolean z = false;
        if (!(i >= 24 && (i >= 26 || (!"samsung".equals(C6958m0.f26347c) && !"XT1650".equals(C6958m0.f26348d))) && ((i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString2.contains("EGL_EXT_protected_content")))) {
            return 0;
        }
        if (i >= 17 && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_KHR_surfaceless_context")) {
            z = true;
        }
        return z ? 1 : 2;
    }

    /* renamed from: b */
    public static synchronized boolean m185b(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f27284e) {
                f27283d = m186a(context);
                f27284e = true;
            }
            if (f27283d == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: c */
    public static DummySurface m184c(Context context, boolean z) {
        boolean z2 = false;
        C5817h0.m2426r(!z || m185b(context));
        HandlerThreadC7183b bVar = new HandlerThreadC7183b();
        int i = z ? f27283d : 0;
        bVar.start();
        Handler handler = new Handler(bVar.getLooper(), bVar);
        bVar.f27289b = handler;
        bVar.f27288a = new EGLSurfaceTexture(handler);
        synchronized (bVar) {
            bVar.f27289b.obtainMessage(1, i, 0).sendToTarget();
            while (bVar.f27292e == null && bVar.f27291d == null && bVar.f27290c == null) {
                try {
                    bVar.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = bVar.f27291d;
        if (runtimeException == null) {
            Error error = bVar.f27290c;
            if (error == null) {
                DummySurface oVar = bVar.f27292e;
                Objects.requireNonNull(oVar);
                return oVar;
            }
            throw error;
        }
        throw runtimeException;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f27286b) {
            if (!this.f27287c) {
                HandlerThreadC7183b bVar = this.f27286b;
                Objects.requireNonNull(bVar.f27289b);
                bVar.f27289b.sendEmptyMessage(2);
                this.f27287c = true;
            }
        }
    }
}
