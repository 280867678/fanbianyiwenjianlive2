package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.i.a;

/* compiled from: VideoGLRender.java */
/* loaded from: classes2.dex */
public class ab {
    private final Context a;
    private m d;
    private FrameLayout e;
    private TextureView f;
    private int g;
    private int h;
    private com.tencent.liteav.renderer.c k;
    private com.tencent.liteav.renderer.c l;
    private SurfaceTexture m;
    private SurfaceTexture n;
    private Surface o;
    private boolean p;

    /* renamed from: q  reason: collision with root package name */
    private com.tencent.liteav.d.e f218q;
    private boolean r;
    private boolean s;
    private TextureView.SurfaceTextureListener t = new a();
    private SurfaceTexture.OnFrameAvailableListener u = new d();
    private float[] b = new float[16];
    private com.tencent.liteav.f.d c = new com.tencent.liteav.f.d();
    private HandlerThread j = new HandlerThread("VideoGLRender");
    private Handler i = new Handler(this.j.getLooper());

    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            TXCLog.d("VideoGLRender", "onSurfaceTextureAvailable surface:" + surfaceTexture + ",width:" + i + ",height:" + i2 + ", mSaveSurfaceTexture = " + ab.this.n);
            ab.this.g = i;
            ab.this.h = i2;
            if (ab.this.n == null) {
                ab.this.n = surfaceTexture;
                ab.this.a(surfaceTexture);
            } else if (Build.VERSION.SDK_INT >= 16) {
                ab.this.f.setSurfaceTexture(ab.this.n);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            TXCLog.d("VideoGLRender", "onSurfaceTextureDestroyed surface:" + surfaceTexture);
            if (!ab.this.r) {
                ab.this.n = null;
                ab.this.b(false);
            }
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            TXCLog.d("VideoGLRender", "wonSurfaceTextureSizeChanged surface:" + surfaceTexture + ",width:" + i + ",height:" + i2);
            ab.this.g = i;
            ab.this.h = i2;
            if (ab.this.d != null) {
                ab.this.d.a(i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        final /* synthetic */ SurfaceTexture a;

        b(SurfaceTexture surfaceTexture) {
            this.a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            ab.this.c.a(this.a);
            ab.this.f();
            if (ab.this.d != null) {
                ab.this.d.a(ab.this.o);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        final /* synthetic */ boolean a;

        c(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ab.this.i != null) {
                    if (ab.this.d != null) {
                        ab.this.d.b(ab.this.o);
                    }
                    ab.this.g();
                    ab.this.c.a();
                    if (this.a) {
                        ab.this.i = null;
                        if (ab.this.j != null) {
                            ab.this.j.quit();
                            ab.this.j = null;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    class d implements SurfaceTexture.OnFrameAvailableListener {
        d() {
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            synchronized (this) {
                ab.this.p = true;
            }
        }
    }

    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {
        final /* synthetic */ com.tencent.liteav.d.e a;

        e(com.tencent.liteav.d.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ab.this.c(this.a)) {
                ab.this.c.b();
            }
        }
    }

    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    class f implements Runnable {
        final /* synthetic */ boolean a;

        f(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ab.this.d != null) {
                ab.this.d.a(this.a);
                ab.this.c.b();
            }
        }
    }

    /* compiled from: VideoGLRender.java */
    /* loaded from: classes2.dex */
    class g implements Runnable {
        final /* synthetic */ com.tencent.liteav.d.e a;

        g(com.tencent.liteav.d.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ab.this.p = true;
            ab.this.c(this.a);
            ab.this.c.b();
        }
    }

    public ab(Context context) {
        this.a = context;
        this.j.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.k = new com.tencent.liteav.renderer.c(true);
        this.k.b();
        this.l = new com.tencent.liteav.renderer.c(false);
        this.l.b();
        this.m = new SurfaceTexture(this.k.a());
        this.o = new Surface(this.m);
        this.m.setOnFrameAvailableListener(this.u);
        this.s = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.s = false;
        com.tencent.liteav.renderer.c cVar = this.k;
        if (cVar != null) {
            cVar.c();
        }
        this.k = null;
        com.tencent.liteav.renderer.c cVar2 = this.l;
        if (cVar2 != null) {
            cVar2.c();
        }
        this.l = null;
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.m.release();
            this.m = null;
        }
        Surface surface = this.o;
        if (surface != null) {
            surface.release();
            this.o = null;
        }
    }

    public void c() {
        this.r = true;
    }

    public void d() {
        this.r = false;
    }

    public void e() {
        this.r = false;
        b(true);
        TextureView textureView = this.f;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.f = null;
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.e = null;
        }
        if (this.d != null) {
            this.d = null;
        }
        this.t = null;
        this.u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(com.tencent.liteav.d.e eVar) {
        if (!this.s) {
            return false;
        }
        if (eVar.p()) {
            TXCLog.d("VideoGLRender", "onDrawFrame, frame isEndFrame");
            if (this.d != null) {
                if (eVar.y() == 0) {
                    this.d.a(eVar.x(), this.b, eVar);
                } else {
                    this.d.a(this.k.a(), this.b, eVar);
                }
            }
            return false;
        }
        this.f218q = eVar;
        synchronized (this) {
            if (!this.p) {
                return false;
            }
            boolean z = this.p;
            this.p = false;
            GLES20.glViewport(0, 0, this.g, this.h);
            if (!z) {
                return true;
            }
            SurfaceTexture surfaceTexture = this.m;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
                this.m.getTransformMatrix(this.b);
            }
            if (this.d == null) {
                com.tencent.liteav.renderer.c cVar = this.l;
                if (cVar == null) {
                    return true;
                }
                cVar.a(this.m);
                return true;
            } else if (eVar.y() == 0) {
                this.d.a(eVar.x(), this.b, eVar);
                return true;
            } else {
                this.d.a(this.k.a(), this.b, eVar);
                return true;
            }
        }
    }

    public int b() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        Handler handler = this.i;
        if (handler != null) {
            handler.post(new c(z));
        }
    }

    public void a(m mVar) {
        this.d = mVar;
    }

    public void b(com.tencent.liteav.d.e eVar) {
        Handler handler = this.i;
        if (handler != null) {
            handler.post(new g(eVar));
        }
    }

    public void a(a.f fVar) {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = fVar.a;
        if (frameLayout2 == null) {
            TXCLog.w("VideoGLRender", "initWithPreview param.videoView is NULL!!!");
            return;
        }
        FrameLayout frameLayout3 = this.e;
        if (frameLayout3 == null || !frameLayout2.equals(frameLayout3)) {
            this.f = new TextureView(this.a);
            this.f.setSurfaceTextureListener(this.t);
        }
        this.e = frameLayout2;
        this.e.addView(this.f);
    }

    public int a() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SurfaceTexture surfaceTexture) {
        Handler handler = this.i;
        if (handler != null) {
            handler.post(new b(surfaceTexture));
        }
    }

    public void a(int i, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
        com.tencent.liteav.renderer.c cVar = this.l;
        if (cVar != null) {
            cVar.a(i, false, 0);
        }
    }

    public void a(com.tencent.liteav.d.e eVar) {
        Handler handler = this.i;
        if (handler != null) {
            handler.post(new e(eVar));
        }
    }

    public void a(boolean z) {
        Handler handler = this.i;
        if (handler != null) {
            handler.post(new f(z));
        }
    }
}
