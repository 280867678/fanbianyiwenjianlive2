package com.google.zxing.r.d.b;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.l;
import com.google.zxing.m;
import com.google.zxing.u.c.d;
import com.google.zxing.u.c.e;
import com.google.zxing.u.c.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* compiled from: MultiFinderPatternFinder.java */
/* loaded from: classes2.dex */
final class b extends e {
    private static final f[] i = new f[0];
    private static final float j = 180.0f;
    private static final float k = 9.0f;
    private static final float l = 0.05f;
    private static final float m = 0.5f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiFinderPatternFinder.java */
    /* renamed from: com.google.zxing.r.d.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0255b implements Serializable, Comparator<d> {
        private C0255b() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            double d2 = dVar2.d() - dVar.d();
            if (d2 < 0.0d) {
                return -1;
            }
            return d2 > 0.0d ? 1 : 0;
        }
    }

    b(com.google.zxing.common.b bVar) {
        super(bVar);
    }

    private d[][] c() throws NotFoundException {
        List<d> b2 = b();
        int size = b2.size();
        int i2 = 3;
        if (size >= 3) {
            char c2 = 0;
            if (size == 3) {
                return new d[][]{new d[]{b2.get(0), b2.get(1), b2.get(2)}};
            }
            Collections.sort(b2, new C0255b());
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 < size - 2) {
                d dVar = b2.get(i3);
                if (dVar != null) {
                    int i4 = i3 + 1;
                    while (i4 < size - 1) {
                        d dVar2 = b2.get(i4);
                        if (dVar2 != null) {
                            float d2 = (dVar.d() - dVar2.d()) / Math.min(dVar.d(), dVar2.d());
                            float abs = Math.abs(dVar.d() - dVar2.d());
                            float f = l;
                            float f2 = 0.5f;
                            if (abs <= 0.5f || d2 < l) {
                                int i5 = i4 + 1;
                                while (i5 < size) {
                                    d dVar3 = b2.get(i5);
                                    if (dVar3 != null) {
                                        float d3 = (dVar2.d() - dVar3.d()) / Math.min(dVar2.d(), dVar3.d());
                                        if (Math.abs(dVar2.d() - dVar3.d()) <= f2 || d3 < f) {
                                            d[] dVarArr = new d[i2];
                                            dVarArr[c2] = dVar;
                                            dVarArr[1] = dVar2;
                                            dVarArr[2] = dVar3;
                                            l.a(dVarArr);
                                            f fVar = new f(dVarArr);
                                            float a2 = l.a(fVar.b(), fVar.a());
                                            float a3 = l.a(fVar.c(), fVar.a());
                                            float a4 = l.a(fVar.b(), fVar.c());
                                            float d4 = (a2 + a4) / (dVar.d() * 2.0f);
                                            if (d4 <= j && d4 >= k && Math.abs((a2 - a4) / Math.min(a2, a4)) < 0.1f) {
                                                float sqrt = (float) Math.sqrt((a2 * a2) + (a4 * a4));
                                                if (Math.abs((a3 - sqrt) / Math.min(a3, sqrt)) < 0.1f) {
                                                    arrayList.add(dVarArr);
                                                }
                                            }
                                        }
                                    }
                                    i5++;
                                    i2 = 3;
                                    c2 = 0;
                                    f = l;
                                    f2 = 0.5f;
                                }
                            }
                        }
                        i4++;
                        i2 = 3;
                        c2 = 0;
                    }
                }
                i3++;
                i2 = 3;
                c2 = 0;
            }
            if (!arrayList.isEmpty()) {
                return (d[][]) arrayList.toArray(new d[arrayList.size()]);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public f[] b(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        com.google.zxing.common.b a2 = a();
        int f = a2.f();
        int i2 = a2.i();
        int i3 = (f * 3) / 388;
        if (i3 < 3 || z) {
            i3 = 3;
        }
        int[] iArr = new int[5];
        for (int i4 = i3 - 1; i4 < f; i4 += i3) {
            a(iArr);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                if (a2.b(i6, i4)) {
                    if ((i5 & 1) == 1) {
                        i5++;
                    }
                    iArr[i5] = iArr[i5] + 1;
                } else if ((i5 & 1) != 0) {
                    iArr[i5] = iArr[i5] + 1;
                } else if (i5 != 4) {
                    i5++;
                    iArr[i5] = iArr[i5] + 1;
                } else if (!e.c(iArr) || !a(iArr, i4, i6)) {
                    b(iArr);
                    i5 = 3;
                } else {
                    a(iArr);
                    i5 = 0;
                }
            }
            if (e.c(iArr)) {
                a(iArr, i4, i2);
            }
        }
        d[][] c2 = c();
        ArrayList arrayList = new ArrayList();
        for (d[] dVarArr : c2) {
            l.a(dVarArr);
            arrayList.add(new f(dVarArr));
        }
        if (arrayList.isEmpty()) {
            return i;
        }
        return (f[]) arrayList.toArray(new f[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(com.google.zxing.common.b bVar, m mVar) {
        super(bVar, mVar);
    }
}
