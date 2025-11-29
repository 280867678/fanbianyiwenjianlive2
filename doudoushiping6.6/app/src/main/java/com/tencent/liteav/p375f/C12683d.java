package com.tencent.liteav.p375f;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.tencent.liteav.f.d */
/* loaded from: classes5.dex */
public class C12683d {

    /* renamed from: a */
    private int f43833a = 12440;

    /* renamed from: b */
    private int f43834b = 4;

    /* renamed from: c */
    private EGL10 f43835c;

    /* renamed from: d */
    private EGLDisplay f43836d;

    /* renamed from: e */
    private EGLConfig f43837e;

    /* renamed from: f */
    private EGLSurface f43838f;

    /* renamed from: g */
    private EGLContext f43839g;

    /* renamed from: a */
    public void m28881a(SurfaceTexture surfaceTexture) {
        this.f43835c = (EGL10) EGLContext.getEGL();
        this.f43836d = this.f43835c.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f43835c.eglInitialize(this.f43836d, new int[2]);
        this.f43837e = m28878c();
        this.f43838f = this.f43835c.eglCreateWindowSurface(this.f43836d, this.f43837e, surfaceTexture, null);
        this.f43839g = m28880a(this.f43835c, this.f43836d, this.f43837e, EGL10.EGL_NO_CONTEXT);
        EGLSurface eGLSurface = this.f43838f;
        if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("GL error:" + GLUtils.getEGLErrorString(this.f43835c.eglGetError()));
        }
        EGL10 egl10 = this.f43835c;
        EGLDisplay eGLDisplay = this.f43836d;
        EGLSurface eGLSurface2 = this.f43838f;
        if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.f43839g)) {
            throw new RuntimeException("GL Make current Error" + GLUtils.getEGLErrorString(this.f43835c.eglGetError()));
        }
    }

    /* renamed from: a */
    public void m28882a() {
        EGL10 egl10 = this.f43835c;
        if (egl10 != null) {
            egl10.eglMakeCurrent(this.f43836d, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            this.f43835c.eglDestroyContext(this.f43836d, this.f43839g);
            this.f43835c.eglDestroySurface(this.f43836d, this.f43838f);
            this.f43835c.eglTerminate(this.f43836d);
            this.f43835c = null;
        }
    }

    /* renamed from: a */
    private EGLContext m28880a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext) {
        return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{this.f43833a, 2, 12344});
    }

    /* renamed from: c */
    private EGLConfig m28878c() {
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.f43835c.eglChooseConfig(this.f43836d, m28877d(), eGLConfigArr, 1, iArr)) {
            throw new IllegalArgumentException("Failed to choose config:" + GLUtils.getEGLErrorString(this.f43835c.eglGetError()));
        } else if (iArr[0] > 0) {
            return eGLConfigArr[0];
        } else {
            return null;
        }
    }

    /* renamed from: d */
    private int[] m28877d() {
        return new int[]{12352, this.f43834b, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    }

    /* renamed from: b */
    public void m28879b() {
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        EGL10 egl10 = this.f43835c;
        if (egl10 != null && (eGLDisplay = this.f43836d) != null && (eGLSurface = this.f43838f) != null) {
            egl10.eglSwapBuffers(eGLDisplay, eGLSurface);
        }
    }
}
