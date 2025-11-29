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
public final class RunnableC2468n implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: a */
    private static final int[] f10464a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: b */
    private final Handler f10465b;

    /* renamed from: c */
    private final int[] f10466c;

    /* renamed from: d */
    private final AbstractC2471c f10467d;

    /* renamed from: e */
    private EGLDisplay f10468e;

    /* renamed from: f */
    private EGLContext f10469f;

    /* renamed from: g */
    private EGLSurface f10470g;

    /* renamed from: h */
    private SurfaceTexture f10471h;

    /* renamed from: c.i.a.a.p2.n$b */
    /* loaded from: classes.dex */
    public static final class C2470b extends RuntimeException {
        private C2470b(String str) {
            super(str);
        }
    }

    /* renamed from: c.i.a.a.p2.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC2471c {
        /* renamed from: a */
        void m17468a();
    }

    public RunnableC2468n(Handler handler) {
        this(handler, null);
    }

    public RunnableC2468n(Handler handler, AbstractC2471c abstractC2471c) {
        this.f10465b = handler;
        this.f10467d = abstractC2471c;
        this.f10466c = new int[1];
    }

    /* renamed from: a */
    private static EGLConfig m17477a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f10464a, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!eglChooseConfig || iArr[0] <= 0 || eGLConfigArr[0] == null) {
            throw new C2470b(C2476p0.m17451C("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfigArr[0];
    }

    /* renamed from: b */
    private static EGLContext m17476b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eglCreateContext != null) {
            return eglCreateContext;
        }
        throw new C2470b("eglCreateContext failed");
    }

    /* renamed from: c */
    private static EGLSurface m17475c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        EGLSurface eglCreatePbufferSurface;
        if (i == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eglCreatePbufferSurface == null) {
                throw new C2470b("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eGLContext)) {
            return eglCreatePbufferSurface;
        }
        throw new C2470b("eglMakeCurrent failed");
    }

    /* renamed from: d */
    private void m17474d() {
        AbstractC2471c abstractC2471c = this.f10467d;
        if (abstractC2471c != null) {
            abstractC2471c.m17468a();
        }
    }

    /* renamed from: e */
    private static void m17473e(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        C2477q.m17350b();
    }

    /* renamed from: f */
    private static EGLDisplay m17472f() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay != null) {
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                throw new C2470b("eglInitialize failed");
            }
            return eglGetDisplay;
        }
        throw new C2470b("eglGetDisplay failed");
    }

    /* renamed from: g */
    public SurfaceTexture m17471g() {
        return (SurfaceTexture) C2445f.m17560e(this.f10471h);
    }

    /* renamed from: h */
    public void m17470h(int i) {
        EGLDisplay m17472f = m17472f();
        this.f10468e = m17472f;
        EGLConfig m17477a = m17477a(m17472f);
        EGLContext m17476b = m17476b(this.f10468e, m17477a, i);
        this.f10469f = m17476b;
        this.f10470g = m17475c(this.f10468e, m17477a, m17476b, i);
        m17473e(this.f10466c);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f10466c[0]);
        this.f10471h = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.opengl.EGLContext, android.graphics.SurfaceTexture, android.opengl.EGLSurface, android.opengl.EGLDisplay] */
    /* renamed from: i */
    public void m17469i() {
        this.f10465b.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f10471h;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f10466c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f10468e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f10468e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f10470g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f10468e, this.f10470g);
            }
            EGLContext eGLContext = this.f10469f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f10468e, eGLContext);
            }
            if (C2476p0.f10472a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f10468e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f10468e);
            }
            this.f10468e = null;
            this.f10469f = null;
            this.f10470g = null;
            this.f10471h = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f10465b.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m17474d();
        SurfaceTexture surfaceTexture = this.f10471h;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
