package com.tencent.liteav.basic.e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.liteav.basic.e.f;
import com.tencent.liteav.basic.log.TXCLog;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCGLSurfaceTextureThread.java */
/* loaded from: classes3.dex */
public class e implements f.a, l {
    private m d;

    /* renamed from: b  reason: collision with root package name */
    private volatile HandlerThread f813b = null;
    private volatile f c = null;
    private int[] e = null;
    private SurfaceTexture f = null;
    private boolean g = false;

    /* renamed from: a  reason: collision with root package name */
    public int f812a = 25;
    private long h = 0;
    private long i = 0;
    private float[] j = new float[16];

    @Override // com.tencent.liteav.basic.e.l
    public void a(int i, boolean z, int i2, int i3, int i4) {
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(int i) {
        this.f812a = i;
        b();
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a() {
        f();
    }

    @Override // com.tencent.liteav.basic.e.l
    public void setSurfaceTextureListener(m mVar) {
        this.d = mVar;
    }

    @Override // com.tencent.liteav.basic.e.l
    public SurfaceTexture getSurfaceTexture() {
        return this.f;
    }

    @Override // com.tencent.liteav.basic.e.l
    public EGLContext getGLContext() {
        EGLContext a2;
        synchronized (this) {
            a2 = this.c != null ? this.c.a() : null;
        }
        return a2;
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(Runnable runnable) {
        synchronized (this) {
            if (this.c != null) {
                this.c.post(runnable);
            }
        }
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(boolean z) {
        synchronized (this) {
            try {
                try {
                    if (this.c != null) {
                        this.c.removeCallbacksAndMessages(null);
                    }
                    this.g = false;
                } catch (Exception unused) {
                }
                if (!(this.f == null || this.e == null)) {
                    this.f.updateTexImage();
                    this.f.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.basic.e.e.1
                        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                            e.this.a(103, new Runnable() { // from class: com.tencent.liteav.basic.e.e.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    e.this.g = true;
                                    e.this.b(102);
                                }
                            });
                            surfaceTexture.setOnFrameAvailableListener(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.liteav.basic.e.f.a
    public void c() {
        h();
    }

    @Override // com.tencent.liteav.basic.e.f.a
    public void d() {
        SurfaceTexture surfaceTexture;
        a(102, 5L);
        if (i() && (surfaceTexture = this.f) != null && this.e != null) {
            try {
                surfaceTexture.updateTexImage();
                this.f.getTransformMatrix(this.j);
            } catch (Exception e) {
                TXCLog.e("TXGLSurfaceTextureThread", "onMsgRend Exception " + e.getMessage());
                e.printStackTrace();
            }
            m mVar = this.d;
            if (mVar != null) {
                mVar.onTextureProcess(this.e[0], this.j);
            }
        }
    }

    @Override // com.tencent.liteav.basic.e.f.a
    public void e() {
        g();
    }

    private void b() {
        f();
        synchronized (this) {
            this.f813b = new HandlerThread("TXGLSurfaceTextureThread");
            this.f813b.start();
            this.c = new f(this.f813b.getLooper());
            this.c.a(this);
            this.c.f818a = 1280;
            this.c.f819b = 720;
            TXCLog.w("TXGLSurfaceTextureThread", "create gl thread " + this.f813b.getName());
        }
        b(100);
    }

    private void f() {
        synchronized (this) {
            if (this.c != null) {
                f.a(this.c, this.f813b);
                TXCLog.w("TXGLSurfaceTextureThread", "destroy gl thread");
            }
            this.c = null;
            this.f813b = null;
        }
    }

    private void a(int i, long j) {
        synchronized (this) {
            if (this.c != null) {
                this.c.sendEmptyMessageDelayed(i, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        synchronized (this) {
            if (this.c != null) {
                this.c.sendEmptyMessage(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Runnable runnable) {
        synchronized (this) {
            if (this.c != null) {
                Message message = new Message();
                message.what = i;
                message.obj = runnable;
                this.c.sendMessage(message);
            }
        }
    }

    private void g() {
        TXCLog.w("TXGLSurfaceTextureThread", "destroy surface texture ");
        m mVar = this.d;
        if (mVar != null) {
            mVar.onSurfaceTextureDestroy(this.f);
        }
        SurfaceTexture surfaceTexture = this.f;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.f.release();
            this.g = false;
            this.f = null;
        }
        int[] iArr = this.e;
        if (iArr != null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.e = null;
        }
    }

    private void h() {
        TXCLog.w("TXGLSurfaceTextureThread", "init surface texture ");
        this.e = new int[1];
        this.e[0] = i.b();
        int[] iArr = this.e;
        if (iArr[0] <= 0) {
            this.e = null;
            return;
        }
        this.f = new SurfaceTexture(iArr[0]);
        this.f.setDefaultBufferSize(1280, 720);
        this.f.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.tencent.liteav.basic.e.e.2
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                e.this.a(103, new Runnable() { // from class: com.tencent.liteav.basic.e.e.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        e.this.g = true;
                        e.this.b(102);
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(null);
            }
        });
        m mVar = this.d;
        if (mVar != null) {
            mVar.onSurfaceTextureAvailable(this.f);
        }
    }

    private boolean i() {
        if (!this.g) {
            this.h = 0L;
            this.i = System.nanoTime();
            return false;
        }
        long nanoTime = System.nanoTime();
        long j = this.i;
        if (nanoTime < ((((this.h * 1000) * 1000) * 1000) / this.f812a) + j) {
            return false;
        }
        if (j == 0) {
            this.i = nanoTime;
        } else if (nanoTime > j + 1000000000) {
            this.h = 0L;
            this.i = nanoTime;
        }
        this.h++;
        return true;
    }
}
