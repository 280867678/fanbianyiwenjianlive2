package com.tencent.liteav.g;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.e.c;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.e.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoJoinGLGenerate.java */
/* loaded from: classes3.dex */
public class n {
    private int e;
    private int f;
    private c g;
    private com.tencent.liteav.renderer.c h;
    private o i;
    private d j;
    private boolean k;
    private j l;

    /* renamed from: a  reason: collision with root package name */
    private final String f1144a = "VideoJoinGLGenerate";

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<Surface> f1145b = new ArrayList<>();
    private HandlerThread d = new HandlerThread("VideoJoinGLGenerate");
    private Handler c = new Handler(this.d.getLooper());

    public n() {
        this.d.start();
    }

    public void a(g gVar) {
        this.e = gVar.f1001a;
        this.f = gVar.f1002b;
    }

    public void a(j jVar) {
        this.l = jVar;
    }

    public void a(d dVar) {
        this.j = dVar;
    }

    public void a(o oVar) {
        this.i = oVar;
    }

    public void a() {
        TXCLog.d("VideoJoinGLGenerate", Ad.TYPE_START);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.n.1
                @Override // java.lang.Runnable
                public void run() {
                    n.this.e();
                    n.this.c();
                }
            });
        }
    }

    public void b() {
        TXCLog.d("VideoJoinGLGenerate", "stop");
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.n.2
                @Override // java.lang.Runnable
                public void run() {
                    n.this.d();
                    n.this.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        TXCLog.d("VideoJoinGLGenerate", "initTextureRender");
        this.h = new com.tencent.liteav.renderer.c(false);
        this.h.b();
        List<i> a2 = this.l.a();
        for (int i = 0; i < a2.size(); i++) {
            final i iVar = a2.get(i);
            final k kVar = new k();
            kVar.e = new float[16];
            kVar.f1134a = new com.tencent.liteav.renderer.c(true);
            kVar.f1134a.b();
            kVar.f1135b = new SurfaceTexture(kVar.f1134a.a());
            kVar.c = new Surface(kVar.f1135b);
            kVar.f1135b.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.g.n.3
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                    k kVar2 = kVar;
                    kVar2.d = true;
                    e eVar = kVar2.f;
                    if (eVar != null) {
                        n.this.b(eVar, iVar);
                        kVar.f = null;
                    }
                }
            });
            iVar.f1131b = kVar;
            this.f1145b.add(kVar.c);
        }
        this.k = true;
        d dVar = this.j;
        if (dVar != null) {
            dVar.a(this.f1145b);
        }
        o oVar = this.i;
        if (oVar != null) {
            oVar.a(this.g.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        TXCLog.i("VideoJoinGLGenerate", "destroyTextureRender mVideoExtractListConfig:" + this.l);
        this.k = false;
        j jVar = this.l;
        if (jVar != null) {
            List<i> a2 = jVar.a();
            for (int i = 0; i < a2.size(); i++) {
                k kVar = a2.get(i).f1131b;
                com.tencent.liteav.renderer.c cVar = kVar.f1134a;
                if (cVar != null) {
                    cVar.c();
                }
                kVar.f1134a = null;
                SurfaceTexture surfaceTexture = kVar.f1135b;
                if (surfaceTexture != null) {
                    surfaceTexture.setOnFrameAvailableListener(null);
                    kVar.f1135b.release();
                }
                kVar.f1135b = null;
                Surface surface = kVar.c;
                if (surface != null) {
                    surface.release();
                }
                kVar.c = null;
            }
        }
        com.tencent.liteav.renderer.c cVar2 = this.h;
        if (cVar2 != null) {
            cVar2.c();
        }
        this.h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        TXCLog.d("VideoJoinGLGenerate", "initEGL");
        this.g = c.a(null, null, null, this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        TXCLog.d("VideoJoinGLGenerate", "destroyEGL");
        d dVar = this.j;
        if (dVar != null) {
            dVar.b(this.f1145b);
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.b();
            this.g = null;
        }
    }

    public synchronized void a(final e eVar, final i iVar) {
        if (this.c != null) {
            this.c.post(new Runnable() { // from class: com.tencent.liteav.g.n.4
                @Override // java.lang.Runnable
                public void run() {
                    n.this.b(eVar, iVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(e eVar, i iVar) {
        if (!this.k) {
            return false;
        }
        k kVar = iVar.f1131b;
        if (eVar.p()) {
            if (this.j != null) {
                if (eVar.y() == 0) {
                    this.j.a(eVar.x(), kVar.e, eVar);
                } else {
                    this.j.a(kVar.f1134a.a(), kVar.e, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (kVar.d) {
                boolean z = kVar.d;
                kVar.d = false;
                GLES20.glViewport(0, 0, this.e, this.f);
                if (!z) {
                    return true;
                }
                try {
                    if (kVar.f1135b != null) {
                        kVar.f1135b.updateTexImage();
                        kVar.f1135b.getTransformMatrix(kVar.e);
                    }
                } catch (Exception unused) {
                }
                if (this.j == null) {
                    com.tencent.liteav.renderer.c cVar = this.h;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.a(kVar.f1135b);
                    return true;
                } else if (eVar.y() == 0) {
                    this.j.a(eVar.x(), kVar.e, eVar);
                    return true;
                } else {
                    this.j.a(kVar.f1134a.a(), kVar.e, eVar);
                    return true;
                }
            } else {
                kVar.f = eVar;
                return false;
            }
        }
    }
}
