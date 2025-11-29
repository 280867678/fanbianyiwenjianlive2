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

/* loaded from: classes5.dex */
public class TXCGLSurfaceViewBase extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    private static final C12914j f44998a = new C12914j();

    /* renamed from: b */
    protected boolean f44999b = false;

    /* renamed from: c */
    protected boolean f45000c = false;

    /* renamed from: d */
    protected final WeakReference<TXCGLSurfaceViewBase> f45001d = new WeakReference<>(this);

    /* renamed from: e */
    protected boolean f45002e;

    /* renamed from: f */
    protected boolean f45003f;

    /* renamed from: g */
    private C12913i f45004g;

    /* renamed from: h */
    private GLSurfaceView.Renderer f45005h;

    /* renamed from: i */
    private boolean f45006i;

    /* renamed from: j */
    private AbstractC12909e f45007j;

    /* renamed from: k */
    private AbstractC12910f f45008k;

    /* renamed from: l */
    private AbstractC12911g f45009l;

    /* renamed from: m */
    private AbstractC12915k f45010m;

    /* renamed from: n */
    private int f45011n;

    /* renamed from: o */
    private int f45012o;

    /* renamed from: p */
    private boolean f45013p;

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$e */
    /* loaded from: classes5.dex */
    public interface AbstractC12909e {
        /* renamed from: a */
        EGLConfig mo27989a(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$f */
    /* loaded from: classes5.dex */
    public interface AbstractC12910f {
        /* renamed from: a */
        EGLContext mo27988a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        /* renamed from: a */
        void mo27987a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$g */
    /* loaded from: classes5.dex */
    public interface AbstractC12911g {
        /* renamed from: a */
        EGLSurface mo27986a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        /* renamed from: a */
        void mo27985a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$k */
    /* loaded from: classes5.dex */
    public interface AbstractC12915k {
        /* renamed from: a */
        GL m27949a(GL gl);
    }

    /* renamed from: b */
    protected void mo28005b() {
    }

    /* renamed from: c */
    protected int mo28003c() {
        return 0;
    }

    public TXCGLSurfaceViewBase(Context context) {
        super(context);
        m28008a();
    }

    public TXCGLSurfaceViewBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m28008a();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.f45004g != null) {
                this.f45004g.m27962g();
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: a */
    private void m28008a() {
        getHolder().addCallback(this);
    }

    public void setGLWrapper(AbstractC12915k kVar) {
        this.f45010m = kVar;
    }

    public void setDebugFlags(int i) {
        this.f45011n = i;
    }

    public int getDebugFlags() {
        return this.f45011n;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.f45013p = z;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f45013p;
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m27996f();
        if (this.f45007j == null) {
            this.f45007j = new C12917m(true);
        }
        if (this.f45008k == null) {
            this.f45008k = new C12907c();
        }
        if (this.f45009l == null) {
            this.f45009l = new C12908d();
        }
        this.f45005h = renderer;
        this.f45004g = new C12913i(this.f45001d);
        this.f45004g.start();
    }

    public void setEGLContextFactory(AbstractC12910f fVar) {
        m27996f();
        this.f45008k = fVar;
    }

    public void setEGLWindowSurfaceFactory(AbstractC12911g gVar) {
        m27996f();
        this.f45009l = gVar;
    }

    public void setEGLConfigChooser(AbstractC12909e eVar) {
        m27996f();
        this.f45007j = eVar;
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new C12917m(z));
    }

    /* renamed from: a */
    public void m28007a(int i, int i2, int i3, int i4, int i5, int i6) {
        setEGLConfigChooser(new C12906b(i, i2, i3, i4, i5, i6));
    }

    public void setEGLContextClientVersion(int i) {
        m27996f();
        this.f45012o = i;
    }

    public void setRenderMode(int i) {
        this.f45004g.m27971a(i);
    }

    public int getRenderMode() {
        return this.f45004g.m27965d();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f45004g.m27964e();
        setRunInBackground(false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        setRunInBackground(true);
        if (!this.f44999b) {
            this.f45004g.m27968a(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceViewBase.1
                @Override // java.lang.Runnable
                public void run() {
                    TXCGLSurfaceViewBase.this.mo28005b();
                }
            });
            this.f45004g.m27963f();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.f45004g.m27970a(i2, i3);
    }

    /* renamed from: c */
    public void m28001c(boolean z) {
        this.f44999b = z;
        if (!this.f44999b && this.f45000c && this.f45004g != null) {
            TXCLog.m29913w("TXCGLSurfaceViewBase", "background capture destroy surface when not enable background run");
            this.f45004g.m27968a(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceViewBase.2
                @Override // java.lang.Runnable
                public void run() {
                    TXCGLSurfaceViewBase.this.mo28005b();
                }
            });
            this.f45004g.m27963f();
        }
    }

    protected void setRunInBackground(boolean z) {
        this.f45000c = z;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f45006i && this.f45005h != null) {
            C12913i iVar = this.f45004g;
            int d = iVar != null ? iVar.m27965d() : 1;
            this.f45004g = new C12913i(this.f45001d);
            if (d != 1) {
                this.f45004g.m27971a(d);
            }
            this.f45004g.start();
        }
        this.f45006i = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        C12913i iVar = this.f45004g;
        if (iVar != null) {
            iVar.m27962g();
        }
        this.f45006i = true;
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$i */
    /* loaded from: classes5.dex */
    public static class C12913i extends Thread {

        /* renamed from: a */
        private boolean f45034a;

        /* renamed from: b */
        private boolean f45035b;

        /* renamed from: c */
        private boolean f45036c;

        /* renamed from: d */
        private boolean f45037d;

        /* renamed from: e */
        private boolean f45038e;

        /* renamed from: f */
        private boolean f45039f;

        /* renamed from: g */
        private boolean f45040g;

        /* renamed from: h */
        private boolean f45041h;

        /* renamed from: i */
        private boolean f45042i;

        /* renamed from: j */
        private boolean f45043j;

        /* renamed from: k */
        private boolean f45044k;

        /* renamed from: p */
        private boolean f45049p;

        /* renamed from: s */
        private C12912h f45052s;

        /* renamed from: t */
        private WeakReference<TXCGLSurfaceViewBase> f45053t;

        /* renamed from: q */
        private ArrayList<Runnable> f45050q = new ArrayList<>();

        /* renamed from: r */
        private boolean f45051r = true;

        /* renamed from: l */
        private int f45045l = 0;

        /* renamed from: m */
        private int f45046m = 0;

        /* renamed from: o */
        private boolean f45048o = true;

        /* renamed from: n */
        private int f45047n = 1;

        C12913i(WeakReference<TXCGLSurfaceViewBase> weakReference) {
            this.f45053t = weakReference;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m27960i();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                TXCGLSurfaceViewBase.f44998a.m27955a(this);
                throw th;
            }
            TXCGLSurfaceViewBase.f44998a.m27955a(this);
        }

        /* renamed from: a */
        public int m27972a() {
            return this.f45052s.m27978c();
        }

        /* renamed from: b */
        public C12912h m27967b() {
            return this.f45052s;
        }

        /* renamed from: i */
        private void m27960i() throws InterruptedException {
            int i;
            boolean z;
            boolean z2;
            boolean z3;
            this.f45052s = new C12912h(this.f45053t);
            this.f45041h = false;
            this.f45042i = false;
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
                        synchronized (TXCGLSurfaceViewBase.f44998a) {
                            while (!this.f45034a) {
                                if (!this.f45050q.isEmpty()) {
                                    runnable = this.f45050q.remove(0);
                                } else {
                                    if (this.f45037d != this.f45036c) {
                                        z = this.f45036c;
                                        this.f45037d = this.f45036c;
                                        TXCGLSurfaceViewBase.f44998a.notifyAll();
                                    } else {
                                        z = false;
                                    }
                                    if (this.f45044k) {
                                        m27959j();
                                        m27958k();
                                        this.f45044k = false;
                                        z6 = true;
                                    }
                                    if (z4) {
                                        m27959j();
                                        m27958k();
                                        z4 = false;
                                    }
                                    if (z && this.f45042i) {
                                        m27959j();
                                    }
                                    if (z && this.f45041h) {
                                        TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45053t.get();
                                        if (!(tXCGLSurfaceViewBase == null ? false : tXCGLSurfaceViewBase.f45013p) || TXCGLSurfaceViewBase.f44998a.m27956a()) {
                                            m27958k();
                                        }
                                    }
                                    if (z && TXCGLSurfaceViewBase.f44998a.m27953b()) {
                                        this.f45052s.m27974g();
                                    }
                                    if (!this.f45038e && !this.f45040g) {
                                        if (this.f45042i) {
                                            m27959j();
                                        }
                                        this.f45040g = true;
                                        this.f45039f = false;
                                        TXCGLSurfaceViewBase.f44998a.notifyAll();
                                    }
                                    if (this.f45038e && this.f45040g) {
                                        this.f45040g = false;
                                        TXCGLSurfaceViewBase.f44998a.notifyAll();
                                    }
                                    if (z5) {
                                        this.f45049p = true;
                                        TXCGLSurfaceViewBase.f44998a.notifyAll();
                                        z5 = false;
                                        z11 = false;
                                    }
                                    if (m27957l()) {
                                        if (!this.f45041h) {
                                            if (z6) {
                                                z6 = false;
                                            } else if (TXCGLSurfaceViewBase.f44998a.m27952b(this)) {
                                                try {
                                                    this.f45052s.m27984a();
                                                    this.f45041h = true;
                                                    TXCGLSurfaceViewBase.f44998a.notifyAll();
                                                    z7 = true;
                                                } catch (RuntimeException e) {
                                                    TXCGLSurfaceViewBase.f44998a.m27950c(this);
                                                    throw e;
                                                }
                                            }
                                        }
                                        if (!this.f45041h || this.f45042i) {
                                            z2 = z8;
                                        } else {
                                            this.f45042i = true;
                                            z2 = true;
                                            z9 = true;
                                            z10 = true;
                                        }
                                        if (this.f45042i) {
                                            if (this.f45051r) {
                                                i2 = this.f45045l;
                                                i3 = this.f45046m;
                                                z3 = false;
                                                this.f45051r = false;
                                                z2 = true;
                                                z10 = true;
                                                z11 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            this.f45048o = z3;
                                            TXCGLSurfaceViewBase.f44998a.notifyAll();
                                            z8 = z2;
                                        } else {
                                            z8 = z2;
                                        }
                                    }
                                    TXCGLSurfaceViewBase.f44998a.wait();
                                }
                            }
                            synchronized (TXCGLSurfaceViewBase.f44998a) {
                                m27959j();
                                m27958k();
                            }
                            return;
                        }
                        if (runnable != null) {
                            break;
                        }
                        if (z8) {
                            if (this.f45052s.m27980b()) {
                                synchronized (TXCGLSurfaceViewBase.f44998a) {
                                    this.f45043j = true;
                                    TXCGLSurfaceViewBase.f44998a.notifyAll();
                                }
                                z8 = false;
                            } else {
                                synchronized (TXCGLSurfaceViewBase.f44998a) {
                                    this.f45043j = true;
                                    this.f45039f = true;
                                    TXCGLSurfaceViewBase.f44998a.notifyAll();
                                }
                            }
                        }
                        if (z9) {
                            GL10 gl102 = (GL10) this.f45052s.m27977d();
                            TXCGLSurfaceViewBase.f44998a.m27954a(gl102);
                            gl10 = gl102;
                            z9 = false;
                        }
                        if (z7) {
                            TXCGLSurfaceViewBase tXCGLSurfaceViewBase2 = this.f45053t.get();
                            if (tXCGLSurfaceViewBase2 != null) {
                                tXCGLSurfaceViewBase2.f45005h.onSurfaceCreated(gl10, this.f45052s.f45031d);
                            }
                            z7 = false;
                        }
                        if (z10) {
                            TXCGLSurfaceViewBase tXCGLSurfaceViewBase3 = this.f45053t.get();
                            if (tXCGLSurfaceViewBase3 != null) {
                                tXCGLSurfaceViewBase3.f45005h.onSurfaceChanged(gl10, i2, i3);
                            }
                            z10 = false;
                        }
                        TXCGLSurfaceViewBase tXCGLSurfaceViewBase4 = this.f45053t.get();
                        if (tXCGLSurfaceViewBase4 != null) {
                            tXCGLSurfaceViewBase4.f45005h.onDrawFrame(gl10);
                            i = tXCGLSurfaceViewBase4.mo28003c();
                        } else {
                            i = 12288;
                        }
                        if (i != 12288) {
                            if (i != 12302) {
                                C12912h.m27981a("GLThread", "eglSwapBuffers", i);
                                synchronized (TXCGLSurfaceViewBase.f44998a) {
                                    this.f45039f = true;
                                    TXCGLSurfaceViewBase.f44998a.notifyAll();
                                }
                            } else {
                                z4 = true;
                            }
                        }
                        if (z11) {
                            z5 = true;
                        }
                    } catch (Throwable th) {
                        synchronized (TXCGLSurfaceViewBase.f44998a) {
                            m27959j();
                            m27958k();
                            throw th;
                        }
                    }
                }
                runnable.run();
            }
        }

        /* renamed from: j */
        private void m27959j() {
            if (this.f45042i) {
                this.f45042i = false;
                this.f45052s.m27975f();
            }
        }

        /* renamed from: k */
        private void m27958k() {
            if (this.f45041h) {
                this.f45052s.m27974g();
                this.f45041h = false;
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45053t.get();
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.f45003f = false;
                }
                TXCGLSurfaceViewBase.f44998a.m27950c(this);
            }
        }

        /* renamed from: c */
        public boolean m27966c() {
            return this.f45041h && this.f45042i && m27957l();
        }

        /* renamed from: l */
        private boolean m27957l() {
            return !this.f45037d && this.f45038e && !this.f45039f && this.f45045l > 0 && this.f45046m > 0 && (this.f45048o || this.f45047n == 1);
        }

        /* renamed from: a */
        public void m27971a(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (TXCGLSurfaceViewBase.f44998a) {
                this.f45047n = i;
                TXCGLSurfaceViewBase.f44998a.notifyAll();
            }
        }

        /* renamed from: d */
        public int m27965d() {
            int i;
            synchronized (TXCGLSurfaceViewBase.f44998a) {
                i = this.f45047n;
            }
            return i;
        }

        /* renamed from: e */
        public void m27964e() {
            synchronized (TXCGLSurfaceViewBase.f44998a) {
                this.f45038e = true;
                this.f45043j = false;
                TXCGLSurfaceViewBase.f44998a.notifyAll();
                while (this.f45040g && !this.f45043j && !this.f45035b) {
                    try {
                        TXCGLSurfaceViewBase.f44998a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: f */
        public void m27963f() {
            synchronized (TXCGLSurfaceViewBase.f44998a) {
                this.f45038e = false;
                TXCGLSurfaceViewBase.f44998a.notifyAll();
                while (!this.f45040g && !this.f45035b) {
                    try {
                        TXCGLSurfaceViewBase.f44998a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: a */
        public void m27970a(int i, int i2) {
            synchronized (TXCGLSurfaceViewBase.f44998a) {
                this.f45045l = i;
                this.f45046m = i2;
                this.f45051r = true;
                this.f45048o = true;
                this.f45049p = false;
                TXCGLSurfaceViewBase.f44998a.notifyAll();
                while (!this.f45035b && !this.f45037d && !this.f45049p && m27966c()) {
                    try {
                        TXCGLSurfaceViewBase.f44998a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: g */
        public void m27962g() {
            synchronized (TXCGLSurfaceViewBase.f44998a) {
                this.f45034a = true;
                TXCGLSurfaceViewBase.f44998a.notifyAll();
                while (!this.f45035b) {
                    try {
                        TXCGLSurfaceViewBase.f44998a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* renamed from: h */
        public void m27961h() {
            this.f45044k = true;
            TXCGLSurfaceViewBase.f44998a.notifyAll();
        }

        /* renamed from: a */
        public void m27968a(Runnable runnable) {
            if (runnable != null) {
                synchronized (TXCGLSurfaceViewBase.f44998a) {
                    this.f45050q.add(runnable);
                    TXCGLSurfaceViewBase.f44998a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$l */
    /* loaded from: classes5.dex */
    public static class C12916l extends Writer {

        /* renamed from: a */
        private StringBuilder f45061a = new StringBuilder();

        C12916l() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m27948a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m27948a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    m27948a();
                } else {
                    this.f45061a.append(c);
                }
            }
        }

        /* renamed from: a */
        private void m27948a() {
            if (this.f45061a.length() > 0) {
                TXCLog.m29914v("TXCGLSurfaceViewBase", this.f45061a.toString());
                StringBuilder sb = this.f45061a;
                sb.delete(0, sb.length());
            }
        }
    }

    /* renamed from: f */
    private void m27996f() {
        if (this.f45004g != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$j */
    /* loaded from: classes5.dex */
    public static class C12914j {

        /* renamed from: a */
        private static String f45054a = "GLThreadManager";

        /* renamed from: b */
        private boolean f45055b;

        /* renamed from: c */
        private int f45056c;

        /* renamed from: d */
        private boolean f45057d;

        /* renamed from: e */
        private boolean f45058e;

        /* renamed from: f */
        private boolean f45059f;

        /* renamed from: g */
        private C12913i f45060g;

        private C12914j() {
        }

        /* renamed from: a */
        public synchronized void m27955a(C12913i iVar) {
            iVar.f45035b = true;
            if (this.f45060g == iVar) {
                this.f45060g = null;
            }
            notifyAll();
        }

        /* renamed from: b */
        public boolean m27952b(C12913i iVar) {
            C12913i iVar2 = this.f45060g;
            if (iVar2 == iVar || iVar2 == null) {
                this.f45060g = iVar;
                notifyAll();
                return true;
            }
            m27951c();
            if (this.f45058e) {
                return true;
            }
            C12913i iVar3 = this.f45060g;
            if (iVar3 == null) {
                return false;
            }
            iVar3.m27961h();
            return false;
        }

        /* renamed from: c */
        public void m27950c(C12913i iVar) {
            if (this.f45060g == iVar) {
                this.f45060g = null;
            }
            notifyAll();
        }

        /* renamed from: a */
        public synchronized boolean m27956a() {
            return this.f45059f;
        }

        /* renamed from: b */
        public synchronized boolean m27953b() {
            m27951c();
            return !this.f45058e;
        }

        /* renamed from: a */
        public synchronized void m27954a(GL10 gl10) {
            if (!this.f45057d) {
                m27951c();
                String glGetString = gl10.glGetString(7937);
                boolean z = false;
                if (this.f45056c < 131072) {
                    this.f45058e = !glGetString.startsWith("Q3Dimension MSM7500 ");
                    notifyAll();
                }
                if (!this.f45058e) {
                    z = true;
                }
                this.f45059f = z;
                this.f45057d = true;
            }
        }

        /* renamed from: c */
        private void m27951c() {
            this.f45056c = 131072;
            this.f45058e = true;
            this.f45055b = true;
        }
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$h */
    /* loaded from: classes5.dex */
    public static class C12912h {

        /* renamed from: a */
        EGL10 f45028a;

        /* renamed from: b */
        EGLDisplay f45029b;

        /* renamed from: c */
        EGLSurface f45030c;

        /* renamed from: d */
        EGLConfig f45031d;

        /* renamed from: e */
        EGLContext f45032e;

        /* renamed from: f */
        private WeakReference<TXCGLSurfaceViewBase> f45033f;

        public C12912h(WeakReference<TXCGLSurfaceViewBase> weakReference) {
            this.f45033f = weakReference;
        }

        /* renamed from: a */
        public void m27984a() {
            this.f45028a = (EGL10) EGLContext.getEGL();
            this.f45029b = this.f45028a.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            if (this.f45029b != EGL10.EGL_NO_DISPLAY) {
                if (this.f45028a.eglInitialize(this.f45029b, new int[2])) {
                    TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45033f.get();
                    if (tXCGLSurfaceViewBase == null) {
                        this.f45031d = null;
                        this.f45032e = null;
                    } else {
                        this.f45031d = tXCGLSurfaceViewBase.f45007j.mo27989a(this.f45028a, this.f45029b);
                        this.f45032e = tXCGLSurfaceViewBase.f45008k.mo27988a(this.f45028a, this.f45029b, this.f45031d);
                    }
                    EGLContext eGLContext = this.f45032e;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.f45032e = null;
                        m27983a("createContext");
                    }
                    if (tXCGLSurfaceViewBase != null) {
                        tXCGLSurfaceViewBase.f45003f = true;
                    }
                    this.f45030c = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        /* renamed from: b */
        public boolean m27980b() {
            if (this.f45028a == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.f45029b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.f45031d != null) {
                m27973h();
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45033f.get();
                if (tXCGLSurfaceViewBase != null) {
                    this.f45030c = tXCGLSurfaceViewBase.f45009l.mo27986a(this.f45028a, this.f45029b, this.f45031d, tXCGLSurfaceViewBase.getHolder());
                } else {
                    this.f45030c = null;
                }
                EGLSurface eGLSurface = this.f45030c;
                if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                    if (this.f45028a.eglGetError() == 12299) {
                        TXCLog.m29916e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                    }
                    return false;
                }
                EGL10 egl10 = this.f45028a;
                EGLDisplay eGLDisplay = this.f45029b;
                EGLSurface eGLSurface2 = this.f45030c;
                if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.f45032e)) {
                    m27981a("EGLHelper", "eglMakeCurrent", this.f45028a.eglGetError());
                    return false;
                }
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.f45002e = true;
                }
                return true;
            } else {
                throw new RuntimeException("mEglConfig not initialized");
            }
        }

        /* renamed from: c */
        public int m27978c() {
            return m27976e();
        }

        /* renamed from: d */
        GL m27977d() {
            GL gl = this.f45032e.getGL();
            TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45033f.get();
            if (tXCGLSurfaceViewBase == null) {
                return gl;
            }
            if (tXCGLSurfaceViewBase.f45010m != null) {
                gl = tXCGLSurfaceViewBase.f45010m.m27949a(gl);
            }
            if ((tXCGLSurfaceViewBase.f45011n & 3) == 0) {
                return gl;
            }
            int i = 0;
            C12916l lVar = null;
            if ((tXCGLSurfaceViewBase.f45011n & 1) != 0) {
                i = 1;
            }
            if ((tXCGLSurfaceViewBase.f45011n & 2) != 0) {
                lVar = new C12916l();
            }
            return GLDebugHelper.wrap(gl, i, lVar);
        }

        /* renamed from: e */
        public int m27976e() {
            if (!this.f45028a.eglSwapBuffers(this.f45029b, this.f45030c)) {
                return this.f45028a.eglGetError();
            }
            return 12288;
        }

        /* renamed from: f */
        public void m27975f() {
            m27973h();
        }

        /* renamed from: h */
        private void m27973h() {
            EGLSurface eGLSurface = this.f45030c;
            if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                this.f45028a.eglMakeCurrent(this.f45029b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45033f.get();
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.f45009l.mo27985a(this.f45028a, this.f45029b, this.f45030c);
                    tXCGLSurfaceViewBase.f45002e = false;
                }
                this.f45030c = null;
            }
        }

        /* renamed from: g */
        public void m27974g() {
            if (this.f45032e != null) {
                TXCGLSurfaceViewBase tXCGLSurfaceViewBase = this.f45033f.get();
                if (tXCGLSurfaceViewBase != null) {
                    tXCGLSurfaceViewBase.f45008k.mo27987a(this.f45028a, this.f45029b, this.f45032e);
                }
                this.f45032e = null;
            }
            EGLDisplay eGLDisplay = this.f45029b;
            if (eGLDisplay != null) {
                this.f45028a.eglTerminate(eGLDisplay);
                this.f45029b = null;
            }
        }

        /* renamed from: a */
        private void m27983a(String str) {
            m27982a(str, this.f45028a.eglGetError());
        }

        /* renamed from: a */
        public static void m27982a(String str, int i) {
            throw new RuntimeException(m27979b(str, i));
        }

        /* renamed from: a */
        public static void m27981a(String str, String str2, int i) {
            TXCLog.m29913w(str, m27979b(str2, i));
        }

        /* renamed from: b */
        public static String m27979b(String str, int i) {
            return str + " failed: " + i;
        }
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$b */
    /* loaded from: classes5.dex */
    private class C12906b extends AbstractC12905a {

        /* renamed from: c */
        protected int f45018c;

        /* renamed from: d */
        protected int f45019d;

        /* renamed from: e */
        protected int f45020e;

        /* renamed from: f */
        protected int f45021f;

        /* renamed from: g */
        protected int f45022g;

        /* renamed from: h */
        protected int f45023h;

        /* renamed from: j */
        private int[] f45025j = new int[1];

        public C12906b(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.f45018c = i;
            this.f45019d = i2;
            this.f45020e = i3;
            this.f45021f = i4;
            this.f45022g = i5;
            this.f45023h = i6;
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.AbstractC12905a
        /* renamed from: a */
        public EGLConfig mo27990a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a = m27991a(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int a2 = m27991a(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (a >= this.f45022g && a2 >= this.f45023h) {
                    int a3 = m27991a(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int a4 = m27991a(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int a5 = m27991a(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int a6 = m27991a(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (a3 == this.f45018c && a4 == this.f45019d && a5 == this.f45020e && a6 == this.f45021f) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* renamed from: a */
        private int m27991a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.f45025j) ? this.f45025j[0] : i2;
        }
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$m */
    /* loaded from: classes5.dex */
    private class C12917m extends C12906b {
        public C12917m(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$c */
    /* loaded from: classes5.dex */
    private class C12907c implements AbstractC12910f {

        /* renamed from: b */
        private int f45027b;

        private C12907c() {
            this.f45027b = 12440;
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.AbstractC12910f
        /* renamed from: a */
        public EGLContext mo27988a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f45027b, TXCGLSurfaceViewBase.this.f45012o, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (TXCGLSurfaceViewBase.this.f45012o == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.AbstractC12910f
        /* renamed from: a */
        public void mo27987a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                TXCLog.m29916e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                C12912h.m27982a("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$d */
    /* loaded from: classes5.dex */
    private static class C12908d implements AbstractC12911g {
        private C12908d() {
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.AbstractC12911g
        /* renamed from: a */
        public EGLSurface mo27986a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                TXCLog.m29916e("TXCGLSurfaceViewBase", "eglCreateWindowSurface");
                TXCLog.m29916e("TXCGLSurfaceViewBase", e.toString());
                return null;
            }
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.AbstractC12911g
        /* renamed from: a */
        public void mo27985a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* renamed from: com.tencent.liteav.renderer.TXCGLSurfaceViewBase$a */
    /* loaded from: classes5.dex */
    private abstract class AbstractC12905a implements AbstractC12909e {

        /* renamed from: a */
        protected int[] f45016a;

        /* renamed from: a */
        abstract EGLConfig mo27990a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public AbstractC12905a(int[] iArr) {
            this.f45016a = m27992a(iArr);
        }

        @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase.AbstractC12909e
        /* renamed from: a */
        public EGLConfig mo27989a(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, this.f45016a, null, 0, iArr)) {
                int i = iArr[0];
                if (i > 0) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[i];
                    if (egl10.eglChooseConfig(eGLDisplay, this.f45016a, eGLConfigArr, i, iArr)) {
                        EGLConfig a = mo27990a(egl10, eGLDisplay, eGLConfigArr);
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
        private int[] m27992a(int[] iArr) {
            if (TXCGLSurfaceViewBase.this.f45012o != 2) {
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

    /* renamed from: d */
    public int m28000d() {
        return this.f45004g.m27972a();
    }

    public C12912h getEGLHelper() {
        return this.f45004g.m27967b();
    }
}
