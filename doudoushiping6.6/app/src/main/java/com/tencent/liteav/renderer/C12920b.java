package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.tencent.liteav.renderer.b */
/* loaded from: classes5.dex */
class C12920b extends Thread {

    /* renamed from: c */
    private WeakReference<C12918a> f45081c;

    /* renamed from: d */
    private EGL10 f45082d;

    /* renamed from: e */
    private EGLContext f45083e;

    /* renamed from: f */
    private EGLDisplay f45084f;

    /* renamed from: g */
    private EGLSurface f45085g;

    /* renamed from: h */
    private EGLConfig f45086h;

    /* renamed from: i */
    private WeakReference<SurfaceTexture> f45087i;

    /* renamed from: a */
    private int f45079a = 12440;

    /* renamed from: b */
    private int f45080b = 4;

    /* renamed from: j */
    private boolean f45088j = false;

    /* renamed from: k */
    private int f45089k = C10678bc.f36266a;

    /* renamed from: l */
    private int f45090l = 720;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C12920b(WeakReference<C12918a> weakReference) {
        this.f45081c = weakReference;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("VRender" + getId());
        try {
            this.f45088j = true;
            m27928h();
            m27933c();
            m27930f();
            while (this.f45088j) {
                if (!(!m27931e() || this.f45082d == null || this.f45084f == null || this.f45085g == null)) {
                    C12918a aVar = this.f45081c == null ? null : this.f45081c.get();
                    if (!(aVar == null || aVar.m27940f() == null)) {
                        this.f45082d.eglSwapBuffers(this.f45084f, this.f45085g);
                    }
                }
            }
            m27929g();
            m27932d();
            m27927i();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public EGLContext m27936a() {
        return this.f45083e;
    }

    /* renamed from: b */
    public void m27934b() {
        this.f45088j = false;
    }

    /* renamed from: c */
    private void m27933c() {
        try {
            C12918a aVar = this.f45081c.get();
            if (aVar != null) {
                aVar.m27943c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private void m27932d() {
        try {
            C12918a aVar = this.f45081c.get();
            if (aVar != null) {
                aVar.m27942d();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    private boolean m27931e() {
        C12918a aVar;
        try {
            Thread.sleep(10L);
            if (this.f45081c == null || (aVar = this.f45081c.get()) == null) {
                return false;
            }
            return aVar.m27941e();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    private void m27930f() {
        C12918a aVar;
        WeakReference<C12918a> weakReference = this.f45081c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.m27867o();
        }
    }

    /* renamed from: g */
    private void m27929g() {
        C12918a aVar;
        WeakReference<C12918a> weakReference = this.f45081c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.m27866p();
        }
    }

    /* renamed from: h */
    private void m27928h() {
        C12918a aVar = this.f45081c.get();
        if (aVar != null) {
            this.f45082d = (EGL10) EGLContext.getEGL();
            this.f45084f = this.f45082d.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f45082d.eglInitialize(this.f45084f, new int[2]);
            this.f45086h = m27926j();
            SurfaceTexture f = aVar.m27940f();
            if (f != null) {
                this.f45087i = new WeakReference<>(f);
                this.f45085g = this.f45082d.eglCreateWindowSurface(this.f45084f, this.f45086h, f, null);
            } else {
                this.f45085g = this.f45082d.eglCreatePbufferSurface(this.f45084f, this.f45086h, new int[]{12375, this.f45089k, 12374, this.f45090l, 12344});
            }
            this.f45083e = m27935a(this.f45082d, this.f45084f, this.f45086h, EGL10.EGL_NO_CONTEXT);
            TXCLog.m29913w("TXCVideoRenderThread", "vrender: init egl @context=" + this.f45083e + ",surface=" + this.f45085g);
            try {
                if (this.f45085g == null || this.f45085g == EGL10.EGL_NO_SURFACE) {
                    throw new RuntimeException("GL error:" + GLUtils.getEGLErrorString(this.f45082d.eglGetError()));
                } else if (!this.f45082d.eglMakeCurrent(this.f45084f, this.f45085g, this.f45085g, this.f45083e)) {
                    throw new RuntimeException("GL Make current Error" + GLUtils.getEGLErrorString(this.f45082d.eglGetError()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: i */
    private void m27927i() {
        this.f45082d.eglMakeCurrent(this.f45084f, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
        this.f45082d.eglDestroyContext(this.f45084f, this.f45083e);
        this.f45082d.eglDestroySurface(this.f45084f, this.f45085g);
        this.f45082d.eglTerminate(this.f45084f);
        this.f45087i = null;
        TXCLog.m29913w("TXCVideoRenderThread", "vrender: uninit egl @context=" + this.f45083e + ",surface=" + this.f45085g);
    }

    /* renamed from: a */
    private EGLContext m27935a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext) {
        return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{this.f45079a, 2, 12344});
    }

    /* renamed from: j */
    private EGLConfig m27926j() {
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!this.f45082d.eglChooseConfig(this.f45084f, m27925k(), eGLConfigArr, 1, iArr)) {
            throw new IllegalArgumentException("Failed to choose config:" + GLUtils.getEGLErrorString(this.f45082d.eglGetError()));
        } else if (iArr[0] > 0) {
            return eGLConfigArr[0];
        } else {
            return null;
        }
    }

    /* renamed from: k */
    private int[] m27925k() {
        return new int[]{12352, this.f45080b, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    }
}
