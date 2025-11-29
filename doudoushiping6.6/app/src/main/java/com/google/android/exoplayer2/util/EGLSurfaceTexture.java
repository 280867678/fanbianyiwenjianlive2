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
import android.support.annotation.AbstractC0209ag;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@TargetApi(17)
/* loaded from: classes4.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: a */
    public static final int f22455a = 0;

    /* renamed from: b */
    public static final int f22456b = 1;

    /* renamed from: c */
    public static final int f22457c = 2;

    /* renamed from: d */
    private static final int[] f22458d = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: e */
    private static final int f22459e = 12992;

    /* renamed from: f */
    private final Handler f22460f;

    /* renamed from: g */
    private final int[] f22461g = new int[1];
    @AbstractC0209ag

    /* renamed from: h */
    private EGLDisplay f22462h;
    @AbstractC0209ag

    /* renamed from: i */
    private EGLContext f22463i;
    @AbstractC0209ag

    /* renamed from: j */
    private EGLSurface f22464j;
    @AbstractC0209ag

    /* renamed from: k */
    private SurfaceTexture f22465k;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.util.EGLSurfaceTexture$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6807a {
    }

    /* loaded from: classes4.dex */
    public static final class GlException extends RuntimeException {
        private GlException(String str) {
            super(str);
        }
    }

    public EGLSurfaceTexture(Handler handler) {
        this.f22460f = handler;
    }

    /* renamed from: a */
    public void m47842a(int i) {
        this.f22462h = m47836c();
        EGLConfig a = m47841a(this.f22462h);
        this.f22463i = m47840a(this.f22462h, a, i);
        this.f22464j = m47839a(this.f22462h, a, this.f22463i, i);
        m47838a(this.f22461g);
        this.f22465k = new SurfaceTexture(this.f22461g[0]);
        this.f22465k.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public void m47843a() {
        this.f22460f.removeCallbacks(this);
        try {
            if (this.f22465k != null) {
                this.f22465k.release();
                GLES20.glDeleteTextures(1, this.f22461g, 0);
            }
            EGLDisplay eGLDisplay = this.f22462h;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent(this.f22462h, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface = this.f22464j;
            if (eGLSurface != null && !eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f22462h, this.f22464j);
            }
            EGLContext eGLContext = this.f22463i;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f22462h, eGLContext);
            }
            if (C6812ad.f22479a >= 19) {
                EGL14.eglReleaseThread();
            }
            this.f22462h = null;
            this.f22463i = null;
            this.f22464j = null;
            this.f22465k = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay2 = this.f22462h;
            if (eGLDisplay2 != null && !eGLDisplay2.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent(this.f22462h, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f22464j;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f22462h, this.f22464j);
            }
            EGLContext eGLContext2 = this.f22463i;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f22462h, eGLContext2);
            }
            if (C6812ad.f22479a >= 19) {
                EGL14.eglReleaseThread();
            }
            this.f22462h = null;
            this.f22463i = null;
            this.f22464j = null;
            this.f22465k = null;
            throw th;
        }
    }

    /* renamed from: b */
    public SurfaceTexture m47837b() {
        return (SurfaceTexture) C6808a.m47828a(this.f22465k);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f22460f.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceTexture surfaceTexture = this.f22465k;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    /* renamed from: c */
    private static EGLDisplay m47836c() {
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
    private static EGLConfig m47841a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f22458d, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (eglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null) {
            return eGLConfigArr[0];
        }
        throw new GlException(C6812ad.m47774a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
    }

    /* renamed from: a */
    private static EGLContext m47840a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr;
        if (i == 0) {
            iArr = new int[]{12440, 2, 12344};
        } else {
            iArr = new int[]{12440, 2, f22459e, 1, 12344};
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    /* renamed from: a */
    private static EGLSurface m47839a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eGLSurface;
        int[] iArr;
        if (i == 1) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i == 2) {
                iArr = new int[]{12375, 1, 12374, 1, f22459e, 1, 12344};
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
    private static void m47838a(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new GlException("glGenTextures failed. Error: " + Integer.toHexString(glGetError));
        }
    }
}
