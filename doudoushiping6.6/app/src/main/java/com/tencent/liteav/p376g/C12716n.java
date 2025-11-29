package com.tencent.liteav.p376g;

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
import com.tencent.liteav.p374e.AbstractC12650o;
import com.tencent.liteav.renderer.C12921c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.g.n */
/* loaded from: classes5.dex */
public class C12716n {

    /* renamed from: e */
    private int f44149e;

    /* renamed from: f */
    private int f44150f;

    /* renamed from: g */
    private C12418c f44151g;

    /* renamed from: h */
    private C12921c f44152h;

    /* renamed from: i */
    private AbstractC12650o f44153i;

    /* renamed from: j */
    private AbstractC12702d f44154j;

    /* renamed from: k */
    private boolean f44155k;

    /* renamed from: l */
    private C12708j f44156l;

    /* renamed from: a */
    private final String f44145a = "VideoJoinGLGenerate";

    /* renamed from: b */
    private ArrayList<Surface> f44146b = new ArrayList<>();

    /* renamed from: d */
    private HandlerThread f44148d = new HandlerThread("VideoJoinGLGenerate");

    /* renamed from: c */
    private Handler f44147c = new Handler(this.f44148d.getLooper());

    public C12716n() {
        this.f44148d.start();
    }

    /* renamed from: a */
    public void m28607a(C12588g gVar) {
        this.f44149e = gVar.f43455a;
        this.f44150f = gVar.f43456b;
    }

    /* renamed from: a */
    public void m28604a(C12708j jVar) {
        this.f44156l = jVar;
    }

    /* renamed from: a */
    public void m28605a(AbstractC12702d dVar) {
        this.f44154j = dVar;
    }

    /* renamed from: a */
    public void m28606a(AbstractC12650o oVar) {
        this.f44153i = oVar;
    }

    /* renamed from: a */
    public void m28609a() {
        TXCLog.m29917d("VideoJoinGLGenerate", C6639b.f21503L);
        Handler handler = this.f44147c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.n.1
                @Override // java.lang.Runnable
                public void run() {
                    C12716n.this.m28594e();
                    C12716n.this.m28598c();
                }
            });
        }
    }

    /* renamed from: b */
    public void m28601b() {
        TXCLog.m29917d("VideoJoinGLGenerate", "stop");
        Handler handler = this.f44147c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.n.2
                @Override // java.lang.Runnable
                public void run() {
                    C12716n.this.m28596d();
                    C12716n.this.m28593f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m28598c() {
        TXCLog.m29917d("VideoJoinGLGenerate", "initTextureRender");
        this.f44152h = new C12921c(false);
        this.f44152h.m27917b();
        List<C12707i> a = this.f44156l.m28682a();
        for (int i = 0; i < a.size(); i++) {
            final C12707i iVar = a.get(i);
            final C12709k kVar = new C12709k();
            kVar.f44095e = new float[16];
            kVar.f44091a = new C12921c(true);
            kVar.f44091a.m27917b();
            kVar.f44092b = new SurfaceTexture(kVar.f44091a.m27924a());
            kVar.f44093c = new Surface(kVar.f44092b);
            kVar.f44092b.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.g.n.3
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                    C12709k kVar2 = kVar;
                    kVar2.f44094d = true;
                    if (kVar2.f44096f != null) {
                        C12716n.this.m28600b(kVar.f44096f, iVar);
                        kVar.f44096f = null;
                    }
                }
            });
            iVar.f44078b = kVar;
            this.f44146b.add(kVar.f44093c);
        }
        this.f44155k = true;
        AbstractC12702d dVar = this.f44154j;
        if (dVar != null) {
            dVar.mo28492a(this.f44146b);
        }
        AbstractC12650o oVar = this.f44153i;
        if (oVar != null) {
            oVar.mo28534a(this.f44151g.m30074d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m28596d() {
        TXCLog.m29915i("VideoJoinGLGenerate", "destroyTextureRender mVideoExtractListConfig:" + this.f44156l);
        this.f44155k = false;
        C12708j jVar = this.f44156l;
        if (jVar != null) {
            List<C12707i> a = jVar.m28682a();
            for (int i = 0; i < a.size(); i++) {
                C12709k kVar = a.get(i).f44078b;
                if (kVar.f44091a != null) {
                    kVar.f44091a.m27915c();
                }
                kVar.f44091a = null;
                if (kVar.f44092b != null) {
                    kVar.f44092b.setOnFrameAvailableListener(null);
                    kVar.f44092b.release();
                }
                kVar.f44092b = null;
                if (kVar.f44093c != null) {
                    kVar.f44093c.release();
                }
                kVar.f44093c = null;
            }
        }
        C12921c cVar = this.f44152h;
        if (cVar != null) {
            cVar.m27915c();
        }
        this.f44152h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m28594e() {
        TXCLog.m29917d("VideoJoinGLGenerate", "initEGL");
        this.f44151g = C12418c.m30077a(null, null, null, this.f44149e, this.f44150f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m28593f() {
        TXCLog.m29917d("VideoJoinGLGenerate", "destroyEGL");
        AbstractC12702d dVar = this.f44154j;
        if (dVar != null) {
            dVar.mo28491b(this.f44146b);
        }
        C12418c cVar = this.f44151g;
        if (cVar != null) {
            cVar.m30076b();
            this.f44151g = null;
        }
    }

    /* renamed from: a */
    public synchronized void m28608a(final C12586e eVar, final C12707i iVar) {
        if (this.f44147c != null) {
            this.f44147c.post(new Runnable() { // from class: com.tencent.liteav.g.n.4
                @Override // java.lang.Runnable
                public void run() {
                    C12716n.this.m28600b(eVar, iVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m28600b(C12586e eVar, C12707i iVar) {
        if (!this.f44155k) {
            return false;
        }
        C12709k kVar = iVar.f44078b;
        if (eVar.m29311p()) {
            if (this.f44154j != null) {
                if (eVar.m29302y() == 0) {
                    this.f44154j.mo28493a(eVar.m29303x(), kVar.f44095e, eVar);
                } else {
                    this.f44154j.mo28493a(kVar.f44091a.m27924a(), kVar.f44095e, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (kVar.f44094d) {
                boolean z = kVar.f44094d;
                kVar.f44094d = false;
                GLES20.glViewport(0, 0, this.f44149e, this.f44150f);
                if (!z) {
                    return true;
                }
                try {
                    if (kVar.f44092b != null) {
                        kVar.f44092b.updateTexImage();
                        kVar.f44092b.getTransformMatrix(kVar.f44095e);
                    }
                } catch (Exception unused) {
                }
                if (this.f44154j == null) {
                    C12921c cVar = this.f44152h;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.m27920a(kVar.f44092b);
                    return true;
                } else if (eVar.m29302y() == 0) {
                    this.f44154j.mo28493a(eVar.m29303x(), kVar.f44095e, eVar);
                    return true;
                } else {
                    this.f44154j.mo28493a(kVar.f44091a.m27924a(), kVar.f44095e, eVar);
                    return true;
                }
            } else {
                kVar.f44096f = eVar;
                return false;
            }
        }
    }
}
