package com.tencent.liteav.renderer;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.liteav.basic.log.TXCLog;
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

/* loaded from: classes2.dex */
public class TXCGLSurfaceViewBase extends SurfaceView implements SurfaceHolder.Callback {
    private static final m a = new m(null);
    protected boolean b = false;
    protected boolean c = false;
    protected final WeakReference<TXCGLSurfaceViewBase> d = new WeakReference<>(this);
    protected boolean e;
    protected boolean f;
    private l g;
    private GLSurfaceView.Renderer h;
    private boolean i;
    private e j;
    private f k;
    private g l;
    private k m;
    private int n;
    private int o;
    private boolean p;

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TXCGLSurfaceViewBase.this.b();
        }
    }

    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TXCGLSurfaceViewBase.this.b();
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* loaded from: classes2.dex */
    public interface f {
        EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* loaded from: classes2.dex */
    public interface g {
        EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* loaded from: classes2.dex */
    private static class j implements g {
        private j() {
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.g
        public EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                TXCLog.e("TXCGLSurfaceViewBase", "eglCreateWindowSurface");
                TXCLog.e("TXCGLSurfaceViewBase", e.toString());
                return null;
            }
        }

        /* synthetic */ j(a aVar) {
            this();
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.g
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* loaded from: classes2.dex */
    public interface k {
        GL a(GL gl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class l extends Thread {
        private boolean a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean p;
        private h s;
        private WeakReference<TXCGLSurfaceViewBase> t;

        /* renamed from: q  reason: collision with root package name */
        private ArrayList<Runnable> f248q = new ArrayList<>();
        private boolean r = true;
        private int l = 0;
        private int m = 0;
        private boolean o = true;
        private int n = 1;

        l(WeakReference<TXCGLSurfaceViewBase> weakReference) {
            this.t = weakReference;
        }

        private void i() throws InterruptedException {
            int i;
            boolean z;
            boolean z2;
            boolean z3;
            this.s = new h(this.t);
            this.h = false;
            this.i = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            GL10 gl10 = null;
            int i2 = 0;
            int i3 = 0;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (true) {
                Runnable runnable = null;
                while (true) {
                    try {
                        synchronized (TXCGLSurfaceViewBase.a) {
                            while (!this.a) {
                                if (!this.f248q.isEmpty()) {
                                    runnable = this.f248q.remove(0);
                                } else {
                                    if (this.d != this.c) {
                                        z = this.c;
                                        this.d = this.c;
                                        TXCGLSurfaceViewBase.a.notifyAll();
                                    } else {
                                        z = false;
                                    }
                                    if (this.k) {
                                        j();
                                        k();
                                        this.k = false;
                                        z6 = true;
                                    }
                                    if (z4) {
                                        j();
                                        k();
                                        z4 = false;
                                    }
                                    if (z && this.i) {
                                        j();
                                    }
                                    if (z && this.h) {
                                        TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.t.get();
                                        if (!(tXCGLSurfaceViewBase == null ? false : tXCGLSurfaceViewBase.p) || TXCGLSurfaceViewBase.a.a()) {
                                            k();
                                        }
                                    }
                                    if (z && TXCGLSurfaceViewBase.a.b()) {
                                        this.s.g();
                                    }
                                    if (!this.e && !this.g) {
                                        if (this.i) {
                                            j();
                                        }
                                        this.g = true;
                                        this.f = false;
                                        TXCGLSurfaceViewBase.a.notifyAll();
                                    }
                                    if (this.e && this.g) {
                                        this.g = false;
                                        TXCGLSurfaceViewBase.a.notifyAll();
                                    }
                                    if (z5) {
                                        this.p = true;
                                        TXCGLSurfaceViewBase.a.notifyAll();
                                        z5 = false;
                                        z11 = false;
                                    }
                                    if (l()) {
                                        if (!this.h) {
                                            if (z6) {
                                                z6 = false;
                                            } else if (TXCGLSurfaceViewBase.a.b(this)) {
                                                try {
                                                    this.s.a();
                                                    this.h = true;
                                                    TXCGLSurfaceViewBase.a.notifyAll();
                                                    z7 = true;
                                                } catch (RuntimeException e) {
                                                    TXCGLSurfaceViewBase.a.c(this);
                                                    throw e;
                                                }
                                            }
                                        }
                                        if (!this.h || this.i) {
                                            z2 = z8;
                                        } else {
                                            this.i = true;
                                            z2 = true;
                                            z9 = true;
                                            z10 = true;
                                        }
                                        if (this.i) {
                                            if (this.r) {
                                                i2 = this.l;
                                                i3 = this.m;
                                                z3 = false;
                                                this.r = false;
                                                z2 = true;
                                                z10 = true;
                                                z11 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            this.o = z3;
                                            TXCGLSurfaceViewBase.a.notifyAll();
                                            z8 = z2;
                                        } else {
                                            z8 = z2;
                                        }
                                    }
                                    TXCGLSurfaceViewBase.a.wait();
                                }
                            }
                            synchronized (TXCGLSurfaceViewBase.a) {
                                j();
                                k();
                            }
                            return;
                        }
                        if (runnable != null) {
                            break;
                        }
                        if (z8) {
                            if (this.s.b()) {
                                synchronized (TXCGLSurfaceViewBase.a) {
                                    this.j = true;
                                    TXCGLSurfaceViewBase.a.notifyAll();
                                }
                                z8 = false;
                            } else {
                                synchronized (TXCGLSurfaceViewBase.a) {
                                    this.j = true;
                                    this.f = true;
                                    TXCGLSurfaceViewBase.a.notifyAll();
                                }
                            }
                        }
                        if (z9) {
                            GL10 gl102 = (GL10) this.s.d();
                            TXCGLSurfaceViewBase.a.a(gl102);
                            gl10 = gl102;
                            z9 = false;
                        }
                        if (z7) {
                            TXCGLSurfaceViewBase tXCGLSurfaceViewBase2 = this.t.get();
                            if (tXCGLSurfaceViewBase2 != null) {
                                tXCGLSurfaceViewBase2.h.onSurfaceCreated(gl10, this.s.d);
                            }
                            z7 = false;
                        }
                        if (z10) {
                            TXCGLSurfaceViewBase tXCGLSurfaceViewBase3 = this.t.get();
                            if (tXCGLSurfaceViewBase3 != null) {
                                tXCGLSurfaceViewBase3.h.onSurfaceChanged(gl10, i2, i3);
                            }
                            z10 = false;
                        }
                        TXCGLSurfaceViewBase tXCGLSurfaceViewBase4 = this.t.get();
                        if (tXCGLSurfaceViewBase4 != null) {
                            tXCGLSurfaceViewBase4.h.onDrawFrame(gl10);
                            i = tXCGLSurfaceViewBase4.c();
                        } else {
                            i = 12288;
                        }
                        if (i != 12288) {
                            if (i != 12302) {
                                h.a("GLThread", "eglSwapBuffers", i);
                                synchronized (TXCGLSurfaceViewBase.a) {
                                    this.f = true;
                                    TXCGLSurfaceViewBase.a.notifyAll();
                                }
                            } else {
                                z4 = true;
                            }
                        }
                        if (z11) {
                            z5 = true;
                        }
                    } catch (Throwable th) {
                        synchronized (TXCGLSurfaceViewBase.a) {
                            j();
                            k();
                            throw th;
                        }
                    }
                }
                runnable.run();
            }
        }

        private void j() {
            if (this.i) {
                this.i = false;
                this.s.f();
            }
        }

        private void k() {
            if (this.h) {
                this.s.g();
                this.h = false;
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.t.get();
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.f = false;
                }
                TXCGLSurfaceViewBase.a.c(this);
            }
        }

        private boolean l() {
            return !this.d && this.e && !this.f && this.l > 0 && this.m > 0 && (this.o || this.n == 1);
        }

        public h b() {
            return this.s;
        }

        public boolean c() {
            return this.h && this.i && l();
        }

        public int d() {
            int i;
            synchronized (TXCGLSurfaceViewBase.a) {
                i = this.n;
            }
            return i;
        }

        public void e() {
            synchronized (TXCGLSurfaceViewBase.a) {
                this.e = true;
                this.j = false;
                TXCGLSurfaceViewBase.a.notifyAll();
                while (this.g && !this.j && !this.b) {
                    try {
                        TXCGLSurfaceViewBase.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void f() {
            synchronized (TXCGLSurfaceViewBase.a) {
                this.e = false;
                TXCGLSurfaceViewBase.a.notifyAll();
                while (!this.g && !this.b) {
                    try {
                        TXCGLSurfaceViewBase.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            synchronized (TXCGLSurfaceViewBase.a) {
                this.a = true;
                TXCGLSurfaceViewBase.a.notifyAll();
                while (!this.b) {
                    try {
                        TXCGLSurfaceViewBase.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            this.k = true;
            TXCGLSurfaceViewBase.a.notifyAll();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                i();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                TXCGLSurfaceViewBase.a.a(this);
                throw th;
            }
            TXCGLSurfaceViewBase.a.a(this);
        }

        public int a() {
            return this.s.c();
        }

        public void a(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (TXCGLSurfaceViewBase.a) {
                this.n = i;
                TXCGLSurfaceViewBase.a.notifyAll();
            }
        }

        public void a(int i, int i2) {
            synchronized (TXCGLSurfaceViewBase.a) {
                this.l = i;
                this.m = i2;
                this.r = true;
                this.o = true;
                this.p = false;
                TXCGLSurfaceViewBase.a.notifyAll();
                while (!this.b && !this.d && !this.p && c()) {
                    try {
                        TXCGLSurfaceViewBase.a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void a(Runnable runnable) {
            if (runnable != null) {
                synchronized (TXCGLSurfaceViewBase.a) {
                    this.f248q.add(runnable);
                    TXCGLSurfaceViewBase.a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class m {
        private int a;
        private boolean b;
        private boolean c;
        private boolean d;
        private l e;

        private m() {
        }

        public synchronized void a(l lVar) {
            lVar.b = true;
            if (this.e == lVar) {
                this.e = null;
            }
            notifyAll();
        }

        public boolean b(l lVar) {
            l lVar2 = this.e;
            if (lVar2 == lVar || lVar2 == null) {
                this.e = lVar;
                notifyAll();
                return true;
            }
            c();
            if (this.c) {
                return true;
            }
            l lVar3 = this.e;
            if (lVar3 == null) {
                return false;
            }
            lVar3.h();
            return false;
        }

        public void c(l lVar) {
            if (this.e == lVar) {
                this.e = null;
            }
            notifyAll();
        }

        /* synthetic */ m(a aVar) {
            this();
        }

        private void c() {
            this.a = 131072;
            this.c = true;
        }

        public synchronized boolean a() {
            return this.d;
        }

        public synchronized void a(GL10 gl10) {
            if (!this.b) {
                c();
                String glGetString = gl10.glGetString(7937);
                boolean z = false;
                if (this.a < 131072) {
                    this.c = !glGetString.startsWith("Q3Dimension MSM7500 ");
                    notifyAll();
                }
                if (!this.c) {
                    z = true;
                }
                this.d = z;
                this.b = true;
            }
        }

        public synchronized boolean b() {
            c();
            return !this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class n extends Writer {
        private StringBuilder a = new StringBuilder();

        n() {
        }

        private void n() {
            if (this.a.length() > 0) {
                TXCLog.v("TXCGLSurfaceViewBase", this.a.toString());
                StringBuilder sb = this.a;
                sb.delete(0, sb.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            n();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            n();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    n();
                } else {
                    this.a.append(c);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private class o extends d {
        public o(TXCGLSurfaceViewBase tXCGLSurfaceViewBase, boolean z) {
            super(tXCGLSurfaceViewBase, 8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    public TXCGLSurfaceViewBase(Context context) {
        super(context);
        a();
    }

    protected void b() {
    }

    protected int c() {
        return 0;
    }

    protected void finalize() throws Throwable {
        try {
            if (this.g != null) {
                this.g.g();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.n;
    }

    public h getEGLHelper() {
        return this.g.b();
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.p;
    }

    public int getRenderMode() {
        return this.g.d();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i && this.h != null) {
            l lVar = this.g;
            int d2 = lVar != null ? lVar.d() : 1;
            this.g = new l(this.d);
            if (d2 != 1) {
                this.g.a(d2);
            }
            this.g.start();
        }
        this.i = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        l lVar = this.g;
        if (lVar != null) {
            lVar.g();
        }
        this.i = true;
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i2) {
        this.n = i2;
    }

    public void setEGLConfigChooser(e eVar) {
        f();
        this.j = eVar;
    }

    public void setEGLContextClientVersion(int i2) {
        f();
        this.o = i2;
    }

    public void setEGLContextFactory(f fVar) {
        f();
        this.k = fVar;
    }

    public void setEGLWindowSurfaceFactory(g gVar) {
        f();
        this.l = gVar;
    }

    public void setGLWrapper(k kVar) {
        this.m = kVar;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.p = z;
    }

    public void setRenderMode(int i2) {
        this.g.a(i2);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        f();
        if (this.j == null) {
            this.j = new o(this, true);
        }
        if (this.k == null) {
            this.k = new i(this, null);
        }
        if (this.l == null) {
            this.l = new j(null);
        }
        this.h = renderer;
        this.g = new l(this.d);
        this.g.start();
    }

    protected void setRunInBackground(boolean z) {
        this.c = z;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        this.g.a(i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.g.e();
        setRunInBackground(false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        setRunInBackground(true);
        if (!this.b) {
            this.g.a(new a());
            this.g.f();
        }
    }

    /* loaded from: classes2.dex */
    private class i implements f {
        private int a;

        private i() {
            this.a = 12440;
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.f
        public EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.a, TXCGLSurfaceViewBase.this.o, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (TXCGLSurfaceViewBase.this.o == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        /* synthetic */ i(TXCGLSurfaceViewBase tXCGLSurfaceViewBase, a aVar) {
            this();
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.f
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                TXCLog.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                h.a("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    private void a() {
        getHolder().addCallback(this);
    }

    private void f() {
        if (this.g != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void c(boolean z) {
        this.b = z;
        if (!this.b && this.c && this.g != null) {
            TXCLog.w("TXCGLSurfaceViewBase", "background capture destroy surface when not enable background run");
            this.g.a(new b());
            this.g.f();
        }
    }

    public int d() {
        return this.g.a();
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new o(this, z));
    }

    public void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        setEGLConfigChooser(new d(this, i2, i3, i4, i5, i6, i7));
    }

    public TXCGLSurfaceViewBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    /* loaded from: classes2.dex */
    private abstract class c implements e {
        protected int[] a;

        public c(int[] iArr) {
            this.a = a(iArr);
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.e
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, this.a, null, 0, iArr)) {
                int i = iArr[0];
                if (i > 0) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[i];
                    if (egl10.eglChooseConfig(eGLDisplay, this.a, eGLConfigArr, i, iArr)) {
                        EGLConfig a = a(egl10, eGLDisplay, eGLConfigArr);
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

        abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        private int[] a(int[] iArr) {
            if (TXCGLSurfaceViewBase.this.o != 2) {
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

    /* loaded from: classes2.dex */
    private class d extends c {
        private int[] c = new int[1];
        protected int d;
        protected int e;
        protected int f;
        protected int g;
        protected int h;
        protected int i;

        public d(TXCGLSurfaceViewBase tXCGLSurfaceViewBase, int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i6;
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.c
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a = a(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int a2 = a(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (a >= this.h && a2 >= this.i) {
                    int a3 = a(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int a4 = a(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int a5 = a(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int a6 = a(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (a3 == this.d && a4 == this.e && a5 == this.f && a6 == this.g) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.c) ? this.c[0] : i2;
        }
    }

    /* loaded from: classes2.dex */
    public static class h {
        EGL10 a;
        EGLDisplay b;
        EGLSurface c;
        EGLConfig d;
        EGLContext e;
        private WeakReference<TXCGLSurfaceViewBase> f;

        public h(WeakReference<TXCGLSurfaceViewBase> weakReference) {
            this.f = weakReference;
        }

        private void h() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.c;
            if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                this.a.eglMakeCurrent(this.b, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f.get();
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.l.a(this.a, this.b, this.c);
                    tXCGLSurfaceViewBase.e = false;
                }
                this.c = null;
            }
        }

        public void a() {
            this.a = (EGL10) EGLContext.getEGL();
            this.b = this.a.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            EGLDisplay eGLDisplay = this.b;
            if (eGLDisplay != EGL10.EGL_NO_DISPLAY) {
                if (this.a.eglInitialize(eGLDisplay, new int[2])) {
                    TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f.get();
                    if (tXCGLSurfaceViewBase == null) {
                        this.d = null;
                        this.e = null;
                    } else {
                        this.d = tXCGLSurfaceViewBase.j.a(this.a, this.b);
                        this.e = tXCGLSurfaceViewBase.k.a(this.a, this.b, this.d);
                    }
                    EGLContext eGLContext = this.e;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.e = null;
                        a("createContext");
                    }
                    if (tXCGLSurfaceViewBase != null) {
                        tXCGLSurfaceViewBase.f = true;
                    }
                    this.c = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        public boolean b() {
            if (this.a == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.d != null) {
                h();
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f.get();
                if (tXCGLSurfaceViewBase != null) {
                    this.c = tXCGLSurfaceViewBase.l.a(this.a, this.b, this.d, tXCGLSurfaceViewBase.getHolder());
                } else {
                    this.c = null;
                }
                EGLSurface eGLSurface = this.c;
                if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                    if (this.a.eglGetError() == 12299) {
                        TXCLog.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                    }
                    return false;
                } else if (!this.a.eglMakeCurrent(this.b, eGLSurface, eGLSurface, this.e)) {
                    a("EGLHelper", "eglMakeCurrent", this.a.eglGetError());
                    return false;
                } else {
                    if (tXCGLSurfaceViewBase != null) {
                        tXCGLSurfaceViewBase.e = true;
                    }
                    return true;
                }
            } else {
                throw new RuntimeException("mEglConfig not initialized");
            }
        }

        public int c() {
            return e();
        }

        GL d() {
            GL gl = this.e.getGL();
            TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f.get();
            if (tXCGLSurfaceViewBase == null) {
                return gl;
            }
            if (tXCGLSurfaceViewBase.m != null) {
                gl = tXCGLSurfaceViewBase.m.a(gl);
            }
            if ((tXCGLSurfaceViewBase.n & 3) == 0) {
                return gl;
            }
            int i = 0;
            n nVar = null;
            if ((tXCGLSurfaceViewBase.n & 1) != 0) {
                i = 1;
            }
            if ((tXCGLSurfaceViewBase.n & 2) != 0) {
                nVar = new n();
            }
            return GLDebugHelper.wrap(gl, i, nVar);
        }

        public int e() {
            if (!this.a.eglSwapBuffers(this.b, this.c)) {
                return this.a.eglGetError();
            }
            return 12288;
        }

        public void f() {
            h();
        }

        public void g() {
            if (this.e != null) {
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f.get();
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.k.a(this.a, this.b, this.e);
                }
                this.e = null;
            }
            EGLDisplay eGLDisplay = this.b;
            if (eGLDisplay != null) {
                this.a.eglTerminate(eGLDisplay);
                this.b = null;
            }
        }

        private void a(String str) {
            a(str, this.a.eglGetError());
        }

        public static void a(String str, int i) {
            throw new RuntimeException(b(str, i));
        }

        public static String b(String str, int i) {
            return str + " failed: " + i;
        }

        public static void a(String str, String str2, int i) {
            TXCLog.w(str, b(str2, i));
        }
    }
}
