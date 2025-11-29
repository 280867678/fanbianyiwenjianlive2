package com.google.zxing.datamatrix.p238b;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.p232a.C4266a;
import com.google.zxing.common.p232a.WhiteRectangleDetector;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Detector.java */
/* renamed from: com.google.zxing.datamatrix.b.a */
/* loaded from: classes.dex */
public final class C4279a {

    /* renamed from: a */
    private final BitMatrix f24174a;

    /* renamed from: b */
    private final WhiteRectangleDetector f24175b;

    public C4279a(BitMatrix bVar) throws NotFoundException {
        this.f24174a = bVar;
        this.f24175b = new WhiteRectangleDetector(bVar);
    }

    /* renamed from: a */
    public DetectorResult m12789a() throws NotFoundException {
        ResultPoint lVar;
        ResultPoint lVar2;
        BitMatrix bVar;
        ResultPoint lVar3;
        ResultPoint[] a = this.f24175b.m13109a();
        ResultPoint lVar4 = a[0];
        ResultPoint lVar5 = a[1];
        ResultPoint lVar6 = a[2];
        ResultPoint lVar7 = a[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m12782b(lVar4, lVar5));
        arrayList.add(m12782b(lVar4, lVar6));
        arrayList.add(m12782b(lVar5, lVar7));
        arrayList.add(m12782b(lVar6, lVar7));
        ResultPoint lVar8 = null;
        Collections.sort(arrayList, new C4282b());
        C4281a aVar = (C4281a) arrayList.get(0);
        C4281a aVar2 = (C4281a) arrayList.get(1);
        HashMap hashMap = new HashMap();
        m12783a(hashMap, aVar.m12781a());
        m12783a(hashMap, aVar.m12780b());
        m12783a(hashMap, aVar2.m12781a());
        m12783a(hashMap, aVar2.m12780b());
        ResultPoint lVar9 = null;
        ResultPoint lVar10 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            ResultPoint lVar11 = (ResultPoint) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                lVar9 = lVar11;
            } else if (lVar8 == null) {
                lVar8 = lVar11;
            } else {
                lVar10 = lVar11;
            }
        }
        if (lVar8 == null || lVar9 == null || lVar10 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        ResultPoint[] lVarArr = {lVar8, lVar9, lVar10};
        ResultPoint.m12665a(lVarArr);
        ResultPoint lVar12 = lVarArr[0];
        ResultPoint lVar13 = lVarArr[1];
        ResultPoint lVar14 = lVarArr[2];
        if (!hashMap.containsKey(lVar4)) {
            lVar = lVar4;
        } else if (!hashMap.containsKey(lVar5)) {
            lVar = lVar5;
        } else {
            lVar = !hashMap.containsKey(lVar6) ? lVar6 : lVar7;
        }
        int c = m12782b(lVar14, lVar).m12779c();
        int c2 = m12782b(lVar12, lVar).m12779c();
        if ((c & 1) == 1) {
            c++;
        }
        int i = c + 2;
        if ((c2 & 1) == 1) {
            c2++;
        }
        int i2 = c2 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            lVar2 = lVar14;
            lVar3 = m12784a(lVar13, lVar12, lVar14, lVar, i, i2);
            if (lVar3 == null) {
                lVar3 = lVar;
            }
            int c3 = m12782b(lVar2, lVar3).m12779c();
            int c4 = m12782b(lVar12, lVar3).m12779c();
            bVar = m12788a(this.f24174a, lVar2, lVar13, lVar12, lVar3, (c3 & 1) == 1 ? c3 + 1 : c3, (c4 & 1) == 1 ? c4 + 1 : c4);
        } else {
            lVar3 = m12785a(lVar13, lVar12, lVar14, lVar, Math.min(i2, i));
            if (lVar3 == null) {
                lVar3 = lVar;
            }
            int max = Math.max(m12782b(lVar14, lVar3).m12779c(), m12782b(lVar12, lVar3).m12779c()) + 1;
            int i3 = (max & 1) == 1 ? max + 1 : max;
            bVar = m12788a(this.f24174a, lVar14, lVar13, lVar12, lVar3, i3, i3);
            lVar2 = lVar14;
        }
        return new DetectorResult(bVar, new ResultPoint[]{lVar2, lVar13, lVar12, lVar3});
    }

    /* renamed from: a */
    private ResultPoint m12784a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i, int i2) {
        float a = m12786a(lVar, lVar2) / i;
        float a2 = m12786a(lVar3, lVar4);
        ResultPoint lVar5 = new ResultPoint(lVar4.m12668a() + (((lVar4.m12668a() - lVar3.m12668a()) / a2) * a), lVar4.m12664b() + (a * ((lVar4.m12664b() - lVar3.m12664b()) / a2)));
        float a3 = m12786a(lVar, lVar3) / i2;
        float a4 = m12786a(lVar2, lVar4);
        ResultPoint lVar6 = new ResultPoint(lVar4.m12668a() + (((lVar4.m12668a() - lVar2.m12668a()) / a4) * a3), lVar4.m12664b() + (a3 * ((lVar4.m12664b() - lVar2.m12664b()) / a4)));
        if (m12787a(lVar5)) {
            return (m12787a(lVar6) && Math.abs(i - m12782b(lVar3, lVar5).m12779c()) + Math.abs(i2 - m12782b(lVar2, lVar5).m12779c()) > Math.abs(i - m12782b(lVar3, lVar6).m12779c()) + Math.abs(i2 - m12782b(lVar2, lVar6).m12779c())) ? lVar6 : lVar5;
        }
        if (m12787a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    /* renamed from: a */
    private ResultPoint m12785a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i) {
        float f = i;
        float a = m12786a(lVar, lVar2) / f;
        float a2 = m12786a(lVar3, lVar4);
        ResultPoint lVar5 = new ResultPoint(lVar4.m12668a() + (((lVar4.m12668a() - lVar3.m12668a()) / a2) * a), lVar4.m12664b() + (a * ((lVar4.m12664b() - lVar3.m12664b()) / a2)));
        float a3 = m12786a(lVar, lVar3) / f;
        float a4 = m12786a(lVar2, lVar4);
        ResultPoint lVar6 = new ResultPoint(lVar4.m12668a() + (((lVar4.m12668a() - lVar2.m12668a()) / a4) * a3), lVar4.m12664b() + (a3 * ((lVar4.m12664b() - lVar2.m12664b()) / a4)));
        if (m12787a(lVar5)) {
            return (m12787a(lVar6) && Math.abs(m12782b(lVar3, lVar5).m12779c() - m12782b(lVar2, lVar5).m12779c()) > Math.abs(m12782b(lVar3, lVar6).m12779c() - m12782b(lVar2, lVar6).m12779c())) ? lVar6 : lVar5;
        }
        if (m12787a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m12787a(ResultPoint lVar) {
        return lVar.m12668a() >= 0.0f && lVar.m12668a() < ((float) this.f24174a.m13087f()) && lVar.m12664b() > 0.0f && lVar.m12664b() < ((float) this.f24174a.m13086g());
    }

    /* renamed from: a */
    private static int m12786a(ResultPoint lVar, ResultPoint lVar2) {
        return C4266a.m13116a(ResultPoint.m12667a(lVar, lVar2));
    }

    /* renamed from: a */
    private static void m12783a(Map<ResultPoint, Integer> map, ResultPoint lVar) {
        Integer num = map.get(lVar);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(lVar, Integer.valueOf(i));
    }

    /* renamed from: a */
    private static BitMatrix m12788a(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return GridSampler.m13059a().mo13058a(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, lVar.m12668a(), lVar.m12664b(), lVar4.m12668a(), lVar4.m12664b(), lVar3.m12668a(), lVar3.m12664b(), lVar2.m12668a(), lVar2.m12664b());
    }

    /* renamed from: b */
    private C4281a m12782b(ResultPoint lVar, ResultPoint lVar2) {
        int a = (int) lVar.m12668a();
        int b = (int) lVar.m12664b();
        int a2 = (int) lVar2.m12668a();
        int b2 = (int) lVar2.m12664b();
        int i = 0;
        int i2 = 1;
        boolean z = Math.abs(b2 - b) > Math.abs(a2 - a);
        if (z) {
            b = a;
            a = b;
            b2 = a2;
            a2 = b2;
        }
        int abs = Math.abs(a2 - a);
        int abs2 = Math.abs(b2 - b);
        int i3 = (-abs) / 2;
        int i4 = b < b2 ? 1 : -1;
        if (a >= a2) {
            i2 = -1;
        }
        boolean a3 = this.f24174a.m13104a(z ? b : a, z ? a : b);
        while (a != a2) {
            boolean a4 = this.f24174a.m13104a(z ? b : a, z ? a : b);
            if (a4 != a3) {
                i++;
                a3 = a4;
            }
            i3 += abs2;
            if (i3 > 0) {
                if (b == b2) {
                    break;
                }
                b += i4;
                i3 -= abs;
            }
            a += i2;
        }
        return new C4281a(lVar, lVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.datamatrix.b.a$a */
    /* loaded from: classes.dex */
    public static final class C4281a {

        /* renamed from: a */
        private final ResultPoint f24176a;

        /* renamed from: b */
        private final ResultPoint f24177b;

        /* renamed from: c */
        private final int f24178c;

        private C4281a(ResultPoint lVar, ResultPoint lVar2, int i) {
            this.f24176a = lVar;
            this.f24177b = lVar2;
            this.f24178c = i;
        }

        /* renamed from: a */
        ResultPoint m12781a() {
            return this.f24176a;
        }

        /* renamed from: b */
        ResultPoint m12780b() {
            return this.f24177b;
        }

        /* renamed from: c */
        int m12779c() {
            return this.f24178c;
        }

        public String toString() {
            return this.f24176a + "/" + this.f24177b + '/' + this.f24178c;
        }
    }

    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.datamatrix.b.a$b */
    /* loaded from: classes.dex */
    private static final class C4282b implements Serializable, Comparator<C4281a> {
        private C4282b() {
        }

        /* renamed from: a */
        public int compare(C4281a aVar, C4281a aVar2) {
            return aVar.m12779c() - aVar2.m12779c();
        }
    }
}
