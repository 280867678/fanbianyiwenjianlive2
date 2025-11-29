package com.tencent.liteav.basic.p363e;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.HandlerC12427f;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.basic.e.d */
/* loaded from: classes5.dex */
public class C12419d implements HandlerC12427f.AbstractC12430a {

    /* renamed from: a */
    private volatile HandlerThread f42550a = null;

    /* renamed from: b */
    private volatile HandlerC12427f f42551b = null;

    /* renamed from: c */
    private C12431g f42552c = null;

    /* renamed from: d */
    private int f42553d = 0;

    /* renamed from: e */
    private boolean f42554e = false;

    /* renamed from: f */
    private float f42555f = 1.0f;

    /* renamed from: g */
    private float f42556g = 1.0f;

    /* renamed from: h */
    private int f42557h = 0;

    /* renamed from: i */
    private int f42558i = 0;

    /* renamed from: j */
    private boolean f42559j = false;

    /* renamed from: k */
    private AbstractC12449n f42560k = null;

    /* renamed from: l */
    private boolean f42561l = false;

    @Override // com.tencent.liteav.basic.p363e.HandlerC12427f.AbstractC12430a
    /* renamed from: d */
    public void mo30039d() {
    }

    /* renamed from: a */
    public void m30067a(EGLContext eGLContext, Surface surface) {
        TXCLog.m29915i("TXGLSurfaceRenderThread", "surface-render: surface render start " + surface);
        m30064b(eGLContext, surface);
    }

    /* renamed from: a */
    public void m30073a() {
        TXCLog.m29915i("TXGLSurfaceRenderThread", "surface-render: surface render stop ");
        m30063f();
    }

    /* renamed from: b */
    public Surface m30066b() {
        Surface b;
        synchronized (this) {
            b = this.f42551b != null ? this.f42551b.m30046b() : null;
        }
        return b;
    }

    /* renamed from: a */
    public void m30068a(Runnable runnable) {
        synchronized (this) {
            if (this.f42551b != null) {
                this.f42551b.post(runnable);
            }
        }
    }

    /* renamed from: a */
    public void m30071a(final int i, final boolean z, final int i2, final int i3, final int i4, final int i5, final int i6, final boolean z2) {
        GLES20.glFinish();
        synchronized (this) {
            if (this.f42551b != null) {
                this.f42551b.post(new Runnable() { // from class: com.tencent.liteav.basic.e.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C12419d.this.m30065b(i, z, i2, i3, i4, i5, i6, z2);
                        } catch (Exception unused) {
                            TXCLog.m29916e("TXGLSurfaceRenderThread", "surface-render: render texture error occurred!");
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public void m30069a(AbstractC12449n nVar) {
        this.f42560k = nVar;
        this.f42559j = true;
    }

    @Override // com.tencent.liteav.basic.p363e.HandlerC12427f.AbstractC12430a
    /* renamed from: c */
    public void mo30040c() {
        this.f42552c = new C12431g();
        if (this.f42552c.mo29655c()) {
            this.f42552c.m30028a(C12445k.f42672e, C12445k.m29993a(EnumC12444j.NORMAL, false, false));
        }
    }

    @Override // com.tencent.liteav.basic.p363e.HandlerC12427f.AbstractC12430a
    /* renamed from: e */
    public void mo30038e() {
        C12431g gVar = this.f42552c;
        if (gVar != null) {
            gVar.mo28353e();
            this.f42552c = null;
        }
    }

    /* renamed from: b */
    private void m30064b(EGLContext eGLContext, Surface surface) {
        m30063f();
        synchronized (this) {
            this.f42550a = new HandlerThread("TXGLSurfaceRenderThread");
            this.f42550a.start();
            this.f42551b = new HandlerC12427f(this.f42550a.getLooper());
            this.f42551b.m30047a(this);
            this.f42551b.f42594d = eGLContext;
            this.f42551b.f42593c = surface;
            TXCLog.m29913w("TXGLSurfaceRenderThread", "surface-render: create gl thread " + this.f42550a.getName());
        }
        m30072a(100);
    }

    /* renamed from: f */
    private void m30063f() {
        synchronized (this) {
            if (this.f42551b != null) {
                HandlerC12427f.m30049a(this.f42551b, this.f42550a);
                TXCLog.m29913w("TXGLSurfaceRenderThread", "surface-render: destroy gl thread");
            }
            this.f42551b = null;
            this.f42550a = null;
        }
    }

    /* renamed from: a */
    private void m30072a(int i) {
        synchronized (this) {
            if (this.f42551b != null) {
                this.f42551b.sendEmptyMessage(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30065b(int i, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        int i7 = i3;
        if (i4 != 0 && i7 != 0 && i5 != 0 && i6 != 0 && this.f42552c != null) {
            if (this.f42561l) {
                this.f42561l = false;
                return;
            }
            if (z2) {
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16640);
                GLES20.glBindFramebuffer(36160, 0);
                if (this.f42551b != null) {
                    this.f42551b.m30044c();
                }
                this.f42561l = true;
            }
            this.f42557h = i7;
            this.f42558i = i4;
            GLES20.glViewport(0, 0, i7, i4);
            float f = i4 != 0 ? i7 / i4 : 1.0f;
            float f2 = i6 != 0 ? i5 / i6 : 1.0f;
            if (!(this.f42554e == z && this.f42553d == i2 && this.f42555f == f && this.f42556g == f2)) {
                this.f42554e = z;
                this.f42553d = i2;
                this.f42555f = f;
                this.f42556g = f2;
                int i8 = (720 - this.f42553d) % 360;
                boolean z3 = i8 == 90 || i8 == 270;
                int i9 = z3 ? i4 : i7;
                if (!z3) {
                    i7 = i4;
                }
                this.f42552c.m30036a(i5, i6, i8, C12445k.m29993a(EnumC12444j.NORMAL, false, true), i9 / i7, z3 ? false : this.f42554e, z3 ? this.f42554e : false);
                if (z3) {
                    this.f42552c.m30021g();
                } else {
                    this.f42552c.m30020h();
                }
            }
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16640);
            GLES20.glBindFramebuffer(36160, 0);
            this.f42552c.m30027b(i);
            m30062g();
            if (this.f42551b != null) {
                this.f42551b.m30044c();
            }
        }
    }

    /* renamed from: g */
    private void m30062g() {
        int i;
        if (this.f42559j) {
            int i2 = this.f42557h;
            if (!(i2 == 0 || (i = this.f42558i) == 0)) {
                boolean z = i2 <= i;
                int i3 = this.f42558i;
                int i4 = this.f42557h;
                if (i3 < i4) {
                    i3 = i4;
                }
                int i5 = this.f42558i;
                int i6 = this.f42557h;
                if (i5 >= i6) {
                    i5 = i6;
                }
                if (z) {
                    i3 = i5;
                    i5 = i3;
                }
                final ByteBuffer allocate = ByteBuffer.allocate(i3 * i5 * 4);
                final Bitmap createBitmap = Bitmap.createBitmap(i3, i5, Bitmap.Config.ARGB_8888);
                allocate.position(0);
                GLES20.glReadPixels(0, 0, i3, i5, 6408, 5121, allocate);
                final AbstractC12449n nVar = this.f42560k;
                if (nVar != null) {
                    final int i7 = i3;
                    final int i8 = i5;
                    new Thread(new Runnable() { // from class: com.tencent.liteav.basic.e.d.2
                        @Override // java.lang.Runnable
                        public void run() {
                            allocate.position(0);
                            createBitmap.copyPixelsFromBuffer(allocate);
                            Matrix matrix = new Matrix();
                            matrix.setScale(1.0f, -1.0f);
                            nVar.onTakePhotoComplete(Bitmap.createBitmap(createBitmap, 0, 0, i7, i8, matrix, false));
                            createBitmap.recycle();
                        }
                    }).start();
                }
            }
            this.f42560k = null;
            this.f42559j = false;
        }
    }
}
