package com.tencent.liteav.p358b;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12418c;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p374e.AbstractC12648m;
import com.tencent.liteav.p374e.AbstractC12650o;
import com.tencent.liteav.renderer.C12921c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.b.i */
/* loaded from: classes5.dex */
public class C12392i {

    /* renamed from: c */
    private Handler f42276c;

    /* renamed from: d */
    private HandlerThread f42277d;

    /* renamed from: e */
    private int f42278e;

    /* renamed from: f */
    private int f42279f;

    /* renamed from: g */
    private C12418c f42280g;

    /* renamed from: h */
    private C12921c f42281h;

    /* renamed from: i */
    private AbstractC12650o f42282i;

    /* renamed from: j */
    private boolean f42283j;

    /* renamed from: b */
    private final String f42275b = "VideoGLMultiGenerate";

    /* renamed from: a */
    public List<C12396a> f42274a = new ArrayList();

    /* renamed from: com.tencent.liteav.b.i$a */
    /* loaded from: classes5.dex */
    public class C12396a {

        /* renamed from: b */
        private int f42290b;

        /* renamed from: c */
        private float[] f42291c;

        /* renamed from: d */
        private int f42292d;

        /* renamed from: e */
        private int f42293e;

        /* renamed from: f */
        private C12921c f42294f;

        /* renamed from: g */
        private AbstractC12648m f42295g;

        /* renamed from: h */
        private SurfaceTexture f42296h;

        /* renamed from: i */
        private Surface f42297i;

        /* renamed from: j */
        private boolean f42298j;

        /* renamed from: k */
        private C12586e f42299k;

        /* renamed from: l */
        private SurfaceTexture.OnFrameAvailableListener f42300l = new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.b.i.a.1
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                TXCLog.m29917d("VideoGLMultiGenerate", "onFrameAvailable, index = " + C12396a.this.f42290b + ", mFrame = " + C12396a.this.f42299k);
                C12396a.this.f42298j = true;
                if (C12396a.this.f42299k != null) {
                    C12392i.this.m30204b(C12396a.this.f42299k, C12396a.this.f42290b);
                    C12396a.this.f42299k = null;
                }
            }
        };

        public C12396a() {
        }
    }

    public C12392i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            C12396a aVar = new C12396a();
            aVar.f42290b = i2;
            aVar.f42291c = new float[16];
            this.f42274a.add(aVar);
        }
        this.f42277d = new HandlerThread("VideoGLMultiGenerate");
        this.f42277d.start();
        this.f42276c = new Handler(this.f42277d.getLooper());
    }

    /* renamed from: a */
    public void m30209a(C12588g gVar, int i) {
        List<C12396a> list = this.f42274a;
        if (list == null || list.size() == 0 || i >= this.f42274a.size()) {
            TXCLog.m29916e("VideoGLMultiGenerate", "setRenderResolution, mVideoGLInfoList is empty or mIndex is larger than size");
            return;
        }
        C12396a aVar = this.f42274a.get(i);
        aVar.f42292d = gVar.f43455a;
        aVar.f42293e = gVar.f43456b;
        int i2 = gVar.f43455a;
        int i3 = this.f42278e;
        if (i2 > i3) {
            i3 = gVar.f43455a;
        }
        this.f42278e = i3;
        int i4 = gVar.f43456b;
        int i5 = this.f42279f;
        if (i4 > i5) {
            i5 = gVar.f43456b;
        }
        this.f42279f = i5;
        TXCLog.m29915i("VideoGLMultiGenerate", "setRenderResolution, mSurfaceWidth = " + this.f42278e + ", mSurfaceHeight = " + this.f42279f);
    }

    /* renamed from: a */
    public void m30208a(AbstractC12648m mVar, int i) {
        List<C12396a> list = this.f42274a;
        if (list == null || list.size() == 0 || i >= this.f42274a.size()) {
            TXCLog.m29916e("VideoGLMultiGenerate", "setListener, mVideoGLInfoList is empty or mIndex is larger than size");
        } else {
            this.f42274a.get(i).f42295g = mVar;
        }
    }

    /* renamed from: a */
    public void m30207a(AbstractC12650o oVar) {
        this.f42282i = oVar;
    }

    /* renamed from: a */
    public void m30213a() {
        TXCLog.m29917d("VideoGLMultiGenerate", C6639b.f21503L);
        Handler handler = this.f42276c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.b.i.1
                @Override // java.lang.Runnable
                public void run() {
                    C12392i.this.m30199e();
                    C12392i.this.m30203c();
                }
            });
        }
    }

    /* renamed from: b */
    public void m30206b() {
        TXCLog.m29917d("VideoGLMultiGenerate", "stop");
        Handler handler = this.f42276c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.b.i.2
                @Override // java.lang.Runnable
                public void run() {
                    C12392i.this.m30201d();
                    C12392i.this.m30198f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m30203c() {
        TXCLog.m29917d("VideoGLMultiGenerate", "initTextureRender");
        this.f42281h = new C12921c(false);
        this.f42281h.m27917b();
        for (int i = 0; i < this.f42274a.size(); i++) {
            C12396a aVar = this.f42274a.get(i);
            aVar.f42294f = new C12921c(true);
            aVar.f42294f.m27917b();
            aVar.f42296h = new SurfaceTexture(aVar.f42294f.m27924a());
            aVar.f42297i = new Surface(aVar.f42296h);
            aVar.f42296h.setOnFrameAvailableListener(aVar.f42300l);
            if (aVar.f42295g != null) {
                aVar.f42295g.mo28944a(aVar.f42297i);
            }
            if (i == this.f42274a.size() - 1) {
                this.f42283j = true;
            }
        }
        AbstractC12650o oVar = this.f42282i;
        if (oVar != null) {
            oVar.mo28534a(this.f42280g.m30074d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m30201d() {
        TXCLog.m29917d("VideoGLMultiGenerate", "destroyTextureRender");
        this.f42283j = false;
        for (int i = 0; i < this.f42274a.size(); i++) {
            C12396a aVar = this.f42274a.get(i);
            if (aVar.f42294f != null) {
                aVar.f42294f.m27915c();
                aVar.f42294f = null;
                if (aVar.f42296h != null) {
                    aVar.f42296h.setOnFrameAvailableListener(null);
                    aVar.f42296h.release();
                    aVar.f42296h = null;
                }
                if (aVar.f42297i != null) {
                    aVar.f42297i.release();
                    aVar.f42297i = null;
                }
                aVar.f42296h = null;
                aVar.f42299k = null;
                aVar.f42298j = false;
                aVar.f42291c = new float[16];
            }
        }
        C12921c cVar = this.f42281h;
        if (cVar != null) {
            cVar.m27915c();
        }
        this.f42281h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m30199e() {
        TXCLog.m29917d("VideoGLMultiGenerate", "initEGL");
        this.f42280g = C12418c.m30077a(null, null, null, this.f42278e, this.f42279f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m30198f() {
        TXCLog.m29917d("VideoGLMultiGenerate", "destroyEGL");
        for (int i = 0; i < this.f42274a.size(); i++) {
            C12396a aVar = this.f42274a.get(i);
            if (aVar.f42295g != null) {
                aVar.f42295g.mo28942b(aVar.f42297i);
            }
        }
        C12418c cVar = this.f42280g;
        if (cVar != null) {
            cVar.m30076b();
            this.f42280g = null;
        }
    }

    /* renamed from: a */
    public synchronized void m30210a(final C12586e eVar, final int i) {
        if (!(this.f42274a == null || this.f42274a.size() == 0 || i >= this.f42274a.size())) {
            if (this.f42276c != null) {
                this.f42276c.post(new Runnable() { // from class: com.tencent.liteav.b.i.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C12392i.this.m30204b(eVar, i);
                    }
                });
            }
            return;
        }
        TXCLog.m29916e("VideoGLMultiGenerate", "setListener, mVideoGLInfoList is empty or mIndex is larger than size");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m30204b(C12586e eVar, int i) {
        if (!this.f42283j) {
            return false;
        }
        C12396a aVar = this.f42274a.get(i);
        TXCLog.m29917d("VideoGLMultiGenerate", "onDrawFrame, mTextureAvailable = " + aVar.f42298j + ", mIndex = " + i);
        if (eVar.m29311p() || eVar.m29309r()) {
            if (aVar.f42295g != null) {
                if (eVar.m29302y() == 0) {
                    aVar.f42295g.mo28945a(eVar.m29303x(), aVar.f42291c, eVar);
                } else {
                    aVar.f42295g.mo28945a(aVar.f42294f.m27924a(), aVar.f42291c, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (aVar.f42298j) {
                boolean z = aVar.f42298j;
                aVar.f42298j = false;
                GLES20.glViewport(0, 0, aVar.f42292d, aVar.f42293e);
                if (!z) {
                    return true;
                }
                try {
                    if (aVar.f42296h != null) {
                        aVar.f42296h.updateTexImage();
                        aVar.f42296h.getTransformMatrix(aVar.f42291c);
                    }
                } catch (Exception unused) {
                }
                if (aVar.f42295g == null) {
                    C12921c cVar = this.f42281h;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.m27920a(aVar.f42296h);
                    return true;
                } else if (eVar.m29302y() == 0) {
                    aVar.f42295g.mo28945a(eVar.m29303x(), aVar.f42291c, eVar);
                    return true;
                } else {
                    aVar.f42295g.mo28945a(aVar.f42294f.m27924a(), aVar.f42291c, eVar);
                    return true;
                }
            } else {
                aVar.f42299k = eVar;
                return false;
            }
        }
    }
}
