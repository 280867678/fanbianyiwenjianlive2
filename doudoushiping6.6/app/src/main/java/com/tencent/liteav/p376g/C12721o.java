package com.tencent.liteav.p376g;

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
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p375f.C12683d;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.renderer.C12921c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.g.o */
/* loaded from: classes5.dex */
public class C12721o {

    /* renamed from: a */
    private Context f44165a;

    /* renamed from: c */
    private AbstractC12702d f44167c;

    /* renamed from: d */
    private FrameLayout f44168d;

    /* renamed from: e */
    private TextureView f44169e;

    /* renamed from: f */
    private int f44170f;

    /* renamed from: g */
    private int f44171g;

    /* renamed from: j */
    private C12921c f44174j;

    /* renamed from: k */
    private SurfaceTexture f44175k;

    /* renamed from: l */
    private boolean f44176l;

    /* renamed from: m */
    private boolean f44177m;

    /* renamed from: o */
    private TextureView.SurfaceTextureListener f44179o = new TextureView.SurfaceTextureListener() { // from class: com.tencent.liteav.g.o.1
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            TXCLog.m29917d("VideoJoinGLRender", "onSurfaceTextureAvailable surface:" + surfaceTexture + ",width:" + i + ",height:" + i2 + ", mSaveSurfaceTexture = " + C12721o.this.f44175k);
            C12721o.this.f44170f = i;
            C12721o.this.f44171g = i2;
            if (C12721o.this.f44175k == null) {
                C12721o.this.f44175k = surfaceTexture;
                C12721o.this.m28590a(surfaceTexture);
            } else if (Build.VERSION.SDK_INT >= 16) {
                C12721o.this.f44169e.setSurfaceTexture(C12721o.this.f44175k);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            TXCLog.m29917d("VideoJoinGLRender", "onSurfaceTextureSizeChanged surface:" + surfaceTexture + ",width:" + i + ",height:" + i2);
            C12721o.this.f44170f = i;
            C12721o.this.f44171g = i2;
            if (C12721o.this.f44167c != null) {
                C12721o.this.f44167c.mo28494a(i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            TXCLog.m29917d("VideoJoinGLRender", "onSurfaceTextureDestroyed surface:" + surfaceTexture);
            if (!C12721o.this.f44176l) {
                C12721o.this.f44175k = null;
                C12721o.this.m28579a(false);
            }
            return false;
        }
    };

    /* renamed from: n */
    private ArrayList<Surface> f44178n = new ArrayList<>();

    /* renamed from: b */
    private C12683d f44166b = new C12683d();

    /* renamed from: i */
    private HandlerThread f44173i = new HandlerThread("VideoJoinGLRender");

    /* renamed from: h */
    private Handler f44172h = new Handler(this.f44173i.getLooper());

    public C12721o(Context context) {
        this.f44165a = context;
        this.f44173i.start();
    }

    /* renamed from: a */
    public void m28588a(AbstractC12702d dVar) {
        this.f44167c = dVar;
    }

    /* renamed from: a */
    public void m28580a(C12757a.C12763f fVar) {
        FrameLayout frameLayout = this.f44168d;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = fVar.f44366a;
        if (frameLayout2 == null) {
            TXCLog.m29913w("VideoJoinGLRender", "initWithPreview param.videoView is NULL!!!");
            return;
        }
        FrameLayout frameLayout3 = this.f44168d;
        if (frameLayout3 == null || !frameLayout2.equals(frameLayout3)) {
            this.f44169e = new TextureView(this.f44165a);
            this.f44169e.setSurfaceTextureListener(this.f44179o);
        }
        this.f44168d = frameLayout2;
        this.f44168d.addView(this.f44169e);
    }

    /* renamed from: a */
    public int m28592a() {
        return this.f44170f;
    }

    /* renamed from: b */
    public int m28578b() {
        return this.f44171g;
    }

    /* renamed from: c */
    public void m28573c() {
        this.f44176l = true;
    }

    /* renamed from: d */
    public void m28571d() {
        this.f44176l = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28590a(final SurfaceTexture surfaceTexture) {
        Handler handler = this.f44172h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.o.2
                @Override // java.lang.Runnable
                public void run() {
                    C12721o.this.f44166b.m28881a(surfaceTexture);
                    C12721o.this.m28569e();
                    if (C12721o.this.f44167c != null) {
                        C12721o.this.f44167c.mo28492a(C12721o.this.f44178n);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28579a(final boolean z) {
        Handler handler = this.f44172h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.o.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C12721o.this.f44172h != null) {
                            if (C12721o.this.f44167c != null) {
                                C12721o.this.f44167c.mo28491b(C12721o.this.f44178n);
                            }
                            C12721o.this.m28567f();
                            C12721o.this.f44166b.m28882a();
                            if (z) {
                                C12721o.this.f44172h = null;
                                if (C12721o.this.f44173i != null) {
                                    C12721o.this.f44173i.quit();
                                    C12721o.this.f44173i = null;
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m28569e() {
        TXCLog.m29915i("VideoJoinGLRender", "initTextureRender");
        this.f44174j = new C12921c(false);
        this.f44174j.m27917b();
        List<C12707i> c = C12750t.m28482a().m28479c();
        for (int i = 0; i < c.size(); i++) {
            final C12707i iVar = c.get(i);
            final C12709k kVar = new C12709k();
            kVar.f44095e = new float[16];
            kVar.f44091a = new C12921c(true);
            kVar.f44091a.m27917b();
            kVar.f44092b = new SurfaceTexture(kVar.f44091a.m27924a());
            kVar.f44093c = new Surface(kVar.f44092b);
            kVar.f44092b.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.g.o.4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                    C12709k kVar2 = kVar;
                    kVar2.f44094d = true;
                    if (kVar2.f44096f != null && C12721o.this.m28577b(kVar.f44096f, iVar)) {
                        kVar.f44096f = null;
                        C12721o.this.f44166b.m28879b();
                    }
                }
            });
            iVar.f44078b = kVar;
            this.f44178n.add(kVar.f44093c);
        }
        this.f44177m = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m28567f() {
        TXCLog.m29915i("VideoJoinGLRender", "destroyTextureRender");
        this.f44177m = false;
        List<C12707i> c = C12750t.m28482a().m28479c();
        for (int i = 0; i < c.size(); i++) {
            C12709k kVar = c.get(i).f44078b;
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
        C12921c cVar = this.f44174j;
        if (cVar != null) {
            cVar.m27915c();
        }
        this.f44174j = null;
    }

    /* renamed from: a */
    public void m28591a(int i, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
        C12921c cVar = this.f44174j;
        if (cVar != null) {
            cVar.m27921a(i, false, 0);
        }
    }

    /* renamed from: a */
    public void m28589a(final C12586e eVar, final C12707i iVar) {
        Handler handler = this.f44172h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.o.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C12721o.this.m28577b(eVar, iVar)) {
                        C12721o.this.f44166b.m28879b();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m28577b(C12586e eVar, C12707i iVar) {
        if (!this.f44177m) {
            return false;
        }
        C12709k kVar = iVar.f44078b;
        if (eVar.m29311p()) {
            TXCLog.m29917d("VideoJoinGLRender", "onDrawFrame, frame isEndFrame");
            if (this.f44167c != null) {
                if (eVar.m29302y() == 0) {
                    this.f44167c.mo28493a(eVar.m29303x(), kVar.f44095e, eVar);
                } else {
                    this.f44167c.mo28493a(kVar.f44091a.m27924a(), kVar.f44095e, eVar);
                }
            }
            return false;
        }
        synchronized (this) {
            if (kVar.f44094d) {
                boolean z = kVar.f44094d;
                kVar.f44094d = false;
                GLES20.glViewport(0, 0, this.f44170f, this.f44171g);
                if (!z) {
                    return true;
                }
                if (kVar.f44092b != null) {
                    kVar.f44092b.updateTexImage();
                    kVar.f44092b.getTransformMatrix(kVar.f44095e);
                }
                if (this.f44167c == null) {
                    C12921c cVar = this.f44174j;
                    if (cVar == null) {
                        return true;
                    }
                    cVar.m27920a(kVar.f44092b);
                    return true;
                } else if (eVar.m29302y() == 0) {
                    this.f44167c.mo28493a(eVar.m29303x(), kVar.f44095e, eVar);
                    return true;
                } else {
                    this.f44167c.mo28493a(kVar.f44091a.m27924a(), kVar.f44095e, eVar);
                    return true;
                }
            } else {
                kVar.f44096f = eVar;
                return false;
            }
        }
    }
}
