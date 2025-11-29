package p063c.p120j.p121a.p122a.p167p2;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* renamed from: c.j.a.a.p2.n */
/* loaded from: classes.dex */
public final class RunnableC2492n implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: a */
    private static final int[] f10492a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: b */
    private final Handler f10493b;

    /* renamed from: c */
    private final int[] f10494c;

    /* renamed from: d */
    private final AbstractC2495c f10495d;

    /* renamed from: e */
    private EGLDisplay f10496e;

    /* renamed from: f */
    private EGLContext f10497f;

    /* renamed from: g */
    private EGLSurface f10498g;

    /* renamed from: h */
    private SurfaceTexture f10499h;

    /* renamed from: c.j.a.a.p2.n$b */
    /* loaded from: classes.dex */
    public static final class C2494b extends RuntimeException {
        private C2494b(String str) {
            super(str);
        }
    }

    /* renamed from: c.j.a.a.p2.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC2495c {
        /* renamed from: a */
        void m18475a();
    }

    public RunnableC2492n(Handler handler) {
        this(handler, null);
    }

    public RunnableC2492n(Handler handler, AbstractC2495c abstractC2495c) {
        this.f10493b = handler;
        this.f10495d = abstractC2495c;
        this.f10494c = new int[1];
    }

    /* renamed from: a */
    private static EGLConfig m18484a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f10492a, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!eglChooseConfig || iArr[0] <= 0 || eGLConfigArr[0] == null) {
            throw new C2494b(C2500p0.m18458C("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfigArr[0];
    }

    /* renamed from: b */
    private static EGLContext m18483b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new C2494b("eglCreateContext failed");
    }

    /* renamed from: c */
    private static EGLSurface m18482c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eglCreatePbufferSurface;
        if (i == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eglCreatePbufferSurface == null) {
                throw new C2494b("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eGLContext)) {
            return eglCreatePbufferSurface;
        }
        throw new C2494b("eglMakeCurrent failed");
    }

    /* renamed from: d */
    private void m18481d() {
        AbstractC2495c abstractC2495c = this.f10495d;
        if (abstractC2495c != null) {
            abstractC2495c.m18475a();
        }
    }

    /* renamed from: e */
    private static void m18480e(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        C2501q.m18357b();
    }

    /* renamed from: f */
    private static EGLDisplay m18479f() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay != null) {
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                throw new C2494b("eglInitialize failed");
            }
            return eglGetDisplay;
        }
        throw new C2494b("eglGetDisplay failed");
    }

    /* renamed from: g */
    public SurfaceTexture m18478g() {
        return (SurfaceTexture) C2469f.m18567e(this.f10499h);
    }

    /* renamed from: h */
    public void m18477h(int i) {
        EGLDisplay m18479f = m18479f();
        this.f10496e = m18479f;
        EGLConfig m18484a = m18484a(m18479f);
        EGLContext m18483b = m18483b(this.f10496e, m18484a, i);
        this.f10497f = m18483b;
        this.f10498g = m18482c(this.f10496e, m18484a, m18483b, i);
        m18480e(this.f10494c);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f10494c[0]);
        this.f10499h = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.opengl.EGLContext, android.graphics.SurfaceTexture, android.opengl.EGLSurface, android.opengl.EGLDisplay] */
    /* renamed from: i */
    public void m18476i() {
        this.f10493b.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f10499h;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f10494c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f10496e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f10496e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f10498g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f10496e, this.f10498g);
            }
            EGLContext eGLContext = this.f10497f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f10496e, eGLContext);
            }
            if (C2500p0.f10500a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f10496e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f10496e);
            }
            this.f10496e = null;
            this.f10497f = null;
            this.f10498g = null;
            this.f10499h = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f10493b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m18481d();
        SurfaceTexture surfaceTexture = this.f10499h;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
