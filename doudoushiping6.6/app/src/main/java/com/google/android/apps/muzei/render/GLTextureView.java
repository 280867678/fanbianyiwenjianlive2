package com.google.android.apps.muzei.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.xiaomi.mipush.sdk.C16737c;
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

/* loaded from: classes4.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    public static final int f17116a = 0;

    /* renamed from: b */
    public static final int f17117b = 1;

    /* renamed from: c */
    public static final int f17118c = 1;

    /* renamed from: d */
    public static final int f17119d = 2;

    /* renamed from: e */
    private static final String f17120e = "GLTextureView";

    /* renamed from: f */
    private static final boolean f17121f = false;

    /* renamed from: g */
    private static final boolean f17122g = false;

    /* renamed from: h */
    private static final boolean f17123h = false;

    /* renamed from: i */
    private static final boolean f17124i = false;

    /* renamed from: j */
    private static final boolean f17125j = false;

    /* renamed from: k */
    private static final boolean f17126k = false;

    /* renamed from: l */
    private static final boolean f17127l = false;

    /* renamed from: m */
    private static final C5933j f17128m = new C5933j();

    /* renamed from: n */
    private final WeakReference<GLTextureView> f17129n = new WeakReference<>(this);

    /* renamed from: o */
    private C5932i f17130o;

    /* renamed from: p */
    private GLSurfaceView.Renderer f17131p;

    /* renamed from: q */
    private boolean f17132q;

    /* renamed from: r */
    private AbstractC5928e f17133r;

    /* renamed from: s */
    private AbstractC5929f f17134s;

    /* renamed from: t */
    private AbstractC5930g f17135t;

    /* renamed from: u */
    private AbstractC5934k f17136u;

    /* renamed from: v */
    private int f17137v;

    /* renamed from: w */
    private int f17138w;

    /* renamed from: x */
    private boolean f17139x;

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$e */
    /* loaded from: classes4.dex */
    public interface AbstractC5928e {
        /* renamed from: a */
        EGLConfig mo51192a(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$f */
    /* loaded from: classes4.dex */
    public interface AbstractC5929f {
        /* renamed from: a */
        EGLContext mo51191a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        /* renamed from: a */
        void mo51190a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$g */
    /* loaded from: classes4.dex */
    public interface AbstractC5930g {
        /* renamed from: a */
        EGLSurface mo51189a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        /* renamed from: a */
        void mo51188a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$k */
    /* loaded from: classes4.dex */
    public interface AbstractC5934k {
        /* renamed from: a */
        GL m51148a(GL gl);
    }

    public GLTextureView(Context context) {
        super(context);
        m51201e();
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m51201e();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.f17130o != null) {
                this.f17130o.m51161h();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: e */
    private void m51201e() {
        setSurfaceTextureListener(this);
    }

    public void setGLWrapper(AbstractC5934k kVar) {
        this.f17136u = kVar;
    }

    public void setDebugFlags(int i) {
        this.f17137v = i;
    }

    public int getDebugFlags() {
        return this.f17137v;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.f17139x = z;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f17139x;
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m51199f();
        if (this.f17133r == null) {
            this.f17133r = new C5936m(true);
        }
        if (this.f17134s == null) {
            this.f17134s = new C5926c();
        }
        if (this.f17135t == null) {
            this.f17135t = new C5927d();
        }
        this.f17131p = renderer;
        this.f17130o = new C5932i(this.f17129n);
        this.f17130o.start();
    }

    public void setEGLContextFactory(AbstractC5929f fVar) {
        m51199f();
        this.f17134s = fVar;
    }

    public void setEGLWindowSurfaceFactory(AbstractC5930g gVar) {
        m51199f();
        this.f17135t = gVar;
    }

    public void setEGLConfigChooser(AbstractC5928e eVar) {
        m51199f();
        this.f17133r = eVar;
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new C5936m(z));
    }

    public void setEGLConfigChooser(int i, int i2, int i3, int i4, int i5, int i6) {
        setEGLConfigChooser(new C5925b(i, i2, i3, i4, i5, i6));
    }

    public void setEGLContextClientVersion(int i) {
        m51199f();
        this.f17138w = i;
    }

    public void setRenderMode(int i) {
        this.f17130o.m51175a(i);
    }

    public int getRenderMode() {
        return this.f17130o.m51169b();
    }

    /* renamed from: a */
    public void m51211a() {
        this.f17130o.m51166c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f17130o.m51165d();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f17130o.m51174a(i, i2);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f17130o.m51174a(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f17130o.m51164e();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        m51211a();
    }

    /* renamed from: a */
    public void m51210a(SurfaceHolder surfaceHolder) {
        this.f17130o.m51165d();
    }

    /* renamed from: b */
    public void m51207b() {
        this.f17130o.m51163f();
    }

    /* renamed from: c */
    public void m51205c() {
        this.f17130o.m51162g();
    }

    /* renamed from: a */
    public void m51208a(Runnable runnable) {
        this.f17130o.m51170a(runnable);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        int i;
        int i2;
        int i3;
        super.onAttachedToWindow();
        if (this.f17132q && this.f17131p != null) {
            C5932i iVar = this.f17130o;
            if (iVar != null) {
                i3 = iVar.m51169b();
                i2 = this.f17130o.f17169l;
                i = this.f17130o.f17170m;
            } else {
                i3 = 1;
                i2 = 0;
                i = 0;
            }
            this.f17130o = new C5932i(this.f17129n);
            if (i3 != 1) {
                this.f17130o.m51175a(i3);
            }
            if (!(i2 == 0 || i == 0)) {
                this.f17130o.f17169l = i2;
                this.f17130o.f17170m = i;
            }
            this.f17130o.start();
        }
        this.f17132q = false;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        C5932i iVar = this.f17130o;
        if (iVar != null) {
            iVar.m51161h();
        }
        this.f17132q = true;
        super.onDetachedFromWindow();
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$c */
    /* loaded from: classes4.dex */
    private class C5926c implements AbstractC5929f {

        /* renamed from: b */
        private int f17151b;

        private C5926c() {
            this.f17151b = 12440;
        }

        @Override // com.google.android.apps.muzei.render.GLTextureView.AbstractC5929f
        /* renamed from: a */
        public EGLContext mo51191a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f17151b, GLTextureView.this.f17138w, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (GLTextureView.this.f17138w == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // com.google.android.apps.muzei.render.GLTextureView.AbstractC5929f
        /* renamed from: a */
        public void mo51190a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                C5931h.m51185a("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$d */
    /* loaded from: classes4.dex */
    private static class C5927d implements AbstractC5930g {
        private C5927d() {
        }

        @Override // com.google.android.apps.muzei.render.GLTextureView.AbstractC5930g
        /* renamed from: a */
        public EGLSurface mo51189a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                Log.e(GLTextureView.f17120e, "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // com.google.android.apps.muzei.render.GLTextureView.AbstractC5930g
        /* renamed from: a */
        public void mo51188a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$a */
    /* loaded from: classes4.dex */
    private abstract class AbstractC5924a implements AbstractC5928e {

        /* renamed from: a */
        protected int[] f17140a;

        /* renamed from: a */
        abstract EGLConfig mo51193a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public AbstractC5924a(int[] iArr) {
            this.f17140a = m51195a(iArr);
        }

        @Override // com.google.android.apps.muzei.render.GLTextureView.AbstractC5928e
        /* renamed from: a */
        public EGLConfig mo51192a(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, this.f17140a, null, 0, iArr)) {
                int i = iArr[0];
                if (i > 0) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[i];
                    if (egl10.eglChooseConfig(eGLDisplay, this.f17140a, eGLConfigArr, i, iArr)) {
                        EGLConfig a = mo51193a(egl10, eGLDisplay, eGLConfigArr);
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
        private int[] m51195a(int[] iArr) {
            if (GLTextureView.this.f17138w != 2) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            return iArr2;
        }
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$b */
    /* loaded from: classes4.dex */
    private class C5925b extends AbstractC5924a {

        /* renamed from: c */
        protected int f17142c;

        /* renamed from: d */
        protected int f17143d;

        /* renamed from: e */
        protected int f17144e;

        /* renamed from: f */
        protected int f17145f;

        /* renamed from: g */
        protected int f17146g;

        /* renamed from: h */
        protected int f17147h;

        /* renamed from: j */
        private int[] f17149j = new int[1];

        public C5925b(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.f17142c = i;
            this.f17143d = i2;
            this.f17144e = i3;
            this.f17145f = i4;
            this.f17146g = i5;
            this.f17147h = i6;
        }

        @Override // com.google.android.apps.muzei.render.GLTextureView.AbstractC5924a
        /* renamed from: a */
        public EGLConfig mo51193a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a = m51194a(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int a2 = m51194a(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (a >= this.f17146g && a2 >= this.f17147h) {
                    int a3 = m51194a(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int a4 = m51194a(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int a5 = m51194a(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int a6 = m51194a(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (a3 == this.f17142c && a4 == this.f17143d && a5 == this.f17144e && a6 == this.f17145f) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* renamed from: a */
        private int m51194a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.f17149j) ? this.f17149j[0] : i2;
        }
    }

    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$m */
    /* loaded from: classes4.dex */
    private class C5936m extends C5925b {
        public C5936m(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$h */
    /* loaded from: classes4.dex */
    public static class C5931h {

        /* renamed from: a */
        EGL10 f17152a;

        /* renamed from: b */
        EGLDisplay f17153b;

        /* renamed from: c */
        EGLSurface f17154c;

        /* renamed from: d */
        EGLConfig f17155d;

        /* renamed from: e */
        EGLContext f17156e;

        /* renamed from: f */
        private WeakReference<GLTextureView> f17157f;

        public C5931h(WeakReference<GLTextureView> weakReference) {
            this.f17157f = weakReference;
        }

        /* renamed from: a */
        public void m51187a() {
            this.f17152a = (EGL10) EGLContext.getEGL();
            this.f17153b = this.f17152a.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            if (this.f17153b != EGL10.EGL_NO_DISPLAY) {
                if (this.f17152a.eglInitialize(this.f17153b, new int[2])) {
                    GLTextureView gLTextureView = this.f17157f.get();
                    if (gLTextureView == null) {
                        this.f17155d = null;
                        this.f17156e = null;
                    } else {
                        this.f17155d = gLTextureView.f17133r.mo51192a(this.f17152a, this.f17153b);
                        this.f17156e = gLTextureView.f17134s.mo51191a(this.f17152a, this.f17153b, this.f17155d);
                    }
                    EGLContext eGLContext = this.f17156e;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.f17156e = null;
                        m51186a("createContext");
                    }
                    this.f17154c = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        /* renamed from: b */
        public boolean m51183b() {
            if (this.f17152a == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.f17153b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.f17155d != null) {
                m51177g();
                GLTextureView gLTextureView = this.f17157f.get();
                if (gLTextureView != null) {
                    this.f17154c = gLTextureView.f17135t.mo51189a(this.f17152a, this.f17153b, this.f17155d, gLTextureView.getSurfaceTexture());
                } else {
                    this.f17154c = null;
                }
                EGLSurface eGLSurface = this.f17154c;
                if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                    if (this.f17152a.eglGetError() == 12299) {
                        Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                    }
                    return false;
                }
                EGL10 egl10 = this.f17152a;
                EGLDisplay eGLDisplay = this.f17153b;
                EGLSurface eGLSurface2 = this.f17154c;
                if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.f17156e)) {
                    return true;
                }
                m51184a("EGLHelper", "eglMakeCurrent", this.f17152a.eglGetError());
                return false;
            } else {
                throw new RuntimeException("mEglConfig not initialized");
            }
        }

        /* renamed from: c */
        GL m51181c() {
            GL gl = this.f17156e.getGL();
            GLTextureView gLTextureView = this.f17157f.get();
            if (gLTextureView == null) {
                return gl;
            }
            if (gLTextureView.f17136u != null) {
                gl = gLTextureView.f17136u.m51148a(gl);
            }
            if ((gLTextureView.f17137v & 3) == 0) {
                return gl;
            }
            int i = 0;
            C5935l lVar = null;
            if ((gLTextureView.f17137v & 1) != 0) {
                i = 1;
            }
            if ((gLTextureView.f17137v & 2) != 0) {
                lVar = new C5935l();
            }
            return GLDebugHelper.wrap(gl, i, lVar);
        }

        /* renamed from: d */
        public int m51180d() {
            if (!this.f17152a.eglSwapBuffers(this.f17153b, this.f17154c)) {
                return this.f17152a.eglGetError();
            }
            return 12288;
        }

        /* renamed from: e */
        public void m51179e() {
            m51177g();
        }

        /* renamed from: g */
        private void m51177g() {
            EGLSurface eGLSurface = this.f17154c;
            if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                this.f17152a.eglMakeCurrent(this.f17153b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                GLTextureView gLTextureView = this.f17157f.get();
                if (gLTextureView != null) {
                    gLTextureView.f17135t.mo51188a(this.f17152a, this.f17153b, this.f17154c);
                }
                this.f17154c = null;
            }
        }

        /* renamed from: f */
        public void m51178f() {
            if (this.f17156e != null) {
                GLTextureView gLTextureView = this.f17157f.get();
                if (gLTextureView != null) {
                    gLTextureView.f17134s.mo51190a(this.f17152a, this.f17153b, this.f17156e);
                }
                this.f17156e = null;
            }
            EGLDisplay eGLDisplay = this.f17153b;
            if (eGLDisplay != null) {
                this.f17152a.eglTerminate(eGLDisplay);
                this.f17153b = null;
            }
        }

        /* renamed from: a */
        private void m51186a(String str) {
            m51185a(str, this.f17152a.eglGetError());
        }

        /* renamed from: a */
        public static void m51185a(String str, int i) {
            throw new RuntimeException(m51182b(str, i));
        }

        /* renamed from: a */
        public static void m51184a(String str, String str2, int i) {
            Log.w(str, m51182b(str2, i));
        }

        /* renamed from: b */
        public static String m51182b(String str, int i) {
            return str + " failed";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$i */
    /* loaded from: classes4.dex */
    public static class C5932i extends Thread {

        /* renamed from: a */
        private boolean f17158a;

        /* renamed from: b */
        private boolean f17159b;

        /* renamed from: c */
        private boolean f17160c;

        /* renamed from: d */
        private boolean f17161d;

        /* renamed from: e */
        private boolean f17162e;

        /* renamed from: f */
        private boolean f17163f;

        /* renamed from: g */
        private boolean f17164g;

        /* renamed from: h */
        private boolean f17165h;

        /* renamed from: i */
        private boolean f17166i;

        /* renamed from: j */
        private boolean f17167j;

        /* renamed from: k */
        private boolean f17168k;

        /* renamed from: p */
        private boolean f17173p;

        /* renamed from: s */
        private C5931h f17176s;

        /* renamed from: t */
        private WeakReference<GLTextureView> f17177t;

        /* renamed from: q */
        private ArrayList<Runnable> f17174q = new ArrayList<>();

        /* renamed from: r */
        private boolean f17175r = true;

        /* renamed from: l */
        private int f17169l = 0;

        /* renamed from: m */
        private int f17170m = 0;

        /* renamed from: o */
        private boolean f17172o = true;

        /* renamed from: n */
        private int f17171n = 1;

        C5932i(WeakReference<GLTextureView> weakReference) {
            this.f17177t = weakReference;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m51157l();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                GLTextureView.f17128m.m51154a(this);
                throw th;
            }
            GLTextureView.f17128m.m51154a(this);
        }

        /* renamed from: j */
        private void m51159j() {
            if (this.f17166i) {
                this.f17166i = false;
                this.f17176s.m51179e();
            }
        }

        /* renamed from: k */
        private void m51158k() {
            if (this.f17165h) {
                this.f17176s.m51178f();
                this.f17165h = false;
                GLTextureView.f17128m.m51149c(this);
            }
        }

        /* renamed from: l */
        private void m51157l() throws InterruptedException {
            boolean z;
            boolean z2;
            boolean z3;
            this.f17176s = new C5931h(this.f17177t);
            this.f17165h = false;
            this.f17166i = false;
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
            while (true) {
                Runnable runnable = null;
                while (true) {
                    try {
                        synchronized (GLTextureView.f17128m) {
                            while (!this.f17158a) {
                                if (!this.f17174q.isEmpty()) {
                                    runnable = this.f17174q.remove(0);
                                } else {
                                    if (this.f17161d != this.f17160c) {
                                        z = this.f17160c;
                                        this.f17161d = this.f17160c;
                                        GLTextureView.f17128m.notifyAll();
                                    } else {
                                        z = false;
                                    }
                                    if (this.f17168k) {
                                        m51159j();
                                        m51158k();
                                        this.f17168k = false;
                                        z6 = true;
                                    }
                                    if (z4) {
                                        m51159j();
                                        m51158k();
                                        z4 = false;
                                    }
                                    if (z && this.f17166i) {
                                        m51159j();
                                    }
                                    if (z && this.f17165h) {
                                        GLTextureView gLTextureView = this.f17177t.get();
                                        if (!(gLTextureView == null ? false : gLTextureView.f17139x) || GLTextureView.f17128m.m51155a()) {
                                            m51158k();
                                        }
                                    }
                                    if (z && GLTextureView.f17128m.m51152b()) {
                                        this.f17176s.m51178f();
                                    }
                                    if (!this.f17162e && !this.f17164g) {
                                        if (this.f17166i) {
                                            m51159j();
                                        }
                                        this.f17164g = true;
                                        this.f17163f = false;
                                        GLTextureView.f17128m.notifyAll();
                                    }
                                    if (this.f17162e && this.f17164g) {
                                        this.f17164g = false;
                                        GLTextureView.f17128m.notifyAll();
                                    }
                                    if (z5) {
                                        this.f17173p = true;
                                        GLTextureView.f17128m.notifyAll();
                                        z5 = false;
                                        z11 = false;
                                    }
                                    if (m51156m()) {
                                        if (!this.f17165h) {
                                            if (z6) {
                                                z6 = false;
                                            } else if (GLTextureView.f17128m.m51151b(this)) {
                                                try {
                                                    this.f17176s.m51187a();
                                                    this.f17165h = true;
                                                    GLTextureView.f17128m.notifyAll();
                                                    z7 = true;
                                                } catch (RuntimeException e) {
                                                    GLTextureView.f17128m.m51149c(this);
                                                    throw e;
                                                }
                                            }
                                        }
                                        if (!this.f17165h || this.f17166i) {
                                            z2 = z8;
                                        } else {
                                            this.f17166i = true;
                                            z2 = true;
                                            z9 = true;
                                            z10 = true;
                                        }
                                        if (this.f17166i) {
                                            if (this.f17175r) {
                                                i = this.f17169l;
                                                i2 = this.f17170m;
                                                z3 = false;
                                                this.f17175r = false;
                                                z2 = true;
                                                z10 = true;
                                                z11 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            this.f17172o = z3;
                                            GLTextureView.f17128m.notifyAll();
                                            z8 = z2;
                                        } else {
                                            z8 = z2;
                                        }
                                    }
                                    GLTextureView.f17128m.wait();
                                }
                            }
                            synchronized (GLTextureView.f17128m) {
                                m51159j();
                                m51158k();
                            }
                            Log.e(GLTextureView.f17120e, "guardedRun exit:" + Thread.currentThread());
                            return;
                        }
                        if (runnable != null) {
                            break;
                        }
                        if (z8) {
                            if (this.f17176s.m51183b()) {
                                synchronized (GLTextureView.f17128m) {
                                    this.f17167j = true;
                                    GLTextureView.f17128m.notifyAll();
                                }
                                z8 = false;
                            } else {
                                synchronized (GLTextureView.f17128m) {
                                    this.f17167j = true;
                                    this.f17163f = true;
                                    GLTextureView.f17128m.notifyAll();
                                }
                            }
                        }
                        if (z9) {
                            GL10 gl102 = (GL10) this.f17176s.m51181c();
                            GLTextureView.f17128m.m51153a(gl102);
                            gl10 = gl102;
                            z9 = false;
                        }
                        if (z7) {
                            GLTextureView gLTextureView2 = this.f17177t.get();
                            if (gLTextureView2 != null) {
                                gLTextureView2.f17131p.onSurfaceCreated(gl10, this.f17176s.f17155d);
                            }
                            z7 = false;
                        }
                        if (z10) {
                            GLTextureView gLTextureView3 = this.f17177t.get();
                            if (gLTextureView3 != null) {
                                gLTextureView3.f17131p.onSurfaceChanged(gl10, i, i2);
                            }
                            z10 = false;
                        }
                        GLTextureView gLTextureView4 = this.f17177t.get();
                        if (gLTextureView4 != null) {
                            gLTextureView4.f17131p.onDrawFrame(gl10);
                        }
                        int d = this.f17176s.m51180d();
                        if (d != 12288) {
                            if (d != 12302) {
                                C5931h.m51184a("GLThread", "eglSwapBuffers", d);
                                synchronized (GLTextureView.f17128m) {
                                    this.f17163f = true;
                                    GLTextureView.f17128m.notifyAll();
                                }
                            } else {
                                z4 = true;
                            }
                        }
                        if (z11) {
                            z5 = true;
                        }
                    } catch (Throwable th) {
                        synchronized (GLTextureView.f17128m) {
                            m51159j();
                            m51158k();
                            Log.e(GLTextureView.f17120e, "guardedRun exit:" + Thread.currentThread());
                            throw th;
                        }
                    }
                }
                runnable.run();
            }
        }

        /* renamed from: a */
        public boolean m51176a() {
            return this.f17165h && this.f17166i && m51156m();
        }

        /* renamed from: m */
        private boolean m51156m() {
            return !this.f17161d && this.f17162e && !this.f17163f && this.f17169l > 0 && this.f17170m > 0 && (this.f17172o || this.f17171n == 1);
        }

        /* renamed from: a */
        public void m51175a(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (GLTextureView.f17128m) {
                this.f17171n = i;
                GLTextureView.f17128m.notifyAll();
            }
        }

        /* renamed from: b */
        public int m51169b() {
            int i;
            synchronized (GLTextureView.f17128m) {
                i = this.f17171n;
            }
            return i;
        }

        /* renamed from: c */
        public void m51166c() {
            synchronized (GLTextureView.f17128m) {
                this.f17172o = true;
                GLTextureView.f17128m.notifyAll();
            }
        }

        /* renamed from: d */
        public void m51165d() {
            synchronized (GLTextureView.f17128m) {
                this.f17162e = true;
                this.f17167j = false;
                GLTextureView.f17128m.notifyAll();
                while (this.f17164g && !this.f17167j && !this.f17159b) {
                    try {
                        GLTextureView.f17128m.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: e */
        public void m51164e() {
            synchronized (GLTextureView.f17128m) {
                this.f17162e = false;
                GLTextureView.f17128m.notifyAll();
                while (!this.f17164g && !this.f17159b) {
                    try {
                        GLTextureView.f17128m.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: f */
        public void m51163f() {
            synchronized (GLTextureView.f17128m) {
                this.f17160c = true;
                GLTextureView.f17128m.notifyAll();
                while (!this.f17159b && !this.f17161d) {
                    try {
                        GLTextureView.f17128m.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: g */
        public void m51162g() {
            synchronized (GLTextureView.f17128m) {
                this.f17160c = false;
                this.f17172o = true;
                this.f17173p = false;
                GLTextureView.f17128m.notifyAll();
                while (!this.f17159b && this.f17161d && !this.f17173p) {
                    try {
                        GLTextureView.f17128m.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: a */
        public void m51174a(int i, int i2) {
            Log.d(GLTextureView.f17120e, "onWindowResize:" + i + C16737c.f52602r + i2);
            synchronized (GLTextureView.f17128m) {
                this.f17169l = i;
                this.f17170m = i2;
                this.f17175r = true;
                this.f17172o = true;
                this.f17173p = false;
                GLTextureView.f17128m.notifyAll();
                while (!this.f17159b && !this.f17161d && !this.f17173p && m51176a()) {
                    try {
                        GLTextureView.f17128m.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: h */
        public void m51161h() {
            synchronized (GLTextureView.f17128m) {
                this.f17158a = true;
                GLTextureView.f17128m.notifyAll();
                while (!this.f17159b) {
                    try {
                        GLTextureView.f17128m.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: i */
        public void m51160i() {
            this.f17168k = true;
            GLTextureView.f17128m.notifyAll();
        }

        /* renamed from: a */
        public void m51170a(Runnable runnable) {
            if (runnable != null) {
                synchronized (GLTextureView.f17128m) {
                    this.f17174q.add(runnable);
                    GLTextureView.f17128m.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$l */
    /* loaded from: classes4.dex */
    public static class C5935l extends Writer {

        /* renamed from: a */
        private StringBuilder f17187a = new StringBuilder();

        C5935l() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m51147a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m51147a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    m51147a();
                } else {
                    this.f17187a.append(c);
                }
            }
        }

        /* renamed from: a */
        private void m51147a() {
            if (this.f17187a.length() > 0) {
                Log.v("GLSurfaceView", this.f17187a.toString());
                StringBuilder sb = this.f17187a;
                sb.delete(0, sb.length());
            }
        }
    }

    /* renamed from: f */
    private void m51199f() {
        if (this.f17130o != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.apps.muzei.render.GLTextureView$j */
    /* loaded from: classes4.dex */
    public static class C5933j {

        /* renamed from: a */
        private static String f17178a = "GLThreadManager";

        /* renamed from: g */
        private static final int f17179g = 131072;

        /* renamed from: h */
        private static final String f17180h = "Q3Dimension MSM7500 ";

        /* renamed from: b */
        private boolean f17181b;

        /* renamed from: c */
        private int f17182c;

        /* renamed from: d */
        private boolean f17183d;

        /* renamed from: e */
        private boolean f17184e;

        /* renamed from: f */
        private boolean f17185f;

        /* renamed from: i */
        private C5932i f17186i;

        private C5933j() {
        }

        /* renamed from: a */
        public synchronized void m51154a(C5932i iVar) {
            iVar.f17159b = true;
            if (this.f17186i == iVar) {
                this.f17186i = null;
            }
            notifyAll();
        }

        /* renamed from: b */
        public boolean m51151b(C5932i iVar) {
            C5932i iVar2 = this.f17186i;
            if (iVar2 == iVar || iVar2 == null) {
                this.f17186i = iVar;
                notifyAll();
                return true;
            }
            m51150c();
            if (this.f17184e) {
                return true;
            }
            C5932i iVar3 = this.f17186i;
            if (iVar3 == null) {
                return false;
            }
            iVar3.m51160i();
            return false;
        }

        /* renamed from: c */
        public void m51149c(C5932i iVar) {
            if (this.f17186i == iVar) {
                this.f17186i = null;
            }
            notifyAll();
        }

        /* renamed from: a */
        public synchronized boolean m51155a() {
            return this.f17185f;
        }

        /* renamed from: b */
        public synchronized boolean m51152b() {
            m51150c();
            return !this.f17184e;
        }

        /* renamed from: a */
        public synchronized void m51153a(GL10 gl10) {
            if (!this.f17183d) {
                m51150c();
                String glGetString = gl10.glGetString(7937);
                boolean z = false;
                if (this.f17182c < 131072) {
                    this.f17184e = !glGetString.startsWith(f17180h);
                    notifyAll();
                }
                if (!this.f17184e) {
                    z = true;
                }
                this.f17185f = z;
                this.f17183d = true;
            }
        }

        /* renamed from: c */
        private void m51150c() {
            if (!this.f17181b) {
                this.f17184e = true;
                this.f17181b = true;
            }
        }
    }
}
