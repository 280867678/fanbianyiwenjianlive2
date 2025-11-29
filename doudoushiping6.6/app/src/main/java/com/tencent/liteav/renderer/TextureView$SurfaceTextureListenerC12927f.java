package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.C12419d;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.rtmp.TXLiveConstants;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.renderer.f */
/* loaded from: classes5.dex */
public class TextureView$SurfaceTextureListenerC12927f extends C12460a implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    private static final float[] f45125a = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: b */
    private SurfaceTexture f45126b;

    /* renamed from: c */
    protected TextureView f45127c;

    /* renamed from: d */
    protected C12923e f45128d;

    /* renamed from: l */
    protected AbstractC12930g f45136l;

    /* renamed from: m */
    WeakReference<AbstractC12414a> f45137m;

    /* renamed from: n */
    private long f45138n;

    /* renamed from: p */
    private C12419d f45140p;

    /* renamed from: q */
    private C12932i f45141q;

    /* renamed from: r */
    private Surface f45142r;

    /* renamed from: t */
    private int f45144t;

    /* renamed from: u */
    private int[] f45145u;

    /* renamed from: e */
    protected int f45129e = 0;

    /* renamed from: f */
    protected int f45130f = 0;

    /* renamed from: g */
    protected int f45131g = 0;

    /* renamed from: h */
    protected int f45132h = 0;

    /* renamed from: o */
    private int f45139o = 800;

    /* renamed from: s */
    private int f45143s = 0;

    /* renamed from: i */
    protected volatile int f45133i = -1;

    /* renamed from: j */
    protected int f45134j = 0;

    /* renamed from: k */
    protected int f45135k = 0;

    /* renamed from: w */
    private boolean f45147w = false;

    /* renamed from: x */
    private C12929a f45148x = new C12929a();

    /* renamed from: v */
    private boolean f45146v = false;

    /* renamed from: com.tencent.liteav.renderer.f$a */
    /* loaded from: classes5.dex */
    public static class C12929a {

        /* renamed from: a */
        public long f45152a;

        /* renamed from: b */
        public long f45153b;

        /* renamed from: c */
        public long f45154c;

        /* renamed from: d */
        public long f45155d;

        /* renamed from: e */
        public long f45156e;

        /* renamed from: f */
        public long f45157f;

        /* renamed from: g */
        public long f45158g;

        /* renamed from: h */
        public long f45159h;

        /* renamed from: i */
        public long f45160i;

        /* renamed from: j */
        public long f45161j;

        /* renamed from: k */
        public int f45162k;

        /* renamed from: l */
        public int f45163l;
    }

    /* renamed from: a */
    public SurfaceTexture mo27900a() {
        return null;
    }

    /* renamed from: a */
    protected void mo27893a(SurfaceTexture surfaceTexture) {
    }

    /* renamed from: b */
    protected void mo27881b(SurfaceTexture surfaceTexture) {
    }

    /* renamed from: g */
    protected void mo27875g() {
    }

    /* renamed from: h */
    protected void mo27874h() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m27867o() {
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    /* renamed from: a */
    public void m27895a(long j) {
        this.f45138n = j;
    }

    /* renamed from: a */
    public void m27899a(int i) {
        if (i > 0) {
            this.f45139o = i;
        }
    }

    /* renamed from: a */
    public void m27887a(AbstractC12930g gVar) {
        this.f45136l = gVar;
    }

    /* renamed from: a */
    public void m27889a(AbstractC12414a aVar) {
        this.f45137m = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public void m27890a(TextureView textureView) {
        m27879b(textureView);
    }

    /* renamed from: a */
    public void m27891a(Surface surface) {
        m27880b(surface);
    }

    /* renamed from: a */
    public void mo27894a(long j, int i, int i2) {
        mo27898a(i, i2);
        m27885b();
    }

    /* renamed from: a */
    public void m27892a(SurfaceTexture surfaceTexture, int i, int i2) {
        mo27898a(i, i2);
        m27885b();
    }

    /* renamed from: a */
    public void mo27896a(int i, int i2, int i3, boolean z, int i4) {
        mo27898a(i2, i3);
    }

    /* renamed from: i */
    public void m27873i() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f45147w = true;
        } else {
            this.f45147w = false;
        }
        this.f45146v = false;
        m27864r();
    }

    /* renamed from: j */
    public void m27872j() {
        this.f45146v = false;
        this.f45147w = false;
        this.f45145u = null;
        if (this.f45133i == 1) {
            this.f45133i = -1;
            mo27874h();
            synchronized (this) {
                if (this.f45140p != null) {
                    this.f45140p.m30073a();
                    this.f45140p = null;
                }
            }
        }
    }

    /* renamed from: b */
    public void m27883b(int i, int i2) {
        mo27898a(i, i2);
    }

    /* renamed from: b */
    public void m27884b(int i) {
        this.f45144t = i;
        C12923e eVar = this.f45128d;
        if (eVar != null) {
            eVar.m27912a(i);
        }
    }

    /* renamed from: c */
    public void m27877c(int i) {
        this.f45143s = i;
        C12923e eVar = this.f45128d;
        if (eVar != null) {
            eVar.m27905c(i);
        }
    }

    /* renamed from: k */
    public int m27871k() {
        TextureView textureView = this.f45127c;
        if (textureView != null) {
            return textureView.getWidth();
        }
        if (this.f45142r != null) {
            return this.f45134j;
        }
        return 0;
    }

    /* renamed from: l */
    public int m27870l() {
        TextureView textureView = this.f45127c;
        if (textureView != null) {
            return textureView.getHeight();
        }
        if (this.f45142r != null) {
            return this.f45135k;
        }
        return 0;
    }

    /* renamed from: m */
    public int m27869m() {
        return this.f45131g;
    }

    /* renamed from: n */
    public int m27868n() {
        return this.f45132h;
    }

    /* renamed from: b */
    private void m27879b(TextureView textureView) {
        TextureView textureView2;
        boolean z = false;
        this.f45133i = 0;
        if ((this.f45127c == null && textureView != null) || ((textureView2 = this.f45127c) != null && !textureView2.equals(textureView))) {
            z = true;
        }
        TXCLog.m29913w("TXCVideoRender", "play:vrender: set video view @old=" + this.f45127c + ",new=" + textureView);
        if (z) {
            TextureView textureView3 = this.f45127c;
            if (textureView3 != null && this.f45126b == null) {
                mo27881b(textureView3.getSurfaceTexture());
            }
            this.f45127c = textureView;
            TextureView textureView4 = this.f45127c;
            if (textureView4 != null) {
                this.f45129e = textureView4.getWidth();
                this.f45130f = this.f45127c.getHeight();
                this.f45128d = new C12923e(this.f45127c);
                this.f45128d.m27907b(this.f45131g, this.f45132h);
                this.f45128d.m27911a(this.f45129e, this.f45130f);
                this.f45127c.setSurfaceTextureListener(this);
                if (this.f45126b != null) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        SurfaceTexture surfaceTexture = this.f45127c.getSurfaceTexture();
                        SurfaceTexture surfaceTexture2 = this.f45126b;
                        if (surfaceTexture != surfaceTexture2) {
                            this.f45127c.setSurfaceTexture(surfaceTexture2);
                        }
                    }
                } else if (this.f45127c.isAvailable()) {
                    mo27893a(this.f45127c.getSurfaceTexture());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo27898a(int i, int i2) {
        if (this.f45131g != i || this.f45132h != i2) {
            if (this.f45131g != i || this.f45132h != i2) {
                this.f45131g = i;
                this.f45132h = i2;
                C12923e eVar = this.f45128d;
                if (eVar != null) {
                    eVar.m27907b(this.f45131g, this.f45132h);
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        TXCLog.m29913w("TXCVideoRender", "play:vrender: texture available @" + surfaceTexture);
        this.f45129e = i;
        this.f45130f = i2;
        C12923e eVar = this.f45128d;
        if (eVar != null) {
            eVar.m27911a(this.f45129e, this.f45130f);
        }
        if (this.f45126b != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                SurfaceTexture surfaceTexture2 = this.f45127c.getSurfaceTexture();
                SurfaceTexture surfaceTexture3 = this.f45126b;
                if (surfaceTexture2 != surfaceTexture3) {
                    this.f45127c.setSurfaceTexture(surfaceTexture3);
                }
            }
            this.f45126b = null;
            return;
        }
        mo27893a(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        TXCLog.m29913w("TXCVideoRender", "play:vrender: texture size change new:" + i + C16737c.f52602r + i2 + " old:" + this.f45129e + C16737c.f52602r + this.f45130f);
        this.f45129e = i;
        this.f45130f = i2;
        C12923e eVar = this.f45128d;
        if (eVar != null) {
            eVar.m27911a(this.f45129e, this.f45130f);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        try {
            TXCLog.m29913w("TXCVideoRender", "play:vrender:  onSurfaceTextureDestroyed when need save texture : " + this.f45147w);
            if (this.f45147w) {
                this.f45126b = surfaceTexture;
            } else {
                this.f45148x.f45152a = 0L;
                mo27881b(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.f45126b == null;
    }

    /* renamed from: b */
    private void m27880b(Surface surface) {
        TXCLog.m29915i("TXCVideoRender", "surface-render: set surface " + surface);
        this.f45142r = surface;
        this.f45133i = 1;
        if (surface != null) {
            mo27875g();
            return;
        }
        synchronized (this) {
            if (this.f45140p != null) {
                this.f45140p.m30073a();
                this.f45140p = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void m27866p() {
        synchronized (this) {
            if (this.f45140p != null) {
                this.f45140p.m30073a();
                this.f45140p = null;
            }
        }
        C12932i iVar = this.f45141q;
        if (iVar != null) {
            iVar.m27849c();
            this.f45141q = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m27886a(EGLContext eGLContext, int i, float[] fArr, boolean z) {
        if (this.f45133i == 1) {
            int[] a = m27897a(i, this.f45131g, this.f45132h, z);
            this.f45145u = a;
            int i2 = a[0];
            int i3 = a[1];
            int i4 = a[2];
            synchronized (this) {
                if (this.f45142r != null) {
                    if (!(this.f45140p == null || this.f45140p.m30066b() == this.f45142r)) {
                        this.f45140p.m30073a();
                        this.f45140p = null;
                    }
                    if (this.f45140p == null && this.f45133i == 1) {
                        this.f45140p = new C12419d();
                        this.f45140p.m30067a(eGLContext, this.f45142r);
                    }
                    if (this.f45140p != null && this.f45133i == 1) {
                        this.f45140p.m30071a(i2, false, 0, this.f45134j, this.f45135k, i3, i4, false);
                    }
                } else if (this.f45140p != null) {
                    this.f45140p.m30073a();
                    this.f45140p = null;
                }
            }
        }
    }

    /* renamed from: a */
    private int[] m27897a(int i, int i2, int i3, boolean z) {
        C12932i iVar = this.f45141q;
        if (!(iVar == null || iVar.m27860a() == z)) {
            this.f45141q.m27849c();
            this.f45141q = null;
        }
        if (this.f45141q == null) {
            this.f45141q = new C12932i(Boolean.valueOf(z));
            this.f45141q.m27853b();
        }
        if (!z) {
            this.f45141q.m27854a(f45125a);
        }
        int i4 = this.f45134j;
        int i5 = this.f45135k;
        if (this.f45144t == 0) {
            this.f45141q.m27859a(C12932i.f45164a);
        } else {
            this.f45141q.m27859a(C12932i.f45165b);
        }
        this.f45141q.m27852b(this.f45143s);
        this.f45141q.m27851b(i2, i3);
        this.f45141q.m27858a(i4, i5);
        return new int[]{this.f45141q.m27846d(i), i4, i5};
    }

    /* renamed from: c */
    public void m27876c(final int i, final int i2) {
        if (i != this.f45134j || i2 != this.f45135k) {
            if (this.f45140p == null || this.f45133i != 1 || this.f45145u == null) {
                this.f45134j = i;
                this.f45135k = i2;
                return;
            }
            this.f45140p.m30068a(new Runnable() { // from class: com.tencent.liteav.renderer.f.1
                @Override // java.lang.Runnable
                public void run() {
                    TextureView$SurfaceTextureListenerC12927f fVar = TextureView$SurfaceTextureListenerC12927f.this;
                    fVar.f45134j = i;
                    fVar.f45135k = i2;
                    if (fVar.f45140p != null) {
                        TextureView$SurfaceTextureListenerC12927f.this.f45140p.m30071a(TextureView$SurfaceTextureListenerC12927f.this.f45145u[0], false, 0, TextureView$SurfaceTextureListenerC12927f.this.f45134j, TextureView$SurfaceTextureListenerC12927f.this.f45135k, TextureView$SurfaceTextureListenerC12927f.this.f45145u[1], TextureView$SurfaceTextureListenerC12927f.this.f45145u[2], true);
                    }
                }
            });
        }
    }

    /* renamed from: q */
    public C12929a m27865q() {
        return this.f45148x;
    }

    /* renamed from: r */
    public void m27864r() {
        C12929a aVar = this.f45148x;
        aVar.f45152a = 0L;
        aVar.f45153b = 0L;
        aVar.f45154c = 0L;
        aVar.f45155d = 0L;
        aVar.f45156e = 0L;
        aVar.f45157f = 0L;
        aVar.f45158g = 0L;
        aVar.f45159h = 0L;
        aVar.f45160i = 0L;
        aVar.f45162k = 0;
        aVar.f45163l = 0;
        setStatusValue(6001, 0L);
        setStatusValue(6002, Double.valueOf(0.0d));
        setStatusValue(6003, 0L);
        setStatusValue(6005, 0L);
        setStatusValue(6006, 0L);
        setStatusValue(6004, 0L);
    }

    /* renamed from: b */
    private long m27882b(long j) {
        long timeTick = TXCTimeUtil.getTimeTick();
        if (j > timeTick) {
            return 0L;
        }
        return timeTick - j;
    }

    /* renamed from: b */
    private void m27885b() {
        if (!this.f45146v) {
            C12462b.m29885a(this.f45137m, this.f45138n, (int) TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME, "渲染首个视频数据包(IDR)");
            setStatusValue(6001, Long.valueOf(TXCTimeUtil.getTimeTick()));
            this.f45146v = true;
        }
        this.f45148x.f45154c++;
        if (this.f45148x.f45152a == 0) {
            this.f45148x.f45152a = TXCTimeUtil.getTimeTick();
        } else {
            long timeTick = TXCTimeUtil.getTimeTick() - this.f45148x.f45152a;
            if (timeTick >= 1000) {
                double d = this.f45148x.f45154c - this.f45148x.f45153b;
                Double.isNaN(d);
                double d2 = timeTick;
                Double.isNaN(d2);
                setStatusValue(6002, Double.valueOf((d * 1000.0d) / d2));
                C12929a aVar = this.f45148x;
                aVar.f45153b = aVar.f45154c;
                this.f45148x.f45152a += timeTick;
            }
        }
        if (this.f45148x.f45155d != 0) {
            C12929a aVar2 = this.f45148x;
            aVar2.f45160i = m27882b(aVar2.f45155d);
            if (this.f45148x.f45160i > 500) {
                this.f45148x.f45156e++;
                setStatusValue(6003, Long.valueOf(this.f45148x.f45156e));
                if (this.f45148x.f45160i > this.f45148x.f45159h) {
                    C12929a aVar3 = this.f45148x;
                    aVar3.f45159h = aVar3.f45160i;
                    setStatusValue(6005, Long.valueOf(this.f45148x.f45159h));
                }
                this.f45148x.f45158g += this.f45148x.f45160i;
                setStatusValue(6006, Long.valueOf(this.f45148x.f45158g));
                TXCLog.m29913w("TXCVideoRender", "render frame count:" + this.f45148x.f45154c + " block time:" + this.f45148x.f45160i + "> 500");
            }
            if (this.f45148x.f45160i > this.f45139o) {
                TXCLog.m29913w("TXCVideoRender", "render frame count:" + this.f45148x.f45154c + " block time:" + this.f45148x.f45160i + "> " + this.f45139o);
            }
            if (this.f45148x.f45160i > 1000) {
                this.f45148x.f45157f++;
                setStatusValue(6004, Long.valueOf(this.f45148x.f45157f));
                TXCLog.m29913w("TXCVideoRender", "render frame count:" + this.f45148x.f45154c + " block time:" + this.f45148x.f45160i + "> 1000");
                C12462b.m29885a(this.f45137m, this.f45138n, (int) TXLiveConstants.PLAY_WARNING_VIDEO_PLAY_LAG, "当前视频播放出现卡顿" + this.f45148x.f45160i + "ms");
            }
        }
        this.f45148x.f45155d = TXCTimeUtil.getTimeTick();
        C12929a aVar4 = this.f45148x;
        aVar4.f45163l = this.f45132h;
        aVar4.f45162k = this.f45131g;
    }
}
