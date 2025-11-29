package com.tencent.liteav.beauty;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.h;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.b.a;
import com.tencent.liteav.beauty.b.ah;
import com.tencent.liteav.beauty.b.c;
import com.tencent.liteav.beauty.b.l;
import com.tencent.liteav.beauty.b.m;
import com.tencent.liteav.beauty.b.p;
import com.tencent.liteav.beauty.b.r;
import com.tencent.liteav.beauty.b.t;
import com.tencent.liteav.beauty.b.v;
import com.tencent.liteav.beauty.d;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TXCFilterDrawer.java */
/* loaded from: classes3.dex */
public class b extends HandlerThread {
    private float[] D;
    private Bitmap O;
    private Bitmap P;
    private float Q;
    private float R;
    private float S;
    private r T;
    private boolean ad;
    private Handler ag;
    private a ah;
    private Context m;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private boolean n = true;
    private d.C0077d o = null;
    private int p = -1;
    private int q = -1;
    private int r = -1;
    private int s = -1;
    private int t = -1;
    private int u = -1;
    private int v = -1;
    private int w = -1;
    private float x = 1.0f;
    private int y = -1;
    private int z = -1;
    private int A = 0;
    private int B = 0;
    private boolean C = false;
    private int E = 0;
    private int F = 0;
    private com.tencent.liteav.basic.e.a G = null;
    private Bitmap H = null;
    private p I = null;
    private v J = null;
    private com.tencent.liteav.beauty.b.b K = null;
    private com.tencent.liteav.beauty.b.a.a L = null;
    private com.tencent.liteav.beauty.b.b.a M = null;
    private c N = null;
    private t U = null;
    private ah V = null;
    private m W = null;
    private l X = null;
    private g Y = null;
    private g Z = null;
    private h aa = null;
    private g ab = null;
    private final Queue<Runnable> ac = new LinkedList();

    /* renamed from: a  reason: collision with root package name */
    boolean f874a = false;
    private Object ae = new Object();
    private Object af = new Object();
    private float ai = 0.5f;
    private int aj = 0;
    private int ak = 0;
    private int al = 0;
    private int am = 0;
    private int an = 0;
    private boolean ao = false;
    private com.tencent.liteav.beauty.a.a.c ap = null;
    private com.tencent.liteav.beauty.a.a.a aq = null;
    private Bitmap ar = null;
    private List<d.C0077d> as = null;
    private long at = 0;
    private int au = 0;
    private final int av = 100;
    private final float aw = 1000.0f;
    private byte[] ax = null;
    private int[] ay = null;
    private boolean az = false;
    private byte[] aA = null;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f875b = null;
    protected int[] c = null;
    private int aB = -1;
    private int aC = 0;
    private int aD = 1;
    private int aE = this.aB;
    private e aF = null;
    private WeakReference<com.tencent.liteav.basic.d.a> aG = new WeakReference<>(null);
    a d = new a();
    a e = new a();
    a f = new a();
    private i.b aH = new i.b() { // from class: com.tencent.liteav.beauty.b.11
    };

    public void a(String str) {
    }

    public void a(String str, boolean z) {
    }

    public void a(boolean z) {
    }

    public void g(int i) {
    }

    public void h(int i) {
    }

    public void i(int i) {
    }

    public void j(int i) {
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, boolean z) {
        super("TXCFilterDrawer");
        this.m = null;
        this.m = context;
        this.ag = new Handler(this.m.getMainLooper());
        this.ad = z;
    }

    public synchronized boolean a(d.b bVar) {
        boolean z;
        z = true;
        if (!bVar.j) {
            if (this.ah == null) {
                start();
                this.ah = new a(getLooper(), this.m);
            }
            this.ah.obtainMessage(0, bVar).sendToTarget();
            this.ah.b();
        } else {
            z = c(bVar);
        }
        return z;
    }

    public int a(int i, int i2) {
        int willAddWatermark;
        a(this.ac);
        boolean z = this.x != 1.0f;
        GLES20.glViewport(0, 0, this.v, this.w);
        g gVar = this.Z;
        if (gVar != null) {
            if (4 == i2) {
                gVar.a(this.D);
            }
            i = this.Z.a(i);
        }
        if (this.K != null && (this.ak > 0 || this.al > 0 || this.an > 0)) {
            i = this.K.a(i);
        }
        r rVar = this.T;
        if (rVar != null) {
            i = rVar.a(i);
        }
        GLES20.glViewport(0, 0, this.t, this.u);
        m mVar = this.W;
        if (mVar != null) {
            i = mVar.a(i);
            z = false;
        }
        l lVar = this.X;
        if (lVar != null) {
            i = lVar.a(i);
            z = false;
        }
        if (z) {
            c(this.t, this.u);
            if (this.ab != null) {
                GLES20.glViewport(0, 0, this.t, this.u);
                i = this.ab.a(i);
            }
        }
        e eVar = this.aF;
        if (eVar != null && (willAddWatermark = eVar.willAddWatermark(i, this.t, this.u)) > 0) {
            i = willAddWatermark;
        }
        GLES20.glViewport(0, 0, this.t, this.u);
        ah ahVar = this.V;
        if (ahVar != null) {
            i = ahVar.a(i);
        }
        if (this.Y != null) {
            GLES20.glViewport(0, 0, this.y, this.z);
            i = this.Y.a(i);
        }
        m(i);
        return i;
    }

    public int a(byte[] bArr, int i) {
        a(bArr);
        if (!this.ad) {
            byte[] bArr2 = (byte[]) bArr.clone();
            this.ah.obtainMessage(2, bArr2).sendToTarget();
            if (!this.az) {
                TXCLog.i("TXCFilterDrawer", "First Frame, clear queue");
                NativeLoad.getInstance();
                NativeLoad.nativeClearQueue();
            }
            this.ah.obtainMessage(3, i, 0).sendToTarget();
            a(bArr2, this.az);
            this.az = true;
            return -1;
        }
        b(bArr);
        return n(i);
    }

    public void a(final float f) {
        this.ai = f;
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.T != null) {
                    b.this.T.a(f);
                }
            }
        });
    }

    public void a(final float[] fArr) {
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.6
            @Override // java.lang.Runnable
            public void run() {
                b.this.D = fArr;
            }
        });
    }

    private void a(com.tencent.liteav.basic.e.a aVar, int i, int i2, int i3, int i4, boolean z, int i5, int i6) {
        if (this.Z == null) {
            TXCLog.i("TXCFilterDrawer", "Create CropFilter");
            if (4 == i6) {
                this.Z = new g("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "#extension GL_OES_EGL_image_external : require\n\nvarying lowp vec2 textureCoordinate;\n \nuniform samplerExternalOES inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}", true);
            } else {
                this.Z = new g();
            }
            if (true == this.Z.c()) {
                this.Z.a(true);
            } else {
                TXCLog.e("TXCFilterDrawer", "mInputCropFilter init failed!");
            }
        }
        int i7 = i3;
        this.Z.a(i7, i4);
        float[] a2 = this.Z.a(this.p, this.q, null, aVar, i6);
        int i8 = (720 - i5) % 360;
        int i9 = (i8 == 90 || i8 == 270) ? i4 : i7;
        if (!(i8 == 90 || i8 == 270)) {
            i7 = i4;
        }
        this.Z.a(i, i2, i8, a2, i9 / i7, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3, int i4, int i5, int i6) {
        synchronized (this.af) {
            int i7 = ((i6 - i3) + 360) % 360;
            TXCLog.i("TXCFilterDrawer", "real outputAngle " + i7);
            if (this.Y == null) {
                if (i == i4 && i2 == i5 && i7 == 0) {
                    TXCLog.i("TXCFilterDrawer", "Don't need change output Image, don't create out filter!");
                    return;
                }
                this.Y = new g();
                if (true == this.Y.c()) {
                    this.Y.a(true);
                } else {
                    TXCLog.e("TXCFilterDrawer", "mOutputZoomFilter init failed!");
                }
            }
            this.Y.a(i4, i5);
            this.Y.a((720 - i7) % 360, (FloatBuffer) null);
        }
    }

    public void a(final Bitmap bitmap, final float f, final float f2, final float f3) {
        if (this.o == null) {
            this.o = new d.C0077d();
        }
        Bitmap bitmap2 = this.o.f935a;
        if (!(bitmap2 == null || bitmap == null || true != bitmap2.equals(bitmap))) {
            d.C0077d dVar = this.o;
            if (f == dVar.f936b && f2 == dVar.c && f3 == dVar.d) {
                Log.d("TXCFilterDrawer", "Same Water Mark; don't set again");
                return;
            }
        }
        d.C0077d dVar2 = this.o;
        dVar2.f935a = bitmap;
        dVar2.f936b = f;
        dVar2.c = f2;
        dVar2.d = f3;
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.8
            @Override // java.lang.Runnable
            public void run() {
                if (bitmap != null) {
                    com.tencent.liteav.beauty.a.a().e();
                }
                if (bitmap != null) {
                    if (b.this.V == null) {
                        if (b.this.t <= 0 || b.this.u <= 0) {
                            TXCLog.e("TXCFilterDrawer", "output Width and Height is error!");
                            return;
                        }
                        b.this.V = new ah();
                        b.this.V.a(true);
                        if (!b.this.V.c()) {
                            TXCLog.e("TXCFilterDrawer", "mWatermarkFilter.init failed!");
                            b.this.V.e();
                            b.this.V = null;
                            return;
                        }
                        b.this.V.a(b.this.t, b.this.u);
                    }
                    b.this.V.d(true);
                    b.this.V.a(bitmap, f, f2, f3);
                } else if (b.this.V != null) {
                    b.this.V.e();
                    b.this.V = null;
                }
            }
        });
    }

    public void a(final List<d.C0077d> list) {
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.9
            @Override // java.lang.Runnable
            public void run() {
                b.this.as = list;
                List list2 = list;
                if ((list2 == null || list2.size() == 0) && b.this.ar == null && b.this.V != null) {
                    b.this.V.e();
                    b.this.V = null;
                    return;
                }
                List list3 = list;
                if (list3 != null && list3.size() != 0) {
                    if (b.this.V == null) {
                        if (b.this.t <= 0 || b.this.u <= 0) {
                            Log.e("TXCFilterDrawer", "output Width and Height is error!");
                            return;
                        }
                        b.this.V = new ah();
                        b.this.V.a(true);
                        if (!b.this.V.c()) {
                            Log.e("TXCFilterDrawer", "mWatermarkFilter.init failed!");
                            b.this.V.e();
                            b.this.V = null;
                            return;
                        }
                        b.this.V.a(b.this.t, b.this.u);
                    }
                    b.this.V.d(true);
                    b.this.V.a(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e eVar) {
        TXCLog.i("TXCFilterDrawer", "set listener");
        this.aF = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.tencent.liteav.basic.d.a aVar) {
        TXCLog.i("TXCFilterDrawer", "set notify");
        this.aG = new WeakReference<>(aVar);
    }

    private int m(int i) {
        int i2 = this.F;
        if (i2 == 0) {
            e eVar = this.aF;
            if (eVar != null) {
                eVar.didProcessFrame(i, this.y, this.z, TXCTimeUtil.getTimeTick());
            }
            return i;
        } else if (1 == i2 || 3 == i2 || 2 == i2) {
            GLES20.glViewport(0, 0, this.y, this.z);
            if (this.J == null) {
                TXCLog.e("TXCFilterDrawer", "mRGBA2I420Filter is null!");
                return i;
            }
            GLES20.glBindFramebuffer(36160, this.f875b[0]);
            this.J.b(i);
            if (2 == this.F) {
                b(this.y, this.z);
            } else {
                b(this.y, (this.z * 3) / 8);
            }
            GLES20.glBindFramebuffer(36160, 0);
            return i;
        } else {
            TXCLog.e("TXCFilterDrawer", "Don't support format!");
            return -1;
        }
    }

    private int b(int i, int i2) {
        if (true == this.ad) {
            if (this.aF != null) {
                NativeLoad.getInstance();
                NativeLoad.nativeGlReadPixs(i, i2, this.ax);
                this.aF.didProcessFrame(this.ax, this.y, this.z, this.F, TXCTimeUtil.getTimeTick());
            } else if (this.aA != null) {
                NativeLoad.getInstance();
                NativeLoad.nativeGlReadPixs(i, i2, this.aA);
            }
        } else if (3 == i.a()) {
            if (0 == this.at) {
                this.at = TXCTimeUtil.getTimeTick();
            }
            int i3 = this.au + 1;
            this.au = i3;
            if (i3 >= 100) {
                float timeTick = 100.0f / (((float) (TXCTimeUtil.getTimeTick() - this.at)) / 1000.0f);
                TXCLog.i("TXCFilterDrawer", "Real fps " + timeTick);
                this.au = 0;
                this.at = TXCTimeUtil.getTimeTick();
            }
            GLES30.glPixelStorei(3333, 1);
            if (Build.VERSION.SDK_INT >= 18) {
                GLES30.glReadBuffer(1029);
            }
            GLES30.glBindBuffer(35051, this.ay[0]);
            NativeLoad.getInstance();
            ByteBuffer byteBuffer = null;
            NativeLoad.nativeGlReadPixs(i, i2, null);
            if (Build.VERSION.SDK_INT < 18 || (byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, i * i2 * 4, 1)) != null) {
                NativeLoad.getInstance();
                NativeLoad.nativeGlMapBufferToQueue(i, i2, byteBuffer);
                if (Build.VERSION.SDK_INT >= 18) {
                    GLES30.glUnmapBuffer(35051);
                }
                GLES30.glBindBuffer(35051, 0);
            } else {
                TXCLog.e("TXCFilterDrawer", "glMapBufferRange is null");
                return -1;
            }
        } else {
            NativeLoad.getInstance();
            NativeLoad.nativeGlReadPixsToQueue(i, i2);
        }
        return 0;
    }

    public void a(final int i) {
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.10
            @Override // java.lang.Runnable
            public void run() {
                b.this.F = i;
            }
        });
    }

    private void a(byte[] bArr, boolean z) {
        if (!z) {
            e eVar = this.aF;
            if (eVar != null) {
                eVar.didProcessFrame(bArr, this.y, this.z, this.F, TXCTimeUtil.getTimeTick());
            } else {
                TXCLog.i("TXCFilterDrawer", "First Frame, don't process!");
            }
        } else {
            int i = this.z;
            i = (i * 3) / 8;
            if (2 != this.F) {
            }
            if (this.aF != null) {
                NativeLoad.getInstance();
                if (true == NativeLoad.nativeGlReadPixsFromQueue(this.y, i, this.ax)) {
                    this.aF.didProcessFrame(this.ax, this.y, this.z, this.F, TXCTimeUtil.getTimeTick());
                    return;
                }
                TXCLog.d("TXCFilterDrawer", "nativeGlReadPixsFromQueue Failed");
                this.aF.didProcessFrame(bArr, this.y, this.z, this.F, TXCTimeUtil.getTimeTick());
                return;
            }
            NativeLoad.getInstance();
            if (!NativeLoad.nativeGlReadPixsFromQueue(this.y, i, this.aA)) {
                TXCLog.d("TXCFilterDrawer", "nativeGlReadPixsFromQueue Failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n(int i) {
        GLES20.glViewport(0, 0, this.p, this.q);
        return a(this.I.r(), i);
    }

    public void a(byte[] bArr) {
        this.aA = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(byte[] bArr) {
        p pVar = this.I;
        if (pVar == null) {
            TXCLog.e("TXCFilterDrawer", "mI4202RGBAFilter is null!");
        } else {
            pVar.a(bArr);
        }
    }

    public void a() {
        if (!this.ad) {
            a aVar = this.ah;
            if (aVar != null) {
                aVar.obtainMessage(1).sendToTarget();
                try {
                    this.d.b();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } else {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        TXCLog.i("TXCFilterDrawer", "come into releaseInternal");
        this.az = false;
        p pVar = this.I;
        if (pVar != null) {
            pVar.e();
            this.I = null;
        }
        v vVar = this.J;
        if (vVar != null) {
            vVar.e();
            this.J = null;
        }
        c();
        r rVar = this.T;
        if (rVar != null) {
            rVar.e();
            this.T = null;
        }
        t tVar = this.U;
        if (tVar != null) {
            tVar.a();
            this.U = null;
        }
        h hVar = this.aa;
        if (hVar != null) {
            hVar.e();
            this.aa = null;
        }
        g gVar = this.Z;
        if (gVar != null) {
            gVar.e();
            this.Z = null;
        }
        g gVar2 = this.Y;
        if (gVar2 != null) {
            gVar2.e();
            this.Y = null;
        }
        ah ahVar = this.V;
        if (ahVar != null) {
            ahVar.e();
            this.V = null;
        }
        m mVar = this.W;
        if (mVar != null) {
            mVar.a();
            this.W = null;
        }
        l lVar = this.X;
        if (lVar != null) {
            lVar.e();
            this.X = null;
        }
        g gVar3 = this.ab;
        if (gVar3 != null) {
            gVar3.e();
            this.ab = null;
        }
        int[] iArr = this.f875b;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.f875b = null;
        }
        int[] iArr2 = this.c;
        if (iArr2 != null) {
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.c = null;
        }
        this.o = null;
        TXCLog.i("TXCFilterDrawer", "come out releaseInternal");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(d.b bVar) {
        TXCLog.i("TXCFilterDrawer", "come into initInternal");
        b();
        this.ad = bVar.j;
        this.p = bVar.d;
        this.q = bVar.e;
        this.G = bVar.m;
        int i = bVar.g;
        this.r = i;
        int i2 = bVar.f;
        this.s = i2;
        this.A = bVar.h;
        this.C = bVar.i;
        this.y = bVar.f932b;
        this.z = bVar.c;
        this.B = bVar.f931a;
        this.t = i;
        this.u = i2;
        int i3 = this.A;
        if (i3 == 90 || i3 == 270) {
            this.t = bVar.f;
            this.u = bVar.g;
        }
        this.F = bVar.l;
        this.E = bVar.k;
        this.ax = new byte[this.y * this.z * 4];
        TXCLog.i("TXCFilterDrawer", "processWidth mPituScaleRatio is " + this.x);
        if (this.x != 1.0f) {
            int i4 = this.t;
            int i5 = this.u;
            if (i4 >= i5) {
                i4 = i5;
            }
            if (i4 > 368) {
                this.x = 432.0f / i4;
            }
            if (this.x > 1.0f) {
                this.x = 1.0f;
            }
        }
        float f = this.x;
        this.v = (int) (this.t * f);
        this.w = (int) (this.u * f);
        a(this.v, this.w, this.aj);
        d.C0077d dVar = this.o;
        if (!(dVar == null || dVar.f935a == null || this.V != null)) {
            TXCLog.i("TXCFilterDrawer", "reset water mark!");
            d.C0077d dVar2 = this.o;
            a(dVar2.f935a, dVar2.f936b, dVar2.c, dVar2.d);
        }
        if (!(this.O == null && this.P == null) && this.T == null) {
            a(this.v, this.w, this.Q, this.O, this.R, this.P, this.S);
        }
        a(this.G, this.r, this.s, this.v, this.w, this.C, this.A, this.E);
        a(this.t, this.u, this.A, this.y, this.z, this.B);
        int[] iArr = this.f875b;
        if (iArr == null) {
            this.f875b = new int[1];
        } else {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
        }
        int[] iArr2 = this.c;
        if (iArr2 == null) {
            this.c = new int[1];
        } else {
            GLES20.glDeleteTextures(1, iArr2, 0);
        }
        a(this.f875b, this.c, this.y, this.z);
        if (3 == i.a()) {
            if (this.ay == null) {
                this.ay = new int[1];
            } else {
                TXCLog.i("TXCFilterDrawer", "m_pbo0 is not null, delete Buffers, and recreate");
                GLES30.glDeleteBuffers(1, this.ay, 0);
            }
            TXCLog.i("TXCFilterDrawer", "opengl es 3.0, use PBO");
            i.a(this.r, this.s, this.ay);
        }
        TXCLog.i("TXCFilterDrawer", "come out initInternal");
        return true;
    }

    public boolean b(d.b bVar) {
        if (!this.ad) {
            a aVar = this.ah;
            if (aVar == null) {
                TXCLog.e("TXCFilterDrawer", "mThreadHandler is null!");
                return false;
            }
            aVar.obtainMessage(5, 0, 0, bVar).sendToTarget();
            return true;
        }
        d(bVar);
        return true;
    }

    private void a(int[] iArr, int[] iArr2, int i, int i2) {
        GLES20.glGenFramebuffers(1, iArr, 0);
        iArr2[0] = i.a(i, i2, 6408, 6408, iArr2);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[0], 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(d.b bVar) {
        int i = bVar.k;
        if ((1 == i || 3 == i || 2 == i) && this.I == null) {
            this.I = new p(bVar.k);
            this.I.a(true);
            if (!this.I.c()) {
                TXCLog.e("TXCFilterDrawer", "mI4202RGBAFilter init failed!!, break init");
                return false;
            }
            this.I.a(bVar.d, bVar.e);
        }
        int i2 = bVar.l;
        if ((1 == i2 || 3 == i2 || 2 == i2) && this.J == null) {
            this.J = new v(bVar.l);
            if (!this.J.c()) {
                TXCLog.e("TXCFilterDrawer", "mRGBA2I420Filter init failed!!, break init");
                return false;
            }
            this.J.a(bVar.f932b, bVar.c);
        }
        return true;
    }

    public void b(final int i) {
        this.ak = i;
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.12
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    com.tencent.liteav.beauty.a.a().b();
                }
                if (b.this.K != null && i >= 0) {
                    b.this.K.c(i);
                }
            }
        });
    }

    public void c(final int i) {
        if (this.aj != i && i <= 2 && i >= 0) {
            this.aj = i;
            a(new Runnable() { // from class: com.tencent.liteav.beauty.b.13
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    bVar.a(bVar.v, b.this.w, i);
                }
            });
        }
    }

    public void d(final int i) {
        this.al = i;
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.14
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    com.tencent.liteav.beauty.a.a().c();
                }
                if (b.this.K != null && i >= 0) {
                    b.this.K.d(i);
                }
            }
        });
    }

    public void e(final int i) {
        this.am = i;
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    com.tencent.liteav.beauty.a.a().c();
                }
                if (b.this.K != null && i >= 0) {
                    b.this.K.f(i);
                }
            }
        });
    }

    public void f(final int i) {
        this.an = i;
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.3
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    com.tencent.liteav.beauty.a.a().c();
                }
                if (b.this.K != null && i >= 0) {
                    b.this.K.e(i);
                }
            }
        });
    }

    public void a(Bitmap bitmap) {
        a(1.0f, bitmap, this.ai, null, 0.0f);
    }

    public void a(final float f, final Bitmap bitmap, final float f2, final Bitmap bitmap2, final float f3) {
        if (this.O != bitmap || this.P != bitmap2) {
            this.O = bitmap;
            this.P = bitmap2;
            this.Q = f;
            this.R = f2;
            this.S = f3;
            a(new Runnable() { // from class: com.tencent.liteav.beauty.b.4
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.T != null) {
                        com.tencent.liteav.beauty.a.a().d();
                    }
                    if (b.this.O == null && b.this.P == null) {
                        if (b.this.T != null) {
                            b.this.T.e();
                            b.this.T = null;
                        }
                    } else if (b.this.T == null) {
                        b bVar = b.this;
                        bVar.a(bVar.v, b.this.w, b.this.Q, b.this.O, b.this.R, b.this.P, b.this.S);
                    } else {
                        b.this.T.a(f, bitmap, f2, bitmap2, f3);
                    }
                }
            });
        } else if (this.T == null) {
        } else {
            if (this.Q != f || this.R != f2 || this.S != f3) {
                this.Q = f;
                this.R = f2;
                this.S = f3;
                a(new Runnable() { // from class: com.tencent.liteav.beauty.b.5
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.T.a(f, f2, f3);
                    }
                });
            }
        }
    }

    public void b(final float f) {
        a(new Runnable() { // from class: com.tencent.liteav.beauty.b.7
            @Override // java.lang.Runnable
            public void run() {
                if (f <= 0.0f) {
                    if (b.this.X != null) {
                        b.this.X.e();
                        b.this.X = null;
                        return;
                    }
                } else if (b.this.X == null) {
                    b.this.X = new l();
                    b.this.X.a(true);
                    if (!b.this.X.c()) {
                        TXCLog.e("TXCFilterDrawer", "Gaussian Filter init failed!");
                        return;
                    }
                    b.this.X.a(b.this.t, b.this.u);
                }
                if (b.this.X != null) {
                    b.this.X.a(f / 4.0f);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3) {
        TXCLog.i("TXCFilterDrawer", "create Beauty Filter!");
        if (i3 == 0) {
            if (this.L == null) {
                this.L = new com.tencent.liteav.beauty.b.a.a();
            }
            this.K = this.L;
            Log.i("TXCFilterDrawer", "0 BeautyFilter");
        } else if (1 == i3) {
            if (this.M == null) {
                this.M = new com.tencent.liteav.beauty.b.b.a();
            }
            this.K = this.M;
            Log.i("TXCFilterDrawer", "1 BeautyFilter");
        } else if (2 == i3) {
            if (this.N == null) {
                this.N = new c();
            }
            this.K = this.N;
            Log.i("TXCFilterDrawer", "2 BeautyFilter");
        }
        com.tencent.liteav.beauty.b.b bVar = this.K;
        if (bVar == null) {
            TXCLog.e("TXCFilterDrawer", "mBeautyFilter set error!");
            return;
        }
        bVar.a(true);
        if (true == this.K.c(i, i2)) {
            int i4 = this.ak;
            if (i4 > 0) {
                this.K.c(i4);
            }
            int i5 = this.al;
            if (i5 > 0) {
                this.K.d(i5);
            }
            int i6 = this.an;
            if (i6 > 0) {
                this.K.e(i6);
            }
            int i7 = this.am;
            if (i7 > 0) {
                this.K.f(i7);
                return;
            }
            return;
        }
        TXCLog.e("TXCFilterDrawer", "mBeautyFilter init failed!");
    }

    private void c() {
        com.tencent.liteav.beauty.b.a.a aVar = this.L;
        if (aVar != null) {
            aVar.e();
            this.L = null;
        }
        com.tencent.liteav.beauty.b.b.a aVar2 = this.M;
        if (aVar2 != null) {
            aVar2.e();
            this.M = null;
        }
        c cVar = this.N;
        if (cVar != null) {
            cVar.e();
            this.N = null;
        }
        this.K = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        if (this.T == null) {
            TXCLog.i("TXCFilterDrawer", "createComLooKupFilter");
            this.T = new r(f, bitmap, f2, bitmap2, f3);
            if (true == this.T.c()) {
                this.T.a(true);
                this.T.a(i, i2);
                return;
            }
            TXCLog.e("TXCFilterDrawer", "mLookupFilterGroup init failed!");
        }
    }

    private void c(int i, int i2) {
        if (this.ab == null) {
            TXCLog.i("TXCFilterDrawer", "createRecoverScaleFilter");
            this.ab = new g();
            if (true == this.ab.c()) {
                this.ab.a(true);
            } else {
                TXCLog.e("TXCFilterDrawer", "mRecoverScaleFilter init failed!");
            }
        }
        g gVar = this.ab;
        if (gVar != null) {
            gVar.a(i, i2);
        }
    }

    private void a(Runnable runnable) {
        synchronized (this.ac) {
            this.ac.add(runnable);
        }
    }

    private void a(Queue<Runnable> queue) {
        while (true) {
            Runnable runnable = null;
            synchronized (queue) {
                if (!queue.isEmpty()) {
                    runnable = queue.poll();
                }
            }
            if (runnable != null) {
                runnable.run();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCFilterDrawer.java */
    /* loaded from: classes3.dex */
    public class a extends Handler {

        /* renamed from: b  reason: collision with root package name */
        private String f904b = "EGLDrawThreadHandler";

        a(Looper looper, Context context) {
            super(looper);
        }

        private void a(Object obj) {
            TXCLog.i(this.f904b, "come into InitEGL");
            d.b bVar = (d.b) obj;
            a();
            b.this.aq = new com.tencent.liteav.beauty.a.a.a();
            b bVar2 = b.this;
            bVar2.ap = new com.tencent.liteav.beauty.a.a.c(bVar2.aq, bVar.g, bVar.f, false);
            b.this.ap.b();
            if (!b.this.c(bVar)) {
                TXCLog.e(this.f904b, "initInternal failed!");
            } else {
                TXCLog.i(this.f904b, "come out InitEGL");
            }
        }

        public void a() {
            TXCLog.i(this.f904b, "come into releaseEGL");
            if (b.this.ay != null && b.this.ay[0] > 0) {
                GLES20.glDeleteBuffers(1, b.this.ay, 0);
                b.this.ay = null;
            }
            b.this.b();
            if (b.this.ap != null) {
                b.this.ap.c();
                b.this.ap = null;
            }
            if (b.this.aq != null) {
                b.this.aq.a();
                b.this.aq = null;
            }
            b.this.ao = false;
            NativeLoad.getInstance();
            NativeLoad.nativeDeleteYuv2Yuv();
            TXCLog.i(this.f904b, "come out releaseEGL");
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void handleMessage(Message message) {
            boolean z;
            super.handleMessage(message);
            int i = message.what;
            if (i != 0) {
                if (i == 1) {
                    a();
                    b.this.d.a();
                } else if (i == 2) {
                    b.this.b((byte[]) message.obj);
                } else if (i == 3) {
                    b.this.n(message.arg1);
                } else if (i == 4) {
                    b.this.ai = (float) (message.arg1 / 100.0d);
                    if (b.this.T != null) {
                        b.this.T.a(b.this.ai);
                    }
                } else if (i == 5) {
                    b.this.d((d.b) message.obj);
                } else if (i == 7) {
                    b bVar = b.this;
                    bVar.a(bVar.t, b.this.u, b.this.A, message.arg1, message.arg2, ((Integer) message.obj).intValue());
                    b.this.f.a();
                }
                z = false;
                synchronized (this) {
                    if (true == z) {
                        notify();
                    }
                }
                return;
            }
            a(message.obj);
            b.this.ao = true;
            z = true;
            synchronized (this) {
            }
        }

        void b() {
            synchronized (this) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
