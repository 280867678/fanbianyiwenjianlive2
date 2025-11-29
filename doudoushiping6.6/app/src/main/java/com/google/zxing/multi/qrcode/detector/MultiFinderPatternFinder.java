package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;
import com.google.zxing.qrcode.detector.C7229d;
import com.google.zxing.qrcode.detector.C7230e;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
final class MultiFinderPatternFinder extends FinderPatternFinder {

    /* renamed from: c */
    private static final C7230e[] f23401c = new C7230e[0];

    /* renamed from: d */
    private static final C7229d[] f23402d = new C7229d[0];

    /* renamed from: e */
    private static final C7229d[][] f23403e = new C7229d[0];

    /* renamed from: f */
    private static final float f23404f = 180.0f;

    /* renamed from: g */
    private static final float f23405g = 9.0f;

    /* renamed from: h */
    private static final float f23406h = 0.05f;

    /* renamed from: i */
    private static final float f23407i = 0.5f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class ModuleSizeComparator implements Serializable, Comparator<C7229d> {
        private ModuleSizeComparator() {
        }

        public int compare(C7229d dVar, C7229d dVar2) {
            double c = dVar2.m45982c() - dVar.m45982c();
            if (c < 0.0d) {
                return -1;
            }
            return c > 0.0d ? 1 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiFinderPatternFinder(C7061b bVar, AbstractC7109m mVar) {
        super(bVar, mVar);
    }

    /* renamed from: c */
    private C7229d[][] m46535c() throws NotFoundException {
        List<C7229d> b = m46014b();
        int size = b.size();
        int i = 3;
        if (size >= 3) {
            char c = 0;
            if (size == 3) {
                return new C7229d[][]{(C7229d[]) b.toArray(f23402d)};
            }
            Collections.sort(b, new ModuleSizeComparator());
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < size - 2) {
                C7229d dVar = b.get(i2);
                if (dVar != null) {
                    int i3 = i2 + 1;
                    while (i3 < size - 1) {
                        C7229d dVar2 = b.get(i3);
                        if (dVar2 != null) {
                            float c2 = (dVar.m45982c() - dVar2.m45982c()) / Math.min(dVar.m45982c(), dVar2.m45982c());
                            float abs = Math.abs(dVar.m45982c() - dVar2.m45982c());
                            float f = f23406h;
                            float f2 = 0.5f;
                            if (abs <= 0.5f || c2 < f23406h) {
                                int i4 = i3 + 1;
                                while (i4 < size) {
                                    C7229d dVar3 = b.get(i4);
                                    if (dVar3 != null) {
                                        float c3 = (dVar2.m45982c() - dVar3.m45982c()) / Math.min(dVar2.m45982c(), dVar3.m45982c());
                                        if (Math.abs(dVar2.m45982c() - dVar3.m45982c()) <= f2 || c3 < f) {
                                            C7229d[] dVarArr = new C7229d[i];
                                            dVarArr[c] = dVar;
                                            dVarArr[1] = dVar2;
                                            dVarArr[2] = dVar3;
                                            C7108l.m46542a(dVarArr);
                                            C7230e eVar = new C7230e(dVarArr);
                                            float a = C7108l.m46544a(eVar.m45979b(), eVar.m45980a());
                                            float a2 = C7108l.m46544a(eVar.m45978c(), eVar.m45980a());
                                            float a3 = C7108l.m46544a(eVar.m45979b(), eVar.m45978c());
                                            float c4 = (a + a3) / (dVar.m45982c() * 2.0f);
                                            if (c4 <= f23404f && c4 >= f23405g && Math.abs((a - a3) / Math.min(a, a3)) < 0.1f) {
                                                double d = a;
                                                Double.isNaN(d);
                                                Double.isNaN(d);
                                                double d2 = a3;
                                                Double.isNaN(d2);
                                                Double.isNaN(d2);
                                                float sqrt = (float) Math.sqrt((d * d) + (d2 * d2));
                                                if (Math.abs((a2 - sqrt) / Math.min(a2, sqrt)) < 0.1f) {
                                                    arrayList.add(dVarArr);
                                                }
                                            }
                                        }
                                    }
                                    i4++;
                                    i = 3;
                                    c = 0;
                                    f = f23406h;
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
                return (C7229d[][]) arrayList.toArray(f23403e);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public C7230e[] m46536a(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        C7061b a = m46022a();
        int g = a.m46775g();
        int f = a.m46776f();
        int i = (g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        for (int i2 = i - 1; i2 < g; i2 += i) {
            m46009c(iArr);
            int i3 = 0;
            for (int i4 = 0; i4 < f; i4++) {
                if (a.m46793a(i4, i2)) {
                    if ((i3 & 1) == 1) {
                        i3++;
                    }
                    iArr[i3] = iArr[i3] + 1;
                } else if ((i3 & 1) != 0) {
                    iArr[i3] = iArr[i3] + 1;
                } else if (i3 != 4) {
                    i3++;
                    iArr[i3] = iArr[i3] + 1;
                } else if (!m46018a(iArr) || !m46016a(iArr, i2, i4)) {
                    m46007d(iArr);
                    i3 = 3;
                } else {
                    m46009c(iArr);
                    i3 = 0;
                }
            }
            if (m46018a(iArr)) {
                m46016a(iArr, i2, f);
            }
        }
        C7229d[][] c = m46535c();
        ArrayList arrayList = new ArrayList();
        for (C7229d[] dVarArr : c) {
            C7108l.m46542a(dVarArr);
            arrayList.add(new C7230e(dVarArr));
        }
        if (arrayList.isEmpty()) {
            return f23401c;
        }
        return (C7230e[]) arrayList.toArray(f23401c);
    }
}
