package com.tencent.liteav.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.basic.e.j;
import com.tencent.liteav.basic.e.k;
import com.tencent.liteav.basic.e.l;
import com.tencent.liteav.basic.e.m;
import com.tencent.liteav.basic.e.n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.b;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes3.dex */
public class TXCGLSurfaceView extends TXCGLSurfaceViewBase implements SurfaceTexture.OnFrameAvailableListener, GLSurfaceView.Renderer, l {
    private boolean A;
    private n B;
    private int C;
    private int D;
    private int E;
    private m F;
    private final Queue<Runnable> G;

    /* renamed from: a  reason: collision with root package name */
    WeakReference<a> f1378a;
    private SurfaceTexture g;
    private EGLContext h;
    private g i;
    private boolean j;
    private int[] k;
    private float[] l;
    private int m;
    private boolean n;
    private float o;
    private float p;
    private int q;
    private long r;
    private long s;
    private int t;
    private boolean u;
    private boolean v;
    private Object w;
    private Handler x;
    private int y;
    private int z;

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
    }

    public TXCGLSurfaceView(Context context) {
        super(context);
        this.j = false;
        this.l = new float[16];
        this.m = 0;
        this.n = false;
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = 20;
        this.r = 0L;
        this.s = 0L;
        this.t = 12288;
        this.u = true;
        this.v = false;
        this.w = new Object();
        this.y = 0;
        this.z = 0;
        this.A = true;
        this.B = null;
        this.C = 0;
        this.G = new LinkedList();
        setEGLContextClientVersion(2);
        a(8, 8, 8, 8, 16, 0);
        setRenderer(this);
    }

    public TXCGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = false;
        this.l = new float[16];
        this.m = 0;
        this.n = false;
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = 20;
        this.r = 0L;
        this.s = 0L;
        this.t = 12288;
        this.u = true;
        this.v = false;
        this.w = new Object();
        this.y = 0;
        this.z = 0;
        this.A = true;
        this.B = null;
        this.C = 0;
        this.G = new LinkedList();
        setEGLContextClientVersion(2);
        a(8, 8, 8, 8, 16, 0);
        setRenderer(this);
    }

    public void setFPS(final int i) {
        b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.1
            @Override // java.lang.Runnable
            public void run() {
                TXCGLSurfaceView.this.q = i;
                if (TXCGLSurfaceView.this.q <= 0) {
                    TXCGLSurfaceView.this.q = 1;
                } else if (TXCGLSurfaceView.this.q > 60) {
                    TXCGLSurfaceView.this.q = 60;
                }
                TXCGLSurfaceView.this.s = 0L;
                TXCGLSurfaceView.this.r = 0L;
            }
        });
    }

    public void setRendMode(final int i) {
        b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.2
            @Override // java.lang.Runnable
            public void run() {
                TXCGLSurfaceView.this.C = i;
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16640);
            }
        });
    }

    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase
    protected void b() {
        m mVar = this.F;
        if (mVar != null) {
            mVar.onSurfaceTextureDestroy(null);
        }
    }

    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase
    protected void setRunInBackground(boolean z) {
        if (z) {
            synchronized (this) {
                TXCLog.d("TXCGLSurfaceView", "background capture enter background");
                this.c = true;
            }
            return;
        }
        b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    TXCLog.d("TXCGLSurfaceView", "background capture exit background");
                    TXCGLSurfaceView.this.c = false;
                }
            }
        });
    }

    public void setNotifyListener(a aVar) {
        this.f1378a = new WeakReference<>(aVar);
    }

    public void a(n nVar) {
        this.B = nVar;
        this.A = true;
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(int i, boolean z, int i2, int i3, int i4) {
        if (this.i != null) {
            synchronized (this) {
                if (!this.c) {
                    int width = getWidth();
                    int height = getHeight();
                    int i5 = this.C;
                    if (i5 == 0) {
                        this.D = 0;
                        this.E = 0;
                    } else if (i5 == 1) {
                        int[] a2 = a(width, height, i3, i4);
                        int i6 = a2[0];
                        int i7 = a2[1];
                        this.D = a2[2];
                        this.E = a2[3];
                        width = i6;
                        height = i7;
                    }
                    this.y = width;
                    this.z = height;
                    GLES20.glViewport(this.D, this.E, width, height);
                    float f = 1.0f;
                    float f2 = height != 0 ? width / height : 1.0f;
                    if (i4 != 0) {
                        f = i3 / i4;
                    }
                    if (!(this.n == z && this.m == i2 && this.o == f2 && this.p == f)) {
                        this.n = z;
                        this.m = i2;
                        this.o = f2;
                        this.p = f;
                        int i8 = (720 - this.m) % 360;
                        boolean z2 = i8 == 90 || i8 == 270;
                        int i9 = z2 ? height : width;
                        if (!z2) {
                            width = height;
                        }
                        this.i.a(i3, i4, i8, k.a(j.NORMAL, false, true), i9 / width, z2 ? false : this.n, z2 ? this.n : false);
                        if (z2) {
                            this.i.g();
                        } else {
                            this.i.h();
                        }
                    }
                    GLES20.glBindFramebuffer(36160, 0);
                    this.i.b(i);
                }
            }
        }
    }

    private int[] a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr = new int[4];
        float f = i2;
        float f2 = i;
        float f3 = i4 / i3;
        if (f / f2 > f3) {
            int i7 = (int) (f2 * f3);
            i6 = (i2 - i7) / 2;
            i2 = i7;
            i5 = 0;
        } else {
            int i8 = (int) (f / f3);
            i6 = 0;
            i5 = (i - i8) / 2;
            i = i8;
        }
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i5;
        iArr[3] = i6;
        return iArr;
    }

    @Override // com.tencent.liteav.basic.e.l
    public SurfaceTexture getSurfaceTexture() {
        return this.g;
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(int i) {
        this.q = i;
        this.j = false;
        this.B = null;
        this.A = false;
        c(true);
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a() {
        c(false);
    }

    @Override // com.tencent.liteav.basic.e.l
    public void setSurfaceTextureListener(m mVar) {
        this.F = mVar;
    }

    @Override // com.tencent.liteav.basic.e.l
    public EGLContext getGLContext() {
        return this.h;
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(Runnable runnable) {
        synchronized (this.G) {
            this.G.add(runnable);
        }
    }

    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase
    protected int c() {
        if (this.t != 12288) {
            TXCLog.e("TXCGLSurfaceView", "background capture swapbuffer error : " + this.t);
        }
        return this.t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        Handler handler;
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 21 && (handler = this.x) != null) {
            handler.getLooper().quitSafely();
        }
    }

    public void b(Runnable runnable) {
        synchronized (this.G) {
            this.G.add(runnable);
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

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.h = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        this.k = new int[1];
        this.k[0] = i.b();
        int[] iArr = this.k;
        if (iArr[0] <= 0) {
            this.k = null;
            TXCLog.e("TXCGLSurfaceView", "create oes texture error!! at glsurfaceview");
            return;
        }
        this.g = new SurfaceTexture(iArr[0]);
        if (Build.VERSION.SDK_INT >= 21) {
            Handler handler = this.x;
            if (handler != null) {
                handler.getLooper().quitSafely();
            }
            HandlerThread handlerThread = new HandlerThread("VideoCaptureThread");
            handlerThread.start();
            this.x = new Handler(handlerThread.getLooper());
            this.g.setOnFrameAvailableListener(this, this.x);
        } else {
            this.g.setOnFrameAvailableListener(this);
        }
        this.i = new g();
        if (this.i.c()) {
            this.i.a(k.e, k.a(j.NORMAL, false, false));
            m mVar = this.F;
            if (mVar != null) {
                mVar.onSurfaceTextureAvailable(this.g);
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        long currentTimeMillis;
        long j;
        long j2;
        a(this.G);
        while (true) {
            currentTimeMillis = System.currentTimeMillis();
            if (this.s == 0) {
                this.s = currentTimeMillis;
            }
            j = this.s;
            j2 = this.r;
            if (currentTimeMillis - j >= (1000 * j2) / this.q) {
                break;
            }
            g();
        }
        this.r = j2 + 1;
        if (currentTimeMillis - j > 2000) {
            this.r = 1L;
            this.s = System.currentTimeMillis();
        }
        if (!this.u) {
            try {
                synchronized (this) {
                    if (this.v) {
                        if (this.g != null) {
                            this.g.updateTexImage();
                            this.g.getTransformMatrix(this.l);
                        }
                        boolean z = false;
                        this.v = false;
                        if (this.F != null) {
                            this.F.onTextureProcess(this.k[0], this.l);
                        }
                        f();
                        synchronized (this) {
                            if (!this.c) {
                                z = true;
                            }
                        }
                        if (z) {
                            this.t = d();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void f() {
        if (this.A) {
            if (!(this.y == 0 || this.z == 0)) {
                boolean z = getWidth() <= getHeight();
                int i = this.z;
                int i2 = this.y;
                if (i < i2) {
                    i = i2;
                }
                int i3 = this.z;
                int i4 = this.y;
                if (i3 >= i4) {
                    i3 = i4;
                }
                if (z) {
                    i = i3;
                    i3 = i;
                }
                final ByteBuffer allocate = ByteBuffer.allocate(i * i3 * 4);
                final Bitmap createBitmap = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                allocate.position(0);
                GLES20.glReadPixels(this.D, this.E, i, i3, 6408, 5121, allocate);
                final int i5 = i;
                final int i6 = i3;
                new Thread(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.4
                    @Override // java.lang.Runnable
                    public void run() {
                        allocate.position(0);
                        createBitmap.copyPixelsFromBuffer(allocate);
                        Matrix matrix = new Matrix();
                        matrix.setScale(1.0f, -1.0f);
                        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, i5, i6, matrix, false);
                        if (TXCGLSurfaceView.this.B != null) {
                            TXCGLSurfaceView.this.B.onTakePhotoComplete(createBitmap2);
                            TXCGLSurfaceView.this.B = null;
                        }
                        createBitmap.recycle();
                    }
                }).start();
            }
            this.A = false;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (!this.j) {
            b.a(this.f1378a, 1007, "首帧画面采集完成");
            this.j = true;
        }
        this.u = false;
        synchronized (this) {
            this.v = true;
        }
    }

    @Override // com.tencent.liteav.basic.e.l
    public void a(boolean z) {
        this.u = true;
        if (z) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            this.t = d();
        }
        synchronized (this) {
            if (this.v) {
                this.v = false;
                if (this.g != null) {
                    this.g.updateTexImage();
                }
            }
        }
    }

    public void b(final boolean z) {
        synchronized (this.w) {
            b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.5
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (TXCGLSurfaceView.this.w) {
                        TXCGLSurfaceView.this.a(z);
                        TXCGLSurfaceView.this.w.notifyAll();
                    }
                }
            });
            try {
                this.w.wait(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void g() {
        try {
            Thread.sleep(15L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
