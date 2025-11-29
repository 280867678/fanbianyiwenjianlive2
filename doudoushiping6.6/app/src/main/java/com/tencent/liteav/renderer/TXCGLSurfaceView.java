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
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.AbstractC12447l;
import com.tencent.liteav.basic.p363e.AbstractC12448m;
import com.tencent.liteav.basic.p363e.AbstractC12449n;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import com.tencent.liteav.basic.util.C12462b;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes5.dex */
public class TXCGLSurfaceView extends TXCGLSurfaceViewBase implements SurfaceTexture.OnFrameAvailableListener, GLSurfaceView.Renderer, AbstractC12447l {

    /* renamed from: A */
    private boolean f44958A;

    /* renamed from: B */
    private AbstractC12449n f44959B;

    /* renamed from: C */
    private int f44960C;

    /* renamed from: D */
    private int f44961D;

    /* renamed from: E */
    private int f44962E;

    /* renamed from: F */
    private AbstractC12448m f44963F;

    /* renamed from: G */
    private final Queue<Runnable> f44964G;

    /* renamed from: a */
    WeakReference<AbstractC12414a> f44965a;

    /* renamed from: g */
    private SurfaceTexture f44966g;

    /* renamed from: h */
    private EGLContext f44967h;

    /* renamed from: i */
    private C12431g f44968i;

    /* renamed from: j */
    private boolean f44969j;

    /* renamed from: k */
    private int[] f44970k;

    /* renamed from: l */
    private float[] f44971l;

    /* renamed from: m */
    private int f44972m;

    /* renamed from: n */
    private boolean f44973n;

    /* renamed from: o */
    private float f44974o;

    /* renamed from: p */
    private float f44975p;

    /* renamed from: q */
    private int f44976q;

    /* renamed from: r */
    private long f44977r;

    /* renamed from: s */
    private long f44978s;

    /* renamed from: t */
    private int f44979t;

    /* renamed from: u */
    private boolean f44980u;

    /* renamed from: v */
    private boolean f44981v;

    /* renamed from: w */
    private Object f44982w;

    /* renamed from: x */
    private Handler f44983x;

    /* renamed from: y */
    private int f44984y;

    /* renamed from: z */
    private int f44985z;

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
    }

    public TXCGLSurfaceView(Context context) {
        super(context);
        this.f44969j = false;
        this.f44971l = new float[16];
        this.f44972m = 0;
        this.f44973n = false;
        this.f44974o = 1.0f;
        this.f44975p = 1.0f;
        this.f44976q = 20;
        this.f44977r = 0L;
        this.f44978s = 0L;
        this.f44979t = 12288;
        this.f44980u = true;
        this.f44981v = false;
        this.f44982w = new Object();
        this.f44984y = 0;
        this.f44985z = 0;
        this.f44958A = true;
        this.f44959B = null;
        this.f44960C = 0;
        this.f44964G = new LinkedList();
        setEGLContextClientVersion(2);
        m28007a(8, 8, 8, 8, 16, 0);
        setRenderer(this);
    }

    public TXCGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f44969j = false;
        this.f44971l = new float[16];
        this.f44972m = 0;
        this.f44973n = false;
        this.f44974o = 1.0f;
        this.f44975p = 1.0f;
        this.f44976q = 20;
        this.f44977r = 0L;
        this.f44978s = 0L;
        this.f44979t = 12288;
        this.f44980u = true;
        this.f44981v = false;
        this.f44982w = new Object();
        this.f44984y = 0;
        this.f44985z = 0;
        this.f44958A = true;
        this.f44959B = null;
        this.f44960C = 0;
        this.f44964G = new LinkedList();
        setEGLContextClientVersion(2);
        m28007a(8, 8, 8, 8, 16, 0);
        setRenderer(this);
    }

    public void setFPS(final int i) {
        m28013b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.1
            @Override // java.lang.Runnable
            public void run() {
                TXCGLSurfaceView.this.f44976q = i;
                if (TXCGLSurfaceView.this.f44976q <= 0) {
                    TXCGLSurfaceView.this.f44976q = 1;
                } else if (TXCGLSurfaceView.this.f44976q > 60) {
                    TXCGLSurfaceView.this.f44976q = 60;
                }
                TXCGLSurfaceView.this.f44978s = 0L;
                TXCGLSurfaceView.this.f44977r = 0L;
            }
        });
    }

    public void setRendMode(final int i) {
        m28013b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.2
            @Override // java.lang.Runnable
            public void run() {
                TXCGLSurfaceView.this.f44960C = i;
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16640);
            }
        });
    }

    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase
    /* renamed from: b */
    protected void mo28005b() {
        AbstractC12448m mVar = this.f44963F;
        if (mVar != null) {
            mVar.onSurfaceTextureDestroy(null);
        }
    }

    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase
    protected void setRunInBackground(boolean z) {
        if (z) {
            synchronized (this) {
                TXCLog.m29917d("TXCGLSurfaceView", "background capture enter background");
                this.f45000c = true;
            }
            return;
        }
        m28013b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    TXCLog.m29917d("TXCGLSurfaceView", "background capture exit background");
                    TXCGLSurfaceView.this.f45000c = false;
                }
            }
        });
    }

    public void setNotifyListener(AbstractC12414a aVar) {
        this.f44965a = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public void m28024a(AbstractC12449n nVar) {
        this.f44959B = nVar;
        this.f44958A = true;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28025a(int i, boolean z, int i2, int i3, int i4) {
        if (this.f44968i != null) {
            synchronized (this) {
                if (!this.f45000c) {
                    int width = getWidth();
                    int height = getHeight();
                    int i5 = this.f44960C;
                    if (i5 == 0) {
                        this.f44961D = 0;
                        this.f44962E = 0;
                    } else if (i5 == 1) {
                        int[] a = m28026a(width, height, i3, i4);
                        int i6 = a[0];
                        int i7 = a[1];
                        this.f44961D = a[2];
                        this.f44962E = a[3];
                        width = i6;
                        height = i7;
                    }
                    this.f44984y = width;
                    this.f44985z = height;
                    GLES20.glViewport(this.f44961D, this.f44962E, width, height);
                    float f = 1.0f;
                    float f2 = height != 0 ? width / height : 1.0f;
                    if (i4 != 0) {
                        f = i3 / i4;
                    }
                    if (!(this.f44973n == z && this.f44972m == i2 && this.f44974o == f2 && this.f44975p == f)) {
                        this.f44973n = z;
                        this.f44972m = i2;
                        this.f44974o = f2;
                        this.f44975p = f;
                        int i8 = (720 - this.f44972m) % 360;
                        boolean z2 = i8 == 90 || i8 == 270;
                        int i9 = z2 ? height : width;
                        if (!z2) {
                            width = height;
                        }
                        this.f44968i.m30036a(i3, i4, i8, C12445k.m29993a(EnumC12444j.NORMAL, false, true), i9 / width, z2 ? false : this.f44973n, z2 ? this.f44973n : false);
                        if (z2) {
                            this.f44968i.m30021g();
                        } else {
                            this.f44968i.m30020h();
                        }
                    }
                    GLES20.glBindFramebuffer(36160, 0);
                    this.f44968i.m30027b(i);
                }
            }
        }
    }

    /* renamed from: a */
    private int[] m28026a(int i, int i2, int i3, int i4) {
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

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    public SurfaceTexture getSurfaceTexture() {
        return this.f44966g;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28027a(int i) {
        this.f44976q = i;
        this.f44969j = false;
        this.f44959B = null;
        this.f44958A = false;
        m28001c(true);
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28028a() {
        m28001c(false);
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    public void setSurfaceTextureListener(AbstractC12448m mVar) {
        this.f44963F = mVar;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    public EGLContext getGLContext() {
        return this.f44967h;
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28019a(Runnable runnable) {
        synchronized (this.f44964G) {
            this.f44964G.add(runnable);
        }
    }

    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase
    /* renamed from: c */
    protected int mo28003c() {
        if (this.f44979t != 12288) {
            TXCLog.m29916e("TXCGLSurfaceView", "background capture swapbuffer error : " + this.f44979t);
        }
        return this.f44979t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.renderer.TXCGLSurfaceViewBase, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        Handler handler;
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 21 && (handler = this.f44983x) != null) {
            handler.getLooper().quitSafely();
        }
    }

    /* renamed from: b */
    public void m28013b(Runnable runnable) {
        synchronized (this.f44964G) {
            this.f44964G.add(runnable);
        }
    }

    /* renamed from: a */
    private boolean m28018a(Queue<Runnable> queue) {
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
        this.f44967h = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        this.f44970k = new int[1];
        this.f44970k[0] = C12441i.m29996b();
        int[] iArr = this.f44970k;
        if (iArr[0] <= 0) {
            this.f44970k = null;
            TXCLog.m29916e("TXCGLSurfaceView", "create oes texture error!! at glsurfaceview");
            return;
        }
        this.f44966g = new SurfaceTexture(iArr[0]);
        if (Build.VERSION.SDK_INT >= 21) {
            Handler handler = this.f44983x;
            if (handler != null) {
                handler.getLooper().quitSafely();
            }
            HandlerThread handlerThread = new HandlerThread("VideoCaptureThread");
            handlerThread.start();
            this.f44983x = new Handler(handlerThread.getLooper());
            this.f44966g.setOnFrameAvailableListener(this, this.f44983x);
        } else {
            this.f44966g.setOnFrameAvailableListener(this);
        }
        this.f44968i = new C12431g();
        if (this.f44968i.mo29655c()) {
            this.f44968i.m30028a(C12445k.f42672e, C12445k.m29993a(EnumC12444j.NORMAL, false, false));
            AbstractC12448m mVar = this.f44963F;
            if (mVar != null) {
                mVar.onSurfaceTextureAvailable(this.f44966g);
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        long currentTimeMillis;
        long j;
        long j2;
        m28018a(this.f44964G);
        while (true) {
            currentTimeMillis = System.currentTimeMillis();
            if (this.f44978s == 0) {
                this.f44978s = currentTimeMillis;
            }
            j = this.f44978s;
            j2 = this.f44977r;
            if (currentTimeMillis - j >= (1000 * j2) / this.f44976q) {
                break;
            }
            m28009g();
        }
        this.f44977r = j2 + 1;
        if (currentTimeMillis - j > C6676a.f21793f) {
            this.f44977r = 1L;
            this.f44978s = System.currentTimeMillis();
        }
        if (!this.f44980u) {
            try {
                synchronized (this) {
                    if (this.f44981v) {
                        if (this.f44966g != null) {
                            this.f44966g.updateTexImage();
                            this.f44966g.getTransformMatrix(this.f44971l);
                        }
                        boolean z = false;
                        this.f44981v = false;
                        if (this.f44963F != null) {
                            this.f44963F.onTextureProcess(this.f44970k[0], this.f44971l);
                        }
                        m28010f();
                        synchronized (this) {
                            if (!this.f45000c) {
                                z = true;
                            }
                        }
                        if (z) {
                            this.f44979t = m28000d();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: f */
    private void m28010f() {
        if (this.f44958A) {
            if (!(this.f44984y == 0 || this.f44985z == 0)) {
                boolean z = getWidth() <= getHeight();
                int i = this.f44985z;
                int i2 = this.f44984y;
                if (i < i2) {
                    i = i2;
                }
                int i3 = this.f44985z;
                int i4 = this.f44984y;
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
                GLES20.glReadPixels(this.f44961D, this.f44962E, i, i3, 6408, 5121, allocate);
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
                        if (TXCGLSurfaceView.this.f44959B != null) {
                            TXCGLSurfaceView.this.f44959B.onTakePhotoComplete(createBitmap2);
                            TXCGLSurfaceView.this.f44959B = null;
                        }
                        createBitmap.recycle();
                    }
                }).start();
            }
            this.f44958A = false;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (!this.f44969j) {
            C12462b.m29887a(this.f44965a, 1007, "首帧画面采集完成");
            this.f44969j = true;
        }
        this.f44980u = false;
        synchronized (this) {
            this.f44981v = true;
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12447l
    /* renamed from: a */
    public void mo28017a(boolean z) {
        this.f44980u = true;
        if (z) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            this.f44979t = m28000d();
        }
        synchronized (this) {
            if (this.f44981v) {
                this.f44981v = false;
                if (this.f44966g != null) {
                    this.f44966g.updateTexImage();
                }
            }
        }
    }

    /* renamed from: b */
    public void m28012b(final boolean z) {
        synchronized (this.f44982w) {
            m28013b(new Runnable() { // from class: com.tencent.liteav.renderer.TXCGLSurfaceView.5
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (TXCGLSurfaceView.this.f44982w) {
                        TXCGLSurfaceView.this.mo28017a(z);
                        TXCGLSurfaceView.this.f44982w.notifyAll();
                    }
                }
            });
            try {
                this.f44982w.wait(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    private void m28009g() {
        try {
            Thread.sleep(15L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
