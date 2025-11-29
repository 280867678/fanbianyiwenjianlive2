package com.tencent.liteav.b;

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
import com.tencent.liteav.e.m;
import com.tencent.liteav.e.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoGLMultiGenerate.java */
/* loaded from: classes3.dex */
public class i {
    private Handler c;
    private HandlerThread d;
    private int e;
    private int f;
    private c g;
    private com.tencent.liteav.renderer.c h;
    private o i;
    private boolean j;

    /* renamed from: b  reason: collision with root package name */
    private final String f772b = "VideoGLMultiGenerate";

    /* renamed from: a  reason: collision with root package name */
    public List<a> f771a = new ArrayList();

    /* compiled from: VideoGLMultiGenerate.java */
    /* loaded from: classes3.dex */
    public class a {

        /* renamed from: b  reason: collision with root package name */
        private int f778b;
        private float[] c;
        private int d;
        private int e;
        private com.tencent.liteav.renderer.c f;
        private m g;
        private SurfaceTexture h;
        private Surface i;
        private boolean j;
        private e k;
        private SurfaceTexture.OnFrameAvailableListener l = new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.b.i.a.1
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                TXCLog.d("VideoGLMultiGenerate", "onFrameAvailable, index = " + a.this.f778b + ", mFrame = " + a.this.k);
                a.this.j = true;
                if (a.this.k != null) {
                    a aVar = a.this;
                    i.this.b(aVar.k, a.this.f778b);
                    a.this.k = null;
                }
            }
        };

        public a() {
        }
    }

    public i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            a aVar = new a();
            aVar.f778b = i2;
            aVar.c = new float[16];
            this.f771a.add(aVar);
        }
        this.d = new HandlerThread("VideoGLMultiGenerate");
        this.d.start();
        this.c = new Handler(this.d.getLooper());
    }

    public void a(g gVar, int i) {
        List<a> list = this.f771a;
        if (list == null || list.size() == 0 || i >= this.f771a.size()) {
            TXCLog.e("VideoGLMultiGenerate", "setRenderResolution, mVideoGLInfoList is empty or mIndex is larger than size");
            return;
        }
        a aVar = this.f771a.get(i);
        aVar.d = gVar.f1001a;
        aVar.e = gVar.f1002b;
        int i2 = gVar.f1001a;
        int i3 = this.e;
        if (i2 <= i3) {
            i2 = i3;
        }
        this.e = i2;
        int i4 = gVar.f1002b;
        int i5 = this.f;
        if (i4 <= i5) {
            i4 = i5;
        }
        this.f = i4;
        TXCLog.i("VideoGLMultiGenerate", "setRenderResolution, mSurfaceWidth = " + this.e + ", mSurfaceHeight = " + this.f);
    }

    public void a(m mVar, int i) {
        List<a> list = this.f771a;
        if (list == null || list.size() == 0 || i >= this.f771a.size()) {
            TXCLog.e("VideoGLMultiGenerate", "setListener, mVideoGLInfoList is empty or mIndex is larger than size");
        } else {
            this.f771a.get(i).g = mVar;
        }
    }

    public void a(o oVar) {
        this.i = oVar;
    }

    public void a() {
        TXCLog.d("VideoGLMultiGenerate", Ad.TYPE_START);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.b.i.1
                @Override // java.lang.Runnable
                public void run() {
                    i.this.e();
                    i.this.c();
                }
            });
        }
    }

    public void b() {
        TXCLog.d("VideoGLMultiGenerate", "stop");
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.b.i.2
                @Override // java.lang.Runnable
                public void run() {
                    i.this.d();
                    i.this.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        TXCLog.d("VideoGLMultiGenerate", "initTextureRender");
        this.h = new com.tencent.liteav.renderer.c(false);
        this.h.b();
        for (int i = 0; i < this.f771a.size(); i++) {
            a aVar = this.f771a.get(i);
            aVar.f = new com.tencent.liteav.renderer.c(true);
            aVar.f.b();
            aVar.h = new SurfaceTexture(aVar.f.a());
            aVar.i = new Surface(aVar.h);
            aVar.h.setOnFrameAvailableListener(aVar.l);
            if (aVar.g != null) {
                aVar.g.a(aVar.i);
            }
            if (i == this.f771a.size() - 1) {
                this.j = true;
            }
        }
        o oVar = this.i;
        if (oVar != null) {
            oVar.a(this.g.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        TXCLog.d("VideoGLMultiGenerate", "destroyTextureRender");
        this.j = false;
        for (int i = 0; i < this.f771a.size(); i++) {
            a aVar = this.f771a.get(i);
            if (aVar.f != null) {
                aVar.f.c();
                aVar.f = null;
                if (aVar.h != null) {
                    aVar.h.setOnFrameAvailableListener(null);
                    aVar.h.release();
                    aVar.h = null;
                }
                if (aVar.i != null) {
                    aVar.i.release();
                    aVar.i = null;
                }
                aVar.h = null;
                aVar.k = null;
                aVar.j = false;
                aVar.c = new float[16];
            }
        }
        com.tencent.liteav.renderer.c cVar = this.h;
        if (cVar != null) {
            cVar.c();
        }
        this.h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        TXCLog.d("VideoGLMultiGenerate", "initEGL");
        this.g = c.a(null, null, null, this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        TXCLog.d("VideoGLMultiGenerate", "destroyEGL");
        for (int i = 0; i < this.f771a.size(); i++) {
            a aVar = this.f771a.get(i);
            if (aVar.g != null) {
                aVar.g.b(aVar.i);
            }
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.b();
            this.g = null;
        }
    }

    public synchronized void a(final e eVar, final int i) {
        if (!(this.f771a == null || this.f771a.size() == 0 || i >= this.f771a.size())) {
            if (this.c != null) {
                this.c.post(new Runnable() { // from class: com.tencent.liteav.b.i.3
                    @Override // java.lang.Runnable
                    public void run() {
                        i.this.b(eVar, i);
                    }
                });
            }
            return;
        }
        TXCLog.e("VideoGLMultiGenerate", "setListener, mVideoGLInfoList is empty or mIndex is larger than size");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(e eVar, int i) {
        if (!this.j) {
            return false;
        }
        a aVar = this.f771a.get(i);
        TXCLog.d("VideoGLMultiGenerate", "onDrawFrame, mTextureAvailable = " + aVar.j + ", mIndex = " + i);
        if (eVar.p() || eVar.r()) {
            if (aVar.g != null) {
                if (eVar.y() == 0) {
                    aVar.g.a(eVar.x(), aVar.c, eVar);
                } else {
                    aVar.g.a(aVar.f.a(), aVar.c, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (aVar.j) {
                boolean z = aVar.j;
                aVar.j = false;
                GLES20.glViewport(0, 0, aVar.d, aVar.e);
                if (!z) {
                    return true;
                }
                try {
                    if (aVar.h != null) {
                        aVar.h.updateTexImage();
                        aVar.h.getTransformMatrix(aVar.c);
                    }
                } catch (Exception unused) {
                }
                if (aVar.g == null) {
                    com.tencent.liteav.renderer.c cVar = this.h;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.a(aVar.h);
                    return true;
                } else if (eVar.y() == 0) {
                    aVar.g.a(eVar.x(), aVar.c, eVar);
                    return true;
                } else {
                    aVar.g.a(aVar.f.a(), aVar.c, eVar);
                    return true;
                }
            } else {
                aVar.k = eVar;
                return false;
            }
        }
    }
}
