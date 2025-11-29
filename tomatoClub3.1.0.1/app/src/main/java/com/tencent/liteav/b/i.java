package com.tencent.liteav.b;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.e.m;
import com.tencent.liteav.e.o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoGLMultiGenerate.java */
/* loaded from: classes2.dex */
public class i {
    private Handler c;
    private HandlerThread d;
    private int e;
    private int f;
    private com.tencent.liteav.basic.e.c g;
    private com.tencent.liteav.renderer.c h;
    private o i;
    private boolean j;
    private final String b = "VideoGLMultiGenerate";
    public List<a> a = new ArrayList();

    /* compiled from: VideoGLMultiGenerate.java */
    /* loaded from: classes2.dex */
    public class a {
        private int b;
        private float[] c;
        private int d;
        private int e;
        private com.tencent.liteav.renderer.c f;
        private m g;
        private SurfaceTexture h;
        private Surface i;
        private boolean j;
        private e k;
        private SurfaceTexture.OnFrameAvailableListener l = new C0111a();

        /* compiled from: VideoGLMultiGenerate.java */
        /* renamed from: com.tencent.liteav.b.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0111a implements SurfaceTexture.OnFrameAvailableListener {
            C0111a() {
            }

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                TXCLog.d("VideoGLMultiGenerate", "onFrameAvailable, index = " + a.this.b + ", mFrame = " + a.this.k);
                a.this.j = true;
                if (a.this.k != null) {
                    a aVar = a.this;
                    i.this.b(aVar.k, a.this.b);
                    a.this.k = null;
                }
            }
        }

        public a() {
        }
    }

    /* compiled from: VideoGLMultiGenerate.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.e();
            i.this.c();
        }
    }

    /* compiled from: VideoGLMultiGenerate.java */
    /* loaded from: classes2.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.d();
            i.this.f();
        }
    }

    /* compiled from: VideoGLMultiGenerate.java */
    /* loaded from: classes2.dex */
    class d implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ int b;

        d(e eVar, int i) {
            this.a = eVar;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.b(this.a, this.b);
        }
    }

    public i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            a aVar = new a();
            aVar.b = i2;
            aVar.c = new float[16];
            this.a.add(aVar);
        }
        this.d = new HandlerThread("VideoGLMultiGenerate");
        this.d.start();
        this.c = new Handler(this.d.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        TXCLog.d("VideoGLMultiGenerate", "initEGL");
        this.g = com.tencent.liteav.basic.e.c.a(null, null, null, this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        TXCLog.d("VideoGLMultiGenerate", "destroyEGL");
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            if (aVar.g != null) {
                aVar.g.b(aVar.i);
            }
        }
        com.tencent.liteav.basic.e.c cVar = this.g;
        if (cVar != null) {
            cVar.b();
            this.g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        TXCLog.d("VideoGLMultiGenerate", "initTextureRender");
        this.h = new com.tencent.liteav.renderer.c(false);
        this.h.b();
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            aVar.f = new com.tencent.liteav.renderer.c(true);
            aVar.f.b();
            aVar.h = new SurfaceTexture(aVar.f.a());
            aVar.i = new Surface(aVar.h);
            aVar.h.setOnFrameAvailableListener(aVar.l);
            if (aVar.g != null) {
                aVar.g.a(aVar.i);
            }
            if (i == this.a.size() - 1) {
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
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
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

    public void b() {
        TXCLog.d("VideoGLMultiGenerate", "stop");
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new c());
        }
    }

    public void a(g gVar, int i) {
        List<a> list = this.a;
        if (list == null || list.size() == 0 || i >= this.a.size()) {
            TXCLog.e("VideoGLMultiGenerate", "setRenderResolution, mVideoGLInfoList is empty or mIndex is larger than size");
            return;
        }
        a aVar = this.a.get(i);
        aVar.d = gVar.a;
        aVar.e = gVar.b;
        int i2 = gVar.a;
        int i3 = this.e;
        if (i2 <= i3) {
            i2 = i3;
        }
        this.e = i2;
        int i4 = gVar.b;
        int i5 = this.f;
        if (i4 <= i5) {
            i4 = i5;
        }
        this.f = i4;
        TXCLog.i("VideoGLMultiGenerate", "setRenderResolution, mSurfaceWidth = " + this.e + ", mSurfaceHeight = " + this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(e eVar, int i) {
        if (!this.j) {
            return false;
        }
        a aVar = this.a.get(i);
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

    public void a(m mVar, int i) {
        List<a> list = this.a;
        if (list == null || list.size() == 0 || i >= this.a.size()) {
            TXCLog.e("VideoGLMultiGenerate", "setListener, mVideoGLInfoList is empty or mIndex is larger than size");
        } else {
            this.a.get(i).g = mVar;
        }
    }

    public void a(o oVar) {
        this.i = oVar;
    }

    public void a() {
        TXCLog.d("VideoGLMultiGenerate", Ad.TYPE_START);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new b());
        }
    }

    public synchronized void a(e eVar, int i) {
        if (!(this.a == null || this.a.size() == 0 || i >= this.a.size())) {
            if (this.c != null) {
                this.c.post(new d(eVar, i));
            }
            return;
        }
        TXCLog.e("VideoGLMultiGenerate", "setListener, mVideoGLInfoList is empty or mIndex is larger than size");
    }
}
