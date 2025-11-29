package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.support.annotation.Nullable;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import io.agora.rtc.gl.EglBase10;

@TargetApi(17)
/* loaded from: classes.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f2690i = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: b  reason: collision with root package name */
    public final Handler f2691b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f2692c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final b f2693d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public EGLDisplay f2694e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public EGLContext f2695f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public EGLSurface f2696g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public SurfaceTexture f2697h;

    /* loaded from: classes.dex */
    public static final class GlException extends RuntimeException {
        public GlException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, null);
    }

    public static EGLDisplay d() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay != null) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                return eglGetDisplay;
            }
            throw new GlException("eglInitialize failed");
        }
        throw new GlException("eglGetDisplay failed");
    }

    public void a(int i2) {
        this.f2694e = d();
        EGLConfig a2 = a(this.f2694e);
        this.f2695f = a(this.f2694e, a2, i2);
        this.f2696g = a(this.f2694e, a2, this.f2695f, i2);
        a(this.f2692c);
        this.f2697h = new SurfaceTexture(this.f2692c[0]);
        this.f2697h.setOnFrameAvailableListener(this);
    }

    public SurfaceTexture b() {
        SurfaceTexture surfaceTexture = this.f2697h;
        e.a(surfaceTexture);
        return surfaceTexture;
    }

    /* JADX WARN: Finally extract failed */
    public void c() {
        this.f2691b.removeCallbacks(this);
        try {
            if (this.f2697h != null) {
                this.f2697h.release();
                GLES20.glDeleteTextures(1, this.f2692c, 0);
            }
            EGLDisplay eGLDisplay = this.f2694e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f2694e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f2696g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f2694e, this.f2696g);
            }
            EGLContext eGLContext = this.f2695f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f2694e, eGLContext);
            }
            if (i0.f10860a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f2694e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f2694e);
            }
            this.f2694e = null;
            this.f2695f = null;
            this.f2696g = null;
            this.f2697h = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay4 = this.f2694e;
            if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay5 = this.f2694e;
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface4 = this.f2696g;
            if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f2694e, this.f2696g);
            }
            EGLContext eGLContext2 = this.f2695f;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f2694e, eGLContext2);
            }
            if (i0.f10860a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay6 = this.f2694e;
            if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f2694e);
            }
            this.f2694e = null;
            this.f2695f = null;
            this.f2696g = null;
            this.f2697h = null;
            throw th;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f2691b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
        SurfaceTexture surfaceTexture = this.f2697h;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public EGLSurfaceTexture(Handler handler, @Nullable b bVar) {
        this.f2691b = handler;
        this.f2693d = bVar;
        this.f2692c = new int[1];
    }

    public final void a() {
        b bVar = this.f2693d;
        if (bVar != null) {
            bVar.a();
        }
    }

    public static EGLConfig a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f2690i, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (eglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null) {
            return eGLConfigArr[0];
        }
        throw new GlException(i0.a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
    }

    public static EGLContext a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i2) {
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i2 == 0 ? new int[]{EglBase10.EGL_CONTEXT_CLIENT_VERSION, 2, 12344} : new int[]{EglBase10.EGL_CONTEXT_CLIENT_VERSION, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    public static EGLSurface a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i2) {
        EGLSurface eGLSurface;
        if (i2 == 1) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i2 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurface == null) {
                throw new GlException("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext)) {
            return eGLSurface;
        }
        throw new GlException("eglMakeCurrent failed");
    }

    public static void a(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new GlException("glGenTextures failed. Error: " + Integer.toHexString(glGetError));
        }
    }
}
