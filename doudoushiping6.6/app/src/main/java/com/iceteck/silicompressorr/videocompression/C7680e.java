package com.iceteck.silicompressorr.videocompression;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.google.android.exoplayer2.C6240h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

@TargetApi(16)
/* renamed from: com.iceteck.silicompressorr.videocompression.e */
/* loaded from: classes4.dex */
public class C7680e implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    private static final int f25557a = 4;

    /* renamed from: b */
    private static final int f25558b = 12440;

    /* renamed from: c */
    private EGL10 f25559c;

    /* renamed from: d */
    private EGLDisplay f25560d;

    /* renamed from: e */
    private EGLContext f25561e;

    /* renamed from: f */
    private EGLSurface f25562f;

    /* renamed from: g */
    private SurfaceTexture f25563g;

    /* renamed from: h */
    private Surface f25564h;

    /* renamed from: i */
    private final Object f25565i;

    /* renamed from: j */
    private boolean f25566j;

    /* renamed from: k */
    private C7682g f25567k;

    /* renamed from: l */
    private int f25568l;

    /* renamed from: m */
    private int f25569m;

    /* renamed from: n */
    private int f25570n;

    /* renamed from: o */
    private ByteBuffer f25571o;

    public C7680e(int i, int i2, int i3) {
        this.f25560d = null;
        this.f25561e = null;
        this.f25562f = null;
        this.f25565i = new Object();
        this.f25570n = 0;
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f25568l = i;
        this.f25569m = i2;
        this.f25570n = i3;
        this.f25571o = ByteBuffer.allocateDirect(this.f25568l * this.f25569m * 4);
        this.f25571o.order(ByteOrder.LITTLE_ENDIAN);
        m44123a(i, i2);
        m44120b();
        m44115f();
    }

    public C7680e() {
        this.f25560d = null;
        this.f25561e = null;
        this.f25562f = null;
        this.f25565i = new Object();
        this.f25570n = 0;
        m44115f();
    }

    /* renamed from: f */
    private void m44115f() {
        this.f25567k = new C7682g(this.f25570n);
        this.f25567k.m44107b();
        this.f25563g = new SurfaceTexture(this.f25567k.m44112a());
        this.f25563g.setOnFrameAvailableListener(this);
        this.f25564h = new Surface(this.f25563g);
    }

    /* renamed from: a */
    private void m44123a(int i, int i2) {
        this.f25559c = (EGL10) EGLContext.getEGL();
        this.f25560d = this.f25559c.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (this.f25560d == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL10 display");
        } else if (this.f25559c.eglInitialize(this.f25560d, null)) {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (this.f25559c.eglChooseConfig(this.f25560d, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12339, 1, 12352, 4, 12344}, eGLConfigArr, eGLConfigArr.length, new int[1])) {
                this.f25561e = this.f25559c.eglCreateContext(this.f25560d, eGLConfigArr[0], EGL10.EGL_NO_CONTEXT, new int[]{f25558b, 2, 12344});
                m44119b("eglCreateContext");
                if (this.f25561e != null) {
                    this.f25562f = this.f25559c.eglCreatePbufferSurface(this.f25560d, eGLConfigArr[0], new int[]{12375, i, 12374, i2, 12344});
                    m44119b("eglCreatePbufferSurface");
                    if (this.f25562f == null) {
                        throw new RuntimeException("surface was null");
                    }
                    return;
                }
                throw new RuntimeException("null context");
            }
            throw new RuntimeException("unable to find RGB888+pbuffer EGL config");
        } else {
            this.f25560d = null;
            throw new RuntimeException("unable to initialize EGL10");
        }
    }

    /* renamed from: a */
    public void m44124a() {
        EGL10 egl10 = this.f25559c;
        if (egl10 != null) {
            if (egl10.eglGetCurrentContext().equals(this.f25561e)) {
                this.f25559c.eglMakeCurrent(this.f25560d, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            }
            this.f25559c.eglDestroySurface(this.f25560d, this.f25562f);
            this.f25559c.eglDestroyContext(this.f25560d, this.f25561e);
        }
        this.f25564h.release();
        this.f25560d = null;
        this.f25561e = null;
        this.f25562f = null;
        this.f25559c = null;
        this.f25567k = null;
        this.f25564h = null;
        this.f25563g = null;
    }

    /* renamed from: b */
    public void m44120b() {
        if (this.f25559c != null) {
            m44119b("before makeCurrent");
            EGL10 egl10 = this.f25559c;
            EGLDisplay eGLDisplay = this.f25560d;
            EGLSurface eGLSurface = this.f25562f;
            if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f25561e)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
            return;
        }
        throw new RuntimeException("not configured for makeCurrent");
    }

    /* renamed from: c */
    public Surface m44118c() {
        return this.f25564h;
    }

    /* renamed from: a */
    public void m44122a(String str) {
        this.f25567k.m44109a(str);
    }

    /* renamed from: d */
    public void m44117d() {
        synchronized (this.f25565i) {
            while (!this.f25566j) {
                try {
                    this.f25565i.wait(C6240h.f19327a);
                    if (!this.f25566j) {
                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            this.f25566j = false;
        }
        this.f25567k.m44106b("before updateTexImage");
        this.f25563g.updateTexImage();
    }

    /* renamed from: a */
    public void m44121a(boolean z) {
        this.f25567k.m44110a(this.f25563g, z);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.f25565i) {
            if (!this.f25566j) {
                this.f25566j = true;
                this.f25565i.notifyAll();
            } else {
                throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
            }
        }
    }

    /* renamed from: e */
    public ByteBuffer m44116e() {
        this.f25571o.rewind();
        GLES20.glReadPixels(0, 0, this.f25568l, this.f25569m, 6408, 5121, this.f25571o);
        return this.f25571o;
    }

    /* renamed from: b */
    private void m44119b(String str) {
        if (this.f25559c.eglGetError() != 12288) {
            throw new RuntimeException("EGL error encountered (see log)");
        }
    }
}
