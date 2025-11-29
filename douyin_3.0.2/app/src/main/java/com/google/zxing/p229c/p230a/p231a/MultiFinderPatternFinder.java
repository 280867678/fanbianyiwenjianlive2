package com.google.zxing.p229c.p230a.p231a;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.p242a.C4293d;
import com.google.zxing.qrcode.p242a.FinderPatternFinder;
import com.google.zxing.qrcode.p242a.FinderPatternInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.c.a.a.b */
/* loaded from: classes.dex */
final class MultiFinderPatternFinder extends FinderPatternFinder {

    /* renamed from: c */
    private static final FinderPatternInfo[] f23731c = new FinderPatternInfo[0];

    /* renamed from: d */
    private static final float f23732d = 180.0f;

    /* renamed from: e */
    private static final float f23733e = 9.0f;

    /* renamed from: f */
    private static final float f23734f = 0.05f;

    /* renamed from: g */
    private static final float f23735g = 0.5f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiFinderPatternFinder.java */
    /* renamed from: com.google.zxing.c.a.a.b$a */
    /* loaded from: classes.dex */
    public static final class C4265a implements Serializable, Comparator<C4293d> {
        private C4265a() {
        }

        /* renamed from: a */
        public int compare(C4293d dVar, C4293d dVar2) {
            double c = dVar2.m12430c() - dVar.m12430c();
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
    private C4293d[][] m13308c() throws NotFoundException {
        List<C4293d> b = m12421b();
        int size = b.size();
        int i = 3;
        if (size >= 3) {
            char c = 0;
            if (size == 3) {
                return new C4293d[][]{new C4293d[]{b.get(0), b.get(1), b.get(2)}};
            }
            Collections.sort(b, new C4265a());
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < size - 2) {
                C4293d dVar = b.get(i2);
                if (dVar != null) {
                    int i3 = i2 + 1;
                    while (i3 < size - 1) {
                        C4293d dVar2 = b.get(i3);
                        if (dVar2 != null) {
                            float c2 = (dVar.m12430c() - dVar2.m12430c()) / Math.min(dVar.m12430c(), dVar2.m12430c());
                            float abs = Math.abs(dVar.m12430c() - dVar2.m12430c());
                            float f = f23734f;
                            float f2 = 0.5f;
                            if (abs <= 0.5f || c2 < f23734f) {
                                int i4 = i3 + 1;
                                while (i4 < size) {
                                    C4293d dVar3 = b.get(i4);
                                    if (dVar3 != null) {
                                        float c3 = (dVar2.m12430c() - dVar3.m12430c()) / Math.min(dVar2.m12430c(), dVar3.m12430c());
                                        if (Math.abs(dVar2.m12430c() - dVar3.m12430c()) <= f2 || c3 < f) {
                                            C4293d[] dVarArr = new C4293d[i];
                                            dVarArr[c] = dVar;
                                            dVarArr[1] = dVar2;
                                            dVarArr[2] = dVar3;
                                            ResultPoint.m12665a(dVarArr);
                                            FinderPatternInfo fVar = new FinderPatternInfo(dVarArr);
                                            float a = ResultPoint.m12667a(fVar.m12408b(), fVar.m12409a());
                                            float a2 = ResultPoint.m12667a(fVar.m12407c(), fVar.m12409a());
                                            float a3 = ResultPoint.m12667a(fVar.m12408b(), fVar.m12407c());
                                            float c4 = (a + a3) / (dVar.m12430c() * 2.0f);
                                            if (c4 <= f23732d && c4 >= f23733e && Math.abs((a - a3) / Math.min(a, a3)) < 0.1f) {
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
                                    f = f23734f;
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
                return (C4293d[][]) arrayList.toArray(new C4293d[arrayList.size()]);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public FinderPatternInfo[] m13309a(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        BitMatrix a = m12428a();
        int g = a.m13086g();
        int f = a.m13087f();
        int i = (g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        for (int i2 = i - 1; i2 < g; i2 += i) {
            m12416c(iArr);
            int i3 = 0;
            for (int i4 = 0; i4 < f; i4++) {
                if (a.m13104a(i4, i2)) {
                    if ((i3 & 1) == 1) {
                        i3++;
                    }
                    iArr[i3] = iArr[i3] + 1;
                } else if ((i3 & 1) != 0) {
                    iArr[i3] = iArr[i3] + 1;
                } else if (i3 != 4) {
                    i3++;
                    iArr[i3] = iArr[i3] + 1;
                } else if (!m12425a(iArr) || !m12423a(iArr, i2, i4)) {
                    m12414d(iArr);
                    i3 = 3;
                } else {
                    m12416c(iArr);
                    i3 = 0;
                }
            }
            if (m12425a(iArr)) {
                m12423a(iArr, i2, f);
            }
        }
        C4293d[][] c = m13308c();
        ArrayList arrayList = new ArrayList();
        for (C4293d[] dVarArr : c) {
            ResultPoint.m12665a(dVarArr);
            arrayList.add(new FinderPatternInfo(dVarArr));
        }
        if (arrayList.isEmpty()) {
            return f23731c;
        }
        return (FinderPatternInfo[]) arrayList.toArray(new FinderPatternInfo[arrayList.size()]);
    }
}
