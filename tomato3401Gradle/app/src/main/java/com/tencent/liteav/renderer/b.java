package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: TXCGLRenderThread.java */
/* loaded from: classes3.dex */
class b extends Thread {
    private WeakReference<a> c;
    private EGL10 d;
    private EGLContext e;
    private EGLDisplay f;
    private EGLSurface g;
    private EGLConfig h;
    private WeakReference<SurfaceTexture> i;

    /* renamed from: a  reason: collision with root package name */
    private int f1405a = 12440;

    /* renamed from: b  reason: collision with root package name */
    private int f1406b = 4;
    private boolean j = false;
    private int k = 1280;
    private int l = 720;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(WeakReference<a> weakReference) {
        this.c = weakReference;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("VRender" + getId());
        try {
            this.j = true;
            h();
            c();
            f();
            while (this.j) {
                if (!(!e() || this.d == null || this.f == null || this.g == null)) {
                    a aVar = this.c == null ? null : this.c.get();
                    if (!(aVar == null || aVar.f() == null)) {
                        this.d.eglSwapBuffers(this.f, this.g);
                    }
                }
            }
            g();
            d();
            i();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public EGLContext a() {
        return this.e;
    }

    public void b() {
        this.j = false;
    }

    private void c() {
        try {
            a aVar = this.c.get();
            if (aVar != null) {
                aVar.c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void d() {
        try {
            a aVar = this.c.get();
            if (aVar != null) {
                aVar.d();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean e() {
        a aVar;
        try {
            Thread.sleep(10L);
            if (this.c == null || (aVar = this.c.get()) == null) {
                return false;
            }
            return aVar.e();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void f() {
        a aVar;
        WeakReference<a> weakReference = this.c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.o();
        }
    }

    private void g() {
        a aVar;
        WeakReference<a> weakReference = this.c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.p();
        }
    }

    private void h() {
        a aVar = this.c.get();
        if (aVar != null) {
            this.d = (EGL10) EGLContext.getEGL();
            this.f = this.d.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.d.eglInitialize(this.f, new int[2]);
            this.h = j();
            SurfaceTexture f = aVar.f();
            if (f != null) {
                this.i = new WeakReference<>(f);
                this.g = this.d.eglCreateWindowSurface(this.f, this.h, f, null);
            } else {
                this.g = this.d.eglCreatePbufferSurface(this.f, this.h, new int[]{12375, this.k, 12374, this.l, 12344});
            }
            this.e = a(this.d, this.f, this.h, EGL10.EGL_NO_CONTEXT);
            TXCLog.w("TXCVideoRenderThread", "vrender: init egl @context=" + this.e + ",surface=" + this.g);
            try {
                if (this.g == null || this.g == EGL10.EGL_NO_SURFACE) {
                    throw new RuntimeException("GL error:" + GLUtils.getEGLErrorString(this.d.eglGetError()));
                } else if (!this.d.eglMakeCurrent(this.f, this.g, this.g, this.e)) {
                    throw new RuntimeException("GL Make current Error" + GLUtils.getEGLErrorString(this.d.eglGetError()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void i() {
        EGL10 egl10 = this.d;
        EGLDisplay eGLDisplay = this.f;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.d.eglDestroyContext(this.f, this.e);
        this.d.eglDestroySurface(this.f, this.g);
        this.d.eglTerminate(this.f);
        this.i = null;
        TXCLog.w("TXCVideoRenderThread", "vrender: uninit egl @context=" + this.e + ",surface=" + this.g);
    }

    private EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext) {
        return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{this.f1405a, 2, 12344});
    }

    private EGLConfig j() {
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.d.eglChooseConfig(this.f, k(), eGLConfigArr, 1, iArr)) {
            throw new IllegalArgumentException("Failed to choose config:" + GLUtils.getEGLErrorString(this.d.eglGetError()));
        } else if (iArr[0] > 0) {
            return eGLConfigArr[0];
        } else {
            return null;
        }
    }

    private int[] k() {
        return new int[]{12352, this.f1406b, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    }
}
