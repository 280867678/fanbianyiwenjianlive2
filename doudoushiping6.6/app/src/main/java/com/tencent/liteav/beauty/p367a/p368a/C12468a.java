package com.tencent.liteav.beauty.p367a.p368a;

import com.tencent.liteav.basic.log.TXCLog;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.tencent.liteav.beauty.a.a.a */
/* loaded from: classes5.dex */
public class C12468a {

    /* renamed from: a */
    private EGL10 f42764a;

    /* renamed from: b */
    private final EGLContext f42765b;

    /* renamed from: c */
    private EGLDisplay f42766c;

    /* renamed from: d */
    private EGLConfig f42767d;

    /* renamed from: e */
    private EGLSurface f42768e;

    public C12468a() {
        this(null);
    }

    public C12468a(EGLConfig eGLConfig) {
        this.f42764a = (EGL10) EGLContext.getEGL();
        this.f42766c = this.f42764a.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (this.f42766c != EGL10.EGL_NO_DISPLAY) {
            if (this.f42764a.eglInitialize(this.f42766c, new int[2])) {
                if (eGLConfig != null) {
                    this.f42767d = eGLConfig;
                } else {
                    this.f42767d = m29854b();
                }
                this.f42765b = this.f42764a.eglCreateContext(this.f42766c, this.f42767d, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
                return;
            }
            this.f42766c = null;
            throw new RuntimeException("unable to initialize EGL10");
        }
        throw new RuntimeException("unable to get EGL10 display");
    }

    /* renamed from: b */
    private EGLConfig m29854b() {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (this.f42764a.eglChooseConfig(this.f42766c, new int[]{12339, 1, 12325, 16, 12326, 0, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, eGLConfigArr, eGLConfigArr.length, new int[1])) {
            return eGLConfigArr[0];
        }
        TXCLog.m29913w("ImageEglSurface", "unable to find RGB8888  EGLConfig");
        return null;
    }

    /* renamed from: a */
    public void m29858a() {
        this.f42764a.eglMakeCurrent(this.f42766c, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
        this.f42764a.eglDestroyContext(this.f42766c, this.f42765b);
        this.f42764a.eglTerminate(this.f42766c);
    }

    /* renamed from: a */
    public void m29855a(EGLSurface eGLSurface) {
        this.f42764a.eglDestroySurface(this.f42766c, eGLSurface);
    }

    /* renamed from: a */
    public EGLSurface m29857a(int i, int i2) {
        this.f42768e = this.f42764a.eglCreatePbufferSurface(this.f42766c, this.f42767d, new int[]{12375, i, 12374, i2, 12344});
        m29856a("eglCreatePbufferSurface");
        EGLSurface eGLSurface = this.f42768e;
        if (eGLSurface != null) {
            return eGLSurface;
        }
        throw new RuntimeException("surface was null");
    }

    /* renamed from: b */
    public void m29853b(EGLSurface eGLSurface) {
        EGLDisplay eGLDisplay = this.f42766c;
        if (eGLDisplay == EGL11.EGL_NO_DISPLAY) {
            TXCLog.m29917d("EglCore", "NOTE: makeCurrent w/o display");
        }
        if (!this.f42764a.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f42765b)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: a */
    private void m29856a(String str) {
        int eglGetError = this.f42764a.eglGetError();
        if (eglGetError != 12288) {
            throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
        }
    }
}
