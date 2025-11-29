package com.tencent.liteav.beauty;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Bitmap;
import android.os.Build;
import com.alipay.sdk.util.C2794j;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.basic.p365g.C12456c;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.tencent.liteav.beauty.d */
/* loaded from: classes5.dex */
public class C12542d extends C12460a implements AbstractC12548e {

    /* renamed from: a */
    protected Context f43200a;

    /* renamed from: b */
    protected boolean f43201b;

    /* renamed from: h */
    protected HandlerThreadC12471b f43207h;

    /* renamed from: k */
    AbstractC12549f f43210k;

    /* renamed from: c */
    protected boolean f43202c = false;

    /* renamed from: d */
    protected int f43203d = 0;

    /* renamed from: e */
    protected int f43204e = 0;

    /* renamed from: f */
    protected int f43205f = 0;

    /* renamed from: g */
    protected C12416a f43206g = null;

    /* renamed from: i */
    protected C12545b f43208i = new C12545b();

    /* renamed from: j */
    protected C12546c f43209j = null;

    /* renamed from: l */
    private boolean f43211l = false;

    /* renamed from: m */
    private long f43212m = 0;

    /* renamed from: n */
    private long f43213n = 0;

    /* renamed from: o */
    private long f43214o = 0;

    /* renamed from: p */
    private C12544a f43215p = new C12544a(this);

    /* renamed from: com.tencent.liteav.beauty.d$d */
    /* loaded from: classes5.dex */
    public static class C12547d {

        /* renamed from: a */
        public Bitmap f43244a;

        /* renamed from: b */
        public float f43245b;

        /* renamed from: c */
        public float f43246c;

        /* renamed from: d */
        public float f43247d;

        /* renamed from: e */
        public int f43248e;

        /* renamed from: f */
        public int f43249f;

        /* renamed from: g */
        public int f43250g;
    }

    /* renamed from: m */
    private int m29600m(int i) {
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i != 3) {
            return i;
        }
        return 270;
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public int willAddWatermark(int i, int i2, int i3) {
        boolean z = false;
        if (this.f43210k == null) {
            return 0;
        }
        C12456c cVar = new C12456c();
        cVar.f42705d = i2;
        cVar.f42706e = i3;
        C12546c cVar2 = this.f43209j;
        cVar.f42710i = cVar2 != null ? cVar2.f43240j : 0;
        C12546c cVar3 = this.f43209j;
        if (cVar3 != null) {
            z = cVar3.f43237g;
        }
        cVar.f42709h = z;
        cVar.f42702a = i;
        return this.f43210k.mo29582a(cVar);
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public void didProcessFrame(int i, int i2, int i3, long j) {
        m29614b();
        if (this.f43210k != null) {
            C12456c cVar = new C12456c();
            cVar.f42705d = i2;
            cVar.f42706e = i3;
            C12546c cVar2 = this.f43209j;
            boolean z = false;
            cVar.f42710i = cVar2 != null ? cVar2.f43240j : 0;
            C12546c cVar3 = this.f43209j;
            if (cVar3 != null) {
                z = cVar3.f43237g;
            }
            cVar.f42709h = z;
            cVar.f42702a = i;
            this.f43210k.mo29581a(cVar, j);
        }
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
        AbstractC12549f fVar = this.f43210k;
        if (fVar != null) {
            fVar.mo29565a(bArr, i, i2, i3, j);
        }
    }

    /* renamed from: b */
    private void m29614b() {
        if (this.f43212m != 0) {
            setStatusValue(3002, Long.valueOf(System.currentTimeMillis() - this.f43212m));
        }
        this.f43213n++;
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f43214o;
        if (currentTimeMillis > C6676a.f21793f + j) {
            double d = this.f43213n;
            Double.isNaN(d);
            double d2 = currentTimeMillis - j;
            Double.isNaN(d2);
            setStatusValue(3003, Double.valueOf((d * 1000.0d) / d2));
            this.f43213n = 0L;
            this.f43214o = currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.beauty.d$c */
    /* loaded from: classes5.dex */
    public static class C12546c {

        /* renamed from: a */
        public boolean f43231a;

        /* renamed from: b */
        public int f43232b;

        /* renamed from: c */
        public int f43233c;

        /* renamed from: d */
        public int f43234d;

        /* renamed from: e */
        public int f43235e;

        /* renamed from: f */
        public int f43236f;

        /* renamed from: g */
        public boolean f43237g;

        /* renamed from: h */
        public int f43238h;

        /* renamed from: i */
        public int f43239i;

        /* renamed from: j */
        public int f43240j;

        /* renamed from: k */
        public int f43241k;

        /* renamed from: l */
        public int f43242l;

        /* renamed from: m */
        public C12416a f43243m;

        private C12546c() {
            this.f43237g = false;
            this.f43241k = 5;
            this.f43242l = 0;
            this.f43243m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.beauty.d$b */
    /* loaded from: classes5.dex */
    public static class C12545b {

        /* renamed from: a */
        int f43218a;

        /* renamed from: b */
        int f43219b;

        /* renamed from: c */
        int f43220c;

        /* renamed from: d */
        int f43221d;

        /* renamed from: e */
        int f43222e;

        /* renamed from: f */
        int f43223f;

        /* renamed from: g */
        int f43224g;

        /* renamed from: h */
        int f43225h;

        /* renamed from: i */
        boolean f43226i;

        /* renamed from: j */
        boolean f43227j;

        /* renamed from: k */
        public int f43228k = 5;

        /* renamed from: l */
        public int f43229l = 0;

        /* renamed from: m */
        C12416a f43230m = null;

        C12545b() {
        }
    }

    public C12542d(Context context, boolean z) {
        this.f43201b = true;
        TXCLog.m29915i("TXCVideoPreprocessor", "TXCVideoPreprocessor version: VideoPreprocessor-v1.1");
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getDeviceConfigurationInfo();
        if (deviceConfigurationInfo != null) {
            TXCLog.m29915i("TXCVideoPreprocessor", "opengl es version " + deviceConfigurationInfo.reqGlEsVersion);
            TXCLog.m29915i("TXCVideoPreprocessor", "set GLContext " + z);
            if (deviceConfigurationInfo.reqGlEsVersion > 131072) {
                TXCLog.m29915i("TXCVideoPreprocessor", "This devices is OpenGlUtils.OPENGL_ES_3");
                C12441i.m30010a(3);
            } else {
                TXCLog.m29915i("TXCVideoPreprocessor", "This devices is OpenGlUtils.OPENGL_ES_2");
                C12441i.m30010a(2);
            }
        } else {
            TXCLog.m29916e("TXCVideoPreprocessor", "getDeviceConfigurationInfo opengl Info failed!");
        }
        this.f43200a = context;
        this.f43201b = z;
        this.f43207h = new HandlerThreadC12471b(this.f43200a, this.f43201b);
        C12467a.m29865a().m29864a(context);
    }

    /* renamed from: a */
    public void m29615a(float[] fArr) {
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29808a(fArr);
        }
    }

    /* renamed from: a */
    public synchronized int m29616a(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        m29630a(i, i2, m29600m(i3), i4, i5);
        this.f43207h.m29799b(this.f43208i);
        return this.f43207h.m29810a(bArr, i4);
    }

    /* renamed from: a */
    public synchronized int m29629a(int i, int i2, int i3, int i4, int i5, int i6) {
        m29630a(i2, i3, m29600m(i4), i5, i6);
        this.f43207h.m29799b(this.f43208i);
        return this.f43207h.m29844a(i, i5);
    }

    /* renamed from: a */
    public synchronized int m29624a(C12456c cVar, int i, int i2) {
        this.f43212m = System.currentTimeMillis();
        m29625a(cVar.f42712k);
        m29631a(cVar.f42707f, cVar.f42708g);
        m29617a(cVar.f42709h);
        m29632a(cVar.f42710i);
        m29615a(cVar.f42704c);
        return m29629a(cVar.f42702a, cVar.f42705d, cVar.f42706e, cVar.f42710i, i, i2);
    }

    /* renamed from: a */
    public synchronized void m29625a(C12416a aVar) {
        this.f43206g = aVar;
    }

    /* renamed from: a */
    public synchronized void m29631a(int i, int i2) {
        this.f43203d = i;
        this.f43204e = i2;
    }

    /* renamed from: a */
    public synchronized void m29632a(int i) {
        this.f43205f = i;
    }

    /* renamed from: a */
    public synchronized void m29627a(Bitmap bitmap, float f, float f2, float f3) {
        if (f < 0.0f || f2 < 0.0f || f3 < 0.0d) {
            TXCLog.m29916e("TXCVideoPreprocessor", "WaterMark param is Error!");
            return;
        }
        if (this.f43207h != null) {
            this.f43207h.m29839a(bitmap, f, f2, f3);
        }
    }

    /* renamed from: a */
    public synchronized void m29618a(List<C12547d> list) {
        if (this.f43207h != null) {
            C12467a.m29865a().m29860e();
            this.f43207h.m29814a(list);
        }
    }

    /* renamed from: a */
    public synchronized void m29617a(boolean z) {
        this.f43202c = z;
    }

    /* renamed from: a */
    public synchronized void m29622a(AbstractC12548e eVar) {
        if (this.f43207h == null) {
            TXCLog.m29916e("TXCVideoPreprocessor", "setListener mDrawer is null!");
        } else {
            this.f43207h.m29818a(eVar);
        }
    }

    /* renamed from: a */
    public synchronized void m29621a(AbstractC12549f fVar) {
        if (this.f43207h == null) {
            TXCLog.m29916e("TXCVideoPreprocessor", "setListener mDrawer is null!");
            return;
        }
        this.f43210k = fVar;
        if (fVar == null) {
            this.f43207h.m29818a((AbstractC12548e) null);
        } else {
            this.f43207h.m29818a(this);
        }
    }

    /* renamed from: a */
    public synchronized void m29626a(AbstractC12414a aVar) {
        if (this.f43207h == null) {
            TXCLog.m29916e("TXCVideoPreprocessor", "setListener mDrawer is null!");
        } else {
            this.f43207h.m29838a(aVar);
        }
    }

    /* renamed from: a */
    private boolean m29630a(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        C12416a aVar;
        if (this.f43209j == null) {
            this.f43209j = new C12546c();
            this.f43213n = 0L;
            this.f43214o = System.currentTimeMillis();
        }
        if (i != this.f43209j.f43232b || i2 != this.f43209j.f43233c || i3 != this.f43209j.f43236f || (((i6 = this.f43203d) > 0 && i6 != this.f43209j.f43238h) || (((i7 = this.f43204e) > 0 && i7 != this.f43209j.f43239i) || (((i8 = this.f43205f) > 0 && i8 != this.f43209j.f43240j) || (((aVar = this.f43206g) != null && ((aVar.f42523c > 0 && (this.f43209j.f43243m == null || this.f43206g.f42523c != this.f43209j.f43243m.f42523c)) || ((this.f43206g.f42524d > 0 && (this.f43209j.f43243m == null || this.f43206g.f42524d != this.f43209j.f43243m.f42524d)) || ((this.f43206g.f42521a >= 0 && (this.f43209j.f43243m == null || this.f43206g.f42521a != this.f43209j.f43243m.f42521a)) || (this.f43206g.f42522b >= 0 && (this.f43209j.f43243m == null || this.f43206g.f42522b != this.f43209j.f43243m.f42522b)))))) || this.f43202c != this.f43209j.f43237g))))) {
            TXCLog.m29915i("TXCVideoPreprocessor", "Init sdk");
            TXCLog.m29915i("TXCVideoPreprocessor", "Input widht " + i + " height " + i2);
            C12546c cVar = this.f43209j;
            cVar.f43232b = i;
            cVar.f43233c = i2;
            C12416a aVar2 = this.f43206g;
            if (aVar2 != null && aVar2.f42521a >= 0 && this.f43206g.f42522b >= 0 && this.f43206g.f42523c > 0 && this.f43206g.f42524d > 0) {
                TXCLog.m29915i("TXCVideoPreprocessor", "set Crop Rect; init ");
                int i9 = i - this.f43206g.f42521a > this.f43206g.f42523c ? this.f43206g.f42523c : i - this.f43206g.f42521a;
                int i10 = i2 - this.f43206g.f42522b > this.f43206g.f42524d ? this.f43206g.f42524d : i2 - this.f43206g.f42522b;
                C12416a aVar3 = this.f43206g;
                aVar3.f42523c = i9;
                aVar3.f42524d = i10;
                i = aVar3.f42523c;
                i2 = this.f43206g.f42524d;
                this.f43209j.f43243m = this.f43206g;
            }
            C12546c cVar2 = this.f43209j;
            cVar2.f43236f = i3;
            cVar2.f43231a = this.f43201b;
            cVar2.f43241k = i4;
            cVar2.f43242l = i5;
            if (true == this.f43211l) {
                cVar2.f43238h = this.f43203d;
                cVar2.f43239i = this.f43204e;
            } else {
                cVar2.f43238h = 0;
                cVar2.f43239i = 0;
            }
            C12546c cVar3 = this.f43209j;
            cVar3.f43240j = this.f43205f;
            if (cVar3.f43240j <= 0) {
                this.f43209j.f43240j = 0;
            }
            if (this.f43209j.f43238h <= 0 || this.f43209j.f43239i <= 0) {
                if (90 == this.f43209j.f43240j || 270 == this.f43209j.f43240j) {
                    C12546c cVar4 = this.f43209j;
                    cVar4.f43238h = i2;
                    cVar4.f43239i = i;
                } else {
                    C12546c cVar5 = this.f43209j;
                    cVar5.f43238h = i;
                    cVar5.f43239i = i2;
                }
            }
            if (90 == this.f43209j.f43240j || 270 == this.f43209j.f43240j) {
                C12546c cVar6 = this.f43209j;
                cVar6.f43234d = cVar6.f43239i;
                C12546c cVar7 = this.f43209j;
                cVar7.f43235e = cVar7.f43238h;
            } else {
                C12546c cVar8 = this.f43209j;
                cVar8.f43234d = cVar8.f43238h;
                C12546c cVar9 = this.f43209j;
                cVar9.f43235e = cVar9.f43239i;
            }
            if (true != this.f43211l) {
                C12546c cVar10 = this.f43209j;
                cVar10.f43238h = this.f43203d;
                cVar10.f43239i = this.f43204e;
                if (cVar10.f43238h <= 0 || this.f43209j.f43239i <= 0) {
                    if (90 == this.f43209j.f43240j || 270 == this.f43209j.f43240j) {
                        C12546c cVar11 = this.f43209j;
                        cVar11.f43238h = i2;
                        cVar11.f43239i = i;
                    } else {
                        C12546c cVar12 = this.f43209j;
                        cVar12.f43238h = i;
                        cVar12.f43239i = i2;
                    }
                }
            }
            C12546c cVar13 = this.f43209j;
            cVar13.f43237g = this.f43202c;
            if (!m29623a(cVar13)) {
                TXCLog.m29916e("TXCVideoPreprocessor", "init failed!");
                return false;
            }
        } else if (!(i4 == this.f43209j.f43241k && i5 == this.f43209j.f43242l)) {
            C12546c cVar14 = this.f43209j;
            cVar14.f43241k = i4;
            C12545b bVar = this.f43208i;
            bVar.f43228k = i4;
            cVar14.f43242l = i5;
            bVar.f43229l = i5;
            this.f43207h.m29845a(i5);
        }
        return true;
    }

    /* renamed from: a */
    private boolean m29623a(C12546c cVar) {
        this.f43208i.f43221d = cVar.f43232b;
        this.f43208i.f43222e = cVar.f43233c;
        this.f43208i.f43230m = cVar.f43243m;
        this.f43208i.f43224g = cVar.f43234d;
        this.f43208i.f43223f = cVar.f43235e;
        this.f43208i.f43225h = (cVar.f43236f + 360) % 360;
        this.f43208i.f43219b = cVar.f43238h;
        this.f43208i.f43220c = cVar.f43239i;
        this.f43208i.f43218a = cVar.f43240j;
        this.f43208i.f43227j = cVar.f43231a;
        this.f43208i.f43226i = cVar.f43237g;
        this.f43208i.f43228k = cVar.f43241k;
        this.f43208i.f43229l = cVar.f43242l;
        if (this.f43207h == null) {
            this.f43207h = new HandlerThreadC12471b(this.f43200a, cVar.f43231a);
        }
        return this.f43207h.m29819a(this.f43208i);
    }

    /* renamed from: a */
    public synchronized void m29635a() {
        if (this.f43207h != null) {
            this.f43207h.m29848a();
        }
        this.f43209j = null;
    }

    /* renamed from: b */
    public synchronized void m29612b(int i) {
        if (this.f43207h != null) {
            this.f43207h.m29796c(i);
        }
        this.f43215p.m29598a("beautyStyle", i);
    }

    /* renamed from: c */
    public synchronized void m29610c(int i) {
        try {
            if (i > 9) {
                TXCLog.m29916e("TXCVideoPreprocessor", "Beauty value too large! set max value 9");
                i = 9;
            } else if (i < 0) {
                TXCLog.m29916e("TXCVideoPreprocessor", "Beauty < 0; set 0");
                i = 0;
            }
            if (this.f43207h != null) {
                this.f43207h.m29804b(i);
            }
            this.f43215p.m29598a("beautyLevel", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public synchronized void m29609d(int i) {
        try {
            if (i > 9) {
                TXCLog.m29916e("TXCVideoPreprocessor", "Brightness value too large! set max value 9");
                i = 9;
            } else if (i < 0) {
                TXCLog.m29916e("TXCVideoPreprocessor", "Brightness < 0; set 0");
                i = 0;
            }
            if (this.f43207h != null) {
                this.f43207h.m29792d(i);
            }
            this.f43215p.m29598a("whiteLevel", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: e */
    public synchronized void m29608e(int i) {
        try {
            if (i > 9) {
                TXCLog.m29916e("TXCVideoPreprocessor", "Ruddy value too large! set max value 9");
                i = 9;
            } else if (i < 0) {
                TXCLog.m29916e("TXCVideoPreprocessor", "Ruddy < 0; set 0");
                i = 0;
            }
            if (this.f43207h != null) {
                this.f43207h.m29787f(i);
            }
            this.f43215p.m29598a("ruddyLevel", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: f */
    public void m29607f(int i) {
        if (i > 9) {
            TXCLog.m29916e("TXCVideoPreprocessor", "Brightness value too large! set max value 9");
            i = 9;
        } else if (i < 0) {
            TXCLog.m29916e("TXCVideoPreprocessor", "Brightness < 0; set 0");
            i = 0;
        }
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29789e(i);
        }
    }

    /* renamed from: a */
    public synchronized void m29620a(String str) {
        if (this.f43207h != null) {
            this.f43207h.m29816a(str);
        }
    }

    /* renamed from: b */
    public synchronized void m29611b(boolean z) {
        if (this.f43207h != null) {
            this.f43207h.m29812a(z);
        }
    }

    @TargetApi(18)
    /* renamed from: a */
    public boolean m29619a(String str, boolean z) {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar == null) {
            return true;
        }
        bVar.m29815a(str, z);
        return true;
    }

    /* renamed from: g */
    public synchronized void m29606g(int i) {
        if (this.f43207h != null) {
            this.f43207h.m29785g(i);
        }
        this.f43215p.m29598a("eyeBigScale", i);
    }

    /* renamed from: h */
    public synchronized void m29605h(int i) {
        if (this.f43207h != null) {
            this.f43207h.m29783h(i);
        }
        this.f43215p.m29598a("faceSlimLevel", i);
    }

    /* renamed from: i */
    public void m29604i(int i) {
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29781i(i);
        }
        this.f43215p.m29598a("faceVLevel", i);
    }

    /* renamed from: j */
    public void m29603j(int i) {
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29779j(i);
        }
        this.f43215p.m29598a("faceShortLevel", i);
    }

    /* renamed from: k */
    public void m29602k(int i) {
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29777k(i);
        }
        this.f43215p.m29598a("chinLevel", i);
    }

    /* renamed from: l */
    public void m29601l(int i) {
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29775l(i);
        }
        this.f43215p.m29598a("noseSlimLevel", i);
    }

    /* renamed from: a */
    public synchronized void m29634a(float f) {
        if (this.f43207h != null) {
            this.f43207h.m29847a(f);
        }
    }

    /* renamed from: a */
    public synchronized void m29628a(Bitmap bitmap) {
        if (this.f43207h != null) {
            this.f43207h.m29840a(bitmap);
        }
    }

    /* renamed from: a */
    public void m29633a(float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        HandlerThreadC12471b bVar = this.f43207h;
        if (bVar != null) {
            bVar.m29846a(f, bitmap, f2, bitmap2, f3);
        }
    }

    /* renamed from: b */
    public synchronized void m29613b(float f) {
        if (this.f43207h != null) {
            this.f43207h.m29805b(f);
        }
    }

    @Override // com.tencent.liteav.basic.module.C12460a
    public void setID(String str) {
        super.setID(str);
        setStatusValue(3001, this.f43215p.m29599a());
    }

    /* renamed from: com.tencent.liteav.beauty.d$a */
    /* loaded from: classes5.dex */
    protected static class C12544a {

        /* renamed from: a */
        WeakReference<C12542d> f43216a;

        /* renamed from: b */
        private HashMap<String, String> f43217b = new HashMap<>();

        public C12544a(C12542d dVar) {
            this.f43216a = new WeakReference<>(dVar);
        }

        /* renamed from: a */
        public void m29598a(String str, int i) {
            String id;
            this.f43217b.put(str, String.valueOf(i));
            C12542d dVar = this.f43216a.get();
            if (dVar != null && (id = dVar.getID()) != null && id.length() > 0) {
                dVar.setStatusValue(3001, m29599a());
            }
        }

        /* renamed from: a */
        public String m29599a() {
            String str = "";
            for (String str2 : this.f43217b.keySet()) {
                str = str + str2 + C16737c.f52579I + this.f43217b.get(str2) + ConstantUtils.PLACEHOLDER_STR_ONE;
            }
            return "{" + str + C2794j.f5766d;
        }
    }
}
