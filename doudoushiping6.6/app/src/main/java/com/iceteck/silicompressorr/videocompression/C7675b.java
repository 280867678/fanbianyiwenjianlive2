package com.iceteck.silicompressorr.videocompression;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;

@TargetApi(18)
/* renamed from: com.iceteck.silicompressorr.videocompression.b */
/* loaded from: classes4.dex */
public class C7675b {

    /* renamed from: a */
    private static final boolean f25532a = false;

    /* renamed from: b */
    private static final int f25533b = 12610;

    /* renamed from: c */
    private static final int f25534c = 4;

    /* renamed from: d */
    private EGLDisplay f25535d;

    /* renamed from: e */
    private EGLContext f25536e;

    /* renamed from: f */
    private EGLSurface f25537f;

    /* renamed from: g */
    private Surface f25538g;

    public C7675b(Surface surface) {
        if (surface != null) {
            this.f25538g = surface;
            m44163e();
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: e */
    private void m44163e() {
        this.f25535d = EGL14.eglGetDisplay(0);
        if (this.f25535d != EGL14.EGL_NO_DISPLAY) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(this.f25535d, iArr, 0, iArr, 1)) {
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (EGL14.eglChooseConfig(this.f25535d, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, eGLConfigArr.length, new int[1], 0)) {
                    this.f25536e = EGL14.eglCreateContext(this.f25535d, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    m44167a("eglCreateContext");
                    if (this.f25536e != null) {
                        this.f25537f = EGL14.eglCreateWindowSurface(this.f25535d, eGLConfigArr[0], this.f25538g, new int[]{12344}, 0);
                        m44167a("eglCreateWindowSurface");
                        if (this.f25537f == null) {
                            throw new RuntimeException("surface was null");
                        }
                        return;
                    }
                    throw new RuntimeException("null context");
                }
                throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            }
            this.f25535d = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        throw new RuntimeException("unable to get EGL14 display");
    }

    /* renamed from: a */
    public void m44169a() {
        if (EGL14.eglGetCurrentContext().equals(this.f25536e)) {
            EGL14.eglMakeCurrent(this.f25535d, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
        }
        EGL14.eglDestroySurface(this.f25535d, this.f25537f);
        EGL14.eglDestroyContext(this.f25535d, this.f25536e);
        this.f25538g.release();
        this.f25535d = null;
        this.f25536e = null;
        this.f25537f = null;
        this.f25538g = null;
    }

    /* renamed from: b */
    public void m44166b() {
        EGLDisplay eGLDisplay = this.f25535d;
        EGLSurface eGLSurface = this.f25537f;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f25536e)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    /* renamed from: c */
    public boolean m44165c() {
        return EGL14.eglSwapBuffers(this.f25535d, this.f25537f);
    }

    /* renamed from: d */
    public Surface m44164d() {
        return this.f25538g;
    }

    /* renamed from: a */
    public void m44168a(long j) {
        EGLExt.eglPresentationTimeANDROID(this.f25535d, this.f25537f, j);
    }

    /* renamed from: a */
    private void m44167a(String str) {
        boolean z = false;
        while (EGL14.eglGetError() != 12288) {
            z = true;
        }
        if (z) {
            throw new RuntimeException("EGL error encountered (see log)");
        }
    }
}
