package com.tencent.liteav.basic.e;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.liteav.basic.e.f;
import com.tencent.liteav.basic.log.TXCLog;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCGLSurfaceRenderThread.java */
/* loaded from: classes3.dex */
public class d implements f.a {

    /* renamed from: a  reason: collision with root package name */
    private volatile HandlerThread f806a = null;

    /* renamed from: b  reason: collision with root package name */
    private volatile f f807b = null;
    private g c = null;
    private int d = 0;
    private boolean e = false;
    private float f = 1.0f;
    private float g = 1.0f;
    private int h = 0;
    private int i = 0;
    private boolean j = false;
    private n k = null;
    private boolean l = false;

    @Override // com.tencent.liteav.basic.e.f.a
    public void d() {
    }

    public void a(EGLContext eGLContext, Surface surface) {
        TXCLog.i("TXGLSurfaceRenderThread", "surface-render: surface render start " + surface);
        b(eGLContext, surface);
    }

    public void a() {
        TXCLog.i("TXGLSurfaceRenderThread", "surface-render: surface render stop ");
        f();
    }

    public Surface b() {
        Surface b2;
        synchronized (this) {
            b2 = this.f807b != null ? this.f807b.b() : null;
        }
        return b2;
    }

    public void a(Runnable runnable) {
        synchronized (this) {
            if (this.f807b != null) {
                this.f807b.post(runnable);
            }
        }
    }

    public void a(final int i, final boolean z, final int i2, final int i3, final int i4, final int i5, final int i6, final boolean z2) {
        GLES20.glFinish();
        synchronized (this) {
            if (this.f807b != null) {
                this.f807b.post(new Runnable() { // from class: com.tencent.liteav.basic.e.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            d.this.b(i, z, i2, i3, i4, i5, i6, z2);
                        } catch (Exception unused) {
                            TXCLog.e("TXGLSurfaceRenderThread", "surface-render: render texture error occurred!");
                        }
                    }
                });
            }
        }
    }

    public void a(n nVar) {
        this.k = nVar;
        this.j = true;
    }

    @Override // com.tencent.liteav.basic.e.f.a
    public void c() {
        this.c = new g();
        if (this.c.c()) {
            this.c.a(k.e, k.a(j.NORMAL, false, false));
        }
    }

    @Override // com.tencent.liteav.basic.e.f.a
    public void e() {
        g gVar = this.c;
        if (gVar != null) {
            gVar.e();
            this.c = null;
        }
    }

    private void b(EGLContext eGLContext, Surface surface) {
        f();
        synchronized (this) {
            this.f806a = new HandlerThread("TXGLSurfaceRenderThread");
            this.f806a.start();
            this.f807b = new f(this.f806a.getLooper());
            this.f807b.a(this);
            this.f807b.d = eGLContext;
            this.f807b.c = surface;
            TXCLog.w("TXGLSurfaceRenderThread", "surface-render: create gl thread " + this.f806a.getName());
        }
        a(100);
    }

    private void f() {
        synchronized (this) {
            if (this.f807b != null) {
                f.a(this.f807b, this.f806a);
                TXCLog.w("TXGLSurfaceRenderThread", "surface-render: destroy gl thread");
            }
            this.f807b = null;
            this.f806a = null;
        }
    }

    private void a(int i) {
        synchronized (this) {
            if (this.f807b != null) {
                this.f807b.sendEmptyMessage(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        int i7 = i3;
        if (i4 != 0 && i7 != 0 && i5 != 0 && i6 != 0 && this.c != null) {
            if (this.l) {
                this.l = false;
                return;
            }
            if (z2) {
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16640);
                GLES20.glBindFramebuffer(36160, 0);
                if (this.f807b != null) {
                    this.f807b.c();
                }
                this.l = true;
            }
            this.h = i7;
            this.i = i4;
            GLES20.glViewport(0, 0, i7, i4);
            float f = i4 != 0 ? i7 / i4 : 1.0f;
            float f2 = i6 != 0 ? i5 / i6 : 1.0f;
            if (!(this.e == z && this.d == i2 && this.f == f && this.g == f2)) {
                this.e = z;
                this.d = i2;
                this.f = f;
                this.g = f2;
                int i8 = (720 - this.d) % 360;
                boolean z3 = i8 == 90 || i8 == 270;
                int i9 = z3 ? i4 : i7;
                if (!z3) {
                    i7 = i4;
                }
                this.c.a(i5, i6, i8, k.a(j.NORMAL, false, true), i9 / i7, z3 ? false : this.e, z3 ? this.e : false);
                if (z3) {
                    this.c.g();
                } else {
                    this.c.h();
                }
            }
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16640);
            GLES20.glBindFramebuffer(36160, 0);
            this.c.b(i);
            g();
            if (this.f807b != null) {
                this.f807b.c();
            }
        }
    }

    private void g() {
        int i;
        if (this.j) {
            int i2 = this.h;
            if (!(i2 == 0 || (i = this.i) == 0)) {
                boolean z = i2 <= i;
                int i3 = this.i;
                int i4 = this.h;
                if (i3 < i4) {
                    i3 = i4;
                }
                int i5 = this.i;
                int i6 = this.h;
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
                final n nVar = this.k;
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
            this.k = null;
            this.j = false;
        }
    }
}
