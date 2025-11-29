package p063c.p118i.p119a.p120a.p165p2;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* renamed from: c.i.a.a.p2.n */
/* loaded from: classes.dex */
public final class RunnableC2450n implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: a */
    private static final int[] f10458a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: b */
    private final Handler f10459b;

    /* renamed from: c */
    private final int[] f10460c;

    /* renamed from: d */
    private final AbstractC2453c f10461d;

    /* renamed from: e */
    private EGLDisplay f10462e;

    /* renamed from: f */
    private EGLContext f10463f;

    /* renamed from: g */
    private EGLSurface f10464g;

    /* renamed from: h */
    private SurfaceTexture f10465h;

    /* renamed from: c.i.a.a.p2.n$b */
    /* loaded from: classes.dex */
    public static final class C2452b extends RuntimeException {
        private C2452b(String str) {
            super(str);
        }
    }

    /* renamed from: c.i.a.a.p2.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC2453c {
        /* renamed from: a */
        void mo8968a();
    }

    public RunnableC2450n(Handler handler) {
        this(handler, null);
    }

    public RunnableC2450n(Handler handler, AbstractC2453c abstractC2453c) {
        this.f10459b = handler;
        this.f10461d = abstractC2453c;
        this.f10460c = new int[1];
    }

    /* renamed from: a */
    private static EGLConfig m11872a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f10458a, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!eglChooseConfig || iArr[0] <= 0 || eGLConfigArr[0] == null) {
            throw new C2452b(C2458p0.m11898C("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfigArr[0];
    }

    /* renamed from: b */
    private static EGLContext m11873b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new C2452b("eglCreateContext failed");
    }

    /* renamed from: c */
    private static EGLSurface m11874c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eglCreatePbufferSurface;
        if (i == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eglCreatePbufferSurface == null) {
                throw new C2452b("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eGLContext)) {
            return eglCreatePbufferSurface;
        }
        throw new C2452b("eglMakeCurrent failed");
    }

    /* renamed from: d */
    private void m11875d() {
        AbstractC2453c abstractC2453c = this.f10461d;
        if (abstractC2453c != null) {
            abstractC2453c.mo8968a();
        }
    }

    /* renamed from: e */
    private static void m11876e(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        C2459q.m11999b();
    }

    /* renamed from: f */
    private static EGLDisplay m11877f() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay != null) {
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                throw new C2452b("eglInitialize failed");
            }
            return eglGetDisplay;
        }
        throw new C2452b("eglGetDisplay failed");
    }

    /* renamed from: g */
    public SurfaceTexture mo8963g() {
        return (SurfaceTexture) C2427f.m11766e(this.f10465h);
    }

    /* renamed from: h */
    public void mo8964h(int i) {
        EGLDisplay m11877f = m11877f();
        this.f10462e = m11877f;
        EGLConfig m11872a = m11872a(m11877f);
        EGLContext m11873b = m11873b(this.f10462e, m11872a, i);
        this.f10463f = m11873b;
        this.f10464g = m11874c(this.f10462e, m11872a, m11873b, i);
        m11876e(this.f10460c);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f10460c[0]);
        this.f10465h = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.opengl.EGLContext, android.graphics.SurfaceTexture, android.opengl.EGLSurface, android.opengl.EGLDisplay] */
    /* renamed from: i */
    public void mo8965i() {
        this.f10459b.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f10465h;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f10460c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f10462e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f10462e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f10464g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f10462e, this.f10464g);
            }
            EGLContext eGLContext = this.f10463f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f10462e, eGLContext);
            }
            if (C2458p0.f10466a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f10462e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f10462e);
            }
            this.f10462e = null;
            this.f10463f = null;
            this.f10464g = null;
            this.f10465h = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f10459b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m11875d();
        SurfaceTexture surfaceTexture = this.f10465h;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
