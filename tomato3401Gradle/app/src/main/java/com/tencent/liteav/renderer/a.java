package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.TextureView;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCGLRender.java */
/* loaded from: classes3.dex */
public class a extends f implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    h f1403a;

    /* renamed from: b  reason: collision with root package name */
    AbstractC0088a f1404b;
    private b s;
    private SurfaceTexture t;
    private c u;
    private boolean v;
    private c x;
    private TXCYuvTextureRender z;
    private final int n = 0;
    private final int o = 0;
    private final int p = 0;
    private final int q = 0;
    private Object r = new Object();
    private ArrayList<Long> y = new ArrayList<>();
    private final Queue<Runnable> A = new LinkedList();
    private float[] w = new float[16];

    /* compiled from: TXCGLRender.java */
    /* renamed from: com.tencent.liteav.renderer.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface AbstractC0088a {
        void d(int i);
    }

    @Override // com.tencent.liteav.renderer.f, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void a(h hVar) {
        this.f1403a = hVar;
    }

    public void a(AbstractC0088a aVar) {
        TXCYuvTextureRender tXCYuvTextureRender;
        this.f1404b = aVar;
        if (aVar != null && (tXCYuvTextureRender = this.z) != null) {
            tXCYuvTextureRender.setHasFrameBuffer(this.g, this.h);
        }
    }

    @Override // com.tencent.liteav.renderer.f
    public void a(long j, int i, int i2) {
        synchronized (this) {
            this.y.add(Long.valueOf(j));
        }
        super.a(j, i, i2);
    }

    @Override // com.tencent.liteav.renderer.f
    public void a(int i, int i2, int i3, boolean z, int i4) {
        GLES20.glViewport(0, 0, k(), l());
        c cVar = this.x;
        if (cVar != null) {
            cVar.a(i, z, i4);
        }
        super.a(i, i2, i3, z, i4);
    }

    @Override // com.tencent.liteav.renderer.f
    public SurfaceTexture a() {
        return this.t;
    }

    public EGLContext b() {
        EGLContext a2;
        synchronized (this.r) {
            a2 = this.s != null ? this.s.a() : null;
        }
        return a2;
    }

    @Override // com.tencent.liteav.renderer.f
    protected void a(SurfaceTexture surfaceTexture) {
        g();
    }

    @Override // com.tencent.liteav.renderer.f
    protected void b(SurfaceTexture surfaceTexture) {
        h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.renderer.f
    public void a(int i, int i2) {
        super.a(i, i2);
        TXCYuvTextureRender tXCYuvTextureRender = this.z;
        if (tXCYuvTextureRender != null) {
            tXCYuvTextureRender.setVideoSize(i, i2);
        }
        c cVar = this.u;
        if (cVar != null) {
            cVar.a(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        TXCYuvTextureRender tXCYuvTextureRender;
        s();
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(this.e, this.f);
            this.d.b(this.g, this.h);
        }
        c cVar = this.u;
        if (cVar != null) {
            cVar.b();
            this.t = new SurfaceTexture(this.u.a());
            this.t.setOnFrameAvailableListener(this);
        }
        TXCYuvTextureRender tXCYuvTextureRender2 = this.z;
        if (tXCYuvTextureRender2 != null) {
            tXCYuvTextureRender2.createTexture();
        }
        if (!(this.f1404b == null || (tXCYuvTextureRender = this.z) == null)) {
            tXCYuvTextureRender.setHasFrameBuffer(this.g, this.h);
        }
        c cVar2 = this.x;
        if (cVar2 != null) {
            cVar2.b();
        }
        g gVar = this.l;
        if (gVar != null) {
            gVar.a(this.t);
        }
    }

    private void s() {
        this.u = new c(true);
        this.z = new TXCYuvTextureRender();
        this.x = new c(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        try {
            if (this.l != null) {
                this.l.b(this.t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        c cVar = this.u;
        if (cVar != null) {
            cVar.c();
            this.u = null;
        }
        TXCYuvTextureRender tXCYuvTextureRender = this.z;
        if (tXCYuvTextureRender != null) {
            tXCYuvTextureRender.onSurfaceDestroy();
            this.z = null;
        }
        c cVar2 = this.x;
        if (cVar2 != null) {
            cVar2.c();
            this.x = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        do {
        } while (a(this.A));
        return t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SurfaceTexture f() {
        TextureView textureView = this.c;
        if (textureView != null) {
            return textureView.getSurfaceTexture();
        }
        return null;
    }

    @Override // com.tencent.liteav.renderer.f
    protected void g() {
        synchronized (this.r) {
            if (this.s == null) {
                this.s = new b(new WeakReference(this));
                this.s.start();
                TXCLog.w("TXCVideoRender", "play:vrender: start render thread");
            } else {
                TXCLog.w("TXCVideoRender", "play:vrender: render thread is running");
            }
        }
    }

    @Override // com.tencent.liteav.renderer.f
    protected void h() {
        synchronized (this.r) {
            if (this.s != null) {
                this.s.b();
                this.s = null;
                TXCLog.w("TXCVideoRender", "play:vrender: quit render thread");
            }
        }
        this.t = null;
    }

    private boolean t() {
        long j;
        boolean z;
        TXCYuvTextureRender tXCYuvTextureRender;
        int i;
        synchronized (this) {
            if (this.v) {
                z = this.v;
                this.v = false;
                j = 0;
            } else if (this.y.isEmpty()) {
                return false;
            } else {
                j = this.y.get(0).longValue();
                this.y.remove(0);
                z = false;
            }
            GLES20.glViewport(0, 0, k(), l());
            EGLContext b2 = this.i == 1 ? b() : null;
            if (z) {
                SurfaceTexture surfaceTexture = this.t;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                    this.t.getTransformMatrix(this.w);
                }
                h hVar = this.f1403a;
                if (hVar != null) {
                    hVar.a(this.u.a(), this.w);
                } else {
                    c cVar = this.u;
                    if (cVar != null) {
                        cVar.a(this.t);
                    }
                }
                if (this.i == 1) {
                    a(b2, this.u.a(), this.w, true);
                }
            } else if (!(j == 0 || (tXCYuvTextureRender = this.z) == null)) {
                if (this.f1404b != null) {
                    tXCYuvTextureRender.setHasFrameBuffer(this.g, this.h);
                    i = this.z.drawToTexture(j);
                    this.f1404b.d(i);
                } else {
                    if (this.i == 0) {
                        this.z.drawFrame(j);
                    }
                    i = -1;
                }
                if (this.i == 1) {
                    if (i == -1) {
                        this.z.setHasFrameBuffer(this.g, this.h);
                        i = this.z.drawToTexture(j);
                    }
                    a(b2, i, (float[]) null, false);
                }
            }
            return true;
        }
    }

    private boolean a(Queue<Runnable> queue) {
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
            this.v = true;
        }
    }

    @Override // com.tencent.liteav.basic.module.a
    public void finalize() throws Throwable {
        super.finalize();
        TXCLog.w("TXCVideoRender", "play:vrender: quit render thread when finalize");
        try {
            h();
        } catch (Exception unused) {
        }
    }
}
