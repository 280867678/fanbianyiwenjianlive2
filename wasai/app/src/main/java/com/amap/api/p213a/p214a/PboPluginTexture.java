package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.p213a.p214a.GlShaderManager;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amap.api.a.a.e */
/* loaded from: classes.dex */
public class PboPluginTexture {

    /* renamed from: c */
    private final IAMapDelegate f9394c;

    /* renamed from: h */
    private ExecutorService f9399h;

    /* renamed from: j */
    private boolean f9401j;

    /* renamed from: n */
    private volatile EGLContext f9405n;

    /* renamed from: o */
    private volatile EGLConfig f9406o;

    /* renamed from: p */
    private EGLDisplay f9407p;

    /* renamed from: q */
    private EGLContext f9408q;

    /* renamed from: r */
    private EGLSurface f9409r;

    /* renamed from: s */
    private GlShaderManager.C2017f f9410s;

    /* renamed from: t */
    private FloatBuffer f9411t;

    /* renamed from: u */
    private FloatBuffer f9412u;

    /* renamed from: v */
    private AbstractC2041a f9413v;

    /* renamed from: w */
    private CrossOverlay.GenerateCrossImageListener f9414w;

    /* renamed from: d */
    private int f9395d = 0;

    /* renamed from: e */
    private int f9396e = 0;

    /* renamed from: f */
    private int f9397f = 0;

    /* renamed from: g */
    private BlockingQueue<Runnable> f9398g = new LinkedBlockingQueue();

    /* renamed from: i */
    private boolean f9400i = false;

    /* renamed from: k */
    private int f9402k = 0;

    /* renamed from: l */
    private int f9403l = 0;

    /* renamed from: m */
    private int f9404m = 0;

    /* renamed from: a */
    float[] f9392a = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: b */
    float[] f9393b = {-1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, -1.0f, 0.0f};

    /* compiled from: PboPluginTexture.java */
    /* renamed from: com.amap.api.a.a.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2041a {
        int getTextureID();
    }

    /* renamed from: a */
    private void m15513a(String str) {
    }

    public PboPluginTexture(IAMapDelegate lmVar) {
        this.f9399h = null;
        this.f9401j = false;
        this.f9394c = lmVar;
        this.f9401j = false;
        this.f9399h = new ThreadPoolExecutor(1, Runtime.getRuntime().availableProcessors() * 2, 1, TimeUnit.SECONDS, this.f9398g, new NamedThreadFactory("AMapPboRenderThread"), new ThreadPoolExecutor.AbortPolicy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m15507d() {
        this.f9407p = EGL14.eglGetDisplay(0);
        if (this.f9407p == EGL14.EGL_NO_DISPLAY) {
            m15513a("eglGetDisplay failed");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f9407p, iArr, 0, iArr, 1)) {
            this.f9407p = null;
            m15513a("eglInitialize failed");
            return;
        }
        this.f9408q = EGL14.eglCreateContext(this.f9407p, this.f9406o, this.f9405n, new int[]{12440, 2, 12344}, 0);
        if (this.f9408q == EGL14.EGL_NO_CONTEXT) {
            m15513a("eglCreateContext failed");
            return;
        }
        this.f9409r = EGL14.eglCreatePbufferSurface(this.f9407p, this.f9406o, new int[]{12375, this.f9396e, 12374, this.f9397f, 12344}, 0);
        if (this.f9409r == EGL14.EGL_NO_SURFACE) {
            m15513a("eglCreatePbufferSurface failed");
            return;
        }
        EGLDisplay eGLDisplay = this.f9407p;
        EGLSurface eGLSurface = this.f9409r;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f9408q)) {
            m15513a("eglMakeCurrent failed");
            return;
        }
        GLES20.glFlush();
        m15513a("initOpenGL complete");
        this.f9400i = true;
    }

    /* renamed from: a */
    public void m15518a(int i, int i2) {
        this.f9396e = i;
        this.f9397f = i2;
        this.f9405n = EGL14.eglGetCurrentContext();
        if (this.f9405n == EGL14.EGL_NO_CONTEXT) {
            m15513a("eglGetCurrentContext failed");
            return;
        }
        EGLDisplay eglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        if (eglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
            m15513a("sharedEglDisplay failed");
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglGetConfigs(eglGetCurrentDisplay, eGLConfigArr, 0, eGLConfigArr.length, new int[1], 0)) {
            m15513a("eglGetConfigs failed");
            return;
        }
        this.f9406o = eGLConfigArr[0];
        ExecutorService executorService = this.f9399h;
        if (executorService != null && !executorService.isShutdown()) {
            this.f9399h.execute(new Runnable() { // from class: com.amap.api.a.a.e.1
                @Override // java.lang.Runnable
                public void run() {
                    PboPluginTexture.this.m15507d();
                }
            });
        }
    }

    /* renamed from: e */
    private void m15505e() {
        IAMapDelegate lmVar = this.f9394c;
        if (lmVar != null) {
            this.f9410s = (GlShaderManager.C2017f) lmVar.mo13884u(0);
        }
    }

    /* renamed from: a */
    public void m15519a() {
        ExecutorService executorService = this.f9399h;
        if (executorService != null && !executorService.isShutdown()) {
            this.f9399h.execute(new Runnable() { // from class: com.amap.api.a.a.e.2
                @Override // java.lang.Runnable
                public void run() {
                    PboPluginTexture.this.f9402k = 0;
                    while (!PboPluginTexture.this.f9401j && PboPluginTexture.this.f9402k < 5) {
                        try {
                            Thread.sleep(16L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        if (PboPluginTexture.this.f9400i) {
                            GLES20.glViewport(0, 0, PboPluginTexture.this.f9396e, PboPluginTexture.this.f9397f);
                            GLES20.glClear(16640);
                            PboPluginTexture.this.m15503f();
                        } else if (PboPluginTexture.this.f9414w != null) {
                            PboPluginTexture.this.f9414w.onGenerateComplete(null, -1);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m15503f() {
        try {
            if (!this.f9401j) {
                if (this.f9413v == null) {
                    m15513a("renderTextureAndReadPixel failed textureHelper is null");
                    return;
                }
                if (this.f9413v != null) {
                    this.f9395d = this.f9413v.getTextureID();
                }
                if (this.f9395d <= 0) {
                    m15513a("renderTextureAndReadPixel failed mTextureID is <= 0 mTextureID " + this.f9395d);
                    return;
                }
                if (this.f9410s == null || this.f9410s.m15678c()) {
                    m15505e();
                }
                if (this.f9411t == null) {
                    this.f9411t = C2044en.m15400a(this.f9393b);
                }
                if (this.f9412u == null) {
                    this.f9412u = C2044en.m15400a(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f});
                }
                this.f9410s.m15685a();
                GLES20.glDisable(3042);
                GLES20.glBlendFunc(1, 771);
                GLES20.glBlendColor(1.0f, 1.0f, 1.0f, 1.0f);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.f9395d);
                GLES20.glEnableVertexAttribArray(this.f9410s.f9247b);
                GLES20.glVertexAttribPointer(this.f9410s.f9247b, 3, 5126, false, 12, (Buffer) this.f9411t);
                GLES20.glEnableVertexAttribArray(this.f9410s.f9248c);
                GLES20.glVertexAttribPointer(this.f9410s.f9248c, 2, 5126, false, 8, (Buffer) this.f9412u);
                Matrix.setIdentityM(this.f9392a, 0);
                Matrix.scaleM(this.f9392a, 0, 1.0f, 1.0f, 1.0f);
                GLES20.glUniformMatrix4fv(this.f9410s.f9246a, 1, false, this.f9392a, 0);
                GLES20.glDrawArrays(6, 0, 4);
                GLES20.glDisableVertexAttribArray(this.f9410s.f9247b);
                GLES20.glDisableVertexAttribArray(this.f9410s.f9248c);
                GLES20.glBindTexture(3553, 0);
                GLES20.glUseProgram(0);
                GLES20.glDisable(3042);
                GlesUtility.m15547a("drawTexure");
                GLES20.glFinish();
                this.f9402k++;
                if (this.f9402k == 5) {
                    m15501g();
                }
            }
        } catch (Throwable unused) {
            CrossOverlay.GenerateCrossImageListener generateCrossImageListener = this.f9414w;
            if (generateCrossImageListener != null) {
                generateCrossImageListener.onGenerateComplete(null, -1);
            }
        }
    }

    /* renamed from: g */
    private void m15501g() {
        if (this.f9414w != null) {
            if (this.f9403l == 0) {
                this.f9403l = this.f9396e;
            }
            if (this.f9404m == 0) {
                this.f9404m = this.f9397f;
            }
            int i = this.f9397f;
            int i2 = this.f9404m;
            int i3 = 0;
            Bitmap a = C2044en.m15439a(0, i - i2, this.f9403l, i2);
            CrossOverlay.GenerateCrossImageListener generateCrossImageListener = this.f9414w;
            if (!this.f9400i) {
                i3 = -1;
            }
            generateCrossImageListener.onGenerateComplete(a, i3);
        }
    }

    /* renamed from: b */
    public void m15512b() {
        this.f9401j = true;
        FloatBuffer floatBuffer = this.f9412u;
        if (floatBuffer != null) {
            floatBuffer.clear();
            this.f9412u = null;
        }
        FloatBuffer floatBuffer2 = this.f9411t;
        if (floatBuffer2 != null) {
            floatBuffer2.clear();
            this.f9411t = null;
        }
        this.f9413v = null;
        this.f9399h.shutdownNow();
    }

    /* renamed from: c */
    public boolean m15509c() {
        return this.f9401j;
    }

    /* renamed from: a */
    public void m15514a(CrossOverlay.GenerateCrossImageListener generateCrossImageListener) {
        this.f9414w = generateCrossImageListener;
    }

    /* renamed from: a */
    public void m15517a(AbstractC2041a aVar) {
        this.f9413v = aVar;
    }

    /* renamed from: b */
    public void m15511b(int i, int i2) {
        this.f9403l = i;
        this.f9404m = i2;
    }
}
