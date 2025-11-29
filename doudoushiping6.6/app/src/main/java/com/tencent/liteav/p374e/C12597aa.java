package com.tencent.liteav.p374e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12418c;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.renderer.C12921c;

/* renamed from: com.tencent.liteav.e.aa */
/* loaded from: classes5.dex */
public class C12597aa {

    /* renamed from: e */
    private int f43491e;

    /* renamed from: f */
    private int f43492f;

    /* renamed from: g */
    private C12418c f43493g;

    /* renamed from: h */
    private C12921c f43494h;

    /* renamed from: i */
    private C12921c f43495i;

    /* renamed from: j */
    private AbstractC12650o f43496j;

    /* renamed from: k */
    private AbstractC12648m f43497k;

    /* renamed from: l */
    private SurfaceTexture f43498l;

    /* renamed from: m */
    private Surface f43499m;

    /* renamed from: n */
    private boolean f43500n;

    /* renamed from: o */
    private boolean f43501o;

    /* renamed from: p */
    private C12586e f43502p;

    /* renamed from: a */
    private final String f43487a = "VideoGLGenerate";

    /* renamed from: q */
    private SurfaceTexture.OnFrameAvailableListener f43503q = new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.e.aa.3
        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            C12597aa.this.f43500n = true;
            if (C12597aa.this.f43502p != null) {
                C12597aa aaVar = C12597aa.this;
                aaVar.m29255c(aaVar.f43502p);
                C12597aa.this.f43502p = null;
            }
        }
    };

    /* renamed from: b */
    private float[] f43488b = new float[16];

    /* renamed from: d */
    private HandlerThread f43490d = new HandlerThread("VideoGLGenerate");

    /* renamed from: c */
    private Handler f43489c = new Handler(this.f43490d.getLooper());

    public C12597aa() {
        this.f43490d.start();
    }

    /* renamed from: a */
    public void m29266a(C12588g gVar) {
        this.f43491e = gVar.f43455a;
        this.f43492f = gVar.f43456b;
    }

    /* renamed from: a */
    public void m29262a(AbstractC12648m mVar) {
        this.f43497k = mVar;
    }

    /* renamed from: a */
    public void m29261a(AbstractC12650o oVar) {
        this.f43496j = oVar;
    }

    /* renamed from: a */
    public void m29268a() {
        TXCLog.m29917d("VideoGLGenerate", C6639b.f21503L);
        Handler handler = this.f43489c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.aa.1
                @Override // java.lang.Runnable
                public void run() {
                    C12597aa.this.m29249f();
                    C12597aa.this.m29253d();
                }
            });
        }
    }

    /* renamed from: b */
    public void m29260b() {
        TXCLog.m29917d("VideoGLGenerate", "stop");
        Handler handler = this.f43489c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.aa.2
                @Override // java.lang.Runnable
                public void run() {
                    C12597aa.this.m29251e();
                    C12597aa.this.m29248g();
                }
            });
        }
    }

    /* renamed from: c */
    public void m29256c() {
        if (this.f43489c != null) {
            if (this.f43490d != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f43490d.quitSafely();
                } else {
                    this.f43490d.quit();
                }
                this.f43490d = null;
            }
            this.f43497k = null;
            this.f43496j = null;
            this.f43503q = null;
            this.f43489c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m29253d() {
        TXCLog.m29917d("VideoGLGenerate", "initTextureRender");
        this.f43494h = new C12921c(true);
        this.f43494h.m27917b();
        this.f43495i = new C12921c(false);
        this.f43495i.m27917b();
        this.f43498l = new SurfaceTexture(this.f43494h.m27924a());
        this.f43499m = new Surface(this.f43498l);
        this.f43498l.setOnFrameAvailableListener(this.f43503q);
        this.f43501o = true;
        AbstractC12648m mVar = this.f43497k;
        if (mVar != null) {
            mVar.mo28944a(this.f43499m);
        }
        AbstractC12650o oVar = this.f43496j;
        if (oVar != null) {
            oVar.mo28534a(this.f43493g.m30074d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m29251e() {
        TXCLog.m29917d("VideoGLGenerate", "destroyTextureRender");
        this.f43501o = false;
        C12921c cVar = this.f43494h;
        if (cVar != null) {
            cVar.m27915c();
        }
        this.f43494h = null;
        C12921c cVar2 = this.f43495i;
        if (cVar2 != null) {
            cVar2.m27915c();
        }
        this.f43495i = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m29249f() {
        TXCLog.m29917d("VideoGLGenerate", "initEGL");
        this.f43493g = C12418c.m30077a(null, null, null, this.f43491e, this.f43492f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m29248g() {
        TXCLog.m29917d("VideoGLGenerate", "destroyEGL");
        AbstractC12648m mVar = this.f43497k;
        if (mVar != null) {
            mVar.mo28942b(this.f43499m);
        }
        C12418c cVar = this.f43493g;
        if (cVar != null) {
            cVar.m30076b();
            this.f43493g = null;
        }
    }

    /* renamed from: a */
    public synchronized void m29267a(final C12586e eVar) {
        if (this.f43489c != null) {
            this.f43489c.post(new Runnable() { // from class: com.tencent.liteav.e.aa.4
                @Override // java.lang.Runnable
                public void run() {
                    C12597aa.this.m29255c(eVar);
                }
            });
        }
    }

    /* renamed from: b */
    public void m29259b(final C12586e eVar) {
        Handler handler = this.f43489c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.aa.5
                @Override // java.lang.Runnable
                public void run() {
                    C12597aa.this.f43500n = true;
                    C12597aa.this.m29255c(eVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m29255c(C12586e eVar) {
        if (!this.f43501o) {
            return false;
        }
        if (eVar.m29311p() || eVar.m29309r()) {
            if (this.f43497k != null) {
                if (eVar.m29302y() == 0) {
                    this.f43497k.mo28945a(eVar.m29303x(), this.f43488b, eVar);
                } else {
                    this.f43497k.mo28945a(this.f43494h.m27924a(), this.f43488b, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (this.f43500n) {
                boolean z = this.f43500n;
                this.f43500n = false;
                GLES20.glViewport(0, 0, this.f43491e, this.f43492f);
                if (!z) {
                    return true;
                }
                try {
                    if (this.f43498l != null) {
                        this.f43498l.updateTexImage();
                        this.f43498l.getTransformMatrix(this.f43488b);
                    }
                } catch (Exception unused) {
                }
                if (this.f43497k == null) {
                    C12921c cVar = this.f43495i;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.m27920a(this.f43498l);
                    return true;
                } else if (eVar.m29302y() == 0) {
                    this.f43497k.mo28945a(eVar.m29303x(), this.f43488b, eVar);
                    return true;
                } else {
                    this.f43497k.mo28945a(this.f43494h.m27924a(), this.f43488b, eVar);
                    return true;
                }
            } else {
                this.f43502p = eVar;
                return false;
            }
        }
    }
}
