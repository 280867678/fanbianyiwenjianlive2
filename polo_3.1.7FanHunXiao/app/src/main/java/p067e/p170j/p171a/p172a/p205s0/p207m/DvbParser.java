package p067e.p170j.p171a.p172a.p205s0.p207m;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.SparseArray;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;

/* renamed from: e.j.a.a.s0.m.b */
/* loaded from: classes.dex */
public final class DvbParser {

    /* renamed from: h */
    public static final byte[] f15852h = {0, 7, 8, 15};

    /* renamed from: i */
    public static final byte[] f15853i = {0, 119, -120, -1};

    /* renamed from: j */
    public static final byte[] f15854j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a */
    public final Paint f15855a = new Paint();

    /* renamed from: b */
    public final Paint f15856b = new Paint();

    /* renamed from: c */
    public final Canvas f15857c = new Canvas();

    /* renamed from: d */
    public final C4585b f15858d = new C4585b(719, 575, 0, 719, 0, 575);

    /* renamed from: e */
    public final C4584a f15859e = new C4584a(0, m6858b(), m6854c(), m6851d());

    /* renamed from: f */
    public final C4591h f15860f;

    /* renamed from: g */
    public Bitmap f15861g;

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$a */
    /* loaded from: classes.dex */
    public static final class C4584a {

        /* renamed from: a */
        public final int f15862a;

        /* renamed from: b */
        public final int[] f15863b;

        /* renamed from: c */
        public final int[] f15864c;

        /* renamed from: d */
        public final int[] f15865d;

        public C4584a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f15862a = i;
            this.f15863b = iArr;
            this.f15864c = iArr2;
            this.f15865d = iArr3;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$b */
    /* loaded from: classes.dex */
    public static final class C4585b {

        /* renamed from: a */
        public final int f15866a;

        /* renamed from: b */
        public final int f15867b;

        /* renamed from: c */
        public final int f15868c;

        /* renamed from: d */
        public final int f15869d;

        /* renamed from: e */
        public final int f15870e;

        /* renamed from: f */
        public final int f15871f;

        public C4585b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f15866a = i;
            this.f15867b = i2;
            this.f15868c = i3;
            this.f15869d = i4;
            this.f15870e = i5;
            this.f15871f = i6;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$c */
    /* loaded from: classes.dex */
    public static final class C4586c {

        /* renamed from: a */
        public final int f15872a;

        /* renamed from: b */
        public final boolean f15873b;

        /* renamed from: c */
        public final byte[] f15874c;

        /* renamed from: d */
        public final byte[] f15875d;

        public C4586c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f15872a = i;
            this.f15873b = z;
            this.f15874c = bArr;
            this.f15875d = bArr2;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$d */
    /* loaded from: classes.dex */
    public static final class C4587d {

        /* renamed from: a */
        public final int f15876a;

        /* renamed from: b */
        public final int f15877b;

        /* renamed from: c */
        public final SparseArray<C4588e> f15878c;

        public C4587d(int i, int i2, int i3, SparseArray<C4588e> sparseArray) {
            this.f15876a = i2;
            this.f15877b = i3;
            this.f15878c = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$e */
    /* loaded from: classes.dex */
    public static final class C4588e {

        /* renamed from: a */
        public final int f15879a;

        /* renamed from: b */
        public final int f15880b;

        public C4588e(int i, int i2) {
            this.f15879a = i;
            this.f15880b = i2;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$f */
    /* loaded from: classes.dex */
    public static final class C4589f {

        /* renamed from: a */
        public final int f15881a;

        /* renamed from: b */
        public final boolean f15882b;

        /* renamed from: c */
        public final int f15883c;

        /* renamed from: d */
        public final int f15884d;

        /* renamed from: e */
        public final int f15885e;

        /* renamed from: f */
        public final int f15886f;

        /* renamed from: g */
        public final int f15887g;

        /* renamed from: h */
        public final int f15888h;

        /* renamed from: i */
        public final int f15889i;

        /* renamed from: j */
        public final SparseArray<C4590g> f15890j;

        public C4589f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<C4590g> sparseArray) {
            this.f15881a = i;
            this.f15882b = z;
            this.f15883c = i2;
            this.f15884d = i3;
            this.f15885e = i5;
            this.f15886f = i6;
            this.f15887g = i7;
            this.f15888h = i8;
            this.f15889i = i9;
            this.f15890j = sparseArray;
        }

        /* renamed from: a */
        public void m6850a(C4589f fVar) {
            if (fVar != null) {
                SparseArray<C4590g> sparseArray = fVar.f15890j;
                for (int i = 0; i < sparseArray.size(); i++) {
                    this.f15890j.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$g */
    /* loaded from: classes.dex */
    public static final class C4590g {

        /* renamed from: a */
        public final int f15891a;

        /* renamed from: b */
        public final int f15892b;

        public C4590g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f15891a = i3;
            this.f15892b = i4;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: e.j.a.a.s0.m.b$h */
    /* loaded from: classes.dex */
    public static final class C4591h {

        /* renamed from: a */
        public final int f15893a;

        /* renamed from: b */
        public final int f15894b;

        /* renamed from: c */
        public final SparseArray<C4589f> f15895c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<C4584a> f15896d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C4586c> f15897e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<C4584a> f15898f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<C4586c> f15899g = new SparseArray<>();

        /* renamed from: h */
        public C4585b f15900h;

        /* renamed from: i */
        public C4587d f15901i;

        public C4591h(int i, int i2) {
            this.f15893a = i;
            this.f15894b = i2;
        }

        /* renamed from: a */
        public void m6849a() {
            this.f15895c.clear();
            this.f15896d.clear();
            this.f15897e.clear();
            this.f15898f.clear();
            this.f15899g.clear();
            this.f15900h = null;
            this.f15901i = null;
        }
    }

    public DvbParser(int i, int i2) {
        this.f15855a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f15855a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f15855a.setPathEffect(null);
        this.f15856b.setStyle(Paint.Style.FILL);
        this.f15856b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f15856b.setPathEffect(null);
        this.f15860f = new C4591h(i, i2);
    }

    /* renamed from: a */
    public static int m6867a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* renamed from: b */
    public static C4587d m6856b(ParsableBitArray uVar, int i) {
        int a = uVar.m6148a(8);
        int a2 = uVar.m6148a(4);
        int a3 = uVar.m6148a(2);
        uVar.m6138c(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int a4 = uVar.m6148a(8);
            uVar.m6138c(8);
            i2 -= 6;
            sparseArray.put(a4, new C4588e(uVar.m6148a(16), uVar.m6148a(16)));
        }
        return new C4587d(a, a2, a3, sparseArray);
    }

    /* renamed from: c */
    public static C4589f m6853c(ParsableBitArray uVar, int i) {
        int i2;
        int i3;
        int a = uVar.m6148a(8);
        uVar.m6138c(4);
        boolean f = uVar.m6134f();
        uVar.m6138c(3);
        int i4 = 16;
        int a2 = uVar.m6148a(16);
        int a3 = uVar.m6148a(16);
        int a4 = uVar.m6148a(3);
        int a5 = uVar.m6148a(3);
        int i5 = 2;
        uVar.m6138c(2);
        int a6 = uVar.m6148a(8);
        int a7 = uVar.m6148a(8);
        int a8 = uVar.m6148a(4);
        int a9 = uVar.m6148a(2);
        uVar.m6138c(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int a10 = uVar.m6148a(i4);
            int a11 = uVar.m6148a(i5);
            int a12 = uVar.m6148a(i5);
            int a13 = uVar.m6148a(12);
            uVar.m6138c(4);
            int a14 = uVar.m6148a(12);
            i6 -= 6;
            if (a11 == 1 || a11 == 2) {
                i6 -= 2;
                i3 = uVar.m6148a(8);
                i2 = uVar.m6148a(8);
            } else {
                i3 = 0;
                i2 = 0;
            }
            sparseArray.put(a10, new C4590g(a11, a12, a13, a14, i3, i2));
            a9 = a9;
            i5 = 2;
            i4 = 16;
        }
        return new C4589f(a, f, a2, a3, a4, a5, a6, a7, a8, a9, sparseArray);
    }

    /* renamed from: d */
    public static int[] m6851d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < iArr.length; i++) {
            int i2 = 255;
            if (i < 8) {
                int i3 = (i & 1) != 0 ? 255 : 0;
                int i4 = (i & 2) != 0 ? 255 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m6867a(63, i3, i4, i2);
            } else {
                int i5 = i & 136;
                int i6 = TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE;
                int i7 = 85;
                if (i5 == 0) {
                    int i8 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    int i9 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m6867a(255, i8, i9, i7 + i6);
                } else if (i5 != 8) {
                    int i10 = 43;
                    if (i5 == 128) {
                        int i11 = ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0);
                        int i12 = ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        int i13 = i10 + 127;
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m6867a(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m6867a(255, i14, i15, i10 + i7);
                    }
                } else {
                    int i16 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    int i17 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m6867a(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: a */
    public void m6868a() {
        this.f15860f.m6849a();
    }

    /* renamed from: a */
    public List<Cue> m6860a(byte[] bArr, int i) {
        int i2;
        int i3;
        ParsableBitArray uVar = new ParsableBitArray(bArr, i);
        while (uVar.m6142b() >= 48 && uVar.m6148a(8) == 15) {
            m6862a(uVar, this.f15860f);
        }
        C4591h hVar = this.f15860f;
        if (hVar.f15901i == null) {
            return Collections.emptyList();
        }
        C4585b bVar = hVar.f15900h;
        if (bVar == null) {
            bVar = this.f15858d;
        }
        Bitmap bitmap = this.f15861g;
        if (!(bitmap != null && bVar.f15866a + 1 == bitmap.getWidth() && bVar.f15867b + 1 == this.f15861g.getHeight())) {
            this.f15861g = Bitmap.createBitmap(bVar.f15866a + 1, bVar.f15867b + 1, Bitmap.Config.ARGB_8888);
            this.f15857c.setBitmap(this.f15861g);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C4588e> sparseArray = this.f15860f.f15901i.f15878c;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            C4588e valueAt = sparseArray.valueAt(i4);
            C4589f fVar = this.f15860f.f15895c.get(sparseArray.keyAt(i4));
            int i5 = valueAt.f15879a + bVar.f15868c;
            int i6 = valueAt.f15880b + bVar.f15870e;
            float f = i5;
            float f2 = i6;
            this.f15857c.clipRect(f, f2, Math.min(fVar.f15883c + i5, bVar.f15869d), Math.min(fVar.f15884d + i6, bVar.f15871f), Region.Op.REPLACE);
            C4584a aVar = this.f15860f.f15896d.get(fVar.f15886f);
            if (aVar == null && (aVar = this.f15860f.f15898f.get(fVar.f15886f)) == null) {
                aVar = this.f15859e;
            }
            SparseArray<C4590g> sparseArray2 = fVar.f15890j;
            int i7 = 0;
            while (i7 < sparseArray2.size()) {
                int keyAt = sparseArray2.keyAt(i7);
                C4590g valueAt2 = sparseArray2.valueAt(i7);
                C4586c cVar = this.f15860f.f15897e.get(keyAt);
                C4586c cVar2 = cVar == null ? this.f15860f.f15899g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i3 = i7;
                    sparseArray2 = sparseArray2;
                    m6865a(cVar2, aVar, fVar.f15885e, valueAt2.f15891a + i5, i6 + valueAt2.f15892b, cVar2.f15873b ? null : this.f15855a, this.f15857c);
                } else {
                    i3 = i7;
                    sparseArray2 = sparseArray2;
                }
                i7 = i3 + 1;
            }
            if (fVar.f15882b) {
                int i8 = fVar.f15885e;
                if (i8 == 3) {
                    i2 = aVar.f15865d[fVar.f15887g];
                } else if (i8 == 2) {
                    i2 = aVar.f15864c[fVar.f15888h];
                } else {
                    i2 = aVar.f15863b[fVar.f15889i];
                }
                this.f15856b.setColor(i2);
                this.f15857c.drawRect(f, f2, fVar.f15883c + i5, fVar.f15884d + i6, this.f15856b);
            }
            Bitmap createBitmap = Bitmap.createBitmap(this.f15861g, i5, i6, fVar.f15883c, fVar.f15884d);
            int i9 = bVar.f15866a;
            int i10 = bVar.f15867b;
            arrayList.add(new Cue(createBitmap, f / i9, 0, f2 / i10, 0, fVar.f15883c / i9, fVar.f15884d / i10));
            this.f15857c.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    /* renamed from: b */
    public static C4586c m6857b(ParsableBitArray uVar) {
        byte[] bArr;
        int a = uVar.m6148a(16);
        uVar.m6138c(4);
        int a2 = uVar.m6148a(2);
        boolean f = uVar.m6134f();
        uVar.m6138c(1);
        byte[] bArr2 = null;
        if (a2 == 1) {
            uVar.m6138c(uVar.m6148a(8) * 16);
        } else if (a2 == 0) {
            int a3 = uVar.m6148a(16);
            int a4 = uVar.m6148a(16);
            if (a3 > 0) {
                bArr2 = new byte[a3];
                uVar.m6140b(bArr2, 0, a3);
            }
            if (a4 > 0) {
                bArr = new byte[a4];
                uVar.m6140b(bArr, 0, a4);
                return new C4586c(a, f, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C4586c(a, f, bArr2, bArr);
    }

    /* renamed from: b */
    public static int[] m6858b() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* renamed from: c */
    public static int[] m6854c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < iArr.length; i++) {
            if (i < 8) {
                iArr[i] = m6867a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m6867a(255, i3, i4, i2);
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[LOOP:0: B:3:0x0009->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m6855b(p067e.p170j.p171a.p172a.p219w0.ParsableBitArray r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L_0x0009:
            r3 = 4
            int r4 = r13.m6148a(r3)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x0017
            r12 = r2
            r3 = r4
        L_0x0014:
            r11 = 1
            goto L_0x006f
        L_0x0017:
            boolean r4 = r13.m6134f()
            r7 = 3
            if (r4 != 0) goto L_0x002e
            int r3 = r13.m6148a(r7)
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
            boolean r4 = r13.m6134f()
            if (r4 != 0) goto L_0x0040
            int r4 = r13.m6148a(r5)
            int r4 = r4 + r3
            int r3 = r13.m6148a(r3)
        L_0x003d:
            r12 = r2
            r11 = r4
            goto L_0x006f
        L_0x0040:
            int r4 = r13.m6148a(r5)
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
            int r4 = r13.m6148a(r4)
            int r4 = r4 + 25
            int r3 = r13.m6148a(r3)
            goto L_0x003d
        L_0x005d:
            int r4 = r13.m6148a(r3)
            int r4 = r4 + 9
            int r3 = r13.m6148a(r3)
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p205s0.p207m.DvbParser.m6855b(e.j.a.a.w0.u, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* renamed from: c */
    public static int m6852c(ParsableBitArray uVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int a = uVar.m6148a(8);
            if (a != 0) {
                z = z2;
                b = a;
                i3 = 1;
            } else if (!uVar.m6134f()) {
                int a2 = uVar.m6148a(7);
                if (a2 != 0) {
                    z = z2;
                    i3 = a2;
                    b = 0;
                } else {
                    b = 0;
                    i3 = 0;
                    z = true;
                }
            } else {
                int a3 = uVar.m6148a(7);
                b = uVar.m6148a(8);
                z = z2;
                i3 = a3;
            }
            if (!(i3 == 0 || paint == null)) {
                if (bArr != null) {
                    b = bArr[b];
                }
                paint.setColor(iArr[b]);
                canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
            }
            i4 += i3;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    /* renamed from: a */
    public static void m6862a(ParsableBitArray uVar, C4591h hVar) {
        int a = uVar.m6148a(8);
        int a2 = uVar.m6148a(16);
        int a3 = uVar.m6148a(16);
        int d = uVar.m6137d() + a3;
        if (a3 * 8 > uVar.m6142b()) {
            C4646o.m6182d("DvbParser", "Data field length exceeds limit");
            uVar.m6138c(uVar.m6142b());
            return;
        }
        switch (a) {
            case 16:
                if (a2 == hVar.f15893a) {
                    C4587d dVar = hVar.f15901i;
                    C4587d b = m6856b(uVar, a3);
                    if (b.f15877b == 0) {
                        if (!(dVar == null || dVar.f15876a == b.f15876a)) {
                            hVar.f15901i = b;
                            break;
                        }
                    } else {
                        hVar.f15901i = b;
                        hVar.f15895c.clear();
                        hVar.f15896d.clear();
                        hVar.f15897e.clear();
                        break;
                    }
                }
                break;
            case 17:
                C4587d dVar2 = hVar.f15901i;
                if (a2 == hVar.f15893a && dVar2 != null) {
                    C4589f c = m6853c(uVar, a3);
                    if (dVar2.f15877b == 0) {
                        c.m6850a(hVar.f15895c.get(c.f15881a));
                    }
                    hVar.f15895c.put(c.f15881a, c);
                    break;
                }
                break;
            case 18:
                if (a2 != hVar.f15893a) {
                    if (a2 == hVar.f15894b) {
                        C4584a a4 = m6863a(uVar, a3);
                        hVar.f15898f.put(a4.f15862a, a4);
                        break;
                    }
                } else {
                    C4584a a5 = m6863a(uVar, a3);
                    hVar.f15896d.put(a5.f15862a, a5);
                    break;
                }
                break;
            case 19:
                if (a2 != hVar.f15893a) {
                    if (a2 == hVar.f15894b) {
                        C4586c b2 = m6857b(uVar);
                        hVar.f15899g.put(b2.f15872a, b2);
                        break;
                    }
                } else {
                    C4586c b3 = m6857b(uVar);
                    hVar.f15897e.put(b3.f15872a, b3);
                    break;
                }
                break;
            case 20:
                if (a2 == hVar.f15893a) {
                    hVar.f15900h = m6864a(uVar);
                    break;
                }
                break;
        }
        uVar.m6136d(d - uVar.m6137d());
    }

    /* renamed from: a */
    public static C4585b m6864a(ParsableBitArray uVar) {
        int i;
        int i2;
        int i3;
        int i4;
        uVar.m6138c(4);
        boolean f = uVar.m6134f();
        uVar.m6138c(3);
        int a = uVar.m6148a(16);
        int a2 = uVar.m6148a(16);
        if (f) {
            int a3 = uVar.m6148a(16);
            int a4 = uVar.m6148a(16);
            int a5 = uVar.m6148a(16);
            i = uVar.m6148a(16);
            i3 = a4;
            i2 = a5;
            i4 = a3;
        } else {
            i3 = a;
            i = a2;
            i4 = 0;
            i2 = 0;
        }
        return new C4585b(a, a2, i4, i3, i2, i);
    }

    /* renamed from: a */
    public static C4584a m6863a(ParsableBitArray uVar, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 8;
        int a = uVar.m6148a(8);
        uVar.m6138c(8);
        int i7 = 2;
        int i8 = i - 2;
        int[] b = m6858b();
        int[] c = m6854c();
        int[] d = m6851d();
        while (i8 > 0) {
            int a2 = uVar.m6148a(i6);
            int a3 = uVar.m6148a(i6);
            int i9 = i8 - 2;
            int[] iArr = (a3 & 128) != 0 ? b : (a3 & 64) != 0 ? c : d;
            if ((a3 & 1) != 0) {
                i5 = uVar.m6148a(i6);
                i4 = uVar.m6148a(i6);
                i3 = uVar.m6148a(i6);
                i2 = uVar.m6148a(i6);
                i8 = i9 - 4;
            } else {
                i5 = uVar.m6148a(6) << i7;
                i4 = uVar.m6148a(4) << 4;
                i3 = uVar.m6148a(4) << 4;
                i2 = uVar.m6148a(i7) << 6;
                i8 = i9 - 2;
            }
            if (i5 == 0) {
                i4 = 0;
                i3 = 0;
                i2 = 255;
            }
            double d2 = i5;
            double d3 = i4 - 128;
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d4 = i3 - 128;
            Double.isNaN(d4);
            Double.isNaN(d2);
            Double.isNaN(d3);
            Double.isNaN(d4);
            Double.isNaN(d2);
            iArr[a2] = m6867a((byte) (255 - (i2 & 255)), C4643i0.m6283a((int) (d2 + (1.402d * d3)), 0, 255), C4643i0.m6283a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), C4643i0.m6283a((int) (d2 + (d4 * 1.772d)), 0, 255));
            a = a;
            i6 = 8;
            i7 = 2;
        }
        return new C4584a(a, b, c, d);
    }

    /* renamed from: a */
    public static void m6865a(C4586c cVar, C4584a aVar, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = aVar.f15865d;
        } else if (i == 2) {
            iArr = aVar.f15864c;
        } else {
            iArr = aVar.f15863b;
        }
        m6859a(cVar.f15874c, iArr, i, i2, i3, paint, canvas);
        m6859a(cVar.f15875d, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* renamed from: a */
    public static void m6859a(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        ParsableBitArray uVar = new ParsableBitArray(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        while (uVar.m6142b() != 0) {
            int a = uVar.m6148a(8);
            if (a != 240) {
                switch (a) {
                    case 16:
                        if (i != 3) {
                            if (i != 2) {
                                bArr2 = null;
                                i4 = m6861a(uVar, iArr, bArr2, i4, i5, paint, canvas);
                                uVar.m6139c();
                                break;
                            } else {
                                bArr2 = bArr4 == null ? f15852h : bArr4;
                            }
                        } else {
                            bArr2 = bArr3 == null ? f15853i : bArr3;
                        }
                        i4 = m6861a(uVar, iArr, bArr2, i4, i5, paint, canvas);
                        uVar.m6139c();
                    case 17:
                        i4 = m6855b(uVar, iArr, i == 3 ? f15854j : null, i4, i5, paint, canvas);
                        uVar.m6139c();
                        break;
                    case 18:
                        i4 = m6852c(uVar, iArr, null, i4, i5, paint, canvas);
                        break;
                    default:
                        switch (a) {
                            case 32:
                                bArr4 = m6866a(4, 4, uVar);
                                break;
                            case 33:
                                bArr3 = m6866a(4, 8, uVar);
                                break;
                            case 34:
                                bArr3 = m6866a(16, 8, uVar);
                                break;
                        }
                }
            } else {
                i5 += 2;
                i4 = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[LOOP:0: B:3:0x0009->B:32:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m6861a(p067e.p170j.p171a.p172a.p219w0.ParsableBitArray r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L_0x0009:
            r3 = 2
            int r4 = r13.m6148a(r3)
            r5 = 1
            if (r4 == 0) goto L_0x0015
            r12 = r2
            r3 = r4
        L_0x0013:
            r11 = 1
            goto L_0x0061
        L_0x0015:
            boolean r4 = r13.m6134f()
            r6 = 3
            if (r4 == 0) goto L_0x0028
            int r4 = r13.m6148a(r6)
            int r4 = r4 + r6
            int r3 = r13.m6148a(r3)
        L_0x0025:
            r12 = r2
            r11 = r4
            goto L_0x0061
        L_0x0028:
            boolean r4 = r13.m6134f()
            if (r4 == 0) goto L_0x0031
            r12 = r2
            r3 = 0
            goto L_0x0013
        L_0x0031:
            int r4 = r13.m6148a(r3)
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
            int r4 = r13.m6148a(r4)
            int r4 = r4 + 29
            int r3 = r13.m6148a(r3)
            goto L_0x0025
        L_0x004e:
            r4 = 4
            int r4 = r13.m6148a(r4)
            int r4 = r4 + 12
            int r3 = r13.m6148a(r3)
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p205s0.p207m.DvbParser.m6861a(e.j.a.a.w0.u, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* renamed from: a */
    public static byte[] m6866a(int i, int i2, ParsableBitArray uVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) uVar.m6148a(i2);
        }
        return bArr;
    }
}
