package com.tencent.liteav.beauty;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12440h;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.beauty.p367a.p368a.C12468a;
import com.tencent.liteav.beauty.p367a.p368a.C12470c;
import com.tencent.liteav.beauty.p369b.AbstractC12533t;
import com.tencent.liteav.beauty.p369b.C12487a;
import com.tencent.liteav.beauty.p369b.C12501ah;
import com.tencent.liteav.beauty.p369b.C12505b;
import com.tencent.liteav.beauty.p369b.C12508c;
import com.tencent.liteav.beauty.p369b.C12521l;
import com.tencent.liteav.beauty.p369b.C12523m;
import com.tencent.liteav.beauty.p369b.C12526p;
import com.tencent.liteav.beauty.p369b.C12529r;
import com.tencent.liteav.beauty.p369b.C12535v;
import com.tencent.liteav.beauty.p369b.p370a.C12488a;
import com.tencent.liteav.beauty.p369b.p371b.C12506a;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.liteav.beauty.b */
/* loaded from: classes5.dex */
public class HandlerThreadC12471b extends HandlerThread {

    /* renamed from: D */
    private float[] f42778D;

    /* renamed from: O */
    private Bitmap f42789O;

    /* renamed from: P */
    private Bitmap f42790P;

    /* renamed from: Q */
    private float f42791Q;

    /* renamed from: R */
    private float f42792R;

    /* renamed from: S */
    private float f42793S;

    /* renamed from: T */
    private C12529r f42794T;

    /* renamed from: ad */
    private boolean f42813ad;

    /* renamed from: ag */
    private Handler f42816ag;

    /* renamed from: ah */
    private HandlerC12486a f42817ah;

    /* renamed from: m */
    private Context f42847m;

    /* renamed from: g */
    private int f42841g = 0;

    /* renamed from: h */
    private int f42842h = 0;

    /* renamed from: i */
    private int f42843i = 0;

    /* renamed from: j */
    private int f42844j = 0;

    /* renamed from: k */
    private int f42845k = 0;

    /* renamed from: l */
    private int f42846l = 0;

    /* renamed from: n */
    private boolean f42848n = true;

    /* renamed from: o */
    private C12542d.C12547d f42849o = null;

    /* renamed from: p */
    private int f42850p = -1;

    /* renamed from: q */
    private int f42851q = -1;

    /* renamed from: r */
    private int f42852r = -1;

    /* renamed from: s */
    private int f42853s = -1;

    /* renamed from: t */
    private int f42854t = -1;

    /* renamed from: u */
    private int f42855u = -1;

    /* renamed from: v */
    private int f42856v = -1;

    /* renamed from: w */
    private int f42857w = -1;

    /* renamed from: x */
    private float f42858x = 1.0f;

    /* renamed from: y */
    private int f42859y = -1;

    /* renamed from: z */
    private int f42860z = -1;

    /* renamed from: A */
    private int f42775A = 0;

    /* renamed from: B */
    private int f42776B = 0;

    /* renamed from: C */
    private boolean f42777C = false;

    /* renamed from: E */
    private int f42779E = 0;

    /* renamed from: F */
    private int f42780F = 0;

    /* renamed from: G */
    private C12416a f42781G = null;

    /* renamed from: H */
    private Bitmap f42782H = null;

    /* renamed from: I */
    private C12526p f42783I = null;

    /* renamed from: J */
    private C12535v f42784J = null;

    /* renamed from: K */
    private C12505b f42785K = null;

    /* renamed from: L */
    private C12488a f42786L = null;

    /* renamed from: M */
    private C12506a f42787M = null;

    /* renamed from: N */
    private C12508c f42788N = null;

    /* renamed from: U */
    private AbstractC12533t f42795U = null;

    /* renamed from: V */
    private C12501ah f42796V = null;

    /* renamed from: W */
    private C12523m f42797W = null;

    /* renamed from: X */
    private C12521l f42798X = null;

    /* renamed from: Y */
    private C12431g f42799Y = null;

    /* renamed from: Z */
    private C12431g f42800Z = null;

    /* renamed from: aa */
    private C12440h f42810aa = null;

    /* renamed from: ab */
    private C12431g f42811ab = null;

    /* renamed from: ac */
    private final Queue<Runnable> f42812ac = new LinkedList();

    /* renamed from: a */
    boolean f42801a = false;

    /* renamed from: ae */
    private Object f42814ae = new Object();

    /* renamed from: af */
    private Object f42815af = new Object();

    /* renamed from: ai */
    private float f42818ai = 0.5f;

    /* renamed from: aj */
    private int f42819aj = 0;

    /* renamed from: ak */
    private int f42820ak = 0;

    /* renamed from: al */
    private int f42821al = 0;

    /* renamed from: am */
    private int f42822am = 0;

    /* renamed from: an */
    private int f42823an = 0;

    /* renamed from: ao */
    private boolean f42824ao = false;

    /* renamed from: ap */
    private C12470c f42825ap = null;

    /* renamed from: aq */
    private C12468a f42826aq = null;

    /* renamed from: ar */
    private Bitmap f42827ar = null;

    /* renamed from: as */
    private List<C12542d.C12547d> f42828as = null;

    /* renamed from: at */
    private long f42829at = 0;

    /* renamed from: au */
    private int f42830au = 0;

    /* renamed from: av */
    private final int f42831av = 100;

    /* renamed from: aw */
    private final float f42832aw = 1000.0f;

    /* renamed from: ax */
    private byte[] f42833ax = null;

    /* renamed from: ay */
    private int[] f42834ay = null;

    /* renamed from: az */
    private boolean f42835az = false;

    /* renamed from: aA */
    private byte[] f42802aA = null;

    /* renamed from: b */
    protected int[] f42836b = null;

    /* renamed from: c */
    protected int[] f42837c = null;

    /* renamed from: aB */
    private int f42803aB = -1;

    /* renamed from: aC */
    private int f42804aC = 0;

    /* renamed from: aD */
    private int f42805aD = 1;

    /* renamed from: aE */
    private int f42806aE = this.f42803aB;

    /* renamed from: aF */
    private AbstractC12548e f42807aF = null;

    /* renamed from: aG */
    private WeakReference<AbstractC12414a> f42808aG = new WeakReference<>(null);

    /* renamed from: d */
    C12487a f42838d = new C12487a();

    /* renamed from: e */
    C12487a f42839e = new C12487a();

    /* renamed from: f */
    C12487a f42840f = new C12487a();

    /* renamed from: aH */
    private C12441i.AbstractC12443b f42809aH = new C12441i.AbstractC12443b() { // from class: com.tencent.liteav.beauty.b.11
    };

    /* renamed from: a */
    public void m29816a(String str) {
    }

    /* renamed from: a */
    public void m29815a(String str, boolean z) {
    }

    /* renamed from: a */
    public void m29812a(boolean z) {
    }

    /* renamed from: g */
    public void m29785g(int i) {
    }

    /* renamed from: h */
    public void m29783h(int i) {
    }

    /* renamed from: i */
    public void m29781i(int i) {
    }

    /* renamed from: j */
    public void m29779j(int i) {
    }

    /* renamed from: k */
    public void m29777k(int i) {
    }

    /* renamed from: l */
    public void m29775l(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HandlerThreadC12471b(Context context, boolean z) {
        super("TXCFilterDrawer");
        this.f42847m = null;
        this.f42847m = context;
        this.f42816ag = new Handler(this.f42847m.getMainLooper());
        this.f42813ad = z;
    }

    /* renamed from: a */
    public synchronized boolean m29819a(C12542d.C12545b bVar) {
        boolean z;
        z = true;
        if (!bVar.f43227j) {
            if (this.f42817ah == null) {
                start();
                this.f42817ah = new HandlerC12486a(getLooper(), this.f42847m);
            }
            this.f42817ah.obtainMessage(0, bVar).sendToTarget();
            this.f42817ah.m29761b();
        } else {
            z = m29793c(bVar);
        }
        return z;
    }

    /* renamed from: a */
    public int m29844a(int i, int i2) {
        int willAddWatermark;
        m29813a(this.f42812ac);
        boolean z = this.f42858x != 1.0f;
        GLES20.glViewport(0, 0, this.f42856v, this.f42857w);
        C12431g gVar = this.f42800Z;
        if (gVar != null) {
            if (4 == i2) {
                gVar.mo30012a(this.f42778D);
            }
            i = this.f42800Z.mo29296a(i);
        }
        if (this.f42785K != null && (this.f42820ak > 0 || this.f42821al > 0 || this.f42823an > 0)) {
            i = this.f42785K.mo29296a(i);
        }
        C12529r rVar = this.f42794T;
        if (rVar != null) {
            i = rVar.mo29296a(i);
        }
        GLES20.glViewport(0, 0, this.f42854t, this.f42855u);
        C12523m mVar = this.f42797W;
        if (mVar != null) {
            i = mVar.m29685a(i);
            z = false;
        }
        C12521l lVar = this.f42798X;
        if (lVar != null) {
            i = lVar.mo29296a(i);
            z = false;
        }
        if (z) {
            m29795c(this.f42854t, this.f42855u);
            if (this.f42811ab != null) {
                GLES20.glViewport(0, 0, this.f42854t, this.f42855u);
                i = this.f42811ab.mo29296a(i);
            }
        }
        AbstractC12548e eVar = this.f42807aF;
        if (eVar != null && (willAddWatermark = eVar.willAddWatermark(i, this.f42854t, this.f42855u)) > 0) {
            i = willAddWatermark;
        }
        GLES20.glViewport(0, 0, this.f42854t, this.f42855u);
        C12501ah ahVar = this.f42796V;
        if (ahVar != null) {
            i = ahVar.mo29296a(i);
        }
        if (this.f42799Y != null) {
            GLES20.glViewport(0, 0, this.f42859y, this.f42860z);
            i = this.f42799Y.mo29296a(i);
        }
        m29773m(i);
        return i;
    }

    /* renamed from: a */
    public int m29810a(byte[] bArr, int i) {
        m29811a(bArr);
        if (!this.f42813ad) {
            byte[] bArr2 = (byte[]) bArr.clone();
            this.f42817ah.obtainMessage(2, bArr2).sendToTarget();
            if (!this.f42835az) {
                TXCLog.m29915i("TXCFilterDrawer", "First Frame, clear queue");
                NativeLoad.getInstance();
                NativeLoad.nativeClearQueue();
            }
            this.f42817ah.obtainMessage(3, i, 0).sendToTarget();
            m29809a(bArr2, this.f42835az);
            this.f42835az = true;
            return -1;
        }
        m29798b(bArr);
        return m29771n(i);
    }

    /* renamed from: a */
    public void m29847a(final float f) {
        this.f42818ai = f;
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (HandlerThreadC12471b.this.f42794T != null) {
                    HandlerThreadC12471b.this.f42794T.m29671a(f);
                }
            }
        });
    }

    /* renamed from: a */
    public void m29808a(final float[] fArr) {
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.6
            @Override // java.lang.Runnable
            public void run() {
                HandlerThreadC12471b.this.f42778D = fArr;
            }
        });
    }

    /* renamed from: a */
    private void m29837a(C12416a aVar, int i, int i2, int i3, int i4, boolean z, int i5, int i6) {
        if (this.f42800Z == null) {
            TXCLog.m29915i("TXCFilterDrawer", "Create CropFilter");
            if (4 == i6) {
                this.f42800Z = new C12431g("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "#extension GL_OES_EGL_image_external : require\n\nvarying lowp vec2 textureCoordinate;\n \nuniform samplerExternalOES inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}", true);
            } else {
                this.f42800Z = new C12431g();
            }
            if (true == this.f42800Z.mo29655c()) {
                this.f42800Z.mo28355a(true);
            } else {
                TXCLog.m29916e("TXCFilterDrawer", "mInputCropFilter init failed!");
            }
        }
        int i7 = i3;
        this.f42800Z.mo28335a(i7, i4);
        float[] a = this.f42800Z.m30035a(this.f42850p, this.f42851q, null, aVar, i6);
        int i8 = (720 - i5) % 360;
        int i9 = (i8 == 90 || i8 == 270) ? i4 : i7;
        if (!(i8 == 90 || i8 == 270)) {
            i7 = i4;
        }
        this.f42800Z.m30036a(i, i2, i8, a, i9 / i7, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29841a(int i, int i2, int i3, int i4, int i5, int i6) {
        synchronized (this.f42815af) {
            int i7 = ((i6 - i3) + 360) % 360;
            TXCLog.m29915i("TXCFilterDrawer", "real outputAngle " + i7);
            if (this.f42799Y == null) {
                if (i == i4 && i2 == i5 && i7 == 0) {
                    TXCLog.m29915i("TXCFilterDrawer", "Don't need change output Image, don't create out filter!");
                    return;
                }
                this.f42799Y = new C12431g();
                if (true == this.f42799Y.mo29655c()) {
                    this.f42799Y.mo28355a(true);
                } else {
                    TXCLog.m29916e("TXCFilterDrawer", "mOutputZoomFilter init failed!");
                }
            }
            this.f42799Y.mo28335a(i4, i5);
            this.f42799Y.m30033a((720 - i7) % 360, (FloatBuffer) null);
        }
    }

    /* renamed from: a */
    public void m29839a(final Bitmap bitmap, final float f, final float f2, final float f3) {
        if (this.f42849o == null) {
            this.f42849o = new C12542d.C12547d();
        }
        if (this.f42849o.f43244a != null && bitmap != null && true == this.f42849o.f43244a.equals(bitmap) && f == this.f42849o.f43245b && f2 == this.f42849o.f43246c && f3 == this.f42849o.f43247d) {
            Log.d("TXCFilterDrawer", "Same Water Mark; don't set again");
            return;
        }
        C12542d.C12547d dVar = this.f42849o;
        dVar.f43244a = bitmap;
        dVar.f43245b = f;
        dVar.f43246c = f2;
        dVar.f43247d = f3;
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.8
            @Override // java.lang.Runnable
            public void run() {
                if (bitmap != null) {
                    C12467a.m29865a().m29860e();
                }
                if (bitmap != null) {
                    if (HandlerThreadC12471b.this.f42796V == null) {
                        if (HandlerThreadC12471b.this.f42854t <= 0 || HandlerThreadC12471b.this.f42855u <= 0) {
                            TXCLog.m29916e("TXCFilterDrawer", "output Width and Height is error!");
                            return;
                        }
                        HandlerThreadC12471b.this.f42796V = new C12501ah();
                        HandlerThreadC12471b.this.f42796V.mo28355a(true);
                        if (!HandlerThreadC12471b.this.f42796V.mo29655c()) {
                            TXCLog.m29916e("TXCFilterDrawer", "mWatermarkFilter.init failed!");
                            HandlerThreadC12471b.this.f42796V.mo28353e();
                            HandlerThreadC12471b.this.f42796V = null;
                            return;
                        }
                        HandlerThreadC12471b.this.f42796V.mo28335a(HandlerThreadC12471b.this.f42854t, HandlerThreadC12471b.this.f42855u);
                    }
                    HandlerThreadC12471b.this.f42796V.m29728d(true);
                    HandlerThreadC12471b.this.f42796V.m29732a(bitmap, f, f2, f3);
                } else if (HandlerThreadC12471b.this.f42796V != null) {
                    HandlerThreadC12471b.this.f42796V.mo28353e();
                    HandlerThreadC12471b.this.f42796V = null;
                }
            }
        });
    }

    /* renamed from: a */
    public void m29814a(final List<C12542d.C12547d> list) {
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.9
            @Override // java.lang.Runnable
            public void run() {
                HandlerThreadC12471b.this.f42828as = list;
                List list2 = list;
                if ((list2 == null || list2.size() == 0) && HandlerThreadC12471b.this.f42827ar == null && HandlerThreadC12471b.this.f42796V != null) {
                    HandlerThreadC12471b.this.f42796V.mo28353e();
                    HandlerThreadC12471b.this.f42796V = null;
                    return;
                }
                List list3 = list;
                if (list3 != null && list3.size() != 0) {
                    if (HandlerThreadC12471b.this.f42796V == null) {
                        if (HandlerThreadC12471b.this.f42854t <= 0 || HandlerThreadC12471b.this.f42855u <= 0) {
                            Log.e("TXCFilterDrawer", "output Width and Height is error!");
                            return;
                        }
                        HandlerThreadC12471b.this.f42796V = new C12501ah();
                        HandlerThreadC12471b.this.f42796V.mo28355a(true);
                        if (!HandlerThreadC12471b.this.f42796V.mo29655c()) {
                            Log.e("TXCFilterDrawer", "mWatermarkFilter.init failed!");
                            HandlerThreadC12471b.this.f42796V.mo28353e();
                            HandlerThreadC12471b.this.f42796V = null;
                            return;
                        }
                        HandlerThreadC12471b.this.f42796V.mo28335a(HandlerThreadC12471b.this.f42854t, HandlerThreadC12471b.this.f42855u);
                    }
                    HandlerThreadC12471b.this.f42796V.m29728d(true);
                    HandlerThreadC12471b.this.f42796V.m29730a(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29818a(AbstractC12548e eVar) {
        TXCLog.m29915i("TXCFilterDrawer", "set listener");
        this.f42807aF = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29838a(AbstractC12414a aVar) {
        TXCLog.m29915i("TXCFilterDrawer", "set notify");
        this.f42808aG = new WeakReference<>(aVar);
    }

    /* renamed from: m */
    private int m29773m(int i) {
        int i2 = this.f42780F;
        if (i2 == 0) {
            AbstractC12548e eVar = this.f42807aF;
            if (eVar != null) {
                eVar.didProcessFrame(i, this.f42859y, this.f42860z, TXCTimeUtil.getTimeTick());
            }
            return i;
        } else if (1 == i2 || 3 == i2 || 2 == i2) {
            GLES20.glViewport(0, 0, this.f42859y, this.f42860z);
            if (this.f42784J == null) {
                TXCLog.m29916e("TXCFilterDrawer", "mRGBA2I420Filter is null!");
                return i;
            }
            GLES20.glBindFramebuffer(36160, this.f42836b[0]);
            this.f42784J.m30027b(i);
            if (2 == this.f42780F) {
                m29803b(this.f42859y, this.f42860z);
            } else {
                m29803b(this.f42859y, (this.f42860z * 3) / 8);
            }
            GLES20.glBindFramebuffer(36160, 0);
            return i;
        } else {
            TXCLog.m29916e("TXCFilterDrawer", "Don't support format!");
            return -1;
        }
    }

    /* renamed from: b */
    private int m29803b(int i, int i2) {
        if (true == this.f42813ad) {
            if (this.f42807aF != null) {
                NativeLoad.getInstance();
                NativeLoad.nativeGlReadPixs(i, i2, this.f42833ax);
                this.f42807aF.didProcessFrame(this.f42833ax, this.f42859y, this.f42860z, this.f42780F, TXCTimeUtil.getTimeTick());
            } else if (this.f42802aA != null) {
                NativeLoad.getInstance();
                NativeLoad.nativeGlReadPixs(i, i2, this.f42802aA);
            }
        } else if (3 == C12441i.m30011a()) {
            if (0 == this.f42829at) {
                this.f42829at = TXCTimeUtil.getTimeTick();
            }
            int i3 = this.f42830au + 1;
            this.f42830au = i3;
            if (i3 >= 100) {
                float timeTick = 100.0f / (((float) (TXCTimeUtil.getTimeTick() - this.f42829at)) / 1000.0f);
                TXCLog.m29915i("TXCFilterDrawer", "Real fps " + timeTick);
                this.f42830au = 0;
                this.f42829at = TXCTimeUtil.getTimeTick();
            }
            GLES30.glPixelStorei(3333, 1);
            if (Build.VERSION.SDK_INT >= 18) {
                GLES30.glReadBuffer(1029);
            }
            GLES30.glBindBuffer(35051, this.f42834ay[0]);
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
                TXCLog.m29916e("TXCFilterDrawer", "glMapBufferRange is null");
                return -1;
            }
        } else {
            NativeLoad.getInstance();
            NativeLoad.nativeGlReadPixsToQueue(i, i2);
        }
        return 0;
    }

    /* renamed from: a */
    public void m29845a(final int i) {
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.10
            @Override // java.lang.Runnable
            public void run() {
                HandlerThreadC12471b.this.f42780F = i;
            }
        });
    }

    /* renamed from: a */
    private void m29809a(byte[] bArr, boolean z) {
        if (!z) {
            AbstractC12548e eVar = this.f42807aF;
            if (eVar != null) {
                eVar.didProcessFrame(bArr, this.f42859y, this.f42860z, this.f42780F, TXCTimeUtil.getTimeTick());
            } else {
                TXCLog.m29915i("TXCFilterDrawer", "First Frame, don't process!");
            }
        } else {
            int i = this.f42860z;
            i = (i * 3) / 8;
            if (2 != this.f42780F) {
            }
            if (this.f42807aF != null) {
                NativeLoad.getInstance();
                if (true == NativeLoad.nativeGlReadPixsFromQueue(this.f42859y, i, this.f42833ax)) {
                    this.f42807aF.didProcessFrame(this.f42833ax, this.f42859y, this.f42860z, this.f42780F, TXCTimeUtil.getTimeTick());
                    return;
                }
                TXCLog.m29917d("TXCFilterDrawer", "nativeGlReadPixsFromQueue Failed");
                this.f42807aF.didProcessFrame(bArr, this.f42859y, this.f42860z, this.f42780F, TXCTimeUtil.getTimeTick());
                return;
            }
            NativeLoad.getInstance();
            if (!NativeLoad.nativeGlReadPixsFromQueue(this.f42859y, i, this.f42802aA)) {
                TXCLog.m29917d("TXCFilterDrawer", "nativeGlReadPixsFromQueue Failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public int m29771n(int i) {
        GLES20.glViewport(0, 0, this.f42850p, this.f42851q);
        return m29844a(this.f42783I.m29673r(), i);
    }

    /* renamed from: a */
    public void m29811a(byte[] bArr) {
        this.f42802aA = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29798b(byte[] bArr) {
        C12526p pVar = this.f42783I;
        if (pVar == null) {
            TXCLog.m29916e("TXCFilterDrawer", "mI4202RGBAFilter is null!");
        } else {
            pVar.m29674a(bArr);
        }
    }

    /* renamed from: a */
    public void m29848a() {
        if (!this.f42813ad) {
            HandlerC12486a aVar = this.f42817ah;
            if (aVar != null) {
                aVar.obtainMessage(1).sendToTarget();
                try {
                    this.f42838d.b();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } else {
            m29806b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29806b() {
        TXCLog.m29915i("TXCFilterDrawer", "come into releaseInternal");
        this.f42835az = false;
        C12526p pVar = this.f42783I;
        if (pVar != null) {
            pVar.mo28353e();
            this.f42783I = null;
        }
        C12535v vVar = this.f42784J;
        if (vVar != null) {
            vVar.mo28353e();
            this.f42784J = null;
        }
        m29797c();
        C12529r rVar = this.f42794T;
        if (rVar != null) {
            rVar.mo28353e();
            this.f42794T = null;
        }
        AbstractC12533t tVar = this.f42795U;
        if (tVar != null) {
            tVar.m29657a();
            this.f42795U = null;
        }
        C12440h hVar = this.f42810aa;
        if (hVar != null) {
            hVar.mo28353e();
            this.f42810aa = null;
        }
        C12431g gVar = this.f42800Z;
        if (gVar != null) {
            gVar.mo28353e();
            this.f42800Z = null;
        }
        C12431g gVar2 = this.f42799Y;
        if (gVar2 != null) {
            gVar2.mo28353e();
            this.f42799Y = null;
        }
        C12501ah ahVar = this.f42796V;
        if (ahVar != null) {
            ahVar.mo28353e();
            this.f42796V = null;
        }
        C12523m mVar = this.f42797W;
        if (mVar != null) {
            mVar.m29686a();
            this.f42797W = null;
        }
        C12521l lVar = this.f42798X;
        if (lVar != null) {
            lVar.mo28353e();
            this.f42798X = null;
        }
        C12431g gVar3 = this.f42811ab;
        if (gVar3 != null) {
            gVar3.mo28353e();
            this.f42811ab = null;
        }
        int[] iArr = this.f42836b;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.f42836b = null;
        }
        int[] iArr2 = this.f42837c;
        if (iArr2 != null) {
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.f42837c = null;
        }
        this.f42849o = null;
        TXCLog.m29915i("TXCFilterDrawer", "come out releaseInternal");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m29793c(C12542d.C12545b bVar) {
        TXCLog.m29915i("TXCFilterDrawer", "come into initInternal");
        m29806b();
        this.f42813ad = bVar.f43227j;
        this.f42850p = bVar.f43221d;
        this.f42851q = bVar.f43222e;
        this.f42781G = bVar.f43230m;
        this.f42852r = bVar.f43224g;
        this.f42853s = bVar.f43223f;
        this.f42775A = bVar.f43225h;
        this.f42777C = bVar.f43226i;
        this.f42859y = bVar.f43219b;
        this.f42860z = bVar.f43220c;
        this.f42776B = bVar.f43218a;
        this.f42854t = bVar.f43224g;
        this.f42855u = bVar.f43223f;
        int i = this.f42775A;
        if (i == 90 || i == 270) {
            this.f42854t = bVar.f43223f;
            this.f42855u = bVar.f43224g;
        }
        this.f42780F = bVar.f43229l;
        this.f42779E = bVar.f43228k;
        this.f42833ax = new byte[this.f42859y * this.f42860z * 4];
        TXCLog.m29915i("TXCFilterDrawer", "processWidth mPituScaleRatio is " + this.f42858x);
        if (this.f42858x != 1.0f) {
            int i2 = this.f42854t;
            int i3 = this.f42855u;
            if (i2 >= i3) {
                i2 = i3;
            }
            if (i2 > 368) {
                this.f42858x = 432.0f / i2;
            }
            if (this.f42858x > 1.0f) {
                this.f42858x = 1.0f;
            }
        }
        float f = this.f42858x;
        this.f42856v = (int) (this.f42854t * f);
        this.f42857w = (int) (this.f42855u * f);
        m29842a(this.f42856v, this.f42857w, this.f42819aj);
        C12542d.C12547d dVar = this.f42849o;
        if (!(dVar == null || dVar.f43244a == null || this.f42796V != null)) {
            TXCLog.m29915i("TXCFilterDrawer", "reset water mark!");
            m29839a(this.f42849o.f43244a, this.f42849o.f43245b, this.f42849o.f43246c, this.f42849o.f43247d);
        }
        if (!(this.f42789O == null && this.f42790P == null) && this.f42794T == null) {
            m29843a(this.f42856v, this.f42857w, this.f42791Q, this.f42789O, this.f42792R, this.f42790P, this.f42793S);
        }
        m29837a(this.f42781G, this.f42852r, this.f42853s, this.f42856v, this.f42857w, this.f42777C, this.f42775A, this.f42779E);
        m29841a(this.f42854t, this.f42855u, this.f42775A, this.f42859y, this.f42860z, this.f42776B);
        int[] iArr = this.f42836b;
        if (iArr == null) {
            this.f42836b = new int[1];
        } else {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
        }
        int[] iArr2 = this.f42837c;
        if (iArr2 == null) {
            this.f42837c = new int[1];
        } else {
            GLES20.glDeleteTextures(1, iArr2, 0);
        }
        m29807a(this.f42836b, this.f42837c, this.f42859y, this.f42860z);
        if (3 == C12441i.m30011a()) {
            if (this.f42834ay == null) {
                this.f42834ay = new int[1];
            } else {
                TXCLog.m29915i("TXCFilterDrawer", "m_pbo0 is not null, delete Buffers, and recreate");
                GLES30.glDeleteBuffers(1, this.f42834ay, 0);
            }
            TXCLog.m29915i("TXCFilterDrawer", "opengl es 3.0, use PBO");
            C12441i.m30006a(this.f42852r, this.f42853s, this.f42834ay);
        }
        TXCLog.m29915i("TXCFilterDrawer", "come out initInternal");
        return true;
    }

    /* renamed from: b */
    public boolean m29799b(C12542d.C12545b bVar) {
        if (!this.f42813ad) {
            HandlerC12486a aVar = this.f42817ah;
            if (aVar == null) {
                TXCLog.m29916e("TXCFilterDrawer", "mThreadHandler is null!");
                return false;
            }
            aVar.obtainMessage(5, 0, 0, bVar).sendToTarget();
            return true;
        }
        m29790d(bVar);
        return true;
    }

    /* renamed from: a */
    private void m29807a(int[] iArr, int[] iArr2, int i, int i2) {
        GLES20.glGenFramebuffers(1, iArr, 0);
        iArr2[0] = C12441i.m30007a(i, i2, 6408, 6408, iArr2);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[0], 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m29790d(C12542d.C12545b bVar) {
        if ((1 == bVar.f43228k || 3 == bVar.f43228k || 2 == bVar.f43228k) && this.f42783I == null) {
            this.f42783I = new C12526p(bVar.f43228k);
            this.f42783I.mo28355a(true);
            if (!this.f42783I.mo29655c()) {
                TXCLog.m29916e("TXCFilterDrawer", "mI4202RGBAFilter init failed!!, break init");
                return false;
            }
            this.f42783I.mo28335a(bVar.f43221d, bVar.f43222e);
        }
        if ((1 == bVar.f43229l || 3 == bVar.f43229l || 2 == bVar.f43229l) && this.f42784J == null) {
            this.f42784J = new C12535v(bVar.f43229l);
            if (!this.f42784J.mo29655c()) {
                TXCLog.m29916e("TXCFilterDrawer", "mRGBA2I420Filter init failed!!, break init");
                return false;
            }
            this.f42784J.mo28335a(bVar.f43219b, bVar.f43220c);
        }
        return true;
    }

    /* renamed from: b */
    public void m29804b(final int i) {
        this.f42820ak = i;
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.12
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    C12467a.m29865a().m29863b();
                }
                if (HandlerThreadC12471b.this.f42785K != null && i >= 0) {
                    HandlerThreadC12471b.this.f42785K.mo29712c(i);
                }
            }
        });
    }

    /* renamed from: c */
    public void m29796c(final int i) {
        if (this.f42819aj != i && i <= 2 && i >= 0) {
            this.f42819aj = i;
            m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.13
                @Override // java.lang.Runnable
                public void run() {
                    HandlerThreadC12471b bVar = HandlerThreadC12471b.this;
                    bVar.m29842a(bVar.f42856v, HandlerThreadC12471b.this.f42857w, i);
                }
            });
        }
    }

    /* renamed from: d */
    public void m29792d(final int i) {
        this.f42821al = i;
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.14
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    C12467a.m29865a().m29862c();
                }
                if (HandlerThreadC12471b.this.f42785K != null && i >= 0) {
                    HandlerThreadC12471b.this.f42785K.mo29710d(i);
                }
            }
        });
    }

    /* renamed from: e */
    public void m29789e(final int i) {
        this.f42822am = i;
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    C12467a.m29865a().m29862c();
                }
                if (HandlerThreadC12471b.this.f42785K != null && i >= 0) {
                    HandlerThreadC12471b.this.f42785K.mo29708f(i);
                }
            }
        });
    }

    /* renamed from: f */
    public void m29787f(final int i) {
        this.f42823an = i;
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.3
            @Override // java.lang.Runnable
            public void run() {
                if (i > 0) {
                    C12467a.m29865a().m29862c();
                }
                if (HandlerThreadC12471b.this.f42785K != null && i >= 0) {
                    HandlerThreadC12471b.this.f42785K.mo29709e(i);
                }
            }
        });
    }

    /* renamed from: a */
    public void m29840a(Bitmap bitmap) {
        m29846a(1.0f, bitmap, this.f42818ai, null, 0.0f);
    }

    /* renamed from: a */
    public void m29846a(final float f, final Bitmap bitmap, final float f2, final Bitmap bitmap2, final float f3) {
        if (this.f42789O != bitmap || this.f42790P != bitmap2) {
            this.f42789O = bitmap;
            this.f42790P = bitmap2;
            this.f42791Q = f;
            this.f42792R = f2;
            this.f42793S = f3;
            m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.4
                @Override // java.lang.Runnable
                public void run() {
                    if (HandlerThreadC12471b.this.f42794T != null) {
                        C12467a.m29865a().m29861d();
                    }
                    if (HandlerThreadC12471b.this.f42789O == null && HandlerThreadC12471b.this.f42790P == null) {
                        if (HandlerThreadC12471b.this.f42794T != null) {
                            HandlerThreadC12471b.this.f42794T.mo28353e();
                            HandlerThreadC12471b.this.f42794T = null;
                        }
                    } else if (HandlerThreadC12471b.this.f42794T == null) {
                        HandlerThreadC12471b bVar = HandlerThreadC12471b.this;
                        bVar.m29843a(bVar.f42856v, HandlerThreadC12471b.this.f42857w, HandlerThreadC12471b.this.f42791Q, HandlerThreadC12471b.this.f42789O, HandlerThreadC12471b.this.f42792R, HandlerThreadC12471b.this.f42790P, HandlerThreadC12471b.this.f42793S);
                    } else {
                        HandlerThreadC12471b.this.f42794T.m29669a(f, bitmap, f2, bitmap2, f3);
                    }
                }
            });
        } else if (this.f42794T == null) {
        } else {
            if (this.f42791Q != f || this.f42792R != f2 || this.f42793S != f3) {
                this.f42791Q = f;
                this.f42792R = f2;
                this.f42793S = f3;
                m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.5
                    @Override // java.lang.Runnable
                    public void run() {
                        HandlerThreadC12471b.this.f42794T.m29670a(f, f2, f3);
                    }
                });
            }
        }
    }

    /* renamed from: b */
    public void m29805b(final float f) {
        m29817a(new Runnable() { // from class: com.tencent.liteav.beauty.b.7
            @Override // java.lang.Runnable
            public void run() {
                if (f <= 0.0f) {
                    if (HandlerThreadC12471b.this.f42798X != null) {
                        HandlerThreadC12471b.this.f42798X.mo28353e();
                        HandlerThreadC12471b.this.f42798X = null;
                        return;
                    }
                } else if (HandlerThreadC12471b.this.f42798X == null) {
                    HandlerThreadC12471b.this.f42798X = new C12521l();
                    HandlerThreadC12471b.this.f42798X.mo28355a(true);
                    if (!HandlerThreadC12471b.this.f42798X.mo29655c()) {
                        TXCLog.m29916e("TXCFilterDrawer", "Gaussian Filter init failed!");
                        return;
                    }
                    HandlerThreadC12471b.this.f42798X.mo28335a(HandlerThreadC12471b.this.f42854t, HandlerThreadC12471b.this.f42855u);
                }
                if (HandlerThreadC12471b.this.f42798X != null) {
                    HandlerThreadC12471b.this.f42798X.m29689a(f / 4.0f);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29842a(int i, int i2, int i3) {
        TXCLog.m29915i("TXCFilterDrawer", "create Beauty Filter!");
        if (i3 == 0) {
            if (this.f42786L == null) {
                this.f42786L = new C12488a();
            }
            this.f42785K = this.f42786L;
            Log.i("TXCFilterDrawer", "0 BeautyFilter");
        } else if (1 == i3) {
            if (this.f42787M == null) {
                this.f42787M = new C12506a();
            }
            this.f42785K = this.f42787M;
            Log.i("TXCFilterDrawer", "1 BeautyFilter");
        } else if (2 == i3) {
            if (this.f42788N == null) {
                this.f42788N = new C12508c();
            }
            this.f42785K = this.f42788N;
            Log.i("TXCFilterDrawer", "2 BeautyFilter");
        }
        C12505b bVar = this.f42785K;
        if (bVar == null) {
            TXCLog.m29916e("TXCFilterDrawer", "mBeautyFilter set error!");
            return;
        }
        bVar.mo28355a(true);
        if (true == this.f42785K.mo29711c(i, i2)) {
            int i4 = this.f42820ak;
            if (i4 > 0) {
                this.f42785K.mo29712c(i4);
            }
            int i5 = this.f42821al;
            if (i5 > 0) {
                this.f42785K.mo29710d(i5);
            }
            int i6 = this.f42823an;
            if (i6 > 0) {
                this.f42785K.mo29709e(i6);
            }
            int i7 = this.f42822am;
            if (i7 > 0) {
                this.f42785K.mo29708f(i7);
                return;
            }
            return;
        }
        TXCLog.m29916e("TXCFilterDrawer", "mBeautyFilter init failed!");
    }

    /* renamed from: c */
    private void m29797c() {
        C12488a aVar = this.f42786L;
        if (aVar != null) {
            aVar.mo28353e();
            this.f42786L = null;
        }
        C12506a aVar2 = this.f42787M;
        if (aVar2 != null) {
            aVar2.mo28353e();
            this.f42787M = null;
        }
        C12508c cVar = this.f42788N;
        if (cVar != null) {
            cVar.mo28353e();
            this.f42788N = null;
        }
        this.f42785K = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29843a(int i, int i2, float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        if (this.f42794T == null) {
            TXCLog.m29915i("TXCFilterDrawer", "createComLooKupFilter");
            this.f42794T = new C12529r(f, bitmap, f2, bitmap2, f3);
            if (true == this.f42794T.mo29655c()) {
                this.f42794T.mo28355a(true);
                this.f42794T.mo28335a(i, i2);
                return;
            }
            TXCLog.m29916e("TXCFilterDrawer", "mLookupFilterGroup init failed!");
        }
    }

    /* renamed from: c */
    private void m29795c(int i, int i2) {
        if (this.f42811ab == null) {
            TXCLog.m29915i("TXCFilterDrawer", "createRecoverScaleFilter");
            this.f42811ab = new C12431g();
            if (true == this.f42811ab.mo29655c()) {
                this.f42811ab.mo28355a(true);
            } else {
                TXCLog.m29916e("TXCFilterDrawer", "mRecoverScaleFilter init failed!");
            }
        }
        C12431g gVar = this.f42811ab;
        if (gVar != null) {
            gVar.mo28335a(i, i2);
        }
    }

    /* renamed from: a */
    private void m29817a(Runnable runnable) {
        synchronized (this.f42812ac) {
            this.f42812ac.add(runnable);
        }
    }

    /* renamed from: a */
    private void m29813a(Queue<Runnable> queue) {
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
    /* renamed from: com.tencent.liteav.beauty.b$a */
    /* loaded from: classes5.dex */
    public class HandlerC12486a extends Handler {

        /* renamed from: b */
        private String f42898b = "EGLDrawThreadHandler";

        HandlerC12486a(Looper looper, Context context) {
            super(looper);
        }

        /* renamed from: a */
        private void m29762a(Object obj) {
            TXCLog.m29915i(this.f42898b, "come into InitEGL");
            C12542d.C12545b bVar = (C12542d.C12545b) obj;
            m29763a();
            HandlerThreadC12471b.this.f42826aq = new C12468a();
            HandlerThreadC12471b bVar2 = HandlerThreadC12471b.this;
            bVar2.f42825ap = new C12470c(bVar2.f42826aq, bVar.f43224g, bVar.f43223f, false);
            HandlerThreadC12471b.this.f42825ap.m29850b();
            if (!HandlerThreadC12471b.this.m29793c(bVar)) {
                TXCLog.m29916e(this.f42898b, "initInternal failed!");
            } else {
                TXCLog.m29915i(this.f42898b, "come out InitEGL");
            }
        }

        /* renamed from: a */
        public void m29763a() {
            TXCLog.m29915i(this.f42898b, "come into releaseEGL");
            if (HandlerThreadC12471b.this.f42834ay != null && HandlerThreadC12471b.this.f42834ay[0] > 0) {
                GLES20.glDeleteBuffers(1, HandlerThreadC12471b.this.f42834ay, 0);
                HandlerThreadC12471b.this.f42834ay = null;
            }
            HandlerThreadC12471b.this.m29806b();
            if (HandlerThreadC12471b.this.f42825ap != null) {
                HandlerThreadC12471b.this.f42825ap.m29849c();
                HandlerThreadC12471b.this.f42825ap = null;
            }
            if (HandlerThreadC12471b.this.f42826aq != null) {
                HandlerThreadC12471b.this.f42826aq.m29858a();
                HandlerThreadC12471b.this.f42826aq = null;
            }
            HandlerThreadC12471b.this.f42824ao = false;
            NativeLoad.getInstance();
            NativeLoad.nativeDeleteYuv2Yuv();
            TXCLog.m29915i(this.f42898b, "come out releaseEGL");
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r11) {
            /*
                r10 = this;
                super.handleMessage(r11)
                int r0 = r11.what
                r1 = 1
                if (r0 == 0) goto L95
                if (r0 == r1) goto L89
                r2 = 2
                if (r0 == r2) goto L7d
                r2 = 3
                if (r0 == r2) goto L75
                r2 = 4
                if (r0 == r2) goto L4e
                r2 = 5
                if (r0 == r2) goto L44
                r2 = 7
                if (r0 == r2) goto L1b
                goto L93
            L1b:
                com.tencent.liteav.beauty.b r3 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                int r4 = com.tencent.liteav.beauty.HandlerThreadC12471b.m29794c(r3)
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                int r5 = com.tencent.liteav.beauty.HandlerThreadC12471b.m29791d(r0)
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                int r6 = com.tencent.liteav.beauty.HandlerThreadC12471b.m29764t(r0)
                int r7 = r11.arg1
                int r8 = r11.arg2
                java.lang.Object r11 = r11.obj
                java.lang.Integer r11 = (java.lang.Integer) r11
                int r9 = r11.intValue()
                com.tencent.liteav.beauty.HandlerThreadC12471b.m29831a(r3, r4, r5, r6, r7, r8, r9)
                com.tencent.liteav.beauty.b r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                com.tencent.liteav.beauty.b.a r11 = r11.f42840f
                r11.a()
                goto L93
            L44:
                java.lang.Object r11 = r11.obj
                com.tencent.liteav.beauty.d$b r11 = (com.tencent.liteav.beauty.C12542d.C12545b) r11
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                com.tencent.liteav.beauty.HandlerThreadC12471b.m29800b(r0, r11)
                goto L93
            L4e:
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                int r11 = r11.arg1
                double r2 = (double) r11
                r4 = 4636737291354636288(0x4059000000000000, double:100.0)
                java.lang.Double.isNaN(r2)
                double r2 = r2 / r4
                float r11 = (float) r2
                com.tencent.liteav.beauty.HandlerThreadC12471b.m29835a(r0, r11)
                com.tencent.liteav.beauty.b r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                com.tencent.liteav.beauty.b.r r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.m29836a(r11)
                if (r11 == 0) goto L93
                com.tencent.liteav.beauty.b r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                com.tencent.liteav.beauty.b.r r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.m29836a(r11)
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                float r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.m29765s(r0)
                r11.m29671a(r0)
                goto L93
            L75:
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                int r11 = r11.arg1
                com.tencent.liteav.beauty.HandlerThreadC12471b.m29801b(r0, r11)
                goto L9f
            L7d:
                com.tencent.liteav.beauty.b r0 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                java.lang.Object r11 = r11.obj
                byte[] r11 = (byte[]) r11
                byte[] r11 = (byte[]) r11
                com.tencent.liteav.beauty.HandlerThreadC12471b.m29822a(r0, r11)
                goto L93
            L89:
                r10.m29763a()
                com.tencent.liteav.beauty.b r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                com.tencent.liteav.beauty.b.a r11 = r11.f42838d
                r11.a()
            L93:
                r11 = 0
                goto La0
            L95:
                java.lang.Object r11 = r11.obj
                r10.m29762a(r11)
                com.tencent.liteav.beauty.b r11 = com.tencent.liteav.beauty.HandlerThreadC12471b.this
                com.tencent.liteav.beauty.HandlerThreadC12471b.m29823a(r11, r1)
            L9f:
                r11 = 1
            La0:
                monitor-enter(r10)
                if (r1 != r11) goto La6
                r10.notify()     // Catch: java.lang.Throwable -> La8
            La6:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> La8
                return
            La8:
                r11 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> La8
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.beauty.HandlerThreadC12471b.HandlerC12486a.handleMessage(android.os.Message):void");
        }

        /* renamed from: b */
        void m29761b() {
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
