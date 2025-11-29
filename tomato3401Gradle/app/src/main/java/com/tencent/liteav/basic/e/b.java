package com.tencent.liteav.basic.e;

import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import io.agora.rtc.gl.EglBase;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: EGL10Helper.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f802a = "b";
    private static int[] l = {12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, 12344};
    private static int[] m = {12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    /* renamed from: b  reason: collision with root package name */
    private EGL10 f803b;
    private EGLDisplay c;
    private EGLConfig d;
    private boolean e;
    private EGLContext f;
    private boolean g;
    private EGLSurface h;
    private int i = 0;
    private int j = 0;
    private int[] k = new int[2];

    private b() {
    }

    public static b a(EGLConfig eGLConfig, EGLContext eGLContext, Surface surface, int i, int i2) {
        b bVar = new b();
        bVar.i = i;
        bVar.j = i2;
        if (bVar.a(eGLConfig, eGLContext, surface)) {
            return bVar;
        }
        return null;
    }

    public boolean a() {
        boolean eglSwapBuffers = this.f803b.eglSwapBuffers(this.c, this.h);
        d();
        return eglSwapBuffers;
    }

    public void b() {
        EGL10 egl10 = this.f803b;
        EGLDisplay eGLDisplay = this.c;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        EGLSurface eGLSurface2 = this.h;
        if (eGLSurface2 != null) {
            this.f803b.eglDestroySurface(this.c, eGLSurface2);
        }
        EGLContext eGLContext = this.f;
        if (eGLContext != null) {
            this.f803b.eglDestroyContext(this.c, eGLContext);
        }
        this.f803b.eglTerminate(this.c);
        d();
        this.c = null;
        this.h = null;
        this.c = null;
    }

    private boolean a(EGLConfig eGLConfig, EGLContext eGLContext, Surface surface) {
        this.f803b = (EGL10) EGLContext.getEGL();
        this.c = this.f803b.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f803b.eglInitialize(this.c, this.k);
        if (eGLConfig == null) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            this.f803b.eglChooseConfig(this.c, surface == null ? l : m, eGLConfigArr, 1, new int[1]);
            this.d = eGLConfigArr[0];
            this.e = true;
        } else {
            this.d = eGLConfig;
        }
        int[] iArr = {12440, 2, 12344};
        if (eGLContext == null) {
            this.f = this.f803b.eglCreateContext(this.c, this.d, EGL10.EGL_NO_CONTEXT, iArr);
        } else {
            this.f = this.f803b.eglCreateContext(this.c, this.d, eGLContext, iArr);
            this.g = true;
        }
        if (this.f == EGL10.EGL_NO_CONTEXT) {
            d();
            return false;
        }
        int[] iArr2 = {12375, this.i, 12374, this.j, 12344};
        if (surface == null) {
            this.h = this.f803b.eglCreatePbufferSurface(this.c, this.d, iArr2);
        } else {
            this.h = this.f803b.eglCreateWindowSurface(this.c, this.d, surface, null);
        }
        EGLSurface eGLSurface = this.h;
        if (eGLSurface == EGL10.EGL_NO_SURFACE) {
            d();
            return false;
        } else if (this.f803b.eglMakeCurrent(this.c, eGLSurface, eGLSurface, this.f)) {
            return true;
        } else {
            d();
            return false;
        }
    }

    public EGLContext c() {
        return this.f;
    }

    public void d() {
        int eglGetError = this.f803b.eglGetError();
        if (eglGetError != 12288) {
            String str = f802a;
            TXCLog.e(str, "EGL error: 0x" + Integer.toHexString(eglGetError));
        }
    }
}
