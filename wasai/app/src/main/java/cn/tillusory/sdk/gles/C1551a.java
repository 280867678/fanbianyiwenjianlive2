package cn.tillusory.sdk.gles;

import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: cn.tillusory.sdk.gles.a */
/* loaded from: classes.dex */
public class C1551a {

    /* renamed from: b */
    private EGL10 f7363b;

    /* renamed from: a */
    private final String f7362a = "TiEGLPBuffer";

    /* renamed from: c */
    private EGLContext f7364c = EGL11.EGL_NO_CONTEXT;

    /* renamed from: d */
    private EGLDisplay f7365d = EGL11.EGL_NO_DISPLAY;

    /* renamed from: e */
    private EGLSurface f7366e = EGL11.EGL_NO_SURFACE;

    /* renamed from: a */
    public void m17458a() {
        EGL10 egl10 = this.f7363b;
        if (egl10 != null) {
            EGLDisplay eGLDisplay = this.f7365d;
            EGLSurface eGLSurface = EGL11.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL11.EGL_NO_CONTEXT);
            this.f7363b.eglDestroyContext(this.f7365d, this.f7364c);
            this.f7363b.eglDestroySurface(this.f7365d, this.f7366e);
            this.f7363b.eglTerminate(this.f7365d);
            this.f7365d = EGL11.EGL_NO_DISPLAY;
            this.f7366e = EGL11.EGL_NO_SURFACE;
            this.f7364c = EGL11.EGL_NO_CONTEXT;
        }
    }

    /* renamed from: a */
    public void m17457a(int i, int i2) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f7363b = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL11.EGL_DEFAULT_DISPLAY);
        this.f7365d = eglGetDisplay;
        if (eglGetDisplay == EGL11.EGL_NO_DISPLAY) {
            throw new RuntimeException("eglGetDisplay failed : " + GLUtils.getEGLErrorString(this.f7363b.eglGetError()));
        } else if (this.f7363b.eglInitialize(eglGetDisplay, new int[2])) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (this.f7363b.eglChooseConfig(this.f7365d, new int[]{12352, 4, 12339, 1, 12321, 8, 12322, 8, 12323, 8, 12324, 8, 12344}, eGLConfigArr, 1, new int[1])) {
                this.f7364c = this.f7363b.eglCreateContext(this.f7365d, eGLConfigArr[0], this.f7364c, new int[]{12440, 2, 12344});
                EGLSurface eglCreatePbufferSurface = this.f7363b.eglCreatePbufferSurface(this.f7365d, eGLConfigArr[0], new int[]{12375, i, 12374, i2, 12344});
                this.f7366e = eglCreatePbufferSurface;
                if (eglCreatePbufferSurface == null) {
                    throw new RuntimeException("eglCreatePbufferSurface failed : " + GLUtils.getEGLErrorString(this.f7363b.eglGetError()));
                } else if (!this.f7363b.eglMakeCurrent(this.f7365d, eglCreatePbufferSurface, eglCreatePbufferSurface, this.f7364c)) {
                    throw new RuntimeException("eglMakeCurrent failed : " + GLUtils.getEGLErrorString(this.f7363b.eglGetError()));
                }
            } else {
                throw new RuntimeException("eglChooseConfig failed : " + GLUtils.getEGLErrorString(this.f7363b.eglGetError()));
            }
        } else {
            throw new RuntimeException("eglInitialize failed : " + GLUtils.getEGLErrorString(this.f7363b.eglGetError()));
        }
    }
}
