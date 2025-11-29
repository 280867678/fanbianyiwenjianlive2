package com.tencent.liteav.beauty;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Bitmap;
import android.os.Build;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.basic.log.TXCLog;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* compiled from: TXCVideoPreprocessor.java */
/* loaded from: classes3.dex */
public class d extends com.tencent.liteav.basic.module.a implements e {

    /* renamed from: a  reason: collision with root package name */
    protected Context f927a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f928b;
    protected com.tencent.liteav.beauty.b h;
    f k;
    protected boolean c = false;
    protected int d = 0;
    protected int e = 0;
    protected int f = 0;
    protected com.tencent.liteav.basic.e.a g = null;
    protected b i = new b();
    protected c j = null;
    private boolean l = false;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private a p = new a(this);

    /* compiled from: TXCVideoPreprocessor.java */
    /* renamed from: com.tencent.liteav.beauty.d$d  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0077d {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f935a;

        /* renamed from: b  reason: collision with root package name */
        public float f936b;
        public float c;
        public float d;
        public int e;
        public int f;
        public int g;
    }

    private int m(int i) {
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

    @Override // com.tencent.liteav.beauty.e
    public int willAddWatermark(int i, int i2, int i3) {
        boolean z = false;
        if (this.k == null) {
            return 0;
        }
        com.tencent.liteav.basic.g.c cVar = new com.tencent.liteav.basic.g.c();
        cVar.d = i2;
        cVar.e = i3;
        c cVar2 = this.j;
        cVar.i = cVar2 != null ? cVar2.j : 0;
        c cVar3 = this.j;
        if (cVar3 != null) {
            z = cVar3.g;
        }
        cVar.h = z;
        cVar.f854a = i;
        return this.k.a(cVar);
    }

    @Override // com.tencent.liteav.beauty.e
    public void didProcessFrame(int i, int i2, int i3, long j) {
        b();
        if (this.k != null) {
            com.tencent.liteav.basic.g.c cVar = new com.tencent.liteav.basic.g.c();
            cVar.d = i2;
            cVar.e = i3;
            c cVar2 = this.j;
            boolean z = false;
            cVar.i = cVar2 != null ? cVar2.j : 0;
            c cVar3 = this.j;
            if (cVar3 != null) {
                z = cVar3.g;
            }
            cVar.h = z;
            cVar.f854a = i;
            this.k.a(cVar, j);
        }
    }

    @Override // com.tencent.liteav.beauty.e
    public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
        f fVar = this.k;
        if (fVar != null) {
            fVar.a(bArr, i, i2, i3, j);
        }
    }

    private void b() {
        long j;
        if (this.m != 0) {
            setStatusValue(3002, Long.valueOf(System.currentTimeMillis() - this.m));
        }
        this.n++;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > 2000 + this.o) {
            setStatusValue(3003, Double.valueOf((this.n * 1000.0d) / (currentTimeMillis - j)));
            this.n = 0L;
            this.o = currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCVideoPreprocessor.java */
    /* loaded from: classes3.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f933a;

        /* renamed from: b  reason: collision with root package name */
        public int f934b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;
        public com.tencent.liteav.basic.e.a m;

        private c() {
            this.g = false;
            this.k = 5;
            this.l = 0;
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCVideoPreprocessor.java */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f931a;

        /* renamed from: b  reason: collision with root package name */
        int f932b;
        int c;
        int d;
        int e;
        int f;
        int g;
        int h;
        boolean i;
        boolean j;
        public int k = 5;
        public int l = 0;
        com.tencent.liteav.basic.e.a m = null;

        b() {
        }
    }

    public d(Context context, boolean z) {
        this.f928b = true;
        TXCLog.i("TXCVideoPreprocessor", "TXCVideoPreprocessor version: VideoPreprocessor-v1.1");
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) context.getSystemService("activity")).getDeviceConfigurationInfo();
        if (deviceConfigurationInfo != null) {
            TXCLog.i("TXCVideoPreprocessor", "opengl es version " + deviceConfigurationInfo.reqGlEsVersion);
            TXCLog.i("TXCVideoPreprocessor", "set GLContext " + z);
            if (deviceConfigurationInfo.reqGlEsVersion > 131072) {
                TXCLog.i("TXCVideoPreprocessor", "This devices is OpenGlUtils.OPENGL_ES_3");
                i.a(3);
            } else {
                TXCLog.i("TXCVideoPreprocessor", "This devices is OpenGlUtils.OPENGL_ES_2");
                i.a(2);
            }
        } else {
            TXCLog.e("TXCVideoPreprocessor", "getDeviceConfigurationInfo opengl Info failed!");
        }
        this.f927a = context;
        this.f928b = z;
        this.h = new com.tencent.liteav.beauty.b(this.f927a, this.f928b);
        com.tencent.liteav.beauty.a.a().a(context);
    }

    public void a(float[] fArr) {
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.a(fArr);
        }
    }

    public synchronized int a(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        a(i, i2, m(i3), i4, i5);
        this.h.b(this.i);
        return this.h.a(bArr, i4);
    }

    public synchronized int a(int i, int i2, int i3, int i4, int i5, int i6) {
        a(i2, i3, m(i4), i5, i6);
        this.h.b(this.i);
        return this.h.a(i, i5);
    }

    public synchronized int a(com.tencent.liteav.basic.g.c cVar, int i, int i2) {
        this.m = System.currentTimeMillis();
        a(cVar.k);
        a(cVar.f, cVar.g);
        a(cVar.h);
        a(cVar.i);
        a(cVar.c);
        return a(cVar.f854a, cVar.d, cVar.e, cVar.i, i, i2);
    }

    public synchronized void a(com.tencent.liteav.basic.e.a aVar) {
        this.g = aVar;
    }

    public synchronized void a(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    public synchronized void a(int i) {
        this.f = i;
    }

    public synchronized void a(Bitmap bitmap, float f, float f2, float f3) {
        if (f < 0.0f || f2 < 0.0f || f3 < 0.0d) {
            TXCLog.e("TXCVideoPreprocessor", "WaterMark param is Error!");
            return;
        }
        if (this.h != null) {
            this.h.a(bitmap, f, f2, f3);
        }
    }

    public synchronized void a(List<C0077d> list) {
        if (this.h != null) {
            com.tencent.liteav.beauty.a.a().e();
            this.h.a(list);
        }
    }

    public synchronized void a(boolean z) {
        this.c = z;
    }

    public synchronized void a(e eVar) {
        if (this.h == null) {
            TXCLog.e("TXCVideoPreprocessor", "setListener mDrawer is null!");
        } else {
            this.h.a(eVar);
        }
    }

    public synchronized void a(f fVar) {
        if (this.h == null) {
            TXCLog.e("TXCVideoPreprocessor", "setListener mDrawer is null!");
            return;
        }
        this.k = fVar;
        if (fVar == null) {
            this.h.a((e) null);
        } else {
            this.h.a(this);
        }
    }

    public synchronized void a(com.tencent.liteav.basic.d.a aVar) {
        if (this.h == null) {
            TXCLog.e("TXCVideoPreprocessor", "setListener mDrawer is null!");
        } else {
            this.h.a(aVar);
        }
    }

    private boolean a(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        com.tencent.liteav.basic.e.a aVar;
        int i9;
        int i10;
        int i11;
        int i12;
        com.tencent.liteav.basic.e.a aVar2;
        com.tencent.liteav.basic.e.a aVar3;
        com.tencent.liteav.basic.e.a aVar4;
        com.tencent.liteav.basic.e.a aVar5;
        if (this.j == null) {
            this.j = new c();
            this.n = 0L;
            this.o = System.currentTimeMillis();
        }
        c cVar = this.j;
        if (i == cVar.f934b && i2 == cVar.c && i3 == cVar.f && (((i6 = this.d) <= 0 || i6 == cVar.h) && (((i7 = this.e) <= 0 || i7 == this.j.i) && (((i8 = this.f) <= 0 || i8 == this.j.j) && ((aVar = this.g) == null || (((i9 = aVar.c) <= 0 || ((aVar5 = this.j.m) != null && i9 == aVar5.c)) && (((i10 = this.g.d) <= 0 || ((aVar4 = this.j.m) != null && i10 == aVar4.d)) && (((i11 = this.g.f800a) < 0 || ((aVar3 = this.j.m) != null && i11 == aVar3.f800a)) && ((i12 = this.g.f801b) < 0 || ((aVar2 = this.j.m) != null && i12 == aVar2.f801b)))))))))) {
            boolean z = this.c;
            c cVar2 = this.j;
            if (z == cVar2.g) {
                if (!(i4 == cVar2.k && i5 == cVar2.l)) {
                    c cVar3 = this.j;
                    cVar3.k = i4;
                    b bVar = this.i;
                    bVar.k = i4;
                    cVar3.l = i5;
                    bVar.l = i5;
                    this.h.a(i5);
                }
                return true;
            }
        }
        TXCLog.i("TXCVideoPreprocessor", "Init sdk");
        TXCLog.i("TXCVideoPreprocessor", "Input widht " + i + " height " + i2);
        c cVar4 = this.j;
        cVar4.f934b = i;
        cVar4.c = i2;
        com.tencent.liteav.basic.e.a aVar6 = this.g;
        if (aVar6 != null && aVar6.f800a >= 0 && aVar6.f801b >= 0 && aVar6.c > 0 && aVar6.d > 0) {
            TXCLog.i("TXCVideoPreprocessor", "set Crop Rect; init ");
            com.tencent.liteav.basic.e.a aVar7 = this.g;
            int i13 = aVar7.f800a;
            int i14 = i - i13;
            int i15 = aVar7.c;
            if (i14 <= i15) {
                i15 = i - i13;
            }
            com.tencent.liteav.basic.e.a aVar8 = this.g;
            int i16 = aVar8.f801b;
            int i17 = i2 - i16;
            int i18 = aVar8.d;
            if (i17 <= i18) {
                i18 = i2 - i16;
            }
            com.tencent.liteav.basic.e.a aVar9 = this.g;
            aVar9.c = i15;
            aVar9.d = i18;
            i = aVar9.c;
            int i19 = aVar9.d;
            this.j.m = aVar9;
            i2 = i19;
        }
        c cVar5 = this.j;
        cVar5.f = i3;
        cVar5.f933a = this.f928b;
        cVar5.k = i4;
        cVar5.l = i5;
        if (true == this.l) {
            cVar5.h = this.d;
            cVar5.i = this.e;
        } else {
            cVar5.h = 0;
            cVar5.i = 0;
        }
        c cVar6 = this.j;
        cVar6.j = this.f;
        if (cVar6.j <= 0) {
            cVar6.j = 0;
        }
        c cVar7 = this.j;
        if (cVar7.h <= 0 || cVar7.i <= 0) {
            c cVar8 = this.j;
            int i20 = cVar8.j;
            if (90 == i20 || 270 == i20) {
                c cVar9 = this.j;
                cVar9.h = i2;
                cVar9.i = i;
            } else {
                cVar8.h = i;
                cVar8.i = i2;
            }
        }
        c cVar10 = this.j;
        int i21 = cVar10.j;
        if (90 == i21 || 270 == i21) {
            c cVar11 = this.j;
            cVar11.d = cVar11.i;
            cVar11.e = cVar11.h;
        } else {
            cVar10.d = cVar10.h;
            cVar10.e = cVar10.i;
        }
        if (true != this.l) {
            c cVar12 = this.j;
            cVar12.h = this.d;
            cVar12.i = this.e;
            if (cVar12.h <= 0 || cVar12.i <= 0) {
                c cVar13 = this.j;
                int i22 = cVar13.j;
                if (90 == i22 || 270 == i22) {
                    c cVar14 = this.j;
                    cVar14.h = i2;
                    cVar14.i = i;
                } else {
                    cVar13.h = i;
                    cVar13.i = i2;
                }
            }
        }
        c cVar15 = this.j;
        cVar15.g = this.c;
        if (!a(cVar15)) {
            TXCLog.e("TXCVideoPreprocessor", "init failed!");
            return false;
        }
        return true;
    }

    private boolean a(c cVar) {
        b bVar = this.i;
        bVar.d = cVar.f934b;
        bVar.e = cVar.c;
        bVar.m = cVar.m;
        bVar.g = cVar.d;
        bVar.f = cVar.e;
        bVar.h = (cVar.f + 360) % 360;
        bVar.f932b = cVar.h;
        bVar.c = cVar.i;
        bVar.f931a = cVar.j;
        boolean z = cVar.f933a;
        bVar.j = z;
        bVar.i = cVar.g;
        bVar.k = cVar.k;
        bVar.l = cVar.l;
        if (this.h == null) {
            this.h = new com.tencent.liteav.beauty.b(this.f927a, z);
        }
        return this.h.a(this.i);
    }

    public synchronized void a() {
        if (this.h != null) {
            this.h.a();
        }
        this.j = null;
    }

    public synchronized void b(int i) {
        if (this.h != null) {
            this.h.c(i);
        }
        this.p.a("beautyStyle", i);
    }

    public synchronized void c(int i) {
        try {
            if (i > 9) {
                TXCLog.e("TXCVideoPreprocessor", "Beauty value too large! set max value 9");
                i = 9;
            } else if (i < 0) {
                TXCLog.e("TXCVideoPreprocessor", "Beauty < 0; set 0");
                i = 0;
            }
            if (this.h != null) {
                this.h.b(i);
            }
            this.p.a("beautyLevel", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d(int i) {
        try {
            if (i > 9) {
                TXCLog.e("TXCVideoPreprocessor", "Brightness value too large! set max value 9");
                i = 9;
            } else if (i < 0) {
                TXCLog.e("TXCVideoPreprocessor", "Brightness < 0; set 0");
                i = 0;
            }
            if (this.h != null) {
                this.h.d(i);
            }
            this.p.a("whiteLevel", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e(int i) {
        try {
            if (i > 9) {
                TXCLog.e("TXCVideoPreprocessor", "Ruddy value too large! set max value 9");
                i = 9;
            } else if (i < 0) {
                TXCLog.e("TXCVideoPreprocessor", "Ruddy < 0; set 0");
                i = 0;
            }
            if (this.h != null) {
                this.h.f(i);
            }
            this.p.a("ruddyLevel", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void f(int i) {
        if (i > 9) {
            TXCLog.e("TXCVideoPreprocessor", "Brightness value too large! set max value 9");
            i = 9;
        } else if (i < 0) {
            TXCLog.e("TXCVideoPreprocessor", "Brightness < 0; set 0");
            i = 0;
        }
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.e(i);
        }
    }

    public synchronized void a(String str) {
        if (this.h != null) {
            this.h.a(str);
        }
    }

    public synchronized void b(boolean z) {
        if (this.h != null) {
            this.h.a(z);
        }
    }

    @TargetApi(18)
    public boolean a(String str, boolean z) {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar == null) {
            return true;
        }
        bVar.a(str, z);
        return true;
    }

    public synchronized void g(int i) {
        if (this.h != null) {
            this.h.g(i);
        }
        this.p.a("eyeBigScale", i);
    }

    public synchronized void h(int i) {
        if (this.h != null) {
            this.h.h(i);
        }
        this.p.a("faceSlimLevel", i);
    }

    public void i(int i) {
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.i(i);
        }
        this.p.a("faceVLevel", i);
    }

    public void j(int i) {
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.j(i);
        }
        this.p.a("faceShortLevel", i);
    }

    public void k(int i) {
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.k(i);
        }
        this.p.a("chinLevel", i);
    }

    public void l(int i) {
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.l(i);
        }
        this.p.a("noseSlimLevel", i);
    }

    public synchronized void a(float f) {
        if (this.h != null) {
            this.h.a(f);
        }
    }

    public synchronized void a(Bitmap bitmap) {
        if (this.h != null) {
            this.h.a(bitmap);
        }
    }

    public void a(float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        com.tencent.liteav.beauty.b bVar = this.h;
        if (bVar != null) {
            bVar.a(f, bitmap, f2, bitmap2, f3);
        }
    }

    public synchronized void b(float f) {
        if (this.h != null) {
            this.h.b(f);
        }
    }

    @Override // com.tencent.liteav.basic.module.a
    public void setID(String str) {
        super.setID(str);
        setStatusValue(3001, this.p.a());
    }

    /* compiled from: TXCVideoPreprocessor.java */
    /* loaded from: classes3.dex */
    protected static class a {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<d> f929a;

        /* renamed from: b  reason: collision with root package name */
        private HashMap<String, String> f930b = new HashMap<>();

        public a(d dVar) {
            this.f929a = new WeakReference<>(dVar);
        }

        public void a(String str, int i) {
            String id;
            this.f930b.put(str, String.valueOf(i));
            d dVar = this.f929a.get();
            if (dVar != null && (id = dVar.getID()) != null && id.length() > 0) {
                dVar.setStatusValue(3001, a());
            }
        }

        public String a() {
            String str = "";
            for (String str2 : this.f930b.keySet()) {
                str = str + str2 + ":" + this.f930b.get(str2) + ConstantUtils.PLACEHOLDER_STR_ONE;
            }
            return "{" + str + "}";
        }
    }
}
