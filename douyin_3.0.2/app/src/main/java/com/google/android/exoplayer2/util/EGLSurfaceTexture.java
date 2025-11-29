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
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(17)
/* loaded from: classes.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: a */
    public static final int f18306a = 0;

    /* renamed from: b */
    public static final int f18307b = 1;

    /* renamed from: c */
    public static final int f18308c = 2;

    /* renamed from: d */
    private static final int[] f18309d = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: e */
    private static final int f18310e = 12992;

    /* renamed from: f */
    private final Handler f18311f;

    /* renamed from: g */
    private final int[] f18312g = new int[1];
    @Nullable

    /* renamed from: h */
    private EGLDisplay f18313h;
    @Nullable

    /* renamed from: i */
    private EGLContext f18314i;
    @Nullable

    /* renamed from: j */
    private EGLSurface f18315j;
    @Nullable

    /* renamed from: k */
    private SurfaceTexture f18316k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SecureMode {
    }

    /* loaded from: classes.dex */
    public static final class GlException extends RuntimeException {
        private GlException(String str) {
            super(str);
        }
    }

    public EGLSurfaceTexture(Handler handler) {
        this.f18311f = handler;
    }

    /* renamed from: a */
    public void m20424a(int i) {
        this.f18313h = m20418c();
        EGLConfig a = m20423a(this.f18313h);
        this.f18314i = m20422a(this.f18313h, a, i);
        this.f18315j = m20421a(this.f18313h, a, this.f18314i, i);
        m20420a(this.f18312g);
        this.f18316k = new SurfaceTexture(this.f18312g[0]);
        this.f18316k.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public void m20425a() {
        this.f18311f.removeCallbacks(this);
        try {
            if (this.f18316k != null) {
                this.f18316k.release();
                GLES20.glDeleteTextures(1, this.f18312g, 0);
            }
            EGLDisplay eGLDisplay = this.f18313h;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent(this.f18313h, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface = this.f18315j;
            if (eGLSurface != null && !eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f18313h, this.f18315j);
            }
            EGLContext eGLContext = this.f18314i;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f18313h, eGLContext);
            }
            if (C2493ab.f18334a >= 19) {
                EGL14.eglReleaseThread();
            }
            this.f18313h = null;
            this.f18314i = null;
            this.f18315j = null;
            this.f18316k = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay2 = this.f18313h;
            if (eGLDisplay2 != null && !eGLDisplay2.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent(this.f18313h, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f18315j;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f18313h, this.f18315j);
            }
            EGLContext eGLContext2 = this.f18314i;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f18313h, eGLContext2);
            }
            if (C2493ab.f18334a >= 19) {
                EGL14.eglReleaseThread();
            }
            this.f18313h = null;
            this.f18314i = null;
            this.f18315j = null;
            this.f18316k = null;
            throw th;
        }
    }

    /* renamed from: b */
    public SurfaceTexture m20419b() {
        return (SurfaceTexture) Assertions.m20406a(this.f18316k);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f18311f.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceTexture surfaceTexture = this.f18316k;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    /* renamed from: c */
    private static EGLDisplay m20418c() {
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
    private static EGLConfig m20423a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f18309d, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (eglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null) {
            return eGLConfigArr[0];
        }
        throw new GlException(C2493ab.m20366a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
    }

    /* renamed from: a */
    private static EGLContext m20422a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr;
        if (i == 0) {
            iArr = new int[]{12440, 2, 12344};
        } else {
            iArr = new int[]{12440, 2, f18310e, 1, 12344};
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    /* renamed from: a */
    private static EGLSurface m20421a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eGLSurface;
        int[] iArr;
        if (i == 1) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i == 2) {
                iArr = new int[]{12375, 1, 12374, 1, f18310e, 1, 12344};
            } else {
                iArr = new int[]{12375, 1, 12374, 1, 12344};
            }
            eGLSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, iArr, 0);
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
    private static void m20420a(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new GlException("glGenTextures failed. Error: " + Integer.toHexString(glGetError));
        }
    }
}
