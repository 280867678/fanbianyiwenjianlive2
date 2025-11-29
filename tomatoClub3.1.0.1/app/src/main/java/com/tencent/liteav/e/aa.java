package com.tencent.liteav.e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.g;

/* compiled from: VideoGLGenerate.java */
/* loaded from: classes2.dex */
public class aa {
    private int e;
    private int f;
    private com.tencent.liteav.basic.e.c g;
    private com.tencent.liteav.renderer.c h;
    private com.tencent.liteav.renderer.c i;
    private o j;
    private m k;
    private SurfaceTexture l;
    private Surface m;
    private boolean n;
    private boolean o;
    private com.tencent.liteav.d.e p;
    private final String a = "VideoGLGenerate";

    /* renamed from: q  reason: collision with root package name */
    private SurfaceTexture.OnFrameAvailableListener f217q = new c();
    private float[] b = new float[16];
    private HandlerThread d = new HandlerThread("VideoGLGenerate");
    private Handler c = new Handler(this.d.getLooper());

    /* compiled from: VideoGLGenerate.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            aa.this.f();
            aa.this.d();
        }
    }

    /* compiled from: VideoGLGenerate.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            aa.this.e();
            aa.this.g();
        }
    }

    /* compiled from: VideoGLGenerate.java */
    /* loaded from: classes2.dex */
    class c implements SurfaceTexture.OnFrameAvailableListener {
        c() {
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            aa.this.n = true;
            if (aa.this.p != null) {
                aa aaVar = aa.this;
                aaVar.c(aaVar.p);
                aa.this.p = null;
            }
        }
    }

    /* compiled from: VideoGLGenerate.java */
    /* loaded from: classes2.dex */
    class d implements Runnable {
        final /* synthetic */ com.tencent.liteav.d.e a;

        d(com.tencent.liteav.d.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            aa.this.c(this.a);
        }
    }

    /* compiled from: VideoGLGenerate.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {
        final /* synthetic */ com.tencent.liteav.d.e a;

        e(com.tencent.liteav.d.e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            aa.this.n = true;
            aa.this.c(this.a);
        }
    }

    public aa() {
        this.d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        TXCLog.d("VideoGLGenerate", "initEGL");
        this.g = com.tencent.liteav.basic.e.c.a(null, null, null, this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        TXCLog.d("VideoGLGenerate", "destroyEGL");
        m mVar = this.k;
        if (mVar != null) {
            mVar.b(this.m);
        }
        com.tencent.liteav.basic.e.c cVar = this.g;
        if (cVar != null) {
            cVar.b();
            this.g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        TXCLog.d("VideoGLGenerate", "initTextureRender");
        this.h = new com.tencent.liteav.renderer.c(true);
        this.h.b();
        this.i = new com.tencent.liteav.renderer.c(false);
        this.i.b();
        this.l = new SurfaceTexture(this.h.a());
        this.m = new Surface(this.l);
        this.l.setOnFrameAvailableListener(this.f217q);
        this.o = true;
        m mVar = this.k;
        if (mVar != null) {
            mVar.a(this.m);
        }
        o oVar = this.j;
        if (oVar != null) {
            oVar.a(this.g.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        TXCLog.d("VideoGLGenerate", "destroyTextureRender");
        this.o = false;
        com.tencent.liteav.renderer.c cVar = this.h;
        if (cVar != null) {
            cVar.c();
        }
        this.h = null;
        com.tencent.liteav.renderer.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.c();
        }
        this.i = null;
    }

    public void c() {
        if (this.c != null) {
            HandlerThread handlerThread = this.d;
            if (handlerThread != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
                this.d = null;
            }
            this.k = null;
            this.j = null;
            this.f217q = null;
            this.c = null;
        }
    }

    public void b() {
        TXCLog.d("VideoGLGenerate", "stop");
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new b());
        }
    }

    public void a(g gVar) {
        this.e = gVar.a;
        this.f = gVar.b;
    }

    public void a(m mVar) {
        this.k = mVar;
    }

    public void b(com.tencent.liteav.d.e eVar) {
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new e(eVar));
        }
    }

    public void a(o oVar) {
        this.j = oVar;
    }

    public void a() {
        TXCLog.d("VideoGLGenerate", Ad.TYPE_START);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new a());
        }
    }

    public synchronized void a(com.tencent.liteav.d.e eVar) {
        if (this.c != null) {
            this.c.post(new d(eVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(com.tencent.liteav.d.e eVar) {
        if (!this.o) {
            return false;
        }
        if (eVar.p() || eVar.r()) {
            if (this.k != null) {
                if (eVar.y() == 0) {
                    this.k.a(eVar.x(), this.b, eVar);
                } else {
                    this.k.a(this.h.a(), this.b, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (this.n) {
                boolean z = this.n;
                this.n = false;
                GLES20.glViewport(0, 0, this.e, this.f);
                if (!z) {
                    return true;
                }
                try {
                    if (this.l != null) {
                        this.l.updateTexImage();
                        this.l.getTransformMatrix(this.b);
                    }
                } catch (Exception unused) {
                }
                if (this.k == null) {
                    com.tencent.liteav.renderer.c cVar = this.i;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.a(this.l);
                    return true;
                } else if (eVar.y() == 0) {
                    this.k.a(eVar.x(), this.b, eVar);
                    return true;
                } else {
                    this.k.a(this.h.a(), this.b, eVar);
                    return true;
                }
            } else {
                this.p = eVar;
                return false;
            }
        }
    }
}
