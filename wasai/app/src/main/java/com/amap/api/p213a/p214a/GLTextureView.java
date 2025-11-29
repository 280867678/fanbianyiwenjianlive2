package com.amap.api.p213a.p214a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"NewApi"})
/* renamed from: com.amap.api.a.a.lg */
/* loaded from: classes.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    private static final C2198j f10690a = new C2198j();

    /* renamed from: b */
    private final WeakReference<GLTextureView> f10691b = new WeakReference<>(this);

    /* renamed from: c */
    private C2197i f10692c;

    /* renamed from: d */
    private GLSurfaceView.Renderer f10693d;

    /* renamed from: e */
    private boolean f10694e;

    /* renamed from: f */
    private AbstractC2193e f10695f;

    /* renamed from: g */
    private AbstractC2194f f10696g;

    /* renamed from: h */
    private AbstractC2195g f10697h;

    /* renamed from: i */
    private AbstractC2199k f10698i;

    /* renamed from: j */
    private int f10699j;

    /* renamed from: k */
    private int f10700k;

    /* renamed from: l */
    private boolean f10701l;

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$e */
    /* loaded from: classes.dex */
    public interface AbstractC2193e {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$f */
    /* loaded from: classes.dex */
    public interface AbstractC2194f {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$g */
    /* loaded from: classes.dex */
    public interface AbstractC2195g {
        /* renamed from: a */
        EGLSurface mo14061a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        /* renamed from: a */
        void mo14060a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$k */
    /* loaded from: classes.dex */
    public interface AbstractC2199k {
        /* renamed from: a */
        GL m14024a(GL gl);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14079a();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.f10692c != null) {
                this.f10692c.m14037h();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: a */
    private void m14079a() {
        setSurfaceTextureListener(this);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m14075b();
        if (this.f10695f == null) {
            this.f10695f = new C2201m(true);
        }
        if (this.f10696g == null) {
            this.f10696g = new C2191c();
        }
        if (this.f10697h == null) {
            this.f10697h = new C2192d();
        }
        this.f10693d = renderer;
        this.f10692c = new C2197i(this.f10691b);
        this.f10692c.start();
    }

    /* renamed from: a */
    public void m14077a(AbstractC2194f fVar) {
        m14075b();
        this.f10696g = fVar;
    }

    /* renamed from: a */
    public void m14078a(AbstractC2193e eVar) {
        m14075b();
        this.f10695f = eVar;
    }

    public void setRenderMode(int i) {
        this.f10692c.m14047a(i);
    }

    public void requestRender() {
        this.f10692c.m14042c();
    }

    public int getRenderMode() {
        return this.f10692c.m14043b();
    }

    /* renamed from: c */
    public void mo14073c() {
        this.f10692c.m14039f();
    }

    /* renamed from: d */
    public void mo14071d() {
        this.f10692c.m14038g();
    }

    public void queueEvent(Runnable runnable) {
        this.f10692c.m14044a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10694e && this.f10693d != null) {
            C2197i iVar = this.f10692c;
            int b = iVar != null ? iVar.m14043b() : 1;
            this.f10692c = new C2197i(this.f10691b);
            if (b != 1) {
                this.f10692c.m14047a(b);
            }
            this.f10692c.start();
        }
        this.f10694e = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onDetachedFromWindow() {
        C2197i iVar = this.f10692c;
        if (iVar != null) {
            iVar.m14037h();
        }
        this.f10694e = true;
        super.onDetachedFromWindow();
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$c */
    /* loaded from: classes.dex */
    private class C2191c implements AbstractC2194f {
        private C2191c() {
        }

        @Override // com.amap.api.p213a.p214a.GLTextureView.AbstractC2194f
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {12440, GLTextureView.this.f10700k, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (GLTextureView.this.f10700k == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // com.amap.api.p213a.p214a.GLTextureView.AbstractC2194f
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                C2196h.m14057a("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$d */
    /* loaded from: classes.dex */
    private static class C2192d implements AbstractC2195g {
        private C2192d() {
        }

        @Override // com.amap.api.p213a.p214a.GLTextureView.AbstractC2195g
        /* renamed from: a */
        public EGLSurface mo14061a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                Log.e("GLSurfaceView", "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // com.amap.api.p213a.p214a.GLTextureView.AbstractC2195g
        /* renamed from: a */
        public void mo14060a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$a */
    /* loaded from: classes.dex */
    private abstract class AbstractC2189a implements AbstractC2193e {

        /* renamed from: a */
        protected int[] f10702a;

        /* renamed from: a */
        abstract EGLConfig mo14062a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public AbstractC2189a(int[] iArr) {
            this.f10702a = m14064a(iArr);
        }

        @Override // com.amap.api.p213a.p214a.GLTextureView.AbstractC2193e
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, this.f10702a, null, 0, iArr)) {
                int i = iArr[0];
                if (i > 0) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[i];
                    if (egl10.eglChooseConfig(eGLDisplay, this.f10702a, eGLConfigArr, i, iArr)) {
                        EGLConfig a = mo14062a(egl10, eGLDisplay, eGLConfigArr);
                        if (a != null) {
                            return a;
                        }
                        throw new IllegalArgumentException("No config chosen");
                    }
                    throw new IllegalArgumentException("eglChooseConfig#2 failed");
                }
                throw new IllegalArgumentException("No configs match configSpec");
            }
            throw new IllegalArgumentException("eglChooseConfig failed");
        }

        /* renamed from: a */
        private int[] m14064a(int[] iArr) {
            if (GLTextureView.this.f10700k != 2 && GLTextureView.this.f10700k != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (GLTextureView.this.f10700k == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$b */
    /* loaded from: classes.dex */
    private class C2190b extends AbstractC2189a {

        /* renamed from: c */
        protected int f10704c;

        /* renamed from: d */
        protected int f10705d;

        /* renamed from: e */
        protected int f10706e;

        /* renamed from: f */
        protected int f10707f;

        /* renamed from: g */
        protected int f10708g;

        /* renamed from: h */
        protected int f10709h;

        /* renamed from: j */
        private int[] f10711j = new int[1];

        public C2190b(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.f10704c = i;
            this.f10705d = i2;
            this.f10706e = i3;
            this.f10707f = i4;
            this.f10708g = i5;
            this.f10709h = i6;
        }

        @Override // com.amap.api.p213a.p214a.GLTextureView.AbstractC2189a
        /* renamed from: a */
        public EGLConfig mo14062a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a = m14063a(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int a2 = m14063a(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (a >= this.f10708g && a2 >= this.f10709h) {
                    int a3 = m14063a(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int a4 = m14063a(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int a5 = m14063a(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int a6 = m14063a(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (a3 == this.f10704c && a4 == this.f10705d && a5 == this.f10706e && a6 == this.f10707f) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* renamed from: a */
        private int m14063a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.f10711j) ? this.f10711j[0] : i2;
        }
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$m */
    /* loaded from: classes.dex */
    private class C2201m extends C2190b {
        public C2201m(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$h */
    /* loaded from: classes.dex */
    public static class C2196h {

        /* renamed from: a */
        EGL10 f10713a;

        /* renamed from: b */
        EGLDisplay f10714b;

        /* renamed from: c */
        EGLSurface f10715c;

        /* renamed from: d */
        EGLConfig f10716d;

        /* renamed from: e */
        EGLContext f10717e;

        /* renamed from: f */
        private WeakReference<GLTextureView> f10718f;

        public C2196h(WeakReference<GLTextureView> weakReference) {
            this.f10718f = weakReference;
        }

        /* renamed from: a */
        public void m14059a() {
            this.f10713a = (EGL10) EGLContext.getEGL();
            this.f10714b = this.f10713a.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            if (this.f10714b != EGL10.EGL_NO_DISPLAY) {
                if (this.f10713a.eglInitialize(this.f10714b, new int[2])) {
                    GLTextureView lgVar = this.f10718f.get();
                    if (lgVar == null) {
                        this.f10716d = null;
                        this.f10717e = null;
                    } else {
                        this.f10716d = lgVar.f10695f.chooseConfig(this.f10713a, this.f10714b);
                        this.f10717e = lgVar.f10696g.createContext(this.f10713a, this.f10714b, this.f10716d);
                    }
                    EGLContext eGLContext = this.f10717e;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.f10717e = null;
                        m14058a("createContext");
                    }
                    this.f10715c = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        /* renamed from: b */
        public boolean m14055b() {
            if (this.f10713a == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.f10714b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.f10716d != null) {
                m14049g();
                GLTextureView lgVar = this.f10718f.get();
                if (lgVar != null) {
                    this.f10715c = lgVar.f10697h.mo14061a(this.f10713a, this.f10714b, this.f10716d, lgVar.getSurfaceTexture());
                } else {
                    this.f10715c = null;
                }
                EGLSurface eGLSurface = this.f10715c;
                if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                    if (this.f10713a.eglGetError() == 12299) {
                        Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                    }
                    return false;
                }
                EGL10 egl10 = this.f10713a;
                EGLDisplay eGLDisplay = this.f10714b;
                EGLSurface eGLSurface2 = this.f10715c;
                if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.f10717e)) {
                    return true;
                }
                m14056a("EGLHelper", "eglMakeCurrent", this.f10713a.eglGetError());
                return false;
            } else {
                throw new RuntimeException("mEglConfig not initialized");
            }
        }

        /* renamed from: c */
        GL m14053c() {
            GL gl = this.f10717e.getGL();
            GLTextureView lgVar = this.f10718f.get();
            if (lgVar == null) {
                return gl;
            }
            if (lgVar.f10698i != null) {
                gl = lgVar.f10698i.m14024a(gl);
            }
            if ((lgVar.f10699j & 3) == 0) {
                return gl;
            }
            int i = 0;
            C2200l lVar = null;
            if ((lgVar.f10699j & 1) != 0) {
                i = 1;
            }
            if ((lgVar.f10699j & 2) != 0) {
                lVar = new C2200l();
            }
            return GLDebugHelper.wrap(gl, i, lVar);
        }

        /* renamed from: d */
        public int m14052d() {
            if (!this.f10713a.eglSwapBuffers(this.f10714b, this.f10715c)) {
                return this.f10713a.eglGetError();
            }
            return 12288;
        }

        /* renamed from: e */
        public void m14051e() {
            m14049g();
        }

        /* renamed from: g */
        private void m14049g() {
            EGLSurface eGLSurface = this.f10715c;
            if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                this.f10713a.eglMakeCurrent(this.f10714b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                GLTextureView lgVar = this.f10718f.get();
                if (lgVar != null) {
                    lgVar.f10697h.mo14060a(this.f10713a, this.f10714b, this.f10715c);
                }
                this.f10715c = null;
            }
        }

        /* renamed from: f */
        public void m14050f() {
            if (this.f10717e != null) {
                GLTextureView lgVar = this.f10718f.get();
                if (lgVar != null) {
                    lgVar.f10696g.destroyContext(this.f10713a, this.f10714b, this.f10717e);
                }
                this.f10717e = null;
            }
            EGLDisplay eGLDisplay = this.f10714b;
            if (eGLDisplay != null) {
                this.f10713a.eglTerminate(eGLDisplay);
                this.f10714b = null;
            }
        }

        /* renamed from: a */
        private void m14058a(String str) {
            m14057a(str, this.f10713a.eglGetError());
        }

        /* renamed from: a */
        public static void m14057a(String str, int i) {
            throw new RuntimeException(m14054b(str, i));
        }

        /* renamed from: a */
        public static void m14056a(String str, String str2, int i) {
            Log.w(str, m14054b(str2, i));
        }

        /* renamed from: b */
        public static String m14054b(String str, int i) {
            return str + " failed: " + i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$i */
    /* loaded from: classes.dex */
    public static class C2197i extends Thread {

        /* renamed from: a */
        private boolean f10719a;

        /* renamed from: b */
        private boolean f10720b;

        /* renamed from: c */
        private boolean f10721c;

        /* renamed from: d */
        private boolean f10722d;

        /* renamed from: e */
        private boolean f10723e;

        /* renamed from: f */
        private boolean f10724f;

        /* renamed from: g */
        private boolean f10725g;

        /* renamed from: h */
        private boolean f10726h;

        /* renamed from: i */
        private boolean f10727i;

        /* renamed from: j */
        private boolean f10728j;

        /* renamed from: k */
        private boolean f10729k;

        /* renamed from: p */
        private boolean f10734p;

        /* renamed from: s */
        private C2196h f10737s;

        /* renamed from: t */
        private WeakReference<GLTextureView> f10738t;

        /* renamed from: q */
        private ArrayList<Runnable> f10735q = new ArrayList<>();

        /* renamed from: r */
        private boolean f10736r = true;

        /* renamed from: l */
        private int f10730l = 0;

        /* renamed from: m */
        private int f10731m = 0;

        /* renamed from: o */
        private boolean f10733o = true;

        /* renamed from: n */
        private int f10732n = 1;

        C2197i(WeakReference<GLTextureView> weakReference) {
            this.f10738t = weakReference;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m14033l();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                GLTextureView.f10690a.m14030a(this);
                throw th;
            }
            GLTextureView.f10690a.m14030a(this);
        }

        /* renamed from: j */
        private void m14035j() {
            if (this.f10727i) {
                this.f10727i = false;
                this.f10737s.m14051e();
            }
        }

        /* renamed from: k */
        private void m14034k() {
            if (this.f10726h) {
                this.f10737s.m14050f();
                this.f10726h = false;
                GLTextureView.f10690a.m14025c(this);
            }
        }

        /* renamed from: l */
        private void m14033l() throws InterruptedException {
            boolean z;
            boolean z2;
            boolean z3;
            this.f10737s = new C2196h(this.f10738t);
            this.f10726h = false;
            this.f10727i = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            GL10 gl10 = null;
            int i = 0;
            int i2 = 0;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            Runnable runnable = null;
            while (true) {
                try {
                    synchronized (GLTextureView.f10690a) {
                        while (!this.f10719a) {
                            if (!this.f10735q.isEmpty()) {
                                runnable = this.f10735q.remove(0);
                            } else {
                                if (this.f10722d != this.f10721c) {
                                    z = this.f10721c;
                                    this.f10722d = this.f10721c;
                                    GLTextureView.f10690a.notifyAll();
                                } else {
                                    z = false;
                                }
                                if (this.f10729k) {
                                    m14035j();
                                    m14034k();
                                    this.f10729k = false;
                                    z6 = true;
                                }
                                if (z4) {
                                    m14035j();
                                    m14034k();
                                    z4 = false;
                                }
                                if (z && this.f10727i) {
                                    m14035j();
                                }
                                if (z && this.f10726h) {
                                    GLTextureView lgVar = this.f10738t.get();
                                    if (!(lgVar == null ? false : lgVar.f10701l) || GLTextureView.f10690a.m14031a()) {
                                        m14034k();
                                    }
                                }
                                if (z && GLTextureView.f10690a.m14028b()) {
                                    this.f10737s.m14050f();
                                }
                                if (!this.f10723e && !this.f10725g) {
                                    if (this.f10727i) {
                                        m14035j();
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    this.f10725g = z3;
                                    this.f10724f = false;
                                    GLTextureView.f10690a.notifyAll();
                                }
                                if (this.f10723e && this.f10725g) {
                                    this.f10725g = false;
                                    GLTextureView.f10690a.notifyAll();
                                }
                                if (z5) {
                                    this.f10734p = true;
                                    GLTextureView.f10690a.notifyAll();
                                    z5 = false;
                                    z11 = false;
                                }
                                if (m14032m()) {
                                    if (!this.f10726h) {
                                        if (z6) {
                                            z6 = false;
                                        } else if (GLTextureView.f10690a.m14027b(this)) {
                                            try {
                                                this.f10737s.m14059a();
                                                this.f10726h = true;
                                                GLTextureView.f10690a.notifyAll();
                                                z7 = true;
                                            } catch (RuntimeException e) {
                                                GLTextureView.f10690a.m14025c(this);
                                                throw e;
                                            }
                                        }
                                    }
                                    if (!this.f10726h || this.f10727i) {
                                        z8 = z8;
                                    } else {
                                        this.f10727i = true;
                                        z8 = true;
                                        z9 = true;
                                        z10 = true;
                                    }
                                    if (this.f10727i) {
                                        if (this.f10736r) {
                                            i = this.f10730l;
                                            i2 = this.f10731m;
                                            z2 = false;
                                            this.f10736r = false;
                                            z8 = true;
                                            z10 = true;
                                            z11 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        this.f10733o = z2;
                                        GLTextureView.f10690a.notifyAll();
                                    } else {
                                        z8 = z8;
                                    }
                                }
                                GLTextureView.f10690a.wait();
                            }
                        }
                        synchronized (GLTextureView.f10690a) {
                            m14035j();
                            m14034k();
                        }
                        return;
                    }
                    if (runnable != null) {
                        runnable.run();
                        runnable = null;
                    } else {
                        if (z8) {
                            if (this.f10737s.m14055b()) {
                                synchronized (GLTextureView.f10690a) {
                                    this.f10728j = true;
                                    GLTextureView.f10690a.notifyAll();
                                }
                                z8 = false;
                            } else {
                                synchronized (GLTextureView.f10690a) {
                                    this.f10728j = true;
                                    this.f10724f = true;
                                    GLTextureView.f10690a.notifyAll();
                                }
                            }
                        }
                        if (z9) {
                            GL10 gl102 = (GL10) this.f10737s.m14053c();
                            GLTextureView.f10690a.m14029a(gl102);
                            gl10 = gl102;
                            z9 = false;
                        }
                        if (z7) {
                            GLTextureView lgVar2 = this.f10738t.get();
                            if (lgVar2 != null) {
                                lgVar2.f10693d.onSurfaceCreated(gl10, this.f10737s.f10716d);
                            }
                            z7 = false;
                        }
                        if (z10) {
                            GLTextureView lgVar3 = this.f10738t.get();
                            if (lgVar3 != null) {
                                lgVar3.f10693d.onSurfaceChanged(gl10, i, i2);
                            }
                            z10 = false;
                        }
                        GLTextureView lgVar4 = this.f10738t.get();
                        if (lgVar4 != null) {
                            lgVar4.f10693d.onDrawFrame(gl10);
                        }
                        int d = this.f10737s.m14052d();
                        if (d != 12288) {
                            if (d != 12302) {
                                C2196h.m14056a("GLThread", "eglSwapBuffers", d);
                                synchronized (GLTextureView.f10690a) {
                                    this.f10724f = true;
                                    GLTextureView.f10690a.notifyAll();
                                }
                            } else {
                                z4 = true;
                            }
                        }
                        if (z11) {
                            z5 = true;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (GLTextureView.f10690a) {
                        m14035j();
                        m14034k();
                        throw th;
                    }
                }
            }
        }

        /* renamed from: a */
        public boolean m14048a() {
            return this.f10726h && this.f10727i && m14032m();
        }

        /* renamed from: m */
        private boolean m14032m() {
            return !this.f10722d && this.f10723e && !this.f10724f && this.f10730l > 0 && this.f10731m > 0 && (this.f10733o || this.f10732n == 1);
        }

        /* renamed from: a */
        public void m14047a(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (GLTextureView.f10690a) {
                this.f10732n = i;
                GLTextureView.f10690a.notifyAll();
            }
        }

        /* renamed from: b */
        public int m14043b() {
            int i;
            synchronized (GLTextureView.f10690a) {
                i = this.f10732n;
            }
            return i;
        }

        /* renamed from: c */
        public void m14042c() {
            synchronized (GLTextureView.f10690a) {
                this.f10733o = true;
                GLTextureView.f10690a.notifyAll();
            }
        }

        /* renamed from: d */
        public void m14041d() {
            synchronized (GLTextureView.f10690a) {
                this.f10723e = true;
                this.f10728j = false;
                GLTextureView.f10690a.notifyAll();
                while (this.f10725g && !this.f10728j && !this.f10720b) {
                    try {
                        GLTextureView.f10690a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: e */
        public void m14040e() {
            synchronized (GLTextureView.f10690a) {
                this.f10723e = false;
                GLTextureView.f10690a.notifyAll();
                while (!this.f10725g && !this.f10720b) {
                    try {
                        GLTextureView.f10690a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: f */
        public void m14039f() {
            synchronized (GLTextureView.f10690a) {
                this.f10721c = true;
                GLTextureView.f10690a.notifyAll();
                while (!this.f10720b && !this.f10722d) {
                    try {
                        GLTextureView.f10690a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: g */
        public void m14038g() {
            synchronized (GLTextureView.f10690a) {
                this.f10721c = false;
                this.f10733o = true;
                this.f10734p = false;
                GLTextureView.f10690a.notifyAll();
                while (!this.f10720b && this.f10722d && !this.f10734p) {
                    try {
                        GLTextureView.f10690a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: a */
        public void m14046a(int i, int i2) {
            synchronized (GLTextureView.f10690a) {
                this.f10730l = i;
                this.f10731m = i2;
                this.f10736r = true;
                this.f10733o = true;
                this.f10734p = false;
                GLTextureView.f10690a.notifyAll();
                while (!this.f10720b && !this.f10722d && !this.f10734p && m14048a()) {
                    try {
                        GLTextureView.f10690a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: h */
        public void m14037h() {
            synchronized (GLTextureView.f10690a) {
                this.f10719a = true;
                GLTextureView.f10690a.notifyAll();
                while (!this.f10720b) {
                    try {
                        GLTextureView.f10690a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: i */
        public void m14036i() {
            this.f10729k = true;
            GLTextureView.f10690a.notifyAll();
        }

        /* renamed from: a */
        public void m14044a(Runnable runnable) {
            if (runnable != null) {
                synchronized (GLTextureView.f10690a) {
                    this.f10735q.add(runnable);
                    GLTextureView.f10690a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$l */
    /* loaded from: classes.dex */
    public static class C2200l extends Writer {

        /* renamed from: a */
        private StringBuilder f10746a = new StringBuilder();

        C2200l() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m14023a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m14023a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    m14023a();
                } else {
                    this.f10746a.append(c);
                }
            }
        }

        /* renamed from: a */
        private void m14023a() {
            if (this.f10746a.length() > 0) {
                Log.v("GLSurfaceView", this.f10746a.toString());
                StringBuilder sb = this.f10746a;
                sb.delete(0, sb.length());
            }
        }
    }

    /* renamed from: b */
    private void m14075b() {
        if (this.f10692c != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GLTextureView.java */
    /* renamed from: com.amap.api.a.a.lg$j */
    /* loaded from: classes.dex */
    public static class C2198j {

        /* renamed from: a */
        private static String f10739a = "GLThreadManager";

        /* renamed from: b */
        private boolean f10740b;

        /* renamed from: c */
        private int f10741c;

        /* renamed from: d */
        private boolean f10742d;

        /* renamed from: e */
        private boolean f10743e;

        /* renamed from: f */
        private boolean f10744f;

        /* renamed from: g */
        private C2197i f10745g;

        private C2198j() {
        }

        /* renamed from: a */
        public synchronized void m14030a(C2197i iVar) {
            iVar.f10720b = true;
            if (this.f10745g == iVar) {
                this.f10745g = null;
            }
            notifyAll();
        }

        /* renamed from: b */
        public boolean m14027b(C2197i iVar) {
            C2197i iVar2 = this.f10745g;
            if (iVar2 == iVar || iVar2 == null) {
                this.f10745g = iVar;
                notifyAll();
                return true;
            }
            m14026c();
            if (this.f10743e) {
                return true;
            }
            C2197i iVar3 = this.f10745g;
            if (iVar3 == null) {
                return false;
            }
            iVar3.m14036i();
            return false;
        }

        /* renamed from: c */
        public void m14025c(C2197i iVar) {
            if (this.f10745g == iVar) {
                this.f10745g = null;
            }
            notifyAll();
        }

        /* renamed from: a */
        public synchronized boolean m14031a() {
            return this.f10744f;
        }

        /* renamed from: b */
        public synchronized boolean m14028b() {
            m14026c();
            return !this.f10743e;
        }

        /* renamed from: a */
        public synchronized void m14029a(GL10 gl10) {
            if (!this.f10742d && gl10 != null) {
                m14026c();
                String glGetString = gl10.glGetString(7937);
                boolean z = false;
                if (this.f10741c < 131072) {
                    this.f10743e = !glGetString.startsWith("Q3Dimension MSM7500 ");
                    notifyAll();
                }
                if (!this.f10743e) {
                    z = true;
                }
                this.f10744f = z;
                this.f10742d = true;
            }
        }

        /* renamed from: c */
        private void m14026c() {
            if (!this.f10740b) {
                this.f10741c = 131072;
                if (this.f10741c >= 131072) {
                    this.f10743e = true;
                }
                this.f10740b = true;
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f10692c.m14041d();
        onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f10692c.m14040e();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f10692c.m14046a(i, i2);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        onSurfaceTextureSizeChanged(getSurfaceTexture(), i3 - i, i4 - i2);
        super.onLayout(z, i, i2, i3, i4);
    }
}
