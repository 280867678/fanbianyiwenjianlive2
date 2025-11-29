package tencent.p402m6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p340k6.Cue;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p402m6.DvbParser;
import tencent.p774y6.ParsableBitArray;

/* renamed from: tencent.m6.a */
/* loaded from: classes.dex */
public final class DvbDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final DvbParser f13660n;

    public DvbDecoder(List<byte[]> list) {
        super("DvbDecoder");
        byte[] bArr = list.get(0);
        int length = bArr.length;
        int i = 0 + 1;
        int i2 = i + 1;
        this.f13660n = new DvbParser(((bArr[0] & 255) << 8) | (bArr[i] & 255), (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
    }

    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        DvbSubtitle cVar;
        DvbSubtitle cVar2;
        List list;
        char c;
        char c2;
        int i2;
        int i3;
        DvbSubtitle cVar3;
        SparseArray<DvbParser.C3222g> sparseArray;
        SparseArray<DvbParser.C3220e> sparseArray2;
        int[] iArr;
        DvbParser.C3221f fVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (z) {
            DvbParser.C3223h hVar = this.f13660n.f13669f;
            hVar.f13704c.clear();
            hVar.f13705d.clear();
            hVar.f13706e.clear();
            hVar.f13707f.clear();
            hVar.f13708g.clear();
            hVar.f13709h = null;
            hVar.f13710i = null;
        }
        DvbParser bVar = this.f13660n;
        Objects.requireNonNull(bVar);
        ParsableBitArray a0Var = new ParsableBitArray(bArr, i);
        while (a0Var.m750b() >= 48 && a0Var.m745g(8) == 15) {
            DvbParser.C3223h hVar2 = bVar.f13669f;
            int g = a0Var.m745g(8);
            int i10 = 16;
            int g2 = a0Var.m745g(16);
            int g3 = a0Var.m745g(16);
            int d = a0Var.m748d() + g3;
            if (g3 * 8 > a0Var.m750b()) {
                Log.w("DvbParser", "Data field length exceeds limit");
                a0Var.m738n(a0Var.m750b());
            } else {
                switch (g) {
                    case 16:
                        if (g2 == hVar2.f13702a) {
                            DvbParser.C3219d dVar = hVar2.f13710i;
                            int i11 = 8;
                            int g4 = a0Var.m745g(8);
                            int g5 = a0Var.m745g(4);
                            int g6 = a0Var.m745g(2);
                            a0Var.m738n(2);
                            int i12 = g3 - 2;
                            SparseArray sparseArray3 = new SparseArray();
                            while (i12 > 0) {
                                int g7 = a0Var.m745g(i11);
                                a0Var.m738n(i11);
                                i12 -= 6;
                                sparseArray3.put(g7, new DvbParser.C3220e(a0Var.m745g(16), a0Var.m745g(16)));
                                i11 = 8;
                            }
                            DvbParser.C3219d dVar2 = new DvbParser.C3219d(g4, g5, g6, sparseArray3);
                            if (g6 == 0) {
                                if (!(dVar == null || dVar.f13685a == g5)) {
                                    hVar2.f13710i = dVar2;
                                    break;
                                }
                            } else {
                                hVar2.f13710i = dVar2;
                                hVar2.f13704c.clear();
                                hVar2.f13705d.clear();
                                hVar2.f13706e.clear();
                                break;
                            }
                        }
                        break;
                    case 17:
                        DvbParser.C3219d dVar3 = hVar2.f13710i;
                        if (g2 == hVar2.f13702a && dVar3 != null) {
                            int g8 = a0Var.m745g(8);
                            a0Var.m738n(4);
                            boolean f = a0Var.m746f();
                            a0Var.m738n(3);
                            int g9 = a0Var.m745g(16);
                            int g10 = a0Var.m745g(16);
                            int g11 = a0Var.m745g(3);
                            int g12 = a0Var.m745g(3);
                            a0Var.m738n(2);
                            int g13 = a0Var.m745g(8);
                            int g14 = a0Var.m745g(8);
                            int g15 = a0Var.m745g(4);
                            int g16 = a0Var.m745g(2);
                            a0Var.m738n(2);
                            int i13 = g3 - 10;
                            SparseArray sparseArray4 = new SparseArray();
                            while (i13 > 0) {
                                int g17 = a0Var.m745g(i10);
                                int g18 = a0Var.m745g(2);
                                int g19 = a0Var.m745g(2);
                                int g20 = a0Var.m745g(12);
                                a0Var.m738n(4);
                                int g21 = a0Var.m745g(12);
                                i13 -= 6;
                                if (g18 == 1 || g18 == 2) {
                                    i13 -= 2;
                                    i5 = a0Var.m745g(8);
                                    i4 = a0Var.m745g(8);
                                } else {
                                    i5 = 0;
                                    i4 = 0;
                                }
                                sparseArray4.put(g17, new DvbParser.C3222g(g18, g19, g20, g21, i5, i4));
                                i10 = 16;
                            }
                            DvbParser.C3221f fVar2 = new DvbParser.C3221f(g8, f, g9, g10, g11, g12, g13, g14, g15, g16, sparseArray4);
                            if (dVar3.f13686b == 0 && (fVar = hVar2.f13704c.get(g8)) != null) {
                                SparseArray<DvbParser.C3222g> sparseArray5 = fVar.f13699j;
                                for (int i14 = 0; i14 < sparseArray5.size(); i14++) {
                                    fVar2.f13699j.put(sparseArray5.keyAt(i14), sparseArray5.valueAt(i14));
                                }
                            }
                            hVar2.f13704c.put(fVar2.f13690a, fVar2);
                            break;
                        }
                        break;
                    case 18:
                        if (g2 != hVar2.f13702a) {
                            if (g2 == hVar2.f13703b) {
                                DvbParser.C3216a f2 = DvbParser.m7064f(a0Var, g3);
                                hVar2.f13707f.put(f2.f13671a, f2);
                                break;
                            }
                        } else {
                            DvbParser.C3216a f3 = DvbParser.m7064f(a0Var, g3);
                            hVar2.f13705d.put(f3.f13671a, f3);
                            break;
                        }
                        break;
                    case 19:
                        if (g2 != hVar2.f13702a) {
                            if (g2 == hVar2.f13703b) {
                                DvbParser.C3218c g22 = DvbParser.m7063g(a0Var);
                                hVar2.f13708g.put(g22.f13681a, g22);
                                break;
                            }
                        } else {
                            DvbParser.C3218c g23 = DvbParser.m7063g(a0Var);
                            hVar2.f13706e.put(g23.f13681a, g23);
                            break;
                        }
                        break;
                    case 20:
                        if (g2 == hVar2.f13702a) {
                            a0Var.m738n(4);
                            boolean f4 = a0Var.m746f();
                            a0Var.m738n(3);
                            int g24 = a0Var.m745g(16);
                            int g25 = a0Var.m745g(16);
                            if (f4) {
                                int g26 = a0Var.m745g(16);
                                i8 = a0Var.m745g(16);
                                i7 = a0Var.m745g(16);
                                i6 = a0Var.m745g(16);
                                i9 = g26;
                            } else {
                                i8 = g24;
                                i6 = g25;
                                i9 = 0;
                                i7 = 0;
                            }
                            hVar2.f13709h = new DvbParser.C3217b(g24, g25, i9, i8, i7, i6);
                            break;
                        }
                        break;
                }
                a0Var.m737o(d - a0Var.m748d());
            }
        }
        DvbParser.C3223h hVar3 = bVar.f13669f;
        DvbParser.C3219d dVar4 = hVar3.f13710i;
        if (dVar4 == null) {
            list = Collections.emptyList();
            cVar2 = cVar;
        } else {
            DvbParser.C3217b bVar2 = hVar3.f13709h;
            if (bVar2 == null) {
                bVar2 = bVar.f13667d;
            }
            Bitmap bitmap = bVar.f13670g;
            if (!(bitmap != null && bVar2.f13675a + 1 == bitmap.getWidth() && bVar2.f13676b + 1 == bVar.f13670g.getHeight())) {
                Bitmap createBitmap = Bitmap.createBitmap(bVar2.f13675a + 1, bVar2.f13676b + 1, Bitmap.Config.ARGB_8888);
                bVar.f13670g = createBitmap;
                bVar.f13666c.setBitmap(createBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray<DvbParser.C3220e> sparseArray6 = dVar4.f13687c;
            int i15 = 0;
            while (i15 < sparseArray6.size()) {
                bVar.f13666c.save();
                DvbParser.C3220e valueAt = sparseArray6.valueAt(i15);
                DvbParser.C3221f fVar3 = bVar.f13669f.f13704c.get(sparseArray6.keyAt(i15));
                int i16 = valueAt.f13688a + bVar2.f13677c;
                int i17 = valueAt.f13689b + bVar2.f13679e;
                bVar.f13666c.clipRect(i16, i17, Math.min(fVar3.f13692c + i16, bVar2.f13678d), Math.min(fVar3.f13693d + i17, bVar2.f13680f));
                DvbParser.C3216a aVar = bVar.f13669f.f13705d.get(fVar3.f13695f);
                if (aVar == null && (aVar = bVar.f13669f.f13707f.get(fVar3.f13695f)) == null) {
                    aVar = bVar.f13668e;
                }
                SparseArray<DvbParser.C3222g> sparseArray7 = fVar3.f13699j;
                int i18 = 0;
                while (i18 < sparseArray7.size()) {
                    int keyAt = sparseArray7.keyAt(i18);
                    DvbParser.C3222g valueAt2 = sparseArray7.valueAt(i18);
                    DvbParser.C3218c cVar4 = bVar.f13669f.f13706e.get(keyAt);
                    if (cVar4 == null) {
                        cVar4 = bVar.f13669f.f13708g.get(keyAt);
                    }
                    if (cVar4 != null) {
                        Paint paint = cVar4.f13682b ? null : bVar.f13664a;
                        int i19 = fVar3.f13694e;
                        sparseArray2 = sparseArray6;
                        int i20 = valueAt2.f13700a + i16;
                        int i21 = valueAt2.f13701b + i17;
                        sparseArray = sparseArray7;
                        Canvas canvas = bVar.f13666c;
                        cVar3 = cVar;
                        if (i19 == 3) {
                            iArr = aVar.f13674d;
                        } else if (i19 == 2) {
                            iArr = aVar.f13673c;
                        } else {
                            iArr = aVar.f13672b;
                        }
                        i3 = i15;
                        int[] iArr2 = iArr;
                        Paint paint2 = paint;
                        DvbParser.m7065e(cVar4.f13683c, iArr2, i19, i20, i21, paint2, canvas);
                        DvbParser.m7065e(cVar4.f13684d, iArr2, i19, i20, i21 + 1, paint2, canvas);
                    } else {
                        cVar3 = cVar;
                        sparseArray2 = sparseArray6;
                        i3 = i15;
                        sparseArray = sparseArray7;
                    }
                    i18++;
                    sparseArray6 = sparseArray2;
                    sparseArray7 = sparseArray;
                    cVar = cVar3;
                    i15 = i3;
                }
                cVar = cVar;
                sparseArray6 = sparseArray6;
                int i22 = i15;
                if (fVar3.f13691b) {
                    int i23 = fVar3.f13694e;
                    c2 = 3;
                    if (i23 == 3) {
                        i2 = aVar.f13674d[fVar3.f13696g];
                        c = 2;
                    } else {
                        c = 2;
                        if (i23 == 2) {
                            i2 = aVar.f13673c[fVar3.f13697h];
                        } else {
                            i2 = aVar.f13672b[fVar3.f13698i];
                        }
                    }
                    bVar.f13665b.setColor(i2);
                    bVar.f13666c.drawRect(i16, i17, fVar3.f13692c + i16, fVar3.f13693d + i17, bVar.f13665b);
                } else {
                    c2 = 3;
                    c = 2;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap(bVar.f13670g, i16, i17, fVar3.f13692c, fVar3.f13693d);
                float f5 = bVar2.f13675a;
                float f6 = bVar2.f13676b;
                arrayList.add(new Cue(null, null, null, createBitmap2, i17 / f6, 0, 0, i16 / f5, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar3.f13692c / f5, fVar3.f13693d / f6, false, -16777216, Integer.MIN_VALUE, 0.0f, null));
                bVar.f13666c.drawColor(0, PorterDuff.Mode.CLEAR);
                bVar.f13666c.restore();
                i15 = i22 + 1;
            }
            cVar2 = cVar;
            list = Collections.unmodifiableList(arrayList);
        }
        return new DvbSubtitle(list);
    }
}
