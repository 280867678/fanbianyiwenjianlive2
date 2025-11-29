package com.tencent.liteav.e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.e.c;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;

/* compiled from: VideoGLGenerate.java */
/* loaded from: classes3.dex */
public class aa {
    private int e;
    private int f;
    private c g;
    private com.tencent.liteav.renderer.c h;
    private com.tencent.liteav.renderer.c i;
    private o j;
    private m k;
    private SurfaceTexture l;
    private Surface m;
    private boolean n;
    private boolean o;
    private e p;

    /* renamed from: a  reason: collision with root package name */
    private final String f1014a = "VideoGLGenerate";
    private SurfaceTexture.OnFrameAvailableListener q = new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.e.aa.3
        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            aa.this.n = true;
            if (aa.this.p != null) {
                aa aaVar = aa.this;
                aaVar.c(aaVar.p);
                aa.this.p = null;
            }
        }
    };

    /* renamed from: b  reason: collision with root package name */
    private float[] f1015b = new float[16];
    private HandlerThread d = new HandlerThread("VideoGLGenerate");
    private Handler c = new Handler(this.d.getLooper());

    public aa() {
        this.d.start();
    }

    public void a(g gVar) {
        this.e = gVar.f1001a;
        this.f = gVar.f1002b;
    }

    public void a(m mVar) {
        this.k = mVar;
    }

    public void a(o oVar) {
        this.j = oVar;
    }

    public void a() {
        TXCLog.d("VideoGLGenerate", Ad.TYPE_START);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.aa.1
                @Override // java.lang.Runnable
                public void run() {
                    aa.this.f();
                    aa.this.d();
                }
            });
        }
    }

    public void b() {
        TXCLog.d("VideoGLGenerate", "stop");
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.aa.2
                @Override // java.lang.Runnable
                public void run() {
                    aa.this.e();
                    aa.this.g();
                }
            });
        }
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
            this.q = null;
            this.c = null;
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
        this.l.setOnFrameAvailableListener(this.q);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        TXCLog.d("VideoGLGenerate", "initEGL");
        this.g = c.a(null, null, null, this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        TXCLog.d("VideoGLGenerate", "destroyEGL");
        m mVar = this.k;
        if (mVar != null) {
            mVar.b(this.m);
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.b();
            this.g = null;
        }
    }

    public synchronized void a(final e eVar) {
        if (this.c != null) {
            this.c.post(new Runnable() { // from class: com.tencent.liteav.e.aa.4
                @Override // java.lang.Runnable
                public void run() {
                    aa.this.c(eVar);
                }
            });
        }
    }

    public void b(final e eVar) {
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.aa.5
                @Override // java.lang.Runnable
                public void run() {
                    aa.this.n = true;
                    aa.this.c(eVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(e eVar) {
        if (!this.o) {
            return false;
        }
        if (eVar.p() || eVar.r()) {
            if (this.k != null) {
                if (eVar.y() == 0) {
                    this.k.a(eVar.x(), this.f1015b, eVar);
                } else {
                    this.k.a(this.h.a(), this.f1015b, eVar);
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
                        this.l.getTransformMatrix(this.f1015b);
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
                    this.k.a(eVar.x(), this.f1015b, eVar);
                    return true;
                } else {
                    this.k.a(this.h.a(), this.f1015b, eVar);
                    return true;
                }
            } else {
                this.p = eVar;
                return false;
            }
        }
    }
}
