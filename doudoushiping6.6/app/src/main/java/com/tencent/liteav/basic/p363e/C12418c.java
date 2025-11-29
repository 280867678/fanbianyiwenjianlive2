package com.tencent.liteav.basic.p363e;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.util.Log;
import android.view.Surface;

@TargetApi(17)
/* renamed from: com.tencent.liteav.basic.e.c */
/* loaded from: classes5.dex */
public class C12418c {

    /* renamed from: a */
    private static int f42538a = 2;

    /* renamed from: b */
    private static final String f42539b = "c";

    /* renamed from: k */
    private static int[] f42540k;

    /* renamed from: l */
    private static int[] f42541l;

    /* renamed from: h */
    private boolean f42547h;

    /* renamed from: i */
    private EGLSurface f42548i;

    /* renamed from: c */
    private EGLDisplay f42542c = EGL14.EGL_NO_DISPLAY;

    /* renamed from: d */
    private EGLContext f42543d = EGL14.EGL_NO_CONTEXT;

    /* renamed from: e */
    private EGLConfig f42544e = null;

    /* renamed from: f */
    private int f42545f = 0;

    /* renamed from: g */
    private int f42546g = 0;

    /* renamed from: j */
    private int f42549j = -1;

    /* renamed from: a */
    public static C12418c m30077a(EGLConfig eGLConfig, EGLContext eGLContext, Surface surface, int i, int i2) {
        C12418c cVar = new C12418c();
        cVar.f42545f = i;
        cVar.f42546g = i2;
        if (cVar.m30078a(eGLConfig, eGLContext, surface)) {
            return cVar;
        }
        return null;
    }

    /* renamed from: a */
    public void m30080a() {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError != 12288) {
            String str = f42539b;
            Log.e(str, "EGL error:" + eglGetError);
            throw new RuntimeException(": EGL error: 0x" + Integer.toHexString(eglGetError));
        }
    }

    /* renamed from: b */
    public void m30076b() {
        if (this.f42542c != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglMakeCurrent(this.f42542c, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(this.f42542c, this.f42548i);
            EGL14.eglDestroyContext(this.f42542c, this.f42543d);
            this.f42543d = EGL14.EGL_NO_CONTEXT;
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f42542c);
        }
        this.f42542c = EGL14.EGL_NO_DISPLAY;
    }

    /* renamed from: c */
    public boolean m30075c() {
        return EGL14.eglSwapBuffers(this.f42542c, this.f42548i);
    }

    /* renamed from: a */
    private boolean m30078a(EGLConfig eGLConfig, EGLContext eGLContext, Surface surface) {
        EGLContext eGLContext2;
        this.f42542c = EGL14.eglGetDisplay(0);
        if (this.f42542c != EGL14.EGL_NO_DISPLAY) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(this.f42542c, iArr, 0, iArr, 1)) {
                if (eGLConfig != null) {
                    this.f42544e = eGLConfig;
                } else {
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    if (!EGL14.eglChooseConfig(this.f42542c, surface == null ? f42541l : f42540k, 0, eGLConfigArr, 0, eGLConfigArr.length, new int[1], 0)) {
                        return false;
                    }
                    this.f42544e = eGLConfigArr[0];
                }
                if (eGLContext != null) {
                    this.f42547h = true;
                    eGLContext2 = eGLContext;
                } else {
                    eGLContext2 = EGL14.EGL_NO_CONTEXT;
                }
                this.f42543d = EGL14.eglCreateContext(this.f42542c, this.f42544e, eGLContext2, new int[]{12440, f42538a, 12344}, 0);
                int[] iArr2 = {12344};
                if (this.f42543d == EGL14.EGL_NO_CONTEXT) {
                    m30080a();
                    return false;
                }
                if (surface == null) {
                    this.f42548i = EGL14.eglCreatePbufferSurface(this.f42542c, this.f42544e, new int[]{12375, this.f42545f, 12374, this.f42546g, 12344}, 0);
                } else {
                    this.f42548i = EGL14.eglCreateWindowSurface(this.f42542c, this.f42544e, surface, iArr2, 0);
                }
                m30080a();
                EGLDisplay eGLDisplay = this.f42542c;
                EGLSurface eGLSurface = this.f42548i;
                if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f42543d)) {
                    return true;
                }
                m30080a();
                return false;
            }
            this.f42542c = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        throw new RuntimeException("unable to get EGL14 display");
    }

    /* renamed from: a */
    public void m30079a(long j) {
        EGLExt.eglPresentationTimeANDROID(this.f42542c, this.f42548i, j);
    }

    /* renamed from: d */
    public EGLContext m30074d() {
        return this.f42543d;
    }

    static {
        int[] iArr = new int[17];
        iArr[0] = 12324;
        iArr[1] = 8;
        iArr[2] = 12323;
        iArr[3] = 8;
        int i = 4;
        iArr[4] = 12322;
        iArr[5] = 8;
        iArr[6] = 12321;
        iArr[7] = 8;
        iArr[8] = 12325;
        iArr[9] = 0;
        iArr[10] = 12326;
        iArr[11] = 0;
        iArr[12] = 12352;
        iArr[13] = f42538a == 2 ? 4 : 68;
        iArr[14] = 12610;
        iArr[15] = 1;
        iArr[16] = 12344;
        f42540k = iArr;
        int[] iArr2 = new int[19];
        iArr2[0] = 12339;
        iArr2[1] = 1;
        iArr2[2] = 12324;
        iArr2[3] = 8;
        iArr2[4] = 12323;
        iArr2[5] = 8;
        iArr2[6] = 12322;
        iArr2[7] = 8;
        iArr2[8] = 12321;
        iArr2[9] = 8;
        iArr2[10] = 12325;
        iArr2[11] = 0;
        iArr2[12] = 12326;
        iArr2[13] = 0;
        iArr2[14] = 12352;
        if (f42538a != 2) {
            i = 68;
        }
        iArr2[15] = i;
        iArr2[16] = 12610;
        iArr2[17] = 1;
        iArr2[18] = 12344;
        f42541l = iArr2;
    }
}
