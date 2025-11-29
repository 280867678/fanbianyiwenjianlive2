package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.renderer.a */
/* loaded from: classes5.dex */
public class C12918a extends TextureView$SurfaceTextureListenerC12927f implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    AbstractC12931h f45064a;

    /* renamed from: b */
    AbstractC12919a f45065b;

    /* renamed from: s */
    private C12920b f45071s;

    /* renamed from: t */
    private SurfaceTexture f45072t;

    /* renamed from: u */
    private C12921c f45073u;

    /* renamed from: v */
    private boolean f45074v;

    /* renamed from: x */
    private C12921c f45076x;

    /* renamed from: z */
    private TXCYuvTextureRender f45078z;

    /* renamed from: n */
    private final int f45066n = 0;

    /* renamed from: o */
    private final int f45067o = 0;

    /* renamed from: p */
    private final int f45068p = 0;

    /* renamed from: q */
    private final int f45069q = 0;

    /* renamed from: r */
    private Object f45070r = new Object();

    /* renamed from: y */
    private ArrayList<Long> f45077y = new ArrayList<>();

    /* renamed from: A */
    private final Queue<Runnable> f45063A = new LinkedList();

    /* renamed from: w */
    private float[] f45075w = new float[16];

    /* renamed from: com.tencent.liteav.renderer.a$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12919a {
        /* renamed from: d */
        void mo27937d(int i);
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    /* renamed from: a */
    public void m27946a(AbstractC12931h hVar) {
        this.f45064a = hVar;
    }

    /* renamed from: a */
    public void m27947a(AbstractC12919a aVar) {
        TXCYuvTextureRender tXCYuvTextureRender;
        this.f45065b = aVar;
        if (aVar != null && (tXCYuvTextureRender = this.f45078z) != null) {
            tXCYuvTextureRender.setHasFrameBuffer(this.f45131g, this.f45132h);
        }
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    public void mo27894a(long j, int i, int i2) {
        synchronized (this) {
            this.f45077y.add(Long.valueOf(j));
        }
        super.mo27894a(j, i, i2);
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    public void mo27896a(int i, int i2, int i3, boolean z, int i4) {
        GLES20.glViewport(0, 0, m27871k(), m27870l());
        C12921c cVar = this.f45076x;
        if (cVar != null) {
            cVar.m27921a(i, z, i4);
        }
        super.mo27896a(i, i2, i3, z, i4);
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    public SurfaceTexture mo27900a() {
        return this.f45072t;
    }

    /* renamed from: b */
    public EGLContext m27944b() {
        EGLContext a;
        synchronized (this.f45070r) {
            a = this.f45071s != null ? this.f45071s.m27936a() : null;
        }
        return a;
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    protected void mo27893a(SurfaceTexture surfaceTexture) {
        mo27875g();
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: b */
    protected void mo27881b(SurfaceTexture surfaceTexture) {
        mo27874h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    public void mo27898a(int i, int i2) {
        super.mo27898a(i, i2);
        TXCYuvTextureRender tXCYuvTextureRender = this.f45078z;
        if (tXCYuvTextureRender != null) {
            tXCYuvTextureRender.setVideoSize(i, i2);
        }
        C12921c cVar = this.f45073u;
        if (cVar != null) {
            cVar.m27923a(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m27943c() {
        TXCYuvTextureRender tXCYuvTextureRender;
        m27939s();
        if (this.f45128d != null) {
            this.f45128d.m27911a(this.f45129e, this.f45130f);
            this.f45128d.m27907b(this.f45131g, this.f45132h);
        }
        C12921c cVar = this.f45073u;
        if (cVar != null) {
            cVar.m27917b();
            this.f45072t = new SurfaceTexture(this.f45073u.m27924a());
            this.f45072t.setOnFrameAvailableListener(this);
        }
        TXCYuvTextureRender tXCYuvTextureRender2 = this.f45078z;
        if (tXCYuvTextureRender2 != null) {
            tXCYuvTextureRender2.createTexture();
        }
        if (!(this.f45065b == null || (tXCYuvTextureRender = this.f45078z) == null)) {
            tXCYuvTextureRender.setHasFrameBuffer(this.f45131g, this.f45132h);
        }
        C12921c cVar2 = this.f45076x;
        if (cVar2 != null) {
            cVar2.m27917b();
        }
        if (this.f45136l != null) {
            this.f45136l.mo27863a(this.f45072t);
        }
    }

    /* renamed from: s */
    private void m27939s() {
        this.f45073u = new C12921c(true);
        this.f45078z = new TXCYuvTextureRender();
        this.f45076x = new C12921c(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m27942d() {
        try {
            if (this.f45136l != null) {
                this.f45136l.mo27862b(this.f45072t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C12921c cVar = this.f45073u;
        if (cVar != null) {
            cVar.m27915c();
            this.f45073u = null;
        }
        TXCYuvTextureRender tXCYuvTextureRender = this.f45078z;
        if (tXCYuvTextureRender != null) {
            tXCYuvTextureRender.onSurfaceDestroy();
            this.f45078z = null;
        }
        C12921c cVar2 = this.f45076x;
        if (cVar2 != null) {
            cVar2.m27915c();
            this.f45076x = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m27941e() {
        do {
        } while (m27945a(this.f45063A));
        return m27938t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public SurfaceTexture m27940f() {
        if (this.f45127c != null) {
            return this.f45127c.getSurfaceTexture();
        }
        return null;
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: g */
    protected void mo27875g() {
        synchronized (this.f45070r) {
            if (this.f45071s == null) {
                this.f45071s = new C12920b(new WeakReference(this));
                this.f45071s.start();
                TXCLog.m29913w("TXCVideoRender", "play:vrender: start render thread");
            } else {
                TXCLog.m29913w("TXCVideoRender", "play:vrender: render thread is running");
            }
        }
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: h */
    protected void mo27874h() {
        synchronized (this.f45070r) {
            if (this.f45071s != null) {
                this.f45071s.m27934b();
                this.f45071s = null;
                TXCLog.m29913w("TXCVideoRender", "play:vrender: quit render thread");
            }
        }
        this.f45072t = null;
    }

    /* renamed from: t */
    private boolean m27938t() {
        long j;
        boolean z;
        TXCYuvTextureRender tXCYuvTextureRender;
        int i;
        synchronized (this) {
            if (this.f45074v) {
                z = this.f45074v;
                this.f45074v = false;
                j = 0;
            } else if (this.f45077y.isEmpty()) {
                return false;
            } else {
                j = this.f45077y.get(0).longValue();
                this.f45077y.remove(0);
                z = false;
            }
            GLES20.glViewport(0, 0, m27871k(), m27870l());
            EGLContext b = this.f45133i == 1 ? m27944b() : null;
            if (z) {
                SurfaceTexture surfaceTexture = this.f45072t;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                    this.f45072t.getTransformMatrix(this.f45075w);
                }
                AbstractC12931h hVar = this.f45064a;
                if (hVar != null) {
                    hVar.mo27861a(this.f45073u.m27924a(), this.f45075w);
                } else {
                    C12921c cVar = this.f45073u;
                    if (cVar != null) {
                        cVar.m27920a(this.f45072t);
                    }
                }
                if (this.f45133i == 1) {
                    m27886a(b, this.f45073u.m27924a(), this.f45075w, true);
                }
            } else if (!(j == 0 || (tXCYuvTextureRender = this.f45078z) == null)) {
                if (this.f45065b != null) {
                    tXCYuvTextureRender.setHasFrameBuffer(this.f45131g, this.f45132h);
                    i = this.f45078z.drawToTexture(j);
                    this.f45065b.mo27937d(i);
                } else {
                    if (this.f45133i == 0) {
                        this.f45078z.drawFrame(j);
                    }
                    i = -1;
                }
                if (this.f45133i == 1) {
                    if (i == -1) {
                        this.f45078z.setHasFrameBuffer(this.f45131g, this.f45132h);
                        i = this.f45078z.drawToTexture(j);
                    }
                    m27886a(b, i, (float[]) null, false);
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    private boolean m27945a(Queue<Runnable> queue) {
        synchronized (queue) {
            if (queue.isEmpty()) {
                return false;
            }
            Runnable poll = queue.poll();
            if (poll == null) {
                return false;
            }
            poll.run();
            return true;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            this.f45074v = true;
        }
    }

    @Override // com.tencent.liteav.basic.module.C12460a
    public void finalize() throws Throwable {
        super.finalize();
        TXCLog.m29913w("TXCVideoRender", "play:vrender: quit render thread when finalize");
        try {
            mo27874h();
        } catch (Exception unused) {
        }
    }
}
