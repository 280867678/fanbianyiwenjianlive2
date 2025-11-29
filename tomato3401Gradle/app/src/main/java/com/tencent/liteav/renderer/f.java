package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.e.d;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.basic.util.b;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCVideoRender.java */
/* loaded from: classes3.dex */
public class f extends com.tencent.liteav.basic.module.a implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    private static final float[] f1416a = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: b  reason: collision with root package name */
    private SurfaceTexture f1417b;
    protected TextureView c;
    protected e d;
    protected g l;
    WeakReference<com.tencent.liteav.basic.d.a> m;
    private long n;
    private d p;
    private i q;
    private Surface r;
    private int t;
    private int[] u;
    protected int e = 0;
    protected int f = 0;
    protected int g = 0;
    protected int h = 0;
    private int o = 800;
    private int s = 0;
    protected volatile int i = -1;
    protected int j = 0;
    protected int k = 0;
    private boolean w = false;
    private a x = new a();
    private boolean v = false;

    /* compiled from: TXCVideoRender.java */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f1420a;

        /* renamed from: b  reason: collision with root package name */
        public long f1421b;
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public int k;
        public int l;
    }

    public SurfaceTexture a() {
        return null;
    }

    protected void a(SurfaceTexture surfaceTexture) {
    }

    protected void b(SurfaceTexture surfaceTexture) {
    }

    protected void g() {
    }

    protected void h() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o() {
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void a(long j) {
        this.n = j;
    }

    public void a(int i) {
        if (i > 0) {
            this.o = i;
        }
    }

    public void a(g gVar) {
        this.l = gVar;
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        this.m = new WeakReference<>(aVar);
    }

    public void a(TextureView textureView) {
        b(textureView);
    }

    public void a(Surface surface) {
        b(surface);
    }

    public void a(long j, int i, int i2) {
        a(i, i2);
        b();
    }

    public void a(SurfaceTexture surfaceTexture, int i, int i2) {
        a(i, i2);
        b();
    }

    public void a(int i, int i2, int i3, boolean z, int i4) {
        a(i2, i3);
    }

    public void i() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.w = true;
        } else {
            this.w = false;
        }
        this.v = false;
        r();
    }

    public void j() {
        this.v = false;
        this.w = false;
        this.u = null;
        if (this.i == 1) {
            this.i = -1;
            h();
            synchronized (this) {
                if (this.p != null) {
                    this.p.a();
                    this.p = null;
                }
            }
        }
    }

    public void b(int i, int i2) {
        a(i, i2);
    }

    public void b(int i) {
        this.t = i;
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    public void c(int i) {
        this.s = i;
        e eVar = this.d;
        if (eVar != null) {
            eVar.c(i);
        }
    }

    public int k() {
        TextureView textureView = this.c;
        if (textureView != null) {
            return textureView.getWidth();
        }
        if (this.r != null) {
            return this.j;
        }
        return 0;
    }

    public int l() {
        TextureView textureView = this.c;
        if (textureView != null) {
            return textureView.getHeight();
        }
        if (this.r != null) {
            return this.k;
        }
        return 0;
    }

    public int m() {
        return this.g;
    }

    public int n() {
        return this.h;
    }

    private void b(TextureView textureView) {
        TextureView textureView2;
        boolean z = false;
        this.i = 0;
        if ((this.c == null && textureView != null) || ((textureView2 = this.c) != null && !textureView2.equals(textureView))) {
            z = true;
        }
        TXCLog.w("TXCVideoRender", "play:vrender: set video view @old=" + this.c + ",new=" + textureView);
        if (z) {
            TextureView textureView3 = this.c;
            if (textureView3 != null && this.f1417b == null) {
                b(textureView3.getSurfaceTexture());
            }
            this.c = textureView;
            TextureView textureView4 = this.c;
            if (textureView4 != null) {
                this.e = textureView4.getWidth();
                this.f = this.c.getHeight();
                this.d = new e(this.c);
                this.d.b(this.g, this.h);
                this.d.a(this.e, this.f);
                this.c.setSurfaceTextureListener(this);
                if (this.f1417b != null) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                        SurfaceTexture surfaceTexture2 = this.f1417b;
                        if (surfaceTexture != surfaceTexture2) {
                            this.c.setSurfaceTexture(surfaceTexture2);
                        }
                    }
                } else if (this.c.isAvailable()) {
                    a(this.c.getSurfaceTexture());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, int i2) {
        if (this.g != i || this.h != i2) {
            if (this.g != i || this.h != i2) {
                this.g = i;
                this.h = i2;
                e eVar = this.d;
                if (eVar != null) {
                    eVar.b(this.g, this.h);
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        TXCLog.w("TXCVideoRender", "play:vrender: texture available @" + surfaceTexture);
        this.e = i;
        this.f = i2;
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(this.e, this.f);
        }
        if (this.f1417b != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                SurfaceTexture surfaceTexture2 = this.c.getSurfaceTexture();
                SurfaceTexture surfaceTexture3 = this.f1417b;
                if (surfaceTexture2 != surfaceTexture3) {
                    this.c.setSurfaceTexture(surfaceTexture3);
                }
            }
            this.f1417b = null;
            return;
        }
        a(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        TXCLog.w("TXCVideoRender", "play:vrender: texture size change new:" + i + "," + i2 + " old:" + this.e + "," + this.f);
        this.e = i;
        this.f = i2;
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(this.e, this.f);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        try {
            TXCLog.w("TXCVideoRender", "play:vrender:  onSurfaceTextureDestroyed when need save texture : " + this.w);
            if (this.w) {
                this.f1417b = surfaceTexture;
            } else {
                this.x.f1420a = 0L;
                b(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.f1417b == null;
    }

    private void b(Surface surface) {
        TXCLog.i("TXCVideoRender", "surface-render: set surface " + surface);
        this.r = surface;
        this.i = 1;
        if (surface != null) {
            g();
            return;
        }
        synchronized (this) {
            if (this.p != null) {
                this.p.a();
                this.p = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p() {
        synchronized (this) {
            if (this.p != null) {
                this.p.a();
                this.p = null;
            }
        }
        i iVar = this.q;
        if (iVar != null) {
            iVar.c();
            this.q = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(EGLContext eGLContext, int i, float[] fArr, boolean z) {
        if (this.i == 1) {
            int[] a2 = a(i, this.g, this.h, z);
            this.u = a2;
            int i2 = a2[0];
            int i3 = a2[1];
            int i4 = a2[2];
            synchronized (this) {
                if (this.r != null) {
                    if (!(this.p == null || this.p.b() == this.r)) {
                        this.p.a();
                        this.p = null;
                    }
                    if (this.p == null && this.i == 1) {
                        this.p = new d();
                        this.p.a(eGLContext, this.r);
                    }
                    if (this.p != null && this.i == 1) {
                        this.p.a(i2, false, 0, this.j, this.k, i3, i4, false);
                    }
                } else if (this.p != null) {
                    this.p.a();
                    this.p = null;
                }
            }
        }
    }

    private int[] a(int i, int i2, int i3, boolean z) {
        i iVar = this.q;
        if (!(iVar == null || iVar.a() == z)) {
            this.q.c();
            this.q = null;
        }
        if (this.q == null) {
            this.q = new i(Boolean.valueOf(z));
            this.q.b();
        }
        if (!z) {
            this.q.a(f1416a);
        }
        int i4 = this.j;
        int i5 = this.k;
        if (this.t == 0) {
            this.q.a(i.f1422a);
        } else {
            this.q.a(i.f1423b);
        }
        this.q.b(this.s);
        this.q.b(i2, i3);
        this.q.a(i4, i5);
        return new int[]{this.q.d(i), i4, i5};
    }

    public void c(final int i, final int i2) {
        if (i != this.j || i2 != this.k) {
            if (this.p == null || this.i != 1 || this.u == null) {
                this.j = i;
                this.k = i2;
                return;
            }
            this.p.a(new Runnable() { // from class: com.tencent.liteav.renderer.f.1
                @Override // java.lang.Runnable
                public void run() {
                    f fVar = f.this;
                    fVar.j = i;
                    fVar.k = i2;
                    if (fVar.p != null) {
                        d dVar = f.this.p;
                        int i3 = f.this.u[0];
                        f fVar2 = f.this;
                        dVar.a(i3, false, 0, fVar2.j, fVar2.k, fVar2.u[1], f.this.u[2], true);
                    }
                }
            });
        }
    }

    public a q() {
        return this.x;
    }

    public void r() {
        a aVar = this.x;
        aVar.f1420a = 0L;
        aVar.f1421b = 0L;
        aVar.c = 0L;
        aVar.d = 0L;
        aVar.e = 0L;
        aVar.f = 0L;
        aVar.g = 0L;
        aVar.h = 0L;
        aVar.i = 0L;
        aVar.k = 0;
        aVar.l = 0;
        setStatusValue(6001, 0L);
        setStatusValue(6002, Double.valueOf(0.0d));
        setStatusValue(6003, 0L);
        setStatusValue(6005, 0L);
        setStatusValue(6006, 0L);
        setStatusValue(6004, 0L);
    }

    private long b(long j) {
        long timeTick = TXCTimeUtil.getTimeTick();
        if (j > timeTick) {
            return 0L;
        }
        return timeTick - j;
    }

    private void b() {
        a aVar;
        if (!this.v) {
            b.a(this.m, this.n, 2003, "渲染首个视频数据包(IDR)");
            setStatusValue(6001, Long.valueOf(TXCTimeUtil.getTimeTick()));
            this.v = true;
        }
        a aVar2 = this.x;
        aVar2.c++;
        if (aVar2.f1420a == 0) {
            aVar2.f1420a = TXCTimeUtil.getTimeTick();
        } else {
            long timeTick = TXCTimeUtil.getTimeTick() - this.x.f1420a;
            if (timeTick >= 1000) {
                setStatusValue(6002, Double.valueOf(((aVar.c - aVar.f1421b) * 1000.0d) / timeTick));
                a aVar3 = this.x;
                aVar3.f1421b = aVar3.c;
                aVar3.f1420a += timeTick;
            }
        }
        a aVar4 = this.x;
        long j = aVar4.d;
        if (j != 0) {
            aVar4.i = b(j);
            a aVar5 = this.x;
            if (aVar5.i > 500) {
                aVar5.e++;
                setStatusValue(6003, Long.valueOf(aVar5.e));
                a aVar6 = this.x;
                long j2 = aVar6.i;
                if (j2 > aVar6.h) {
                    aVar6.h = j2;
                    setStatusValue(6005, Long.valueOf(aVar6.h));
                }
                a aVar7 = this.x;
                aVar7.g += aVar7.i;
                setStatusValue(6006, Long.valueOf(aVar7.g));
                TXCLog.w("TXCVideoRender", "render frame count:" + this.x.c + " block time:" + this.x.i + "> 500");
            }
            if (this.x.i > this.o) {
                TXCLog.w("TXCVideoRender", "render frame count:" + this.x.c + " block time:" + this.x.i + "> " + this.o);
            }
            a aVar8 = this.x;
            if (aVar8.i > 1000) {
                aVar8.f++;
                setStatusValue(6004, Long.valueOf(aVar8.f));
                TXCLog.w("TXCVideoRender", "render frame count:" + this.x.c + " block time:" + this.x.i + "> 1000");
                b.a(this.m, this.n, (int) TXLiveConstants.PLAY_WARNING_VIDEO_PLAY_LAG, "当前视频播放出现卡顿" + this.x.i + "ms");
            }
        }
        this.x.d = TXCTimeUtil.getTimeTick();
        a aVar9 = this.x;
        aVar9.l = this.h;
        aVar9.k = this.g;
    }
}
