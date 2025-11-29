package com.tencent.liteav.p374e;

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

/* renamed from: com.tencent.liteav.e.ab */
/* loaded from: classes5.dex */
public class C12603ab {

    /* renamed from: a */
    private final Context f43511a;

    /* renamed from: d */
    private AbstractC12648m f43514d;

    /* renamed from: e */
    private FrameLayout f43515e;

    /* renamed from: f */
    private TextureView f43516f;

    /* renamed from: g */
    private int f43517g;

    /* renamed from: h */
    private int f43518h;

    /* renamed from: k */
    private C12921c f43521k;

    /* renamed from: l */
    private C12921c f43522l;

    /* renamed from: m */
    private SurfaceTexture f43523m;

    /* renamed from: n */
    private SurfaceTexture f43524n;

    /* renamed from: o */
    private Surface f43525o;

    /* renamed from: p */
    private boolean f43526p;

    /* renamed from: q */
    private C12586e f43527q;

    /* renamed from: r */
    private boolean f43528r;

    /* renamed from: s */
    private boolean f43529s;

    /* renamed from: t */
    private TextureView.SurfaceTextureListener f43530t = new TextureView.SurfaceTextureListener() { // from class: com.tencent.liteav.e.ab.1
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            TXCLog.m29917d("VideoGLRender", "onSurfaceTextureAvailable surface:" + surfaceTexture + ",width:" + i + ",height:" + i2 + ", mSaveSurfaceTexture = " + C12603ab.this.f43524n);
            C12603ab.this.f43517g = i;
            C12603ab.this.f43518h = i2;
            if (C12603ab.this.f43524n == null) {
                C12603ab.this.f43524n = surfaceTexture;
                C12603ab.this.m29245a(surfaceTexture);
            } else if (Build.VERSION.SDK_INT >= 16) {
                C12603ab.this.f43516f.setSurfaceTexture(C12603ab.this.f43524n);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            TXCLog.m29917d("VideoGLRender", "wonSurfaceTextureSizeChanged surface:" + surfaceTexture + ",width:" + i + ",height:" + i2);
            C12603ab.this.f43517g = i;
            C12603ab.this.f43518h = i2;
            if (C12603ab.this.f43514d != null) {
                C12603ab.this.f43514d.mo28946a(i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            TXCLog.m29917d("VideoGLRender", "onSurfaceTextureDestroyed surface:" + surfaceTexture);
            if (!C12603ab.this.f43528r) {
                C12603ab.this.f43524n = null;
                C12603ab.this.m29227b(false);
            }
            return false;
        }
    };

    /* renamed from: u */
    private SurfaceTexture.OnFrameAvailableListener f43531u = new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.e.ab.4
        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            synchronized (this) {
                C12603ab.this.f43526p = true;
            }
        }
    };

    /* renamed from: b */
    private float[] f43512b = new float[16];

    /* renamed from: c */
    private C12683d f43513c = new C12683d();

    /* renamed from: j */
    private HandlerThread f43520j = new HandlerThread("VideoGLRender");

    /* renamed from: i */
    private Handler f43519i = new Handler(this.f43520j.getLooper());

    public C12603ab(Context context) {
        this.f43511a = context;
        this.f43520j.start();
    }

    /* renamed from: a */
    public void m29236a(AbstractC12648m mVar) {
        this.f43514d = mVar;
    }

    /* renamed from: a */
    public void m29235a(C12757a.C12763f fVar) {
        FrameLayout frameLayout = this.f43515e;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = fVar.f44366a;
        if (frameLayout2 == null) {
            TXCLog.m29913w("VideoGLRender", "initWithPreview param.videoView is NULL!!!");
            return;
        }
        FrameLayout frameLayout3 = this.f43515e;
        if (frameLayout3 == null || !frameLayout2.equals(frameLayout3)) {
            this.f43516f = new TextureView(this.f43511a);
            this.f43516f.setSurfaceTextureListener(this.f43530t);
        }
        this.f43515e = frameLayout2;
        this.f43515e.addView(this.f43516f);
    }

    /* renamed from: a */
    public int m29247a() {
        return this.f43517g;
    }

    /* renamed from: b */
    public int m29233b() {
        return this.f43518h;
    }

    /* renamed from: c */
    public void m29226c() {
        this.f43528r = true;
    }

    /* renamed from: d */
    public void m29223d() {
        this.f43528r = false;
    }

    /* renamed from: e */
    public void m29221e() {
        this.f43528r = false;
        m29227b(true);
        TextureView textureView = this.f43516f;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.f43516f = null;
        }
        FrameLayout frameLayout = this.f43515e;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f43515e = null;
        }
        if (this.f43514d != null) {
            this.f43514d = null;
        }
        this.f43530t = null;
        this.f43531u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29245a(final SurfaceTexture surfaceTexture) {
        Handler handler = this.f43519i;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.ab.2
                @Override // java.lang.Runnable
                public void run() {
                    C12603ab.this.f43513c.m28881a(surfaceTexture);
                    C12603ab.this.m29219f();
                    if (C12603ab.this.f43514d != null) {
                        C12603ab.this.f43514d.mo28944a(C12603ab.this.f43525o);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29227b(final boolean z) {
        Handler handler = this.f43519i;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.ab.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C12603ab.this.f43519i != null) {
                            if (C12603ab.this.f43514d != null) {
                                C12603ab.this.f43514d.mo28942b(C12603ab.this.f43525o);
                            }
                            C12603ab.this.m29217g();
                            C12603ab.this.f43513c.m28882a();
                            if (z) {
                                C12603ab.this.f43519i = null;
                                if (C12603ab.this.f43520j != null) {
                                    C12603ab.this.f43520j.quit();
                                    C12603ab.this.f43520j = null;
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
    /* renamed from: f */
    public void m29219f() {
        this.f43521k = new C12921c(true);
        this.f43521k.m27917b();
        this.f43522l = new C12921c(false);
        this.f43522l.m27917b();
        this.f43523m = new SurfaceTexture(this.f43521k.m27924a());
        this.f43525o = new Surface(this.f43523m);
        this.f43523m.setOnFrameAvailableListener(this.f43531u);
        this.f43529s = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m29217g() {
        this.f43529s = false;
        C12921c cVar = this.f43521k;
        if (cVar != null) {
            cVar.m27915c();
        }
        this.f43521k = null;
        C12921c cVar2 = this.f43522l;
        if (cVar2 != null) {
            cVar2.m27915c();
        }
        this.f43522l = null;
        SurfaceTexture surfaceTexture = this.f43523m;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.f43523m.release();
            this.f43523m = null;
        }
        Surface surface = this.f43525o;
        if (surface != null) {
            surface.release();
            this.f43525o = null;
        }
    }

    /* renamed from: a */
    public void m29246a(int i, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
        C12921c cVar = this.f43522l;
        if (cVar != null) {
            cVar.m27921a(i, false, 0);
        }
    }

    /* renamed from: a */
    public void m29244a(final C12586e eVar) {
        Handler handler = this.f43519i;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.ab.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C12603ab.this.m29225c(eVar)) {
                        C12603ab.this.f43513c.m28879b();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m29234a(final boolean z) {
        Handler handler = this.f43519i;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.ab.6
                @Override // java.lang.Runnable
                public void run() {
                    if (C12603ab.this.f43514d != null) {
                        C12603ab.this.f43514d.mo28943a(z);
                        C12603ab.this.f43513c.m28879b();
                    }
                }
            });
        }
    }

    /* renamed from: b */
    public void m29232b(final C12586e eVar) {
        Handler handler = this.f43519i;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.e.ab.7
                @Override // java.lang.Runnable
                public void run() {
                    C12603ab.this.f43526p = true;
                    C12603ab.this.m29225c(eVar);
                    C12603ab.this.f43513c.m28879b();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m29225c(C12586e eVar) {
        if (!this.f43529s) {
            return false;
        }
        if (eVar.m29311p()) {
            TXCLog.m29917d("VideoGLRender", "onDrawFrame, frame isEndFrame");
            if (this.f43514d != null) {
                if (eVar.m29302y() == 0) {
                    this.f43514d.mo28945a(eVar.m29303x(), this.f43512b, eVar);
                } else {
                    this.f43514d.mo28945a(this.f43521k.m27924a(), this.f43512b, eVar);
                }
            }
            return false;
        }
        this.f43527q = eVar;
        synchronized (this) {
            if (!this.f43526p) {
                return false;
            }
            boolean z = this.f43526p;
            this.f43526p = false;
            GLES20.glViewport(0, 0, this.f43517g, this.f43518h);
            if (!z) {
                return true;
            }
            SurfaceTexture surfaceTexture = this.f43523m;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
                this.f43523m.getTransformMatrix(this.f43512b);
            }
            if (this.f43514d == null) {
                C12921c cVar = this.f43522l;
                if (cVar == null) {
                    return true;
                }
                cVar.m27920a(this.f43523m);
                return true;
            } else if (eVar.m29302y() == 0) {
                this.f43514d.mo28945a(eVar.m29303x(), this.f43512b, eVar);
                return true;
            } else {
                this.f43514d.mo28945a(this.f43521k.m27924a(), this.f43512b, eVar);
                return true;
            }
        }
    }
}
