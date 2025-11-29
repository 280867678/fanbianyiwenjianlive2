package com.google.android.exoplayer2.text.p195b;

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
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableBitArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.C7427n;

/* renamed from: com.google.android.exoplayer2.text.b.b */
/* loaded from: classes.dex */
final class DvbParser {

    /* renamed from: a */
    private static final String f19242a = "DvbParser";

    /* renamed from: b */
    private static final int f19243b = 16;

    /* renamed from: c */
    private static final int f19244c = 17;

    /* renamed from: d */
    private static final int f19245d = 18;

    /* renamed from: e */
    private static final int f19246e = 19;

    /* renamed from: f */
    private static final int f19247f = 20;

    /* renamed from: g */
    private static final int f19248g = 0;

    /* renamed from: h */
    private static final int f19249h = 2;

    /* renamed from: i */
    private static final int f19250i = 3;

    /* renamed from: j */
    private static final int f19251j = 0;

    /* renamed from: k */
    private static final int f19252k = 1;

    /* renamed from: l */
    private static final int f19253l = 16;

    /* renamed from: m */
    private static final int f19254m = 17;

    /* renamed from: n */
    private static final int f19255n = 18;

    /* renamed from: o */
    private static final int f19256o = 32;

    /* renamed from: p */
    private static final int f19257p = 33;

    /* renamed from: q */
    private static final int f19258q = 34;

    /* renamed from: r */
    private static final int f19259r = 240;

    /* renamed from: s */
    private static final byte[] f19260s = {0, 7, 8, 15};

    /* renamed from: t */
    private static final byte[] f19261t = {0, 119, -120, -1};

    /* renamed from: u */
    private static final byte[] f19262u = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: A */
    private final C2778h f19263A;

    /* renamed from: B */
    private Bitmap f19264B;

    /* renamed from: v */
    private final Paint f19265v = new Paint();

    /* renamed from: w */
    private final Paint f19266w = new Paint();

    /* renamed from: x */
    private final Canvas f19267x = new Canvas();

    /* renamed from: y */
    private final C2772b f19268y = new C2772b(719, 575, 0, 719, 0, 575);

    /* renamed from: z */
    private final C2771a f19269z = new C2771a(0, m23799b(), m23795c(), m23792d());

    /* renamed from: a */
    private static int m23808a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public DvbParser(int i, int i2) {
        this.f19265v.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f19265v.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f19265v.setPathEffect(null);
        this.f19266w.setStyle(Paint.Style.FILL);
        this.f19266w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.f19266w.setPathEffect(null);
        this.f19263A = new C2778h(i, i2);
    }

    /* renamed from: a */
    public void m23809a() {
        this.f19263A.m23790a();
    }

    /* renamed from: a */
    public List<Cue> m23801a(byte[] bArr, int i) {
        int i2;
        int i3;
        ParsableBitArray pVar = new ParsableBitArray(bArr, i);
        while (pVar.m22808a() >= 48 && pVar.m22797c(8) == 15) {
            m23803a(pVar, this.f19263A);
        }
        if (this.f19263A.f19315i == null) {
            return Collections.emptyList();
        }
        C2772b bVar = this.f19263A.f19314h != null ? this.f19263A.f19314h : this.f19268y;
        if (!(this.f19264B != null && bVar.f19274a + 1 == this.f19264B.getWidth() && bVar.f19275b + 1 == this.f19264B.getHeight())) {
            this.f19264B = Bitmap.createBitmap(bVar.f19274a + 1, bVar.f19275b + 1, Bitmap.Config.ARGB_8888);
            this.f19267x.setBitmap(this.f19264B);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C2775e> sparseArray = this.f19263A.f19315i.f19287d;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            C2775e valueAt = sparseArray.valueAt(i4);
            C2776f fVar = this.f19263A.f19309c.get(sparseArray.keyAt(i4));
            int i5 = valueAt.f19288a + bVar.f19276c;
            int i6 = valueAt.f19289b + bVar.f19278e;
            float f = i5;
            float f2 = i6;
            this.f19267x.clipRect(f, f2, Math.min(fVar.f19292c + i5, bVar.f19277d), Math.min(fVar.f19293d + i6, bVar.f19279f), Region.Op.REPLACE);
            C2771a aVar = this.f19263A.f19310d.get(fVar.f19296g);
            if (aVar == null && (aVar = this.f19263A.f19312f.get(fVar.f19296g)) == null) {
                aVar = this.f19269z;
            }
            SparseArray<C2777g> sparseArray2 = fVar.f19300k;
            int i7 = 0;
            while (i7 < sparseArray2.size()) {
                int keyAt = sparseArray2.keyAt(i7);
                C2777g valueAt2 = sparseArray2.valueAt(i7);
                C2773c cVar = this.f19263A.f19311e.get(keyAt);
                C2773c cVar2 = cVar == null ? this.f19263A.f19313g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i3 = i7;
                    sparseArray2 = sparseArray2;
                    m23806a(cVar2, aVar, fVar.f19295f, valueAt2.f19303c + i5, i6 + valueAt2.f19304d, cVar2.f19281b ? null : this.f19265v, this.f19267x);
                } else {
                    i3 = i7;
                    sparseArray2 = sparseArray2;
                }
                i7 = i3 + 1;
            }
            if (fVar.f19291b) {
                if (fVar.f19295f == 3) {
                    i2 = aVar.f19273d[fVar.f19297h];
                } else if (fVar.f19295f == 2) {
                    i2 = aVar.f19272c[fVar.f19298i];
                } else {
                    i2 = aVar.f19271b[fVar.f19299j];
                }
                this.f19266w.setColor(i2);
                this.f19267x.drawRect(f, f2, fVar.f19292c + i5, fVar.f19293d + i6, this.f19266w);
            }
            arrayList.add(new Cue(Bitmap.createBitmap(this.f19264B, i5, i6, fVar.f19292c, fVar.f19293d), f / bVar.f19274a, 0, f2 / bVar.f19275b, 0, fVar.f19292c / bVar.f19274a, fVar.f19293d / bVar.f19275b));
            this.f19267x.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m23803a(ParsableBitArray pVar, C2778h hVar) {
        int c = pVar.m22797c(8);
        int c2 = pVar.m22797c(16);
        int c3 = pVar.m22797c(16);
        int c4 = pVar.m22798c() + c3;
        if (c3 * 8 > pVar.m22808a()) {
            Log.w(f19242a, "Data field length exceeds limit");
            pVar.m22800b(pVar.m22808a());
            return;
        }
        switch (c) {
            case 16:
                if (c2 == hVar.f19307a) {
                    C2774d dVar = hVar.f19315i;
                    C2774d a = m23804a(pVar, c3);
                    if (a.f19286c == 0) {
                        if (!(dVar == null || dVar.f19285b == a.f19285b)) {
                            hVar.f19315i = a;
                            break;
                        }
                    } else {
                        hVar.f19315i = a;
                        hVar.f19309c.clear();
                        hVar.f19310d.clear();
                        hVar.f19311e.clear();
                        break;
                    }
                }
                break;
            case 17:
                C2774d dVar2 = hVar.f19315i;
                if (c2 == hVar.f19307a && dVar2 != null) {
                    C2776f b = m23797b(pVar, c3);
                    if (dVar2.f19286c == 0) {
                        b.m23791a(hVar.f19309c.get(b.f19290a));
                    }
                    hVar.f19309c.put(b.f19290a, b);
                    break;
                }
                break;
            case 18:
                if (c2 != hVar.f19307a) {
                    if (c2 == hVar.f19308b) {
                        C2771a c5 = m23794c(pVar, c3);
                        hVar.f19312f.put(c5.f19270a, c5);
                        break;
                    }
                } else {
                    C2771a c6 = m23794c(pVar, c3);
                    hVar.f19310d.put(c6.f19270a, c6);
                    break;
                }
                break;
            case 19:
                if (c2 != hVar.f19307a) {
                    if (c2 == hVar.f19308b) {
                        C2773c b2 = m23798b(pVar);
                        hVar.f19313g.put(b2.f19280a, b2);
                        break;
                    }
                } else {
                    C2773c b3 = m23798b(pVar);
                    hVar.f19311e.put(b3.f19280a, b3);
                    break;
                }
                break;
            case 20:
                if (c2 == hVar.f19307a) {
                    hVar.f19314h = m23805a(pVar);
                    break;
                }
                break;
        }
        pVar.m22795d(c4 - pVar.m22798c());
    }

    /* renamed from: a */
    private static C2772b m23805a(ParsableBitArray pVar) {
        int i;
        int i2;
        int i3;
        int i4;
        pVar.m22800b(4);
        boolean e = pVar.m22794e();
        pVar.m22800b(3);
        int c = pVar.m22797c(16);
        int c2 = pVar.m22797c(16);
        if (e) {
            int c3 = pVar.m22797c(16);
            int c4 = pVar.m22797c(16);
            int c5 = pVar.m22797c(16);
            i = pVar.m22797c(16);
            i3 = c4;
            i2 = c5;
            i4 = c3;
        } else {
            i3 = c;
            i = c2;
            i4 = 0;
            i2 = 0;
        }
        return new C2772b(c, c2, i4, i3, i2, i);
    }

    /* renamed from: a */
    private static C2774d m23804a(ParsableBitArray pVar, int i) {
        int c = pVar.m22797c(8);
        int c2 = pVar.m22797c(4);
        int c3 = pVar.m22797c(2);
        pVar.m22800b(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int c4 = pVar.m22797c(8);
            pVar.m22800b(8);
            i2 -= 6;
            sparseArray.put(c4, new C2775e(pVar.m22797c(16), pVar.m22797c(16)));
        }
        return new C2774d(c, c2, c3, sparseArray);
    }

    /* renamed from: b */
    private static C2776f m23797b(ParsableBitArray pVar, int i) {
        int i2;
        int i3;
        int c = pVar.m22797c(8);
        pVar.m22800b(4);
        boolean e = pVar.m22794e();
        pVar.m22800b(3);
        int i4 = 16;
        int c2 = pVar.m22797c(16);
        int c3 = pVar.m22797c(16);
        int c4 = pVar.m22797c(3);
        int c5 = pVar.m22797c(3);
        int i5 = 2;
        pVar.m22800b(2);
        int c6 = pVar.m22797c(8);
        int c7 = pVar.m22797c(8);
        int c8 = pVar.m22797c(4);
        int c9 = pVar.m22797c(2);
        pVar.m22800b(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int c10 = pVar.m22797c(i4);
            int c11 = pVar.m22797c(i5);
            int c12 = pVar.m22797c(i5);
            int c13 = pVar.m22797c(12);
            pVar.m22800b(4);
            int c14 = pVar.m22797c(12);
            i6 -= 6;
            if (c11 == 1 || c11 == 2) {
                i6 -= 2;
                i3 = pVar.m22797c(8);
                i2 = pVar.m22797c(8);
            } else {
                i3 = 0;
                i2 = 0;
            }
            sparseArray.put(c10, new C2777g(c11, c12, c13, c14, i3, i2));
            c9 = c9;
            i5 = 2;
            i4 = 16;
        }
        return new C2776f(c, e, c2, c3, c4, c5, c6, c7, c8, c9, sparseArray);
    }

    /* renamed from: c */
    private static C2771a m23794c(ParsableBitArray pVar, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 8;
        int c = pVar.m22797c(8);
        pVar.m22800b(8);
        int i7 = 2;
        int i8 = i - 2;
        int[] b = m23799b();
        int[] c2 = m23795c();
        int[] d = m23792d();
        while (i8 > 0) {
            int c3 = pVar.m22797c(i6);
            int c4 = pVar.m22797c(i6);
            int i9 = i8 - 2;
            int[] iArr = (c4 & 128) != 0 ? b : (c4 & 64) != 0 ? c2 : d;
            if ((c4 & 1) != 0) {
                i5 = pVar.m22797c(i6);
                i4 = pVar.m22797c(i6);
                i3 = pVar.m22797c(i6);
                i2 = pVar.m22797c(i6);
                i8 = i9 - 4;
            } else {
                i5 = pVar.m22797c(6) << i7;
                i4 = pVar.m22797c(4) << 4;
                i3 = pVar.m22797c(4) << 4;
                i2 = pVar.m22797c(i7) << 6;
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
            iArr[c3] = m23808a((byte) (255 - (i2 & 255)), C2855ab.m22974a((int) (d2 + (1.402d * d3)), 0, 255), C2855ab.m22974a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), C2855ab.m22974a((int) (d2 + (d4 * 1.772d)), 0, 255));
            c = c;
            i6 = 8;
            i7 = 2;
        }
        return new C2771a(c, b, c2, d);
    }

    /* renamed from: b */
    private static C2773c m23798b(ParsableBitArray pVar) {
        byte[] bArr;
        int c = pVar.m22797c(16);
        pVar.m22800b(4);
        int c2 = pVar.m22797c(2);
        boolean e = pVar.m22794e();
        pVar.m22800b(1);
        byte[] bArr2 = null;
        if (c2 == 1) {
            pVar.m22800b(pVar.m22797c(8) * 16);
        } else if (c2 == 0) {
            int c3 = pVar.m22797c(16);
            int c4 = pVar.m22797c(16);
            if (c3 > 0) {
                bArr2 = new byte[c3];
                pVar.m22799b(bArr2, 0, c3);
            }
            if (c4 > 0) {
                bArr = new byte[c4];
                pVar.m22799b(bArr, 0, c4);
            } else {
                bArr = bArr2;
            }
            return new C2773c(c, e, bArr2, bArr);
        }
        bArr = null;
        return new C2773c(c, e, bArr2, bArr);
    }

    /* renamed from: b */
    private static int[] m23799b() {
        return new int[]{0, -1, ViewCompat.f5179s, -8421505};
    }

    /* renamed from: c */
    private static int[] m23795c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < iArr.length; i++) {
            if (i < 8) {
                iArr[i] = m23808a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = C7427n.f36217c;
                int i4 = i2 != 0 ? C7427n.f36217c : 0;
                int i5 = (i & 2) != 0 ? C7427n.f36217c : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = m23808a(255, i4, i5, i3);
            }
        }
        return iArr;
    }

    /* renamed from: d */
    private static int[] m23792d() {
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
                iArr[i] = m23808a(63, i3, i4, i2);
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
                    iArr[i] = m23808a(255, i8, i9, i7 + i6);
                } else if (i5 != 8) {
                    int i10 = 43;
                    if (i5 == 128) {
                        int i11 = ((i & 1) != 0 ? 43 : 0) + C7427n.f36217c + ((i & 16) != 0 ? 85 : 0);
                        int i12 = ((i & 2) != 0 ? 43 : 0) + C7427n.f36217c + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        int i13 = i10 + C7427n.f36217c;
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m23808a(255, i11, i12, i13 + i7);
                    } else if (i5 == 136) {
                        int i14 = ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0);
                        int i15 = ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0);
                        if ((i & 4) == 0) {
                            i10 = 0;
                        }
                        if ((i & 64) == 0) {
                            i7 = 0;
                        }
                        iArr[i] = m23808a(255, i14, i15, i10 + i7);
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
                    iArr[i] = m23808a(C7427n.f36217c, i16, i17, i7 + i6);
                }
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private static void m23806a(C2773c cVar, C2771a aVar, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = aVar.f19273d;
        } else if (i == 2) {
            iArr = aVar.f19272c;
        } else {
            iArr = aVar.f19271b;
        }
        m23800a(cVar.f19282c, iArr, i, i2, i3, paint, canvas);
        m23800a(cVar.f19283d, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* renamed from: a */
    private static void m23800a(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        ParsableBitArray pVar = new ParsableBitArray(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        while (pVar.m22808a() != 0) {
            int c = pVar.m22797c(8);
            if (c != 240) {
                switch (c) {
                    case 16:
                        if (i == 3) {
                            bArr2 = bArr3 == null ? f19261t : bArr3;
                        } else if (i == 2) {
                            bArr2 = bArr4 == null ? f19260s : bArr4;
                        } else {
                            bArr2 = null;
                        }
                        int a = m23802a(pVar, iArr, bArr2, i4, i5, paint, canvas);
                        pVar.m22793f();
                        i4 = a;
                        continue;
                    case 17:
                        int b = m23796b(pVar, iArr, i == 3 ? f19262u : null, i4, i5, paint, canvas);
                        pVar.m22793f();
                        i4 = b;
                        continue;
                    case 18:
                        i4 = m23793c(pVar, iArr, null, i4, i5, paint, canvas);
                        continue;
                    default:
                        switch (c) {
                            case 32:
                                bArr4 = m23807a(4, 4, pVar);
                                continue;
                            case 33:
                                bArr3 = m23807a(4, 8, pVar);
                                continue;
                            case 34:
                                bArr3 = m23807a(16, 8, pVar);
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
    private static int m23802a(ParsableBitArray pVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = pVar.m22797c(2);
            if (c == 0) {
                if (!pVar.m22794e()) {
                    if (!pVar.m22794e()) {
                        switch (pVar.m22797c(2)) {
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
                                i3 = pVar.m22797c(4) + 12;
                                b = pVar.m22797c(2);
                                z = z2;
                                break;
                            case 3:
                                i3 = pVar.m22797c(8) + 29;
                                b = pVar.m22797c(2);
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
                    i3 = 3 + pVar.m22797c(3);
                    b = pVar.m22797c(2);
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
    private static int m23796b(ParsableBitArray pVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = pVar.m22797c(4);
            if (c == 0) {
                if (pVar.m22794e()) {
                    if (pVar.m22794e()) {
                        switch (pVar.m22797c(2)) {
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
                                i3 = pVar.m22797c(4) + 9;
                                b = pVar.m22797c(4);
                                z = z2;
                                break;
                            case 3:
                                i3 = pVar.m22797c(8) + 25;
                                b = pVar.m22797c(4);
                                z = z2;
                                break;
                            default:
                                z = z2;
                                b = 0;
                                i3 = 0;
                                break;
                        }
                    } else {
                        i3 = pVar.m22797c(2) + 4;
                        b = pVar.m22797c(4);
                        z = z2;
                    }
                } else {
                    int c2 = pVar.m22797c(3);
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
    private static int m23793c(ParsableBitArray pVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        byte b;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c = pVar.m22797c(8);
            if (c != 0) {
                z = z2;
                b = c;
                i3 = 1;
            } else if (!pVar.m22794e()) {
                int c2 = pVar.m22797c(7);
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
                int c3 = pVar.m22797c(7);
                b = pVar.m22797c(8);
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
    private static byte[] m23807a(int i, int i2, ParsableBitArray pVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) pVar.m22797c(i2);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$h */
    /* loaded from: classes.dex */
    public static final class C2778h {

        /* renamed from: a */
        public final int f19307a;

        /* renamed from: b */
        public final int f19308b;

        /* renamed from: c */
        public final SparseArray<C2776f> f19309c = new SparseArray<>();

        /* renamed from: d */
        public final SparseArray<C2771a> f19310d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<C2773c> f19311e = new SparseArray<>();

        /* renamed from: f */
        public final SparseArray<C2771a> f19312f = new SparseArray<>();

        /* renamed from: g */
        public final SparseArray<C2773c> f19313g = new SparseArray<>();

        /* renamed from: h */
        public C2772b f19314h;

        /* renamed from: i */
        public C2774d f19315i;

        public C2778h(int i, int i2) {
            this.f19307a = i;
            this.f19308b = i2;
        }

        /* renamed from: a */
        public void m23790a() {
            this.f19309c.clear();
            this.f19310d.clear();
            this.f19311e.clear();
            this.f19312f.clear();
            this.f19313g.clear();
            this.f19314h = null;
            this.f19315i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$b */
    /* loaded from: classes.dex */
    public static final class C2772b {

        /* renamed from: a */
        public final int f19274a;

        /* renamed from: b */
        public final int f19275b;

        /* renamed from: c */
        public final int f19276c;

        /* renamed from: d */
        public final int f19277d;

        /* renamed from: e */
        public final int f19278e;

        /* renamed from: f */
        public final int f19279f;

        public C2772b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f19274a = i;
            this.f19275b = i2;
            this.f19276c = i3;
            this.f19277d = i4;
            this.f19278e = i5;
            this.f19279f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$d */
    /* loaded from: classes.dex */
    public static final class C2774d {

        /* renamed from: a */
        public final int f19284a;

        /* renamed from: b */
        public final int f19285b;

        /* renamed from: c */
        public final int f19286c;

        /* renamed from: d */
        public final SparseArray<C2775e> f19287d;

        public C2774d(int i, int i2, int i3, SparseArray<C2775e> sparseArray) {
            this.f19284a = i;
            this.f19285b = i2;
            this.f19286c = i3;
            this.f19287d = sparseArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$e */
    /* loaded from: classes.dex */
    public static final class C2775e {

        /* renamed from: a */
        public final int f19288a;

        /* renamed from: b */
        public final int f19289b;

        public C2775e(int i, int i2) {
            this.f19288a = i;
            this.f19289b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$f */
    /* loaded from: classes.dex */
    public static final class C2776f {

        /* renamed from: a */
        public final int f19290a;

        /* renamed from: b */
        public final boolean f19291b;

        /* renamed from: c */
        public final int f19292c;

        /* renamed from: d */
        public final int f19293d;

        /* renamed from: e */
        public final int f19294e;

        /* renamed from: f */
        public final int f19295f;

        /* renamed from: g */
        public final int f19296g;

        /* renamed from: h */
        public final int f19297h;

        /* renamed from: i */
        public final int f19298i;

        /* renamed from: j */
        public final int f19299j;

        /* renamed from: k */
        public final SparseArray<C2777g> f19300k;

        public C2776f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<C2777g> sparseArray) {
            this.f19290a = i;
            this.f19291b = z;
            this.f19292c = i2;
            this.f19293d = i3;
            this.f19294e = i4;
            this.f19295f = i5;
            this.f19296g = i6;
            this.f19297h = i7;
            this.f19298i = i8;
            this.f19299j = i9;
            this.f19300k = sparseArray;
        }

        /* renamed from: a */
        public void m23791a(C2776f fVar) {
            if (fVar != null) {
                SparseArray<C2777g> sparseArray = fVar.f19300k;
                for (int i = 0; i < sparseArray.size(); i++) {
                    this.f19300k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$g */
    /* loaded from: classes.dex */
    public static final class C2777g {

        /* renamed from: a */
        public final int f19301a;

        /* renamed from: b */
        public final int f19302b;

        /* renamed from: c */
        public final int f19303c;

        /* renamed from: d */
        public final int f19304d;

        /* renamed from: e */
        public final int f19305e;

        /* renamed from: f */
        public final int f19306f;

        public C2777g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f19301a = i;
            this.f19302b = i2;
            this.f19303c = i3;
            this.f19304d = i4;
            this.f19305e = i5;
            this.f19306f = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$a */
    /* loaded from: classes.dex */
    public static final class C2771a {

        /* renamed from: a */
        public final int f19270a;

        /* renamed from: b */
        public final int[] f19271b;

        /* renamed from: c */
        public final int[] f19272c;

        /* renamed from: d */
        public final int[] f19273d;

        public C2771a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f19270a = i;
            this.f19271b = iArr;
            this.f19272c = iArr2;
            this.f19273d = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DvbParser.java */
    /* renamed from: com.google.android.exoplayer2.text.b.b$c */
    /* loaded from: classes.dex */
    public static final class C2773c {

        /* renamed from: a */
        public final int f19280a;

        /* renamed from: b */
        public final boolean f19281b;

        /* renamed from: c */
        public final byte[] f19282c;

        /* renamed from: d */
        public final byte[] f19283d;

        public C2773c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f19280a = i;
            this.f19281b = z;
            this.f19282c = bArr;
            this.f19283d = bArr2;
        }
    }
}
