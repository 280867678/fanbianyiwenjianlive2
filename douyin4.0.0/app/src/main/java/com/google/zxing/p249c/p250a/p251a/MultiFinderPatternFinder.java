package com.google.zxing.p249c.p250a.p251a;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.p262a.C4656d;
import com.google.zxing.qrcode.p262a.FinderPatternFinder;
import com.google.zxing.qrcode.p262a.FinderPatternInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.c.a.a.b */
/* loaded from: classes2.dex */
final class MultiFinderPatternFinder extends FinderPatternFinder {

    /* renamed from: c */
    private static final FinderPatternInfo[] f25757c = new FinderPatternInfo[0];

    /* renamed from: d */
    private static final float f25758d = 180.0f;

    /* renamed from: e */
    private static final float f25759e = 9.0f;

    /* renamed from: f */
    private static final float f25760f = 0.05f;

    /* renamed from: g */
    private static final float f25761g = 0.5f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiFinderPatternFinder.java */
    /* renamed from: com.google.zxing.c.a.a.b$a */
    /* loaded from: classes2.dex */
    public static final class C4628a implements Serializable, Comparator<C4656d> {
        private C4628a() {
        }

        /* renamed from: a */
        public int compare(C4656d dVar, C4656d dVar2) {
            double c = dVar2.m15015c() - dVar.m15015c();
            if (c < 0.0d) {
                return -1;
            }
            return c > 0.0d ? 1 : 0;
        }
    }

    MultiFinderPatternFinder(BitMatrix bVar) {
        super(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiFinderPatternFinder(BitMatrix bVar, ResultPointCallback mVar) {
        super(bVar, mVar);
    }

    /* renamed from: c */
    private C4656d[][] m15893c() throws NotFoundException {
        List<C4656d> b = m15006b();
        int size = b.size();
        int i = 3;
        if (size >= 3) {
            char c = 0;
            if (size == 3) {
                return new C4656d[][]{new C4656d[]{b.get(0), b.get(1), b.get(2)}};
            }
            Collections.sort(b, new C4628a());
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < size - 2) {
                C4656d dVar = b.get(i2);
                if (dVar != null) {
                    int i3 = i2 + 1;
                    while (i3 < size - 1) {
                        C4656d dVar2 = b.get(i3);
                        if (dVar2 != null) {
                            float c2 = (dVar.m15015c() - dVar2.m15015c()) / Math.min(dVar.m15015c(), dVar2.m15015c());
                            float abs = Math.abs(dVar.m15015c() - dVar2.m15015c());
                            float f = f25760f;
                            float f2 = 0.5f;
                            if (abs <= 0.5f || c2 < f25760f) {
                                int i4 = i3 + 1;
                                while (i4 < size) {
                                    C4656d dVar3 = b.get(i4);
                                    if (dVar3 != null) {
                                        float c3 = (dVar2.m15015c() - dVar3.m15015c()) / Math.min(dVar2.m15015c(), dVar3.m15015c());
                                        if (Math.abs(dVar2.m15015c() - dVar3.m15015c()) <= f2 || c3 < f) {
                                            C4656d[] dVarArr = new C4656d[i];
                                            dVarArr[c] = dVar;
                                            dVarArr[1] = dVar2;
                                            dVarArr[2] = dVar3;
                                            ResultPoint.m15250a(dVarArr);
                                            FinderPatternInfo fVar = new FinderPatternInfo(dVarArr);
                                            float a = ResultPoint.m15252a(fVar.m14993b(), fVar.m14994a());
                                            float a2 = ResultPoint.m15252a(fVar.m14992c(), fVar.m14994a());
                                            float a3 = ResultPoint.m15252a(fVar.m14993b(), fVar.m14992c());
                                            float c4 = (a + a3) / (dVar.m15015c() * 2.0f);
                                            if (c4 <= f25758d && c4 >= f25759e && Math.abs((a - a3) / Math.min(a, a3)) < 0.1f) {
                                                float sqrt = (float) Math.sqrt((a * a) + (a3 * a3));
                                                if (Math.abs((a2 - sqrt) / Math.min(a2, sqrt)) < 0.1f) {
                                                    arrayList.add(dVarArr);
                                                }
                                            }
                                        }
                                    }
                                    i4++;
                                    i = 3;
                                    c = 0;
                                    f = f25760f;
                                    f2 = 0.5f;
                                }
                            }
                        }
                        i3++;
                        i = 3;
                        c = 0;
                    }
                }
                i2++;
                i = 3;
                c = 0;
            }
            if (!arrayList.isEmpty()) {
                return (C4656d[][]) arrayList.toArray(new C4656d[arrayList.size()]);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public FinderPatternInfo[] m15894a(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        BitMatrix a = m15013a();
        int g = a.m15671g();
        int f = a.m15672f();
        int i = (g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        for (int i2 = i - 1; i2 < g; i2 += i) {
            m15001c(iArr);
            int i3 = 0;
            for (int i4 = 0; i4 < f; i4++) {
                if (a.m15689a(i4, i2)) {
                    if ((i3 & 1) == 1) {
                        i3++;
                    }
                    iArr[i3] = iArr[i3] + 1;
                } else if ((i3 & 1) != 0) {
                    iArr[i3] = iArr[i3] + 1;
                } else if (i3 != 4) {
                    i3++;
                    iArr[i3] = iArr[i3] + 1;
                } else if (!m15010a(iArr) || !m15008a(iArr, i2, i4)) {
                    m14999d(iArr);
                    i3 = 3;
                } else {
                    m15001c(iArr);
                    i3 = 0;
                }
            }
            if (m15010a(iArr)) {
                m15008a(iArr, i2, f);
            }
        }
        C4656d[][] c = m15893c();
        ArrayList arrayList = new ArrayList();
        for (C4656d[] dVarArr : c) {
            ResultPoint.m15250a(dVarArr);
            arrayList.add(new FinderPatternInfo(dVarArr));
        }
        if (arrayList.isEmpty()) {
            return f25757c;
        }
        return (FinderPatternInfo[]) arrayList.toArray(new FinderPatternInfo[arrayList.size()]);
    }
}
