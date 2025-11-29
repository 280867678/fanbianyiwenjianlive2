package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.e.d;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCVideoRender.java */
/* loaded from: classes2.dex */
public class f extends com.tencent.liteav.basic.module.a implements TextureView.SurfaceTextureListener {
    private static final float[] a = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
    private SurfaceTexture b;
    protected TextureView c;
    protected e d;
    protected g l;
    WeakReference<com.tencent.liteav.basic.d.a> m;
    private long n;
    private d p;

    /* renamed from: q  reason: collision with root package name */
    private i f251q;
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
    /* loaded from: classes2.dex */
    public static class a {
        public long a;
        public long b;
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

    /* compiled from: TXCVideoRender.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.j = this.a;
            fVar.k = this.b;
            if (fVar.p != null) {
                d dVar = f.this.p;
                int i = f.this.u[0];
                f fVar2 = f.this;
                dVar.a(i, false, 0, fVar2.j, fVar2.k, fVar2.u[1], f.this.u[2], true);
            }
        }
    }

    public SurfaceTexture a() {
        return null;
    }

    protected void a(SurfaceTexture surfaceTexture) {
    }

    protected void b(SurfaceTexture surfaceTexture) {
    }

    public void c(int i) {
        this.s = i;
        e eVar = this.d;
        if (eVar != null) {
            eVar.c(i);
        }
    }

    protected void g() {
    }

    protected void h() {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void o() {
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
        if (this.b != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                SurfaceTexture surfaceTexture2 = this.c.getSurfaceTexture();
                SurfaceTexture surfaceTexture3 = this.b;
                if (surfaceTexture2 != surfaceTexture3) {
                    this.c.setSurfaceTexture(surfaceTexture3);
                }
            }
            this.b = null;
            return;
        }
        a(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        try {
            TXCLog.w("TXCVideoRender", "play:vrender:  onSurfaceTextureDestroyed when need save texture : " + this.w);
            if (this.w) {
                this.b = surfaceTexture;
            } else {
                this.x.a = 0L;
                b(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.b == null;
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

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p() {
        synchronized (this) {
            if (this.p != null) {
                this.p.a();
                this.p = null;
            }
        }
        i iVar = this.f251q;
        if (iVar != null) {
            iVar.c();
            this.f251q = null;
        }
    }

    public a q() {
        return this.x;
    }

    public void r() {
        a aVar = this.x;
        aVar.a = 0L;
        aVar.b = 0L;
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

    public void a(long j) {
        this.n = j;
    }

    public void b(int i, int i2) {
        a(i, i2);
    }

    public void a(int i) {
        if (i > 0) {
            this.o = i;
        }
    }

    public void b(int i) {
        this.t = i;
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    public void a(g gVar) {
        this.l = gVar;
    }

    public void c(int i, int i2) {
        if (i != this.j || i2 != this.k) {
            if (this.p == null || this.i != 1 || this.u == null) {
                this.j = i;
                this.k = i2;
                return;
            }
            this.p.a(new b(i, i2));
        }
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        this.m = new WeakReference<>(aVar);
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
            if (textureView3 != null && this.b == null) {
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
                if (this.b != null) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                        SurfaceTexture surfaceTexture2 = this.b;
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
            com.tencent.liteav.basic.util.b.a(this.m, this.n, (int) TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME, "渲染首个视频数据包(IDR)");
            setStatusValue(6001, Long.valueOf(TXCTimeUtil.getTimeTick()));
            this.v = true;
        }
        a aVar2 = this.x;
        aVar2.c++;
        if (aVar2.a == 0) {
            aVar2.a = TXCTimeUtil.getTimeTick();
        } else {
            long timeTick = TXCTimeUtil.getTimeTick() - this.x.a;
            if (timeTick >= 1000) {
                setStatusValue(6002, Double.valueOf(((aVar.c - aVar.b) * 1000.0d) / timeTick));
                a aVar3 = this.x;
                aVar3.b = aVar3.c;
                aVar3.a += timeTick;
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
                com.tencent.liteav.basic.util.b.a(this.m, this.n, (int) TXLiveConstants.PLAY_WARNING_VIDEO_PLAY_LAG, "当前视频播放出现卡顿" + this.x.i + "ms");
            }
        }
        this.x.d = TXCTimeUtil.getTimeTick();
        a aVar9 = this.x;
        aVar9.l = this.h;
        aVar9.k = this.g;
    }

    private int[] a(int i, int i2, int i3, boolean z) {
        i iVar = this.f251q;
        if (!(iVar == null || iVar.a() == z)) {
            this.f251q.c();
            this.f251q = null;
        }
        if (this.f251q == null) {
            this.f251q = new i(Boolean.valueOf(z));
            this.f251q.b();
        }
        if (!z) {
            this.f251q.a(a);
        }
        int i4 = this.j;
        int i5 = this.k;
        if (this.t == 0) {
            this.f251q.a(i.a);
        } else {
            this.f251q.a(i.b);
        }
        this.f251q.b(this.s);
        this.f251q.b(i2, i3);
        this.f251q.a(i4, i5);
        return new int[]{this.f251q.d(i), i4, i5};
    }
}
