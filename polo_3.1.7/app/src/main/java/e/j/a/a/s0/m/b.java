package e.j.a.a.s0.m;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.SparseArray;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: DvbParser.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f10436h = {0, 7, 8, 15};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f10437i = {0, 119, -120, -1};
    public static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a  reason: collision with root package name */
    public final Paint f10438a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    public final Paint f10439b = new Paint();

    /* renamed from: c  reason: collision with root package name */
    public final Canvas f10440c = new Canvas();

    /* renamed from: d  reason: collision with root package name */
    public final C0105b f10441d = new C0105b(719, 575, 0, 719, 0, 575);

    /* renamed from: e  reason: collision with root package name */
    public final a f10442e = new a(0, b(), c(), d());

    /* renamed from: f  reason: collision with root package name */
    public final h f10443f;

    /* renamed from: g  reason: collision with root package name */
    public Bitmap f10444g;

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f10445a;

        /* renamed from: b  reason: collision with root package name */
        public final int[] f10446b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f10447c;

        /* renamed from: d  reason: collision with root package name */
        public final int[] f10448d;

        public a(int i2, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f10445a = i2;
            this.f10446b = iArr;
            this.f10447c = iArr2;
            this.f10448d = iArr3;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0105b {

        /* renamed from: a  reason: collision with root package name */
        public final int f10449a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10450b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10451c;

        /* renamed from: d  reason: collision with root package name */
        public final int f10452d;

        /* renamed from: e  reason: collision with root package name */
        public final int f10453e;

        /* renamed from: f  reason: collision with root package name */
        public final int f10454f;

        public C0105b(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f10449a = i2;
            this.f10450b = i3;
            this.f10451c = i4;
            this.f10452d = i5;
            this.f10453e = i6;
            this.f10454f = i7;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f10455a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f10456b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f10457c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f10458d;

        public c(int i2, boolean z, byte[] bArr, byte[] bArr2) {
            this.f10455a = i2;
            this.f10456b = z;
            this.f10457c = bArr;
            this.f10458d = bArr2;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f10459a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10460b;

        /* renamed from: c  reason: collision with root package name */
        public final SparseArray<e> f10461c;

        public d(int i2, int i3, int i4, SparseArray<e> sparseArray) {
            this.f10459a = i3;
            this.f10460b = i4;
            this.f10461c = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f10462a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10463b;

        public e(int i2, int i3) {
            this.f10462a = i2;
            this.f10463b = i3;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f10464a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f10465b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10466c;

        /* renamed from: d  reason: collision with root package name */
        public final int f10467d;

        /* renamed from: e  reason: collision with root package name */
        public final int f10468e;

        /* renamed from: f  reason: collision with root package name */
        public final int f10469f;

        /* renamed from: g  reason: collision with root package name */
        public final int f10470g;

        /* renamed from: h  reason: collision with root package name */
        public final int f10471h;

        /* renamed from: i  reason: collision with root package name */
        public final int f10472i;
        public final SparseArray<g> j;

        public f(int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, SparseArray<g> sparseArray) {
            this.f10464a = i2;
            this.f10465b = z;
            this.f10466c = i3;
            this.f10467d = i4;
            this.f10468e = i6;
            this.f10469f = i7;
            this.f10470g = i8;
            this.f10471h = i9;
            this.f10472i = i10;
            this.j = sparseArray;
        }

        public void a(f fVar) {
            if (fVar != null) {
                SparseArray<g> sparseArray = fVar.j;
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    this.j.put(sparseArray.keyAt(i2), sparseArray.valueAt(i2));
                }
            }
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f10473a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10474b;

        public g(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f10473a = i4;
            this.f10474b = i5;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final int f10475a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10476b;

        /* renamed from: c  reason: collision with root package name */
        public final SparseArray<f> f10477c = new SparseArray<>();

        /* renamed from: d  reason: collision with root package name */
        public final SparseArray<a> f10478d = new SparseArray<>();

        /* renamed from: e  reason: collision with root package name */
        public final SparseArray<c> f10479e = new SparseArray<>();

        /* renamed from: f  reason: collision with root package name */
        public final SparseArray<a> f10480f = new SparseArray<>();

        /* renamed from: g  reason: collision with root package name */
        public final SparseArray<c> f10481g = new SparseArray<>();

        /* renamed from: h  reason: collision with root package name */
        public C0105b f10482h;

        /* renamed from: i  reason: collision with root package name */
        public d f10483i;

        public h(int i2, int i3) {
            this.f10475a = i2;
            this.f10476b = i3;
        }

        public void a() {
            this.f10477c.clear();
            this.f10478d.clear();
            this.f10479e.clear();
            this.f10480f.clear();
            this.f10481g.clear();
            this.f10482h = null;
            this.f10483i = null;
        }
    }

    public b(int i2, int i3) {
        this.f10438a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f10438a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f10438a.setPathEffect(null);
        this.f10439b.setStyle(Paint.Style.FILL);
        this.f10439b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f10439b.setPathEffect(null);
        this.f10443f = new h(i2, i3);
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public static d b(u uVar, int i2) {
        int a2 = uVar.a(8);
        int a3 = uVar.a(4);
        int a4 = uVar.a(2);
        uVar.c(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int a5 = uVar.a(8);
            uVar.c(8);
            i3 -= 6;
            sparseArray.put(a5, new e(uVar.a(16), uVar.a(16)));
        }
        return new d(a2, a3, a4, sparseArray);
    }

    public static f c(u uVar, int i2) {
        int i3;
        int i4;
        int a2 = uVar.a(8);
        uVar.c(4);
        boolean f2 = uVar.f();
        uVar.c(3);
        int i5 = 16;
        int a3 = uVar.a(16);
        int a4 = uVar.a(16);
        int a5 = uVar.a(3);
        int a6 = uVar.a(3);
        int i6 = 2;
        uVar.c(2);
        int a7 = uVar.a(8);
        int a8 = uVar.a(8);
        int a9 = uVar.a(4);
        int a10 = uVar.a(2);
        uVar.c(2);
        int i7 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int a11 = uVar.a(i5);
            int a12 = uVar.a(i6);
            int a13 = uVar.a(i6);
            int a14 = uVar.a(12);
            uVar.c(4);
            int a15 = uVar.a(12);
            i7 -= 6;
            if (a12 == 1 || a12 == 2) {
                i7 -= 2;
                i4 = uVar.a(8);
                i3 = uVar.a(8);
            } else {
                i4 = 0;
                i3 = 0;
            }
            sparseArray.put(a11, new g(a12, a13, a14, a15, i4, i3));
            a10 = a10;
            i6 = 2;
            i5 = 16;
        }
        return new f(a2, f2, a3, a4, a5, a6, a7, a8, a9, a10, sparseArray);
    }

    public static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = 255;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = a(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE;
                int i8 = 85;
                if (i6 == 0) {
                    int i9 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    int i10 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    if ((i2 & 4) == 0) {
                        i8 = 0;
                    }
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = a(255, i9, i10, i8 + i7);
                } else if (i6 != 8) {
                    int i11 = 43;
                    if (i6 == 128) {
                        int i12 = ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0);
                        int i13 = ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0);
                        if ((i2 & 4) == 0) {
                            i11 = 0;
                        }
                        int i14 = i11 + 127;
                        if ((i2 & 64) == 0) {
                            i8 = 0;
                        }
                        iArr[i2] = a(255, i12, i13, i14 + i8);
                    } else if (i6 == 136) {
                        int i15 = ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0);
                        int i16 = ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0);
                        if ((i2 & 4) == 0) {
                            i11 = 0;
                        }
                        if ((i2 & 64) == 0) {
                            i8 = 0;
                        }
                        iArr[i2] = a(255, i15, i16, i11 + i8);
                    }
                } else {
                    int i17 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    int i18 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    if ((i2 & 4) == 0) {
                        i8 = 0;
                    }
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = a(127, i17, i18, i8 + i7);
                }
            }
        }
        return iArr;
    }

    public void a() {
        this.f10443f.a();
    }

    public List<e.j.a.a.s0.b> a(byte[] bArr, int i2) {
        int i3;
        int i4;
        u uVar = new u(bArr, i2);
        while (uVar.b() >= 48 && uVar.a(8) == 15) {
            a(uVar, this.f10443f);
        }
        h hVar = this.f10443f;
        if (hVar.f10483i == null) {
            return Collections.emptyList();
        }
        C0105b bVar = hVar.f10482h;
        if (bVar == null) {
            bVar = this.f10441d;
        }
        Bitmap bitmap = this.f10444g;
        if (!(bitmap != null && bVar.f10449a + 1 == bitmap.getWidth() && bVar.f10450b + 1 == this.f10444g.getHeight())) {
            this.f10444g = Bitmap.createBitmap(bVar.f10449a + 1, bVar.f10450b + 1, Bitmap.Config.ARGB_8888);
            this.f10440c.setBitmap(this.f10444g);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = this.f10443f.f10483i.f10461c;
        for (int i5 = 0; i5 < sparseArray.size(); i5++) {
            e valueAt = sparseArray.valueAt(i5);
            f fVar = this.f10443f.f10477c.get(sparseArray.keyAt(i5));
            int i6 = valueAt.f10462a + bVar.f10451c;
            int i7 = valueAt.f10463b + bVar.f10453e;
            float f2 = i6;
            float f3 = i7;
            this.f10440c.clipRect(f2, f3, Math.min(fVar.f10466c + i6, bVar.f10452d), Math.min(fVar.f10467d + i7, bVar.f10454f), Region.Op.REPLACE);
            a aVar = this.f10443f.f10478d.get(fVar.f10469f);
            if (aVar == null && (aVar = this.f10443f.f10480f.get(fVar.f10469f)) == null) {
                aVar = this.f10442e;
            }
            SparseArray<g> sparseArray2 = fVar.j;
            int i8 = 0;
            while (i8 < sparseArray2.size()) {
                int keyAt = sparseArray2.keyAt(i8);
                g valueAt2 = sparseArray2.valueAt(i8);
                c cVar = this.f10443f.f10479e.get(keyAt);
                c cVar2 = cVar == null ? this.f10443f.f10481g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i4 = i8;
                    sparseArray2 = sparseArray2;
                    a(cVar2, aVar, fVar.f10468e, valueAt2.f10473a + i6, i7 + valueAt2.f10474b, cVar2.f10456b ? null : this.f10438a, this.f10440c);
                } else {
                    i4 = i8;
                    sparseArray2 = sparseArray2;
                }
                i8 = i4 + 1;
            }
            if (fVar.f10465b) {
                int i9 = fVar.f10468e;
                if (i9 == 3) {
                    i3 = aVar.f10448d[fVar.f10470g];
                } else if (i9 == 2) {
                    i3 = aVar.f10447c[fVar.f10471h];
                } else {
                    i3 = aVar.f10446b[fVar.f10472i];
                }
                this.f10439b.setColor(i3);
                this.f10440c.drawRect(f2, f3, fVar.f10466c + i6, fVar.f10467d + i7, this.f10439b);
            }
            Bitmap createBitmap = Bitmap.createBitmap(this.f10444g, i6, i7, fVar.f10466c, fVar.f10467d);
            int i10 = bVar.f10449a;
            int i11 = bVar.f10450b;
            arrayList.add(new e.j.a.a.s0.b(createBitmap, f2 / i10, 0, f3 / i11, 0, fVar.f10466c / i10, fVar.f10467d / i11));
            this.f10440c.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    public static c b(u uVar) {
        byte[] bArr;
        int a2 = uVar.a(16);
        uVar.c(4);
        int a3 = uVar.a(2);
        boolean f2 = uVar.f();
        uVar.c(1);
        byte[] bArr2 = null;
        if (a3 == 1) {
            uVar.c(uVar.a(8) * 16);
        } else if (a3 == 0) {
            int a4 = uVar.a(16);
            int a5 = uVar.a(16);
            if (a4 > 0) {
                bArr2 = new byte[a4];
                uVar.b(bArr2, 0, a4);
            }
            if (a5 > 0) {
                bArr = new byte[a5];
                uVar.b(bArr, 0, a5);
                return new c(a2, f2, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(a2, f2, bArr2, bArr);
    }

    public static int[] b() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (i2 < 8) {
                iArr[i2] = a(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                int i3 = 127;
                int i4 = (i2 & 1) != 0 ? 127 : 0;
                int i5 = (i2 & 2) != 0 ? 127 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = a(255, i4, i5, i3);
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[LOOP:0: B:3:0x0009->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(e.j.a.a.w0.u r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L_0x0009:
            r3 = 4
            int r4 = r13.a(r3)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x0017
            r12 = r2
            r3 = r4
        L_0x0014:
            r11 = 1
            goto L_0x006f
        L_0x0017:
            boolean r4 = r13.f()
            r7 = 3
            if (r4 != 0) goto L_0x002e
            int r3 = r13.a(r7)
            if (r3 == 0) goto L_0x002a
            int r3 = r3 + 2
            r12 = r2
            r11 = r3
            r3 = 0
            goto L_0x006f
        L_0x002a:
            r3 = 0
            r11 = 0
            r12 = 1
            goto L_0x006f
        L_0x002e:
            boolean r4 = r13.f()
            if (r4 != 0) goto L_0x0040
            int r4 = r13.a(r5)
            int r4 = r4 + r3
            int r3 = r13.a(r3)
        L_0x003d:
            r12 = r2
            r11 = r4
            goto L_0x006f
        L_0x0040:
            int r4 = r13.a(r5)
            if (r4 == 0) goto L_0x006c
            if (r4 == r6) goto L_0x0068
            if (r4 == r5) goto L_0x005d
            if (r4 == r7) goto L_0x0050
            r12 = r2
            r3 = 0
            r11 = 0
            goto L_0x006f
        L_0x0050:
            r4 = 8
            int r4 = r13.a(r4)
            int r4 = r4 + 25
            int r3 = r13.a(r3)
            goto L_0x003d
        L_0x005d:
            int r4 = r13.a(r3)
            int r4 = r4 + 9
            int r3 = r13.a(r3)
            goto L_0x003d
        L_0x0068:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L_0x006f
        L_0x006c:
            r12 = r2
            r3 = 0
            goto L_0x0014
        L_0x006f:
            if (r11 == 0) goto L_0x008b
            if (r8 == 0) goto L_0x008b
            if (r15 == 0) goto L_0x0077
            r3 = r15[r3]
        L_0x0077:
            r2 = r14[r3]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r11
            float r5 = (float) r2
            int r2 = r1 + 1
            float r6 = (float) r2
            r2 = r19
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L_0x008b:
            int r10 = r10 + r11
            if (r12 == 0) goto L_0x008f
            return r10
        L_0x008f:
            r2 = r12
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.s0.m.b.b(e.j.a.a.w0.u, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    public static int c(u uVar, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        byte b2;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int a2 = uVar.a(8);
            if (a2 != 0) {
                z = z2;
                b2 = a2;
                i4 = 1;
            } else if (!uVar.f()) {
                int a3 = uVar.a(7);
                if (a3 != 0) {
                    z = z2;
                    i4 = a3;
                    b2 = 0;
                } else {
                    b2 = 0;
                    i4 = 0;
                    z = true;
                }
            } else {
                int a4 = uVar.a(7);
                b2 = uVar.a(8);
                z = z2;
                i4 = a4;
            }
            if (!(i4 == 0 || paint == null)) {
                if (bArr != null) {
                    b2 = bArr[b2];
                }
                paint.setColor(iArr[b2]);
                canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
            }
            i5 += i4;
            if (z) {
                return i5;
            }
            z2 = z;
        }
    }

    public static void a(u uVar, h hVar) {
        int a2 = uVar.a(8);
        int a3 = uVar.a(16);
        int a4 = uVar.a(16);
        int d2 = uVar.d() + a4;
        if (a4 * 8 > uVar.b()) {
            o.d("DvbParser", "Data field length exceeds limit");
            uVar.c(uVar.b());
            return;
        }
        switch (a2) {
            case 16:
                if (a3 == hVar.f10475a) {
                    d dVar = hVar.f10483i;
                    d b2 = b(uVar, a4);
                    if (b2.f10460b == 0) {
                        if (!(dVar == null || dVar.f10459a == b2.f10459a)) {
                            hVar.f10483i = b2;
                            break;
                        }
                    } else {
                        hVar.f10483i = b2;
                        hVar.f10477c.clear();
                        hVar.f10478d.clear();
                        hVar.f10479e.clear();
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f10483i;
                if (a3 == hVar.f10475a && dVar2 != null) {
                    f c2 = c(uVar, a4);
                    if (dVar2.f10460b == 0) {
                        c2.a(hVar.f10477c.get(c2.f10464a));
                    }
                    hVar.f10477c.put(c2.f10464a, c2);
                    break;
                }
                break;
            case 18:
                if (a3 != hVar.f10475a) {
                    if (a3 == hVar.f10476b) {
                        a a5 = a(uVar, a4);
                        hVar.f10480f.put(a5.f10445a, a5);
                        break;
                    }
                } else {
                    a a6 = a(uVar, a4);
                    hVar.f10478d.put(a6.f10445a, a6);
                    break;
                }
                break;
            case 19:
                if (a3 != hVar.f10475a) {
                    if (a3 == hVar.f10476b) {
                        c b3 = b(uVar);
                        hVar.f10481g.put(b3.f10455a, b3);
                        break;
                    }
                } else {
                    c b4 = b(uVar);
                    hVar.f10479e.put(b4.f10455a, b4);
                    break;
                }
                break;
            case 20:
                if (a3 == hVar.f10475a) {
                    hVar.f10482h = a(uVar);
                    break;
                }
                break;
        }
        uVar.d(d2 - uVar.d());
    }

    public static C0105b a(u uVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        uVar.c(4);
        boolean f2 = uVar.f();
        uVar.c(3);
        int a2 = uVar.a(16);
        int a3 = uVar.a(16);
        if (f2) {
            int a4 = uVar.a(16);
            int a5 = uVar.a(16);
            int a6 = uVar.a(16);
            i2 = uVar.a(16);
            i4 = a5;
            i3 = a6;
            i5 = a4;
        } else {
            i4 = a2;
            i2 = a3;
            i5 = 0;
            i3 = 0;
        }
        return new C0105b(a2, a3, i5, i4, i3, i2);
    }

    public static a a(u uVar, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int a2 = uVar.a(8);
        uVar.c(8);
        int i8 = 2;
        int i9 = i2 - 2;
        int[] b2 = b();
        int[] c2 = c();
        int[] d2 = d();
        while (i9 > 0) {
            int a3 = uVar.a(i7);
            int a4 = uVar.a(i7);
            int i10 = i9 - 2;
            int[] iArr = (a4 & 128) != 0 ? b2 : (a4 & 64) != 0 ? c2 : d2;
            if ((a4 & 1) != 0) {
                i6 = uVar.a(i7);
                i5 = uVar.a(i7);
                i4 = uVar.a(i7);
                i3 = uVar.a(i7);
                i9 = i10 - 4;
            } else {
                i6 = uVar.a(6) << i8;
                i5 = uVar.a(4) << 4;
                i4 = uVar.a(4) << 4;
                i3 = uVar.a(i8) << 6;
                i9 = i10 - 2;
            }
            if (i6 == 0) {
                i5 = 0;
                i4 = 0;
                i3 = 255;
            }
            double d3 = i6;
            double d4 = i5 - 128;
            Double.isNaN(d4);
            Double.isNaN(d3);
            double d5 = i4 - 128;
            Double.isNaN(d5);
            Double.isNaN(d3);
            Double.isNaN(d4);
            Double.isNaN(d5);
            Double.isNaN(d3);
            iArr[a3] = a((byte) (255 - (i3 & 255)), i0.a((int) (d3 + (1.402d * d4)), 0, 255), i0.a((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), i0.a((int) (d3 + (d5 * 1.772d)), 0, 255));
            a2 = a2;
            i7 = 8;
            i8 = 2;
        }
        return new a(a2, b2, c2, d2);
    }

    public static void a(c cVar, a aVar, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = aVar.f10448d;
        } else if (i2 == 2) {
            iArr = aVar.f10447c;
        } else {
            iArr = aVar.f10446b;
        }
        a(cVar.f10457c, iArr, i2, i3, i4, paint, canvas);
        a(cVar.f10458d, iArr, i2, i3, i4 + 1, paint, canvas);
    }

    public static void a(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        u uVar = new u(bArr);
        int i5 = i3;
        int i6 = i4;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        while (uVar.b() != 0) {
            int a2 = uVar.a(8);
            if (a2 != 240) {
                switch (a2) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 != 2) {
                                bArr2 = null;
                                i5 = a(uVar, iArr, bArr2, i5, i6, paint, canvas);
                                uVar.c();
                                break;
                            } else {
                                bArr2 = bArr4 == null ? f10436h : bArr4;
                            }
                        } else {
                            bArr2 = bArr3 == null ? f10437i : bArr3;
                        }
                        i5 = a(uVar, iArr, bArr2, i5, i6, paint, canvas);
                        uVar.c();
                    case 17:
                        i5 = b(uVar, iArr, i2 == 3 ? j : null, i5, i6, paint, canvas);
                        uVar.c();
                        break;
                    case 18:
                        i5 = c(uVar, iArr, null, i5, i6, paint, canvas);
                        break;
                    default:
                        switch (a2) {
                            case 32:
                                bArr4 = a(4, 4, uVar);
                                break;
                            case 33:
                                bArr3 = a(4, 8, uVar);
                                break;
                            case 34:
                                bArr3 = a(16, 8, uVar);
                                break;
                        }
                }
            } else {
                i6 += 2;
                i5 = i3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[LOOP:0: B:3:0x0009->B:32:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(e.j.a.a.w0.u r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L_0x0009:
            r3 = 2
            int r4 = r13.a(r3)
            r5 = 1
            if (r4 == 0) goto L_0x0015
            r12 = r2
            r3 = r4
        L_0x0013:
            r11 = 1
            goto L_0x0061
        L_0x0015:
            boolean r4 = r13.f()
            r6 = 3
            if (r4 == 0) goto L_0x0028
            int r4 = r13.a(r6)
            int r4 = r4 + r6
            int r3 = r13.a(r3)
        L_0x0025:
            r12 = r2
            r11 = r4
            goto L_0x0061
        L_0x0028:
            boolean r4 = r13.f()
            if (r4 == 0) goto L_0x0031
            r12 = r2
            r3 = 0
            goto L_0x0013
        L_0x0031:
            int r4 = r13.a(r3)
            if (r4 == 0) goto L_0x005e
            if (r4 == r5) goto L_0x005a
            if (r4 == r3) goto L_0x004e
            if (r4 == r6) goto L_0x0041
            r12 = r2
            r3 = 0
            r11 = 0
            goto L_0x0061
        L_0x0041:
            r4 = 8
            int r4 = r13.a(r4)
            int r4 = r4 + 29
            int r3 = r13.a(r3)
            goto L_0x0025
        L_0x004e:
            r4 = 4
            int r4 = r13.a(r4)
            int r4 = r4 + 12
            int r3 = r13.a(r3)
            goto L_0x0025
        L_0x005a:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L_0x0061
        L_0x005e:
            r3 = 0
            r11 = 0
            r12 = 1
        L_0x0061:
            if (r11 == 0) goto L_0x007f
            if (r8 == 0) goto L_0x007f
            if (r15 == 0) goto L_0x0069
            r3 = r15[r3]
        L_0x0069:
            r2 = r14[r3]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r11
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L_0x007f:
            int r10 = r10 + r11
            if (r12 == 0) goto L_0x0083
            return r10
        L_0x0083:
            r2 = r12
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.s0.m.b.a(e.j.a.a.w0.u, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    public static byte[] a(int i2, int i3, u uVar) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) uVar.a(i3);
        }
        return bArr;
    }
}
