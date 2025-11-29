package com.google.android.exoplayer2.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: a */
    public static final int[] f19451a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: b */
    public final Handler f19452b;

    /* renamed from: c */
    public final int[] f19453c;
    @Nullable

    /* renamed from: d */
    public final TextureImageListener f19454d;
    @Nullable

    /* renamed from: e */
    public EGLDisplay f19455e;
    @Nullable

    /* renamed from: f */
    public EGLContext f19456f;
    @Nullable

    /* renamed from: g */
    public EGLSurface f19457g;
    @Nullable

    /* renamed from: h */
    public SurfaceTexture f19458h;

    /* loaded from: classes.dex */
    public static final class GlException extends RuntimeException {
        public GlException(String str) {
            super(str);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SecureMode {
    }

    /* loaded from: classes.dex */
    public interface TextureImageListener {
        /* renamed from: a */
        void m25665a();
    }

    public EGLSurfaceTexture(Handler handler) {
        this(handler, null);
    }

    /* renamed from: b */
    public static EGLDisplay m25668b() {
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
    public void m25673a(int i) {
        this.f19455e = m25668b();
        EGLConfig a = m25672a(this.f19455e);
        this.f19456f = m25671a(this.f19455e, a, i);
        this.f19457g = m25670a(this.f19455e, a, this.f19456f, i);
        m25669a(this.f19453c);
        this.f19458h = new SurfaceTexture(this.f19453c[0]);
        this.f19458h.setOnFrameAvailableListener(this);
    }

    /* renamed from: c */
    public SurfaceTexture m25667c() {
        SurfaceTexture surfaceTexture = this.f19458h;
        Assertions.m25717a(surfaceTexture);
        return surfaceTexture;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: d */
    public void m25666d() {
        this.f19452b.removeCallbacks(this);
        try {
            if (this.f19458h != null) {
                this.f19458h.release();
                GLES20.glDeleteTextures(1, this.f19453c, 0);
            }
            EGLDisplay eGLDisplay = this.f19455e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f19455e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f19457g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f19455e, this.f19457g);
            }
            EGLContext eGLContext = this.f19456f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f19455e, eGLContext);
            }
            if (Util.f19577a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f19455e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f19455e);
            }
            this.f19455e = null;
            this.f19456f = null;
            this.f19457g = null;
            this.f19458h = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay4 = this.f19455e;
            if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay5 = this.f19455e;
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface4 = this.f19457g;
            if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f19455e, this.f19457g);
            }
            EGLContext eGLContext2 = this.f19456f;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f19455e, eGLContext2);
            }
            if (Util.f19577a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay6 = this.f19455e;
            if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f19455e);
            }
            this.f19455e = null;
            this.f19456f = null;
            this.f19457g = null;
            this.f19458h = null;
            throw th;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f19452b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m25674a();
        SurfaceTexture surfaceTexture = this.f19458h;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public EGLSurfaceTexture(Handler handler, @Nullable TextureImageListener textureImageListener) {
        this.f19452b = handler;
        this.f19454d = textureImageListener;
        this.f19453c = new int[1];
    }

    /* renamed from: a */
    public final void m25674a() {
        TextureImageListener textureImageListener = this.f19454d;
        if (textureImageListener != null) {
            textureImageListener.m25665a();
        }
    }

    /* renamed from: a */
    public static EGLConfig m25672a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f19451a, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (eglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null) {
            return eGLConfigArr[0];
        }
        throw new GlException(Util.m25329a("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
    }

    /* renamed from: a */
    public static EGLContext m25671a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr;
        if (i == 0) {
            iArr = new int[]{12440, 2, 12344};
        } else {
            iArr = new int[]{12440, 2, 12992, 1, 12344};
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new GlException("eglCreateContext failed");
    }

    /* renamed from: a */
    public static EGLSurface m25670a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eGLSurface;
        int[] iArr;
        if (i == 1) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i == 2) {
                iArr = new int[]{12375, 1, 12374, 1, 12992, 1, 12344};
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
    public static void m25669a(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        GlUtil.m25630a();
    }
}
