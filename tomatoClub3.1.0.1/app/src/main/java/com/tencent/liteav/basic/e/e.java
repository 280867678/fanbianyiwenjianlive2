package com.tencent.liteav.basic.e;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.liteav.basic.e.f;
import com.tencent.liteav.basic.log.TXCLog;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCGLSurfaceTextureThread.java */
/* loaded from: classes2.dex */
public class e implements f.b, l {
    private m d;
    private volatile HandlerThread b = null;
    private volatile f c = null;
    private int[] e = null;
    private SurfaceTexture f = null;
    private boolean g = false;
    public int a = 25;
    private long h = 0;
    private long i = 0;
    private float[] j = new float[16];

    /* compiled from: TXCGLSurfaceTextureThread.java */
    /* loaded from: classes2.dex */
    class a implements SurfaceTexture.OnFrameAvailableListener {

        /* compiled from: TXCGLSurfaceTextureThread.java */
        /* renamed from: com.tencent.liteav.basic.e.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class RunnableC0113a implements Runnable {
            RunnableC0113a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.g = true;
                e.this.b(102);
            }
        }

        a() {
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            e.this.a(103, new RunnableC0113a());
            surfaceTexture.setOnFrameAvailableListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCGLSurfaceTextureThread.java */
    /* loaded from: classes2.dex */
    public class b implements SurfaceTexture.OnFrameAvailableListener {

        /* compiled from: TXCGLSurfaceTextureThread.java */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.g = true;
                e.this.b(102);
            }
        }

        b() {
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            e.this.a(103, new a());
            surfaceTexture.setOnFrameAvailableListener(null);
        }
    }

    private void b() {
        f();
        synchronized (this) {
            this.b = new HandlerThread("TXGLSurfaceTextureThread");
            this.b.start();
            this.c = new f(this.b.getLooper());
            this.c.a(this);
            this.c.a = 1280;
            this.c.b = 720;
            TXCLog.w("TXGLSurfaceTextureThread", "create gl thread " + this.b.getName());
        }
        b(100);
    }

    private void f() {
        synchronized (this) {
            if (this.c != null) {
                f.a(this.c, this.b);
                TXCLog.w("TXGLSurfaceTextureThread", "destroy gl thread");
            }
            this.c = null;
            this.b = null;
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
        this.f.setOnFrameAvailableListener(new b());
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
        if (nanoTime < ((((this.h * 1000) * 1000) * 1000) / this.a) + j) {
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

    @Override // com.tencent.liteav.basic.e.l
    public void a(int i, boolean z, int i2, int i3, int i4) {
    }

    @Override // com.tencent.liteav.basic.e.f.b
    public void c() {
        h();
    }

    @Override // com.tencent.liteav.basic.e.f.b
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

    @Override // com.tencent.liteav.basic.e.f.b
    public void e() {
        g();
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
    public SurfaceTexture getSurfaceTexture() {
        return this.f;
    }

    @Override // com.tencent.liteav.basic.e.l
    public void setSurfaceTextureListener(m mVar) {
        this.d = mVar;
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(int i) {
        this.a = i;
        b();
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a() {
        f();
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
                    this.f.setOnFrameAvailableListener(new a());
                }
            } catch (Throwable th) {
                throw th;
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

    private void a(int i, long j) {
        synchronized (this) {
            if (this.c != null) {
                this.c.sendEmptyMessageDelayed(i, j);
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
}
