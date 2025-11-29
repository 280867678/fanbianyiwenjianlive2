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
import io.agora.rtc.p539gl.EglBase10;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

@TargetApi(17)
/* loaded from: classes.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: i */
    public static final int[] f3806i = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: b */
    public final Handler f3807b;

    /* renamed from: c */
    public final int[] f3808c;
    @Nullable

    /* renamed from: d */
    public final AbstractC1518b f3809d;
    @Nullable

    /* renamed from: e */
    public EGLDisplay f3810e;
    @Nullable

    /* renamed from: f */
    public EGLContext f3811f;
    @Nullable

    /* renamed from: g */
    public EGLSurface f3812g;
    @Nullable

    /* renamed from: h */
    public SurfaceTexture f3813h;

    /* loaded from: classes.dex */
    public static final class GlException extends RuntimeException {
        public GlException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.EGLSurfaceTexture$b */
    /* loaded from: classes.dex */
    public interface AbstractC1518b {
        /* renamed from: a */
        void m18866a();
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, null);
    }

    /* renamed from: d */
    public static EGLDisplay m18867d() {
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

    /* renamed from: a */
    public void m18874a(int i) {
        this.f3810e = m18867d();
        EGLConfig a = m18873a(this.f3810e);
        this.f3811f = m18872a(this.f3810e, a, i);
        this.f3812g = m18871a(this.f3810e, a, this.f3811f, i);
        m18870a(this.f3808c);
        this.f3813h = new SurfaceTexture(this.f3808c[0]);
        this.f3813h.setOnFrameAvailableListener(this);
    }

    /* renamed from: b */
    public SurfaceTexture m18869b() {
        SurfaceTexture surfaceTexture = this.f3813h;
        Assertions.m6345a(surfaceTexture);
        return surfaceTexture;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    public void m18868c() {
        this.f3807b.removeCallbacks(this);
        try {
            if (this.f3813h != null) {
                this.f3813h.release();
                GLES20.glDeleteTextures(1, this.f3808c, 0);
            }
            EGLDisplay eGLDisplay = this.f3810e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f3810e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f3812g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f3810e, this.f3812g);
            }
            EGLContext eGLContext = this.f3811f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f3810e, eGLContext);
            }
            if (C4643i0.f16423a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f3810e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f3810e);
            }
            this.f3810e = null;
            this.f3811f = null;
            this.f3812g = null;
            this.f3813h = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay4 = this.f3810e;
            if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay5 = this.f3810e;
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface4 = this.f3812g;
            if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f3810e, this.f3812g);
            }
            EGLContext eGLContext2 = this.f3811f;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f3810e, eGLContext2);
            }
            if (C4643i0.f16423a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay6 = this.f3810e;
            if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f3810e);
            }
            this.f3810e = null;
            this.f3811f = null;
            this.f3812g = null;
            this.f3813h = null;
            throw th;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f3807b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m18875a();
        SurfaceTexture surfaceTexture = this.f3813h;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public EGLSurfaceTexture(Handler handler, @Nullable AbstractC1518b bVar) {
        this.f3807b = handler;
        this.f3809d = bVar;
        this.f3808c = new int[1];
    }

    /* renamed from: a */
    public final void m18875a() {
        AbstractC1518b bVar = this.f3809d;
        if (bVar != null) {
            bVar.m18866a();
        }
    }

    /* renamed from: a */
    public static EGLConfig m18873a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f3806i, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (eglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null) {
            return eGLConfigArr[0];
        }
        throw new GlException(C4643i0.m6259a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
    }

    /* renamed from: a */
    public static EGLContext m18872a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{EglBase10.EGL_CONTEXT_CLIENT_VERSION, 2, 12344} : new int[]{EglBase10.EGL_CONTEXT_CLIENT_VERSION, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    /* renamed from: a */
    public static EGLSurface m18871a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eGLSurface;
        if (i == 1) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurface == null) {
                throw new GlException("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext)) {
            return eGLSurface;
        }
        throw new GlException("eglMakeCurrent failed");
    }

    /* renamed from: a */
    public static void m18870a(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new GlException("glGenTextures failed. Error: " + Integer.toHexString(glGetError));
        }
    }
}
