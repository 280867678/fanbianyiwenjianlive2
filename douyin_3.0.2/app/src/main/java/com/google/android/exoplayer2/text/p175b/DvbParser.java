package com.google.android.exoplayer2.text.p175b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableBitArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.google.android.exoplayer2.text.b.b */
/* loaded from: classes.dex */
final class DvbParser {

    /* renamed from: a */
    private static final String f17216a = "DvbParser";

    /* renamed from: b */
    private static final int f17217b = 16;

    /* renamed from: c */
    private static final int f17218c = 17;

    /* renamed from: d */
    private static final int f17219d = 18;

    /* renamed from: e */
    private static final int f17220e = 19;

    /* renamed from: f */
    private static final int f17221f = 20;

    /* renamed from: g */
    private static final int f17222g = 0;

    /* renamed from: h */
    private static final int f17223h = 2;

    /* renamed from: i */
    private static final int f17224i = 3;

    /* renamed from: j */
    private static final int f17225j = 0;

    /* renamed from: k */
    private static final int f17226k = 1;

    /* renamed from: l */
    private static final int f17227l = 16;

    /* renamed from: m */
    private static final int f17228m = 17;

    /* renamed from: n */
    private static final int f17229n = 18;

    /* renamed from: o */
    private static final int f17230o = 32;

    /* renamed from: p */
    private static final int f17231p = 33;

    /* renamed from: q */
    private static final int f17232q = 34;

    /* renamed from: r */
    private static final int f17233r = 240;

    /* renamed from: s */
    private static final byte[] f17234s = {0, 7, 8, 15};

    /* renamed from: t */
    private static final byte[] f17235t = {0, 119, -120, -1};

    /* renamed from: u */
    private static final byte[] f17236u = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: A */
    private final C2416h f17237A;

    /* renamed from: B */
    private Bitmap f17238B;

    /* renamed from: v */
    private final Paint f17239v = new Paint();

    /* renamed from: w */
    private final Paint f17240w = new Paint();

    /* renamed from: x */
    private final Canvas f17241x = new Canvas();

    /* renamed from: y */
    private final C2410b f17242y = new C2410b(719, 575, 0, 719, 0, 575);

    /* renamed from: z */
    private final C2409a f17243z = new C2409a(0, m21214b(), m21210c(), m21207d());

    /* renamed from: a */
    private static int m21223a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public DvbParser(int i, int i2) {
        this.f17239v.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f17239v.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f17239v.setPathEffect(null);
        this.f17240w.setStyle(Paint.Style.FILL);
        this.f17240w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f17240w.setPathEffect(null);
        this.f17237A = new C2416h(i, i2);
    }

    /* renamed from: a */
    public void m21224a() {
        this.f17237A.m21205a();
    }

    /* renamed from: a */
    public List<Cue> m21216a(byte[] bArr, int i) {
        int i2;
        int i3;
        ParsableBitArray pVar = new ParsableBitArray(bArr, i);
        while (pVar.m20223a() >= 48 && pVar.m20212c(8) == 15) {
            m21218a(pVar, this.f17237A);
        }
        if (this.f17237A.f17289i == null) {
            return Collections.emptyList();
        }
        C2410b bVar = this.f17237A.f17288h != null ? this.f17237A.f17288h : this.f17242y;
        if (!(this.f17238B != null && bVar.f17248a + 1 == this.f17238B.getWidth() && bVar.f17249b + 1 == this.f17238B.getHeight())) {
            this.f17238B = Bitmap.createBitmap(bVar.f17248a + 1, bVar.f17249b + 1, Bitmap.Config.ARGB_8888);
            this.f17241x.setBitmap(this.f17238B);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C2413e> sparseArray = this.f17237A.f17289i.f17261d;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            C2413e valueAt = sparseArray.valueAt(i4);
            C2414f fVar = this.f17237A.f17283c.get(sparseArray.keyAt(i4));
            int i5 = valueAt.f17262a + bVar.f17250c;
            int i6 = valueAt.f17263b + bVar.f17252e;
            float f = i5;
            float f2 = i6;
            this.f17241x.clipRect(f, f2, Math.min(fVar.f17266c + i5, bVar.f17251d), Math.min(fVar.f17267d + i6, bVar.f17253f), Region.Op.REPLACE);
            C2409a aVar = this.f17237A.f17284d.get(fVar.f17270g);
            if (aVar == null && (aVar = this.f17237A.f17286f.get(fVar.f17270g)) == null) {
                aVar = this.f17243z;
            }
            SparseArray<C2415g> sparseArray2 = fVar.f17274k;
            int i7 = 0;
            while (i7 < sparseArray2.size()) {
                int keyAt = sparseArray2.keyAt(i7);
                C2415g valueAt2 = sparseArray2.valueAt(i7);
                C2411c cVar = this.f17237A.f17285e.get(keyAt);
                C2411c cVar2 = cVar == null ? this.f17237A.f17287g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i3 = i7;
                    sparseArray2 = sparseArray2;
                    m21221a(cVar2, aVar, fVar.f17269f, valueAt2.f17277c + i5, i6 + valueAt2.f17278d, cVar2.f17255b ? null : this.f17239v, this.f17241x);
                } else {
                    i3 = i7;
                    sparseArray2 = sparseArray2;
                }
                i7 = i3 + 1;
            }
            if (fVar.f17265b) {
                if (fVar.f17269f == 3) {
                    i2 = aVar.f17247d[fVar.f17271h];
                } else if (fVar.f17269f == 2) {
                    i2 = aVar.f17246c[fVar.f17272i];
                } else {
                    i2 = aVar.f17245b[fVar.f17273j];
                }
                this.f17240w.setColor(i2);
                this.f17241x.drawRect(f, f2, fVar.f17266c + i5, fVar.f17267d + i6, this.f17240w);
            }
            arrayList.add(new Cue(Bitmap.createBitmap(this.f17238B, i5, i6, fVar.f17266c, fVar.f17267d), f / bVar.f17248a, 0, f2 / bVar.f17249b, 0, fVar.f17266c / bVar.f17248a, fVar.f17267d / bVar.f17249b));
            this.f17241x.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m21218a(ParsableBitArray pVar, C2416h hVar) {
        int c = pVar.m20212c(8);
        int c2 = pVar.m20212c(16);
        int c3 = pVar.m20212c(16);
        int c4 = pVar.m20213c() + c3;
        if (c3 * 8 > pVar.m20223a()) {
            Log.w(f17216a, "Data field length exceeds limit");
            pVar.m20215b(pVar.m20223a());
            return;
        }
        switch (c) {
            case 16:
                if (c2 == hVar.f17281a) {
                    C2412d dVar = hVar.f17289i;
                    C2412d a = m21219a(pVar, c3);
                    if (a.f17260c == 0) {
                        if (!(dVar == null || dVar.f17259b == a.f17259b)) {
                            hVar.f17289i = a;
                            break;
                        }
                    } else {
                        hVar.f17289i = a;
                        hVar.f17283c.clear();
                        hVar.f17284d.clear();
                        hVar.f17285e.clear();
                        break;
                    }
                }
                break;
            case 17:
                C2412d dVar2 = hVar.f17289i;
                if (c2 == hVar.f17281a && dVar2 != null) {
                    C2414f b = m21212b(pVar, c3);
                    if (dVar2.f17260c == 0) {
                        b.m21206a(hVar.f17283c.get(b.f17264a));
                    }
                    hVar.f17283c.put(b.f17264a, b);
                    break;
                }
                break;
            case 18:
                if (c2 != hVar.f17281a) {
                    if (c2 == hVar.f17282b) {
                        C2409a c5 = m21209c(pVar, c3);
                        hVar.f17286f.put(c5.f17244a, c5);
                        break;
                    }
                } else {
                    C2409a c6 = m21209c(pVar, c3);
                    hVar.f17284d.put(c6.f17244a, c6);
                    break;
                }
                break;
            case 19:
                if (c2 != hVar.f17281a) {
                    if (c2 == hVar.f17282b) {
                        C2411c b2 = m21213b(pVar);
                        hVar.f17287g.put(b2.f17254a, b2);
                        break;
                    }
                } else {
                    C2411c b3 = m21213b(pVar);
                    hVar.f17285e.put(b3.f17254a, b3);
                    break;
                }
                break;
            case 20:
                if (c2 == hVar.f17281a) {
                    hVar.f17288h = m21220a(pVar);
                    break;
                }
                break;
        }
        pVar.m20210d(c4 - pVar.m20213c());
    }

    /* renamed from: a */
    private static C2410b m21220a(ParsableBitArray pVar) {
        int i;
        int i2;
        int i3;
        int i4;
        pVar.m20215b(4);
        boolean e = pVar.m20209e();
        pVar.m20215b(3);
        int c = pVar.m20212c(16);
        int c2 = pVar.m20212c(16);
        if (e) {
            int c3 = pVar.m20212c(16);
            int c4 = pVar.m20212c(16);
            int c5 = pVar.m20212c(16);
            i = pVar.m20212c(16);
            i3 = c4;
            i2 = c5;
            i4 = c3;
        } else {
            i3 = c;
            i = c2;
            i4 = 0;
            i2 = 0;
        }
        return new C2410b(c, c2, i4, i3, i2, i);
    }

    /* renamed from: a */
    private static C2412d m21219a(ParsableBitArray pVar, int i) {
        int c = pVar.m20212c(8);
        int c2 = pVar.m20212c(4);
        int c3 = pVar.m20212c(2);
        pVar.m20215b(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int c4 = pVar.m20212c(8);
            pVar.m20215b(8);
            i2 -= 6;
            sparseArray.put(c4, new C2413e(pVar.m20212c(16), pVar.m20212c(16)));
        }
        return new C2412d(c, c2, c3, sparseArray);
    }

    /* renamed from: b */
    private static C2414f m21212b(ParsableBitArray pVar, int i) {
        int i2;
        int i3;
        int c = pVar.m20212c(8);
        pVar.m20215b(4);
        boolean e = pVar.m20209e();
        pVar.m20215b(3);
        int i4 = 16;
        int c2 = pVar.m20212c(16);
        int c3 = pVar.m20212c(16);
        int c4 = pVar.m20212c(3);
        int c5 = pVar.m20212c(3);
        int i5 = 2;
        pVar.m20215b(2);
        int c6 = pVar.m20212c(8);
        int c7 = pVar.m20212c(8);
        int c8 = pVar.m20212c(4);
        int c9 = pVar.m20212c(2);
        pVar.m20215b(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int c10 = pVar.m20212c(i4);
            int c11 = pVar.m20212c(i5);
            int c12 = pVar.m20212c(i5);
            int c13 = pVar.m20212c(12);
            pVar.m20215b(4);
            int c14 = pVar.m20212c(12);
            i6 -= 6;
            if (c11 == 1 || c11 == 2) {
                i6 -= 2;
                i3 = pVar.m20212c(8);
                i2 = pVar.m20212c(8);
            } else {
                i3 = 0;
                i2 = 0;
            }
            sparseArray.put(c10, new C2415g(c11, c12, c13, c14, i3, i2));
            c9 = c9;
            i5 = 2;
            i4 = 16;
        }
        return new C2414f(c, e, c2, c3, c4, c5, c6, c7, c8, c9, sparseArray);
    }

    /* renamed from: c */
    private static C2409a m21209c(ParsableBitArray pVar, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 8;
        int c = pVar.m20212c(8);
        pVar.m20215b(8);
        int i7 = 2;
        int i8 = i - 2;
        int[] b = m21214b();
        int[] c2 = m21210c();
        int[] d = m21207d();
        while (i8 > 0) {
            int c3 = pVar.m20212c(i6);
            int c4 = pVar.m20212c(i6);
            int i9 = i8 - 2;
            int[] iArr = (c4 & 128) != 0 ? b : (c4 & 64) != 0 ? c2 : d;
            if ((c4 & 1) != 0) {
                i5 = pVar.m20212c(i6);
                i4 = pVar.m20212c(i6);
                i3 = pVar.m20212c(i6);
                i2 = pVar.m20212c(i6);
                i8 = i9 - 4;
            } else {
                i5 = pVar.m20212c(6) << i7;
                i4 = pVar.m20212c(4) << 4;
                i3 = pVar.m20212c(4) << 4;
                i2 = pVar.m20212c(i7) << 6;
                i8 = i9 - 2;
            }
            if (i5 == 0) {
                i4 = 0;
                i3 = 0;
                i2 = 255;
            }
            double d2 = i5;
            double d3 = i4 - 128;
            double d4 = i3 - 128;
            iArr[c3] = m21223a((byte) (255 - (i2 & 255)), C2493ab.m20389a((int) (d2 + (1.402d * d3)), 0, 255), C2493ab.m20389a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), C2493ab.m20389a((int) (d2 + (d4 * 1.772d)), 0, 255));
            c = c;
            i6 = 8;
            i7 = 2;
        }
        return new C2409a(c, b, c2, d);
    }

    /* renamed from: b */
    private static C2411c m21213b(ParsableBitArray pVar) {
        byte[] bArr;
        int c = pVar.m20212c(16);
        pVar.m20215b(4);
        int c2 = pVar.m20212c(2);
        boolean e = pVar.m20209e();
        pVar.m20215b(1);
        byte[] bArr2 = null;
        if (c2 == 1) {
            pVar.m20215b(pVar.m20212c(8) * 16);
        } else if (c2 == 0) {
            int c3 = pVar.m20212c(16);
            int c4 = pVar.m20212c(16);
            if (c3 > 0) {
                bArr2 = new byte[c3];
                pVar.m20214b(bArr2, 0, c3);
            }
            if (c4 > 0) {
                bArr = new byte[c4];
                pVar.m20214b(bArr, 0, c4);
            } else {
                bArr = bArr2;
            }
            return new C2411c(c, e, bArr2, bArr);
        }
        bArr = null;
        return new C2411c(c, e, bArr2, bArr);
    }

    /* renamed from: b */
    private static int[] m21214b() {
        return new int[]{0, -1, ViewCompat.f3799s, -8421505};
    }

    /* renamed from: c */
    private static int[] m21210c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < iArr.length; i++) {
            if (i < 8) {
                iArr[i] = m21223a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = C6359n.f32699c;
                int i4 = i2 != 0 ? C6359n.f32699c : 0;
                int i5 = (i & 2) != 0 ? C6359n.f32699c : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = m21223a(255, i4, i5, i3);
            }
        }
        return iArr;
    }

    /* renamed from: d */
    private static int[] m21207d() {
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
                iArr[i] = m21223a(63, i3, i4, i2);
            } else {
                int i5 = i & 136;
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
                    iArr[i] = m21223a(255, i8, i9, i7 + i6);
                } else if (i5 != 8) {
                    int i10 = 43;
                    if (i5 == 128) {
                        int i11 = ((i & 1) != 0 ? 43 : 0) + C6359n.f32699c + ((i & 16) != 0 ? 85 : 0);
                        int i12 = ((i & 2) != 0 ? 43 : 0) + C6359n.f32699c + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        int i13 = i10 + C6359n.f32699c;
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m21223a(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m21223a(255, i14, i15, i10 + i7);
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
                    iArr[i] = m21223a(C6359n.f32699c, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private static void m21221a(C2411c cVar, C2409a aVar, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = aVar.f17247d;
        } else if (i == 2) {
            iArr = aVar.f17246c;
        } else {
            iArr = aVar.f17245b;
        }
        m21215a(cVar.f17256c, iArr, i, i2, i3, paint, canvas);
        m21215a(cVar.f17257d, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* renamed from: a */
    private static void m21215a(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        ParsableBitArray pVar = new ParsableBitArray(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        while (pVar.m20223a() != 0) {
            int c = pVar.m20212c(8);
            if (c != 240) {
                switch (c) {
                    case 16:
                        if (i == 3) {
                            bArr2 = bArr3 == null ? f17235t : bArr3;
                        } else if (i == 2) {
                            bArr2 = bArr4 == null ? f17234s : bArr4;
                        } else {
                            bArr2 = null;
                        }
                        int a = m21217a(pVar, iArr, bArr2, i4, i5, paint, canvas);
                        pVar.m20208f();
                        i4 = a;
                        continue;
                    case 17:
                        int b = m21211b(pVar, iArr, i == 3 ? f17236u : null, i4, i5, paint, canvas);
                        pVar.m20208f();
                        i4 = b;
                        continue;
                    case 18:
                        i4 = m21208c(pVar, iArr, null, i4, i5, paint, canvas);
                        continue;
                    default:
                        switch (c) {
                            case 32:
                                bArr4 = m21222a(4, 4, pVar);
                                continue;
                            case 33:
                                bArr3 = m21222a(4, 8, pVar);
                                continue;
                            case 34:
                                bArr3 = m21222a(16, 8, pVar);
                                continue;
                            default:
                                continue;
                        }
                }
            } else {
                i5 += 2;
                i4 = i2;
            }
        }
    }

    /* renamed from: a */
    private static int m21217a(ParsableBitArray pVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = pVar.m20212c(2);
            if (c == 0) {
                if (!pVar.m20209e()) {
                    if (!pVar.m20209e()) {
                        switch (pVar.m20212c(2)) {
                            case 0:
                                b = 0;
                                i3 = 0;
                                z = true;
                                break;
                            case 1:
                                z = z2;
                                b = 0;
                                i3 = 2;
                                break;
                            case 2:
                                i3 = pVar.m20212c(4) + 12;
                                b = pVar.m20212c(2);
                                z = z2;
                                break;
                            case 3:
                                i3 = pVar.m20212c(8) + 29;
                                b = pVar.m20212c(2);
                                z = z2;
                                break;
                            default:
                                z = z2;
                                b = 0;
                                i3 = 0;
                                break;
                        }
                    } else {
                        z = z2;
                        b = 0;
                        i3 = 1;
                    }
                } else {
                    i3 = 3 + pVar.m20212c(3);
                    b = pVar.m20212c(2);
                    z = z2;
                }
            } else {
                z = z2;
                b = c;
                i3 = 1;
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

    /* renamed from: b */
    private static int m21211b(ParsableBitArray pVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = pVar.m20212c(4);
            if (c == 0) {
                if (pVar.m20209e()) {
                    if (pVar.m20209e()) {
                        switch (pVar.m20212c(2)) {
                            case 0:
                                z = z2;
                                b = 0;
                                i3 = 1;
                                break;
                            case 1:
                                z = z2;
                                b = 0;
                                i3 = 2;
                                break;
                            case 2:
                                i3 = pVar.m20212c(4) + 9;
                                b = pVar.m20212c(4);
                                z = z2;
                                break;
                            case 3:
                                i3 = pVar.m20212c(8) + 25;
                                b = pVar.m20212c(4);
                                z = z2;
                                break;
                            default:
                                z = z2;
                                b = 0;
                                i3 = 0;
                                break;
                        }
                    } else {
                        i3 = pVar.m20212c(2) + 4;
                        b = pVar.m20212c(4);
                        z = z2;
                    }
                } else {
                    int c2 = pVar.m20212c(3);
                    if (c2 != 0) {
                        i3 = c2 + 2;
                        z = z2;
                        b = 0;
                    } else {
                        b = 0;
                        i3 = 0;
                        z = true;
                    }
                }
            } else {
                z = z2;
                b = c;
                i3 = 1;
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

    /* renamed from: c */
    private static int m21208c(ParsableBitArray pVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = pVar.m20212c(8);
            if (c != 0) {
                z = z2;
                b = c;
                i3 = 1;
            } else if (!pVar.m20209e()) {
                int c2 = pVar.m20212c(7);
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
                int c3 = pVar.m20212c(7);
                b = pVar.m20212c(8);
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
    private static byte[] m21222a(int i, int i2, ParsableBitArray pVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) pVar.m20212c(i2);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$h */
    /* loaded from: classes.dex */
    public static final class C2416h {

        /* renamed from: a */
        public final int f17281a;

        /* renamed from: b */
        public final int f17282b;

        /* renamed from: c */
        public final SparseArray<C2414f> f17283c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<C2409a> f17284d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C2411c> f17285e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<C2409a> f17286f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<C2411c> f17287g = new SparseArray<>();

        /* renamed from: h */
        public C2410b f17288h;

        /* renamed from: i */
        public C2412d f17289i;

        public C2416h(int i, int i2) {
            this.f17281a = i;
            this.f17282b = i2;
        }

        /* renamed from: a */
        public void m21205a() {
            this.f17283c.clear();
            this.f17284d.clear();
            this.f17285e.clear();
            this.f17286f.clear();
            this.f17287g.clear();
            this.f17288h = null;
            this.f17289i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$b */
    /* loaded from: classes.dex */
    public static final class C2410b {

        /* renamed from: a */
        public final int f17248a;

        /* renamed from: b */
        public final int f17249b;

        /* renamed from: c */
        public final int f17250c;

        /* renamed from: d */
        public final int f17251d;

        /* renamed from: e */
        public final int f17252e;

        /* renamed from: f */
        public final int f17253f;

        public C2410b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f17248a = i;
            this.f17249b = i2;
            this.f17250c = i3;
            this.f17251d = i4;
            this.f17252e = i5;
            this.f17253f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$d */
    /* loaded from: classes.dex */
    public static final class C2412d {

        /* renamed from: a */
        public final int f17258a;

        /* renamed from: b */
        public final int f17259b;

        /* renamed from: c */
        public final int f17260c;

        /* renamed from: d */
        public final SparseArray<C2413e> f17261d;

        public C2412d(int i, int i2, int i3, SparseArray<C2413e> sparseArray) {
            this.f17258a = i;
            this.f17259b = i2;
            this.f17260c = i3;
            this.f17261d = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$e */
    /* loaded from: classes.dex */
    public static final class C2413e {

        /* renamed from: a */
        public final int f17262a;

        /* renamed from: b */
        public final int f17263b;

        public C2413e(int i, int i2) {
            this.f17262a = i;
            this.f17263b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$f */
    /* loaded from: classes.dex */
    public static final class C2414f {

        /* renamed from: a */
        public final int f17264a;

        /* renamed from: b */
        public final boolean f17265b;

        /* renamed from: c */
        public final int f17266c;

        /* renamed from: d */
        public final int f17267d;

        /* renamed from: e */
        public final int f17268e;

        /* renamed from: f */
        public final int f17269f;

        /* renamed from: g */
        public final int f17270g;

        /* renamed from: h */
        public final int f17271h;

        /* renamed from: i */
        public final int f17272i;

        /* renamed from: j */
        public final int f17273j;

        /* renamed from: k */
        public final SparseArray<C2415g> f17274k;

        public C2414f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<C2415g> sparseArray) {
            this.f17264a = i;
            this.f17265b = z;
            this.f17266c = i2;
            this.f17267d = i3;
            this.f17268e = i4;
            this.f17269f = i5;
            this.f17270g = i6;
            this.f17271h = i7;
            this.f17272i = i8;
            this.f17273j = i9;
            this.f17274k = sparseArray;
        }

        /* renamed from: a */
        public void m21206a(C2414f fVar) {
            if (fVar != null) {
                SparseArray<C2415g> sparseArray = fVar.f17274k;
                for (int i = 0; i < sparseArray.size(); i++) {
                    this.f17274k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$g */
    /* loaded from: classes.dex */
    public static final class C2415g {

        /* renamed from: a */
        public final int f17275a;

        /* renamed from: b */
        public final int f17276b;

        /* renamed from: c */
        public final int f17277c;

        /* renamed from: d */
        public final int f17278d;

        /* renamed from: e */
        public final int f17279e;

        /* renamed from: f */
        public final int f17280f;

        public C2415g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f17275a = i;
            this.f17276b = i2;
            this.f17277c = i3;
            this.f17278d = i4;
            this.f17279e = i5;
            this.f17280f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$a */
    /* loaded from: classes.dex */
    public static final class C2409a {

        /* renamed from: a */
        public final int f17244a;

        /* renamed from: b */
        public final int[] f17245b;

        /* renamed from: c */
        public final int[] f17246c;

        /* renamed from: d */
        public final int[] f17247d;

        public C2409a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f17244a = i;
            this.f17245b = iArr;
            this.f17246c = iArr2;
            this.f17247d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$c */
    /* loaded from: classes.dex */
    public static final class C2411c {

        /* renamed from: a */
        public final int f17254a;

        /* renamed from: b */
        public final boolean f17255b;

        /* renamed from: c */
        public final byte[] f17256c;

        /* renamed from: d */
        public final byte[] f17257d;

        public C2411c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f17254a = i;
            this.f17255b = z;
            this.f17256c = bArr;
            this.f17257d = bArr2;
        }
    }
}
