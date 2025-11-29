package com.tencent.liteav.basic.p363e;

import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import io.agora.rtc.p460gl.EglBase;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.tencent.liteav.basic.e.b */
/* loaded from: classes5.dex */
public class C12417b {

    /* renamed from: a */
    public static final String f42525a = "b";

    /* renamed from: l */
    private static int[] f42526l = {12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, 12344};

    /* renamed from: m */
    private static int[] f42527m = {12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    /* renamed from: b */
    private EGL10 f42528b;

    /* renamed from: c */
    private EGLDisplay f42529c;

    /* renamed from: d */
    private EGLConfig f42530d;

    /* renamed from: e */
    private boolean f42531e;

    /* renamed from: f */
    private EGLContext f42532f;

    /* renamed from: g */
    private boolean f42533g;

    /* renamed from: h */
    private EGLSurface f42534h;

    /* renamed from: i */
    private int f42535i = 0;

    /* renamed from: j */
    private int f42536j = 0;

    /* renamed from: k */
    private int[] f42537k = new int[2];

    private C12417b() {
    }

    /* renamed from: a */
    public static C12417b m30084a(EGLConfig eGLConfig, EGLContext eGLContext, Surface surface, int i, int i2) {
        C12417b bVar = new C12417b();
        bVar.f42535i = i;
        bVar.f42536j = i2;
        if (bVar.m30085a(eGLConfig, eGLContext, surface)) {
            return bVar;
        }
        return null;
    }

    /* renamed from: a */
    public boolean m30086a() {
        boolean eglSwapBuffers = this.f42528b.eglSwapBuffers(this.f42529c, this.f42534h);
        m30081d();
        return eglSwapBuffers;
    }

    /* renamed from: b */
    public void m30083b() {
        this.f42528b.eglMakeCurrent(this.f42529c, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
        EGLSurface eGLSurface = this.f42534h;
        if (eGLSurface != null) {
            this.f42528b.eglDestroySurface(this.f42529c, eGLSurface);
        }
        EGLContext eGLContext = this.f42532f;
        if (eGLContext != null) {
            this.f42528b.eglDestroyContext(this.f42529c, eGLContext);
        }
        this.f42528b.eglTerminate(this.f42529c);
        m30081d();
        this.f42529c = null;
        this.f42534h = null;
        this.f42529c = null;
    }

    /* renamed from: a */
    private boolean m30085a(EGLConfig eGLConfig, EGLContext eGLContext, Surface surface) {
        this.f42528b = (EGL10) EGLContext.getEGL();
        this.f42529c = this.f42528b.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f42528b.eglInitialize(this.f42529c, this.f42537k);
        if (eGLConfig == null) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            this.f42528b.eglChooseConfig(this.f42529c, surface == null ? f42526l : f42527m, eGLConfigArr, 1, new int[1]);
            this.f42530d = eGLConfigArr[0];
            this.f42531e = true;
        } else {
            this.f42530d = eGLConfig;
        }
        int[] iArr = {12440, 2, 12344};
        if (eGLContext == null) {
            this.f42532f = this.f42528b.eglCreateContext(this.f42529c, this.f42530d, EGL10.EGL_NO_CONTEXT, iArr);
        } else {
            this.f42532f = this.f42528b.eglCreateContext(this.f42529c, this.f42530d, eGLContext, iArr);
            this.f42533g = true;
        }
        if (this.f42532f == EGL10.EGL_NO_CONTEXT) {
            m30081d();
            return false;
        }
        int[] iArr2 = {12375, this.f42535i, 12374, this.f42536j, 12344};
        if (surface == null) {
            this.f42534h = this.f42528b.eglCreatePbufferSurface(this.f42529c, this.f42530d, iArr2);
        } else {
            this.f42534h = this.f42528b.eglCreateWindowSurface(this.f42529c, this.f42530d, surface, null);
        }
        if (this.f42534h == EGL10.EGL_NO_SURFACE) {
            m30081d();
            return false;
        }
        EGL10 egl10 = this.f42528b;
        EGLDisplay eGLDisplay = this.f42529c;
        EGLSurface eGLSurface = this.f42534h;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f42532f)) {
            return true;
        }
        m30081d();
        return false;
    }

    /* renamed from: c */
    public EGLContext m30082c() {
        return this.f42532f;
    }

    /* renamed from: d */
    public void m30081d() {
        int eglGetError = this.f42528b.eglGetError();
        if (eglGetError != 12288) {
            String str = f42525a;
            TXCLog.m29916e(str, "EGL error: 0x" + Integer.toHexString(eglGetError));
        }
    }
}
