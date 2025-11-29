package com.google.android.exoplayer2.text.p210b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import com.fasterxml.jackson.core.p165d.C4782a;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6835q;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.umeng.commonsdk.proguard.C16075n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.b */
/* loaded from: classes4.dex */
final class C6615b {

    /* renamed from: a */
    private static final String f21357a = "DvbParser";

    /* renamed from: b */
    private static final int f21358b = 16;

    /* renamed from: c */
    private static final int f21359c = 17;

    /* renamed from: d */
    private static final int f21360d = 18;

    /* renamed from: e */
    private static final int f21361e = 19;

    /* renamed from: f */
    private static final int f21362f = 20;

    /* renamed from: g */
    private static final int f21363g = 0;

    /* renamed from: h */
    private static final int f21364h = 2;

    /* renamed from: i */
    private static final int f21365i = 3;

    /* renamed from: j */
    private static final int f21366j = 0;

    /* renamed from: k */
    private static final int f21367k = 1;

    /* renamed from: l */
    private static final int f21368l = 16;

    /* renamed from: m */
    private static final int f21369m = 17;

    /* renamed from: n */
    private static final int f21370n = 18;

    /* renamed from: o */
    private static final int f21371o = 32;

    /* renamed from: p */
    private static final int f21372p = 33;

    /* renamed from: q */
    private static final int f21373q = 34;

    /* renamed from: r */
    private static final int f21374r = 240;

    /* renamed from: s */
    private static final byte[] f21375s = {0, 7, 8, C16075n.f50006m};

    /* renamed from: t */
    private static final byte[] f21376t = {0, 119, -120, -1};

    /* renamed from: u */
    private static final byte[] f21377u = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, C4782a.f14068b, -52, -35, -18, -1};

    /* renamed from: A */
    private final C6623h f21378A;

    /* renamed from: B */
    private Bitmap f21379B;

    /* renamed from: v */
    private final Paint f21380v = new Paint();

    /* renamed from: w */
    private final Paint f21381w = new Paint();

    /* renamed from: x */
    private final Canvas f21382x = new Canvas();

    /* renamed from: y */
    private final C6617b f21383y = new C6617b(719, 575, 0, 719, 0, 575);

    /* renamed from: z */
    private final C6616a f21384z = new C6616a(0, m48648b(), m48644c(), m48641d());

    /* renamed from: a */
    private static int m48657a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public C6615b(int i, int i2) {
        this.f21380v.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f21380v.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f21380v.setPathEffect(null);
        this.f21381w.setStyle(Paint.Style.FILL);
        this.f21381w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f21381w.setPathEffect(null);
        this.f21378A = new C6623h(i, i2);
    }

    /* renamed from: a */
    public void m48658a() {
        this.f21378A.m48639a();
    }

    /* renamed from: a */
    public List<C6610b> m48650a(byte[] bArr, int i) {
        int i2;
        int i3;
        SparseArray<C6622g> sparseArray;
        C6835q qVar = new C6835q(bArr, i);
        while (qVar.m47629a() >= 48 && qVar.m47618c(8) == 15) {
            m48652a(qVar, this.f21378A);
        }
        if (this.f21378A.f21430i == null) {
            return Collections.emptyList();
        }
        C6617b bVar = this.f21378A.f21429h != null ? this.f21378A.f21429h : this.f21383y;
        if (!(this.f21379B != null && bVar.f21389a + 1 == this.f21379B.getWidth() && bVar.f21390b + 1 == this.f21379B.getHeight())) {
            this.f21379B = Bitmap.createBitmap(bVar.f21389a + 1, bVar.f21390b + 1, Bitmap.Config.ARGB_8888);
            this.f21382x.setBitmap(this.f21379B);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C6620e> sparseArray2 = this.f21378A.f21430i.f21402d;
        for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
            C6620e valueAt = sparseArray2.valueAt(i4);
            C6621f fVar = this.f21378A.f21424c.get(sparseArray2.keyAt(i4));
            int i5 = valueAt.f21403a + bVar.f21391c;
            int i6 = valueAt.f21404b + bVar.f21393e;
            float f = i5;
            float f2 = i6;
            this.f21382x.clipRect(f, f2, Math.min(fVar.f21407c + i5, bVar.f21392d), Math.min(fVar.f21408d + i6, bVar.f21394f), Region.Op.REPLACE);
            C6616a aVar = this.f21378A.f21425d.get(fVar.f21411g);
            if (aVar == null && (aVar = this.f21378A.f21427f.get(fVar.f21411g)) == null) {
                aVar = this.f21384z;
            }
            SparseArray<C6622g> sparseArray3 = fVar.f21415k;
            int i7 = 0;
            while (i7 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i7);
                C6622g valueAt2 = sparseArray3.valueAt(i7);
                C6618c cVar = this.f21378A.f21426e.get(keyAt);
                C6618c cVar2 = cVar == null ? this.f21378A.f21428g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i3 = i7;
                    sparseArray = sparseArray3;
                    m48655a(cVar2, aVar, fVar.f21410f, valueAt2.f21418c + i5, i6 + valueAt2.f21419d, cVar2.f21396b ? null : this.f21380v, this.f21382x);
                } else {
                    i3 = i7;
                    sparseArray = sparseArray3;
                }
                i7 = i3 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f21406b) {
                if (fVar.f21410f == 3) {
                    i2 = aVar.f21388d[fVar.f21412h];
                } else if (fVar.f21410f == 2) {
                    i2 = aVar.f21387c[fVar.f21413i];
                } else {
                    i2 = aVar.f21386b[fVar.f21414j];
                }
                this.f21381w.setColor(i2);
                this.f21382x.drawRect(f, f2, fVar.f21407c + i5, fVar.f21408d + i6, this.f21381w);
            }
            arrayList.add(new C6610b(Bitmap.createBitmap(this.f21379B, i5, i6, fVar.f21407c, fVar.f21408d), f / bVar.f21389a, 0, f2 / bVar.f21390b, 0, fVar.f21407c / bVar.f21389a, fVar.f21408d / bVar.f21390b));
            this.f21382x.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m48652a(C6835q qVar, C6623h hVar) {
        int c = qVar.m47618c(8);
        int c2 = qVar.m47618c(16);
        int c3 = qVar.m47618c(16);
        int c4 = qVar.m47619c() + c3;
        if (c3 * 8 > qVar.m47629a()) {
            Log.w(f21357a, "Data field length exceeds limit");
            qVar.m47621b(qVar.m47629a());
            return;
        }
        switch (c) {
            case 16:
                if (c2 == hVar.f21422a) {
                    C6619d dVar = hVar.f21430i;
                    C6619d a = m48653a(qVar, c3);
                    if (a.f21401c == 0) {
                        if (!(dVar == null || dVar.f21400b == a.f21400b)) {
                            hVar.f21430i = a;
                            break;
                        }
                    } else {
                        hVar.f21430i = a;
                        hVar.f21424c.clear();
                        hVar.f21425d.clear();
                        hVar.f21426e.clear();
                        break;
                    }
                }
                break;
            case 17:
                C6619d dVar2 = hVar.f21430i;
                if (c2 == hVar.f21422a && dVar2 != null) {
                    C6621f b = m48646b(qVar, c3);
                    if (dVar2.f21401c == 0) {
                        b.m48640a(hVar.f21424c.get(b.f21405a));
                    }
                    hVar.f21424c.put(b.f21405a, b);
                    break;
                }
                break;
            case 18:
                if (c2 != hVar.f21422a) {
                    if (c2 == hVar.f21423b) {
                        C6616a c5 = m48643c(qVar, c3);
                        hVar.f21427f.put(c5.f21385a, c5);
                        break;
                    }
                } else {
                    C6616a c6 = m48643c(qVar, c3);
                    hVar.f21425d.put(c6.f21385a, c6);
                    break;
                }
                break;
            case 19:
                if (c2 != hVar.f21422a) {
                    if (c2 == hVar.f21423b) {
                        C6618c b2 = m48647b(qVar);
                        hVar.f21428g.put(b2.f21395a, b2);
                        break;
                    }
                } else {
                    C6618c b3 = m48647b(qVar);
                    hVar.f21426e.put(b3.f21395a, b3);
                    break;
                }
                break;
            case 20:
                if (c2 == hVar.f21422a) {
                    hVar.f21429h = m48654a(qVar);
                    break;
                }
                break;
        }
        qVar.m47616d(c4 - qVar.m47619c());
    }

    /* renamed from: a */
    private static C6617b m48654a(C6835q qVar) {
        int i;
        int i2;
        int i3;
        int i4;
        qVar.m47621b(4);
        boolean e = qVar.m47615e();
        qVar.m47621b(3);
        int c = qVar.m47618c(16);
        int c2 = qVar.m47618c(16);
        if (e) {
            int c3 = qVar.m47618c(16);
            int c4 = qVar.m47618c(16);
            int c5 = qVar.m47618c(16);
            i = qVar.m47618c(16);
            i3 = c4;
            i2 = c5;
            i4 = c3;
        } else {
            i3 = c;
            i = c2;
            i4 = 0;
            i2 = 0;
        }
        return new C6617b(c, c2, i4, i3, i2, i);
    }

    /* renamed from: a */
    private static C6619d m48653a(C6835q qVar, int i) {
        int c = qVar.m47618c(8);
        int c2 = qVar.m47618c(4);
        int c3 = qVar.m47618c(2);
        qVar.m47621b(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int c4 = qVar.m47618c(8);
            qVar.m47621b(8);
            i2 -= 6;
            sparseArray.put(c4, new C6620e(qVar.m47618c(16), qVar.m47618c(16)));
        }
        return new C6619d(c, c2, c3, sparseArray);
    }

    /* renamed from: b */
    private static C6621f m48646b(C6835q qVar, int i) {
        int i2;
        int i3;
        int c = qVar.m47618c(8);
        qVar.m47621b(4);
        boolean e = qVar.m47615e();
        qVar.m47621b(3);
        int i4 = 16;
        int c2 = qVar.m47618c(16);
        int c3 = qVar.m47618c(16);
        int c4 = qVar.m47618c(3);
        int c5 = qVar.m47618c(3);
        int i5 = 2;
        qVar.m47621b(2);
        int c6 = qVar.m47618c(8);
        int c7 = qVar.m47618c(8);
        int c8 = qVar.m47618c(4);
        int c9 = qVar.m47618c(2);
        qVar.m47621b(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int c10 = qVar.m47618c(i4);
            int c11 = qVar.m47618c(i5);
            int c12 = qVar.m47618c(i5);
            int c13 = qVar.m47618c(12);
            c9 = c9;
            qVar.m47621b(4);
            int c14 = qVar.m47618c(12);
            i6 -= 6;
            if (c11 == 1 || c11 == 2) {
                i6 -= 2;
                i3 = qVar.m47618c(8);
                i2 = qVar.m47618c(8);
            } else {
                i3 = 0;
                i2 = 0;
            }
            sparseArray.put(c10, new C6622g(c11, c12, c13, c14, i3, i2));
            i5 = 2;
            i4 = 16;
        }
        return new C6621f(c, e, c2, c3, c4, c5, c6, c7, c8, c9, sparseArray);
    }

    /* renamed from: c */
    private static C6616a m48643c(C6835q qVar, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int c = qVar.m47618c(8);
        qVar.m47621b(8);
        int i8 = 2;
        int i9 = i - 2;
        int[] b = m48648b();
        int[] c2 = m48644c();
        int[] d = m48641d();
        while (i9 > 0) {
            int c3 = qVar.m47618c(i7);
            int c4 = qVar.m47618c(i7);
            int i10 = i9 - 2;
            int[] iArr = (c4 & 128) != 0 ? b : (c4 & 64) != 0 ? c2 : d;
            if ((c4 & 1) != 0) {
                i5 = qVar.m47618c(i7);
                i4 = qVar.m47618c(i7);
                i3 = qVar.m47618c(i7);
                i2 = qVar.m47618c(i7);
                i6 = i10 - 4;
            } else {
                i5 = qVar.m47618c(6) << i8;
                i4 = qVar.m47618c(4) << 4;
                i3 = qVar.m47618c(4) << 4;
                i2 = qVar.m47618c(i8) << 6;
                i6 = i10 - 2;
            }
            if (i5 == 0) {
                i4 = 0;
                i3 = 0;
                i2 = 255;
            }
            i9 = i6;
            double d2 = i5;
            c = c;
            double d3 = i4 - 128;
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d4 = i3 - 128;
            Double.isNaN(d4);
            Double.isNaN(d2);
            Double.isNaN(d3);
            Double.isNaN(d4);
            Double.isNaN(d2);
            iArr[c3] = m48657a((byte) (255 - (i2 & 255)), C6812ad.m47797a((int) (d2 + (1.402d * d3)), 0, 255), C6812ad.m47797a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), C6812ad.m47797a((int) (d2 + (d4 * 1.772d)), 0, 255));
            i7 = 8;
            i8 = 2;
        }
        return new C6616a(c, b, c2, d);
    }

    /* renamed from: b */
    private static C6618c m48647b(C6835q qVar) {
        byte[] bArr;
        int c = qVar.m47618c(16);
        qVar.m47621b(4);
        int c2 = qVar.m47618c(2);
        boolean e = qVar.m47615e();
        qVar.m47621b(1);
        byte[] bArr2 = null;
        if (c2 == 1) {
            qVar.m47621b(qVar.m47618c(8) * 16);
        } else if (c2 == 0) {
            int c3 = qVar.m47618c(16);
            int c4 = qVar.m47618c(16);
            if (c3 > 0) {
                bArr2 = new byte[c3];
                qVar.m47620b(bArr2, 0, c3);
            }
            if (c4 > 0) {
                bArr = new byte[c4];
                qVar.m47620b(bArr, 0, c4);
                return new C6618c(c, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C6618c(c, e, bArr2, bArr);
    }

    /* renamed from: b */
    private static int[] m48648b() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* renamed from: c */
    private static int[] m48644c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < iArr.length; i++) {
            if (i < 8) {
                iArr[i] = m48657a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = 127;
                int i3 = (i & 1) != 0 ? 127 : 0;
                int i4 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = m48657a(255, i3, i4, i2);
            }
        }
        return iArr;
    }

    /* renamed from: d */
    private static int[] m48641d() {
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
                iArr[i] = m48657a(63, i3, i4, i2);
            } else {
                int i5 = i & Opcodes.FLOAT_TO_LONG;
                int i6 = 170;
                int i7 = 85;
                if (i5 == 0) {
                    int i8 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0);
                    int i9 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m48657a(255, i8, i9, i7 + i6);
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
                        iArr[i] = m48657a(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m48657a(255, i14, i15, i10 + i7);
                    }
                } else {
                    int i16 = ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0);
                    int i17 = ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0);
                    if ((i & 4) == 0) {
                        i7 = 0;
                    }
                    if ((i & 64) == 0) {
                        i6 = 0;
                    }
                    iArr[i] = m48657a(127, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private static void m48655a(C6618c cVar, C6616a aVar, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = aVar.f21388d;
        } else if (i == 2) {
            iArr = aVar.f21387c;
        } else {
            iArr = aVar.f21386b;
        }
        int[] iArr2 = iArr;
        m48649a(cVar.f21397c, iArr2, i, i2, i3, paint, canvas);
        m48649a(cVar.f21398d, iArr2, i, i2, i3 + 1, paint, canvas);
    }

    /* renamed from: a */
    private static void m48649a(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] a;
        byte[] bArr2;
        int a2;
        byte[] bArr3;
        C6835q qVar = new C6835q(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (qVar.m47629a() != 0) {
            int c = qVar.m47618c(8);
            if (c != 240) {
                switch (c) {
                    case 16:
                        if (i != 3) {
                            if (i != 2) {
                                bArr2 = null;
                                a2 = m48651a(qVar, iArr, bArr2, i4, i5, paint, canvas);
                                qVar.m47614f();
                                i4 = a2;
                                break;
                            } else {
                                bArr3 = bArr5 == null ? f21375s : bArr5;
                            }
                        } else {
                            bArr3 = bArr4 == null ? f21376t : bArr4;
                        }
                        bArr2 = bArr3;
                        a2 = m48651a(qVar, iArr, bArr2, i4, i5, paint, canvas);
                        qVar.m47614f();
                        i4 = a2;
                    case 17:
                        a2 = m48645b(qVar, iArr, i == 3 ? f21377u : null, i4, i5, paint, canvas);
                        qVar.m47614f();
                        i4 = a2;
                        break;
                    case 18:
                        a2 = m48642c(qVar, iArr, null, i4, i5, paint, canvas);
                        i4 = a2;
                        break;
                    default:
                        switch (c) {
                            case 32:
                                bArr5 = m48656a(4, 4, qVar);
                                break;
                            case 33:
                                a = m48656a(4, 8, qVar);
                                bArr4 = a;
                                break;
                            case 34:
                                a = m48656a(16, 8, qVar);
                                bArr4 = a;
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
    private static int m48651a(com.google.android.exoplayer2.util.C6835q r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 2
            int r4 = r13.m47618c(r3)
            r5 = 1
            if (r4 == 0) goto L15
            r12 = r2
            r3 = r4
        L13:
            r11 = 1
            goto L61
        L15:
            boolean r4 = r13.m47615e()
            r6 = 3
            if (r4 == 0) goto L28
            int r4 = r13.m47618c(r6)
            int r4 = r4 + r6
            int r3 = r13.m47618c(r3)
        L25:
            r12 = r2
            r11 = r4
            goto L61
        L28:
            boolean r4 = r13.m47615e()
            if (r4 == 0) goto L31
            r12 = r2
            r3 = 0
            goto L13
        L31:
            int r4 = r13.m47618c(r3)
            if (r4 == 0) goto L5e
            if (r4 == r5) goto L5a
            if (r4 == r3) goto L4e
            if (r4 == r6) goto L41
            r12 = r2
            r3 = 0
            r11 = 0
            goto L61
        L41:
            r4 = 8
            int r4 = r13.m47618c(r4)
            int r4 = r4 + 29
            int r3 = r13.m47618c(r3)
            goto L25
        L4e:
            r4 = 4
            int r4 = r13.m47618c(r4)
            int r4 = r4 + 12
            int r3 = r13.m47618c(r3)
            goto L25
        L5a:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L61
        L5e:
            r3 = 0
            r11 = 0
            r12 = 1
        L61:
            if (r11 == 0) goto L7f
            if (r8 == 0) goto L7f
            if (r15 == 0) goto L69
            r3 = r15[r3]
        L69:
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
        L7f:
            int r10 = r10 + r11
            if (r12 == 0) goto L83
            return r10
        L83:
            r2 = r12
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p210b.C6615b.m48651a(com.google.android.exoplayer2.util.q, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[LOOP:0: B:3:0x0009->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m48645b(com.google.android.exoplayer2.util.C6835q r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 4
            int r4 = r13.m47618c(r3)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L17
            r12 = r2
            r3 = r4
        L14:
            r11 = 1
            goto L6f
        L17:
            boolean r4 = r13.m47615e()
            r7 = 3
            if (r4 != 0) goto L2e
            int r3 = r13.m47618c(r7)
            if (r3 == 0) goto L2a
            int r3 = r3 + 2
            r12 = r2
            r11 = r3
            r3 = 0
            goto L6f
        L2a:
            r3 = 0
            r11 = 0
            r12 = 1
            goto L6f
        L2e:
            boolean r4 = r13.m47615e()
            if (r4 != 0) goto L40
            int r4 = r13.m47618c(r5)
            int r4 = r4 + r3
            int r3 = r13.m47618c(r3)
        L3d:
            r12 = r2
            r11 = r4
            goto L6f
        L40:
            int r4 = r13.m47618c(r5)
            if (r4 == 0) goto L6c
            if (r4 == r6) goto L68
            if (r4 == r5) goto L5d
            if (r4 == r7) goto L50
            r12 = r2
            r3 = 0
            r11 = 0
            goto L6f
        L50:
            r4 = 8
            int r4 = r13.m47618c(r4)
            int r4 = r4 + 25
            int r3 = r13.m47618c(r3)
            goto L3d
        L5d:
            int r4 = r13.m47618c(r3)
            int r4 = r4 + 9
            int r3 = r13.m47618c(r3)
            goto L3d
        L68:
            r12 = r2
            r3 = 0
            r11 = 2
            goto L6f
        L6c:
            r12 = r2
            r3 = 0
            goto L14
        L6f:
            if (r11 == 0) goto L8b
            if (r8 == 0) goto L8b
            if (r15 == 0) goto L77
            r3 = r15[r3]
        L77:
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
        L8b:
            int r10 = r10 + r11
            if (r12 == 0) goto L8f
            return r10
        L8f:
            r2 = r12
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p210b.C6615b.m48645b(com.google.android.exoplayer2.util.q, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* renamed from: c */
    private static int m48642c(C6835q qVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = qVar.m47618c(8);
            if (c != 0) {
                z = z2;
                b = c;
                i3 = 1;
            } else if (!qVar.m47615e()) {
                int c2 = qVar.m47618c(7);
                if (c2 != 0) {
                    z = z2;
                    i3 = c2;
                    b = 0;
                } else {
                    b = 0;
                    i3 = 0;
                    z = true;
                }
            } else {
                int c3 = qVar.m47618c(7);
                b = qVar.m47618c(8);
                z = z2;
                i3 = c3;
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
    private static byte[] m48656a(int i, int i2, C6835q qVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) qVar.m47618c(i2);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$h */
    /* loaded from: classes4.dex */
    public static final class C6623h {

        /* renamed from: a */
        public final int f21422a;

        /* renamed from: b */
        public final int f21423b;

        /* renamed from: c */
        public final SparseArray<C6621f> f21424c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<C6616a> f21425d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C6618c> f21426e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<C6616a> f21427f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<C6618c> f21428g = new SparseArray<>();

        /* renamed from: h */
        public C6617b f21429h;

        /* renamed from: i */
        public C6619d f21430i;

        public C6623h(int i, int i2) {
            this.f21422a = i;
            this.f21423b = i2;
        }

        /* renamed from: a */
        public void m48639a() {
            this.f21424c.clear();
            this.f21425d.clear();
            this.f21426e.clear();
            this.f21427f.clear();
            this.f21428g.clear();
            this.f21429h = null;
            this.f21430i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$b */
    /* loaded from: classes4.dex */
    public static final class C6617b {

        /* renamed from: a */
        public final int f21389a;

        /* renamed from: b */
        public final int f21390b;

        /* renamed from: c */
        public final int f21391c;

        /* renamed from: d */
        public final int f21392d;

        /* renamed from: e */
        public final int f21393e;

        /* renamed from: f */
        public final int f21394f;

        public C6617b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f21389a = i;
            this.f21390b = i2;
            this.f21391c = i3;
            this.f21392d = i4;
            this.f21393e = i5;
            this.f21394f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$d */
    /* loaded from: classes4.dex */
    public static final class C6619d {

        /* renamed from: a */
        public final int f21399a;

        /* renamed from: b */
        public final int f21400b;

        /* renamed from: c */
        public final int f21401c;

        /* renamed from: d */
        public final SparseArray<C6620e> f21402d;

        public C6619d(int i, int i2, int i3, SparseArray<C6620e> sparseArray) {
            this.f21399a = i;
            this.f21400b = i2;
            this.f21401c = i3;
            this.f21402d = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$e */
    /* loaded from: classes4.dex */
    public static final class C6620e {

        /* renamed from: a */
        public final int f21403a;

        /* renamed from: b */
        public final int f21404b;

        public C6620e(int i, int i2) {
            this.f21403a = i;
            this.f21404b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$f */
    /* loaded from: classes4.dex */
    public static final class C6621f {

        /* renamed from: a */
        public final int f21405a;

        /* renamed from: b */
        public final boolean f21406b;

        /* renamed from: c */
        public final int f21407c;

        /* renamed from: d */
        public final int f21408d;

        /* renamed from: e */
        public final int f21409e;

        /* renamed from: f */
        public final int f21410f;

        /* renamed from: g */
        public final int f21411g;

        /* renamed from: h */
        public final int f21412h;

        /* renamed from: i */
        public final int f21413i;

        /* renamed from: j */
        public final int f21414j;

        /* renamed from: k */
        public final SparseArray<C6622g> f21415k;

        public C6621f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<C6622g> sparseArray) {
            this.f21405a = i;
            this.f21406b = z;
            this.f21407c = i2;
            this.f21408d = i3;
            this.f21409e = i4;
            this.f21410f = i5;
            this.f21411g = i6;
            this.f21412h = i7;
            this.f21413i = i8;
            this.f21414j = i9;
            this.f21415k = sparseArray;
        }

        /* renamed from: a */
        public void m48640a(C6621f fVar) {
            if (fVar != null) {
                SparseArray<C6622g> sparseArray = fVar.f21415k;
                for (int i = 0; i < sparseArray.size(); i++) {
                    this.f21415k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$g */
    /* loaded from: classes4.dex */
    public static final class C6622g {

        /* renamed from: a */
        public final int f21416a;

        /* renamed from: b */
        public final int f21417b;

        /* renamed from: c */
        public final int f21418c;

        /* renamed from: d */
        public final int f21419d;

        /* renamed from: e */
        public final int f21420e;

        /* renamed from: f */
        public final int f21421f;

        public C6622g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f21416a = i;
            this.f21417b = i2;
            this.f21418c = i3;
            this.f21419d = i4;
            this.f21420e = i5;
            this.f21421f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$a */
    /* loaded from: classes4.dex */
    public static final class C6616a {

        /* renamed from: a */
        public final int f21385a;

        /* renamed from: b */
        public final int[] f21386b;

        /* renamed from: c */
        public final int[] f21387c;

        /* renamed from: d */
        public final int[] f21388d;

        public C6616a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f21385a = i;
            this.f21386b = iArr;
            this.f21387c = iArr2;
            this.f21388d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.b.b$c */
    /* loaded from: classes4.dex */
    public static final class C6618c {

        /* renamed from: a */
        public final int f21395a;

        /* renamed from: b */
        public final boolean f21396b;

        /* renamed from: c */
        public final byte[] f21397c;

        /* renamed from: d */
        public final byte[] f21398d;

        public C6618c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f21395a = i;
            this.f21396b = z;
            this.f21397c = bArr;
            this.f21398d = bArr2;
        }
    }
}
