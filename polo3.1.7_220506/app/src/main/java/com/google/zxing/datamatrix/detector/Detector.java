package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DetectorResult;
import p067e.p170j.p222b.p226o.GridSampler;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p226o.p227l.WhiteRectangleDetector;

/* loaded from: classes.dex */
public final class Detector {

    /* renamed from: a */
    public final BitMatrix f3842a;

    /* renamed from: b */
    public final WhiteRectangleDetector f3843b;

    /* loaded from: classes.dex */
    public static final class ResultPointsAndTransitionsComparator implements Serializable, Comparator<C1613b> {
        public ResultPointsAndTransitionsComparator() {
        }

        public int compare(C1613b bVar, C1613b bVar2) {
            return bVar.m18826c() - bVar2.m18826c();
        }
    }

    /* renamed from: com.google.zxing.datamatrix.detector.Detector$b */
    /* loaded from: classes.dex */
    public static final class C1613b {

        /* renamed from: a */
        public final ResultPoint f3844a;

        /* renamed from: b */
        public final ResultPoint f3845b;

        /* renamed from: c */
        public final int f3846c;

        /* renamed from: a */
        public ResultPoint m18828a() {
            return this.f3844a;
        }

        /* renamed from: b */
        public ResultPoint m18827b() {
            return this.f3845b;
        }

        /* renamed from: c */
        public int m18826c() {
            return this.f3846c;
        }

        public String toString() {
            return this.f3844a + "/" + this.f3845b + IOUtils.DIR_SEPARATOR_UNIX + this.f3846c;
        }

        public C1613b(ResultPoint kVar, ResultPoint kVar2, int i) {
            this.f3844a = kVar;
            this.f3845b = kVar2;
            this.f3846c = i;
        }
    }

    public Detector(BitMatrix bVar) throws NotFoundException {
        this.f3842a = bVar;
        this.f3843b = new WhiteRectangleDetector(bVar);
    }

    /* renamed from: b */
    public static int m18829b(ResultPoint kVar, ResultPoint kVar2) {
        return MathUtils.m5770a(ResultPoint.m5907a(kVar, kVar2));
    }

    /* renamed from: a */
    public DetectorResult m18836a() throws NotFoundException {
        ResultPoint kVar;
        ResultPoint kVar2;
        BitMatrix bVar;
        ResultPoint kVar3;
        ResultPoint[] a = this.f3843b.m5766a();
        ResultPoint kVar4 = a[0];
        ResultPoint kVar5 = a[1];
        ResultPoint kVar6 = a[2];
        ResultPoint kVar7 = a[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m18834a(kVar4, kVar5));
        arrayList.add(m18834a(kVar4, kVar6));
        arrayList.add(m18834a(kVar5, kVar7));
        arrayList.add(m18834a(kVar6, kVar7));
        ResultPoint kVar8 = null;
        Collections.sort(arrayList, new ResultPointsAndTransitionsComparator());
        C1613b bVar2 = (C1613b) arrayList.get(0);
        C1613b bVar3 = (C1613b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        m18830a(hashMap, bVar2.m18828a());
        m18830a(hashMap, bVar2.m18827b());
        m18830a(hashMap, bVar3.m18828a());
        m18830a(hashMap, bVar3.m18827b());
        ResultPoint kVar9 = null;
        ResultPoint kVar10 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            ResultPoint kVar11 = (ResultPoint) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                kVar9 = kVar11;
            } else if (kVar8 == null) {
                kVar8 = kVar11;
            } else {
                kVar10 = kVar11;
            }
        }
        if (kVar8 == null || kVar9 == null || kVar10 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        ResultPoint[] kVarArr = {kVar8, kVar9, kVar10};
        ResultPoint.m5905a(kVarArr);
        ResultPoint kVar12 = kVarArr[0];
        ResultPoint kVar13 = kVarArr[1];
        ResultPoint kVar14 = kVarArr[2];
        if (!hashMap.containsKey(kVar4)) {
            kVar = kVar4;
        } else if (!hashMap.containsKey(kVar5)) {
            kVar = kVar5;
        } else {
            kVar = !hashMap.containsKey(kVar6) ? kVar6 : kVar7;
        }
        int c = m18834a(kVar14, kVar).m18826c();
        int c2 = m18834a(kVar12, kVar).m18826c();
        if ((c & 1) == 1) {
            c++;
        }
        int i = c + 2;
        if ((c2 & 1) == 1) {
            c2++;
        }
        int i2 = c2 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            kVar2 = kVar14;
            kVar3 = m18832a(kVar13, kVar12, kVar14, kVar, i, i2);
            if (kVar3 == null) {
                kVar3 = kVar;
            }
            int c3 = m18834a(kVar2, kVar3).m18826c();
            int c4 = m18834a(kVar12, kVar3).m18826c();
            if ((c3 & 1) == 1) {
                c3++;
            }
            if ((c4 & 1) == 1) {
                c4++;
            }
            bVar = m18831a(this.f3842a, kVar2, kVar13, kVar12, kVar3, c3, c4);
        } else {
            kVar3 = m18833a(kVar13, kVar12, kVar14, kVar, Math.min(i2, i));
            if (kVar3 == null) {
                kVar3 = kVar;
            }
            int max = Math.max(m18834a(kVar14, kVar3).m18826c(), m18834a(kVar12, kVar3).m18826c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            bVar = m18831a(this.f3842a, kVar14, kVar13, kVar12, kVar3, max, max);
            kVar2 = kVar14;
        }
        return new DetectorResult(bVar, new ResultPoint[]{kVar2, kVar13, kVar12, kVar3});
    }

    /* renamed from: a */
    public final ResultPoint m18832a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4, int i, int i2) {
        float b = m18829b(kVar, kVar2) / i;
        float b2 = m18829b(kVar3, kVar4);
        ResultPoint kVar5 = new ResultPoint(kVar4.m5908a() + (((kVar4.m5908a() - kVar3.m5908a()) / b2) * b), kVar4.m5904b() + (b * ((kVar4.m5904b() - kVar3.m5904b()) / b2)));
        float b3 = m18829b(kVar, kVar3) / i2;
        float b4 = m18829b(kVar2, kVar4);
        ResultPoint kVar6 = new ResultPoint(kVar4.m5908a() + (((kVar4.m5908a() - kVar2.m5908a()) / b4) * b3), kVar4.m5904b() + (b3 * ((kVar4.m5904b() - kVar2.m5904b()) / b4)));
        if (m18835a(kVar5)) {
            return (m18835a(kVar6) && Math.abs(i - m18834a(kVar3, kVar5).m18826c()) + Math.abs(i2 - m18834a(kVar2, kVar5).m18826c()) > Math.abs(i - m18834a(kVar3, kVar6).m18826c()) + Math.abs(i2 - m18834a(kVar2, kVar6).m18826c())) ? kVar6 : kVar5;
        }
        if (m18835a(kVar6)) {
            return kVar6;
        }
        return null;
    }

    /* renamed from: a */
    public final ResultPoint m18833a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4, int i) {
        float f = i;
        float b = m18829b(kVar, kVar2) / f;
        float b2 = m18829b(kVar3, kVar4);
        ResultPoint kVar5 = new ResultPoint(kVar4.m5908a() + (((kVar4.m5908a() - kVar3.m5908a()) / b2) * b), kVar4.m5904b() + (b * ((kVar4.m5904b() - kVar3.m5904b()) / b2)));
        float b3 = m18829b(kVar, kVar3) / f;
        float b4 = m18829b(kVar2, kVar4);
        ResultPoint kVar6 = new ResultPoint(kVar4.m5908a() + (((kVar4.m5908a() - kVar2.m5908a()) / b4) * b3), kVar4.m5904b() + (b3 * ((kVar4.m5904b() - kVar2.m5904b()) / b4)));
        if (m18835a(kVar5)) {
            return (m18835a(kVar6) && Math.abs(m18834a(kVar3, kVar5).m18826c() - m18834a(kVar2, kVar5).m18826c()) > Math.abs(m18834a(kVar3, kVar6).m18826c() - m18834a(kVar2, kVar6).m18826c())) ? kVar6 : kVar5;
        }
        if (m18835a(kVar6)) {
            return kVar6;
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m18835a(ResultPoint kVar) {
        return kVar.m5908a() >= 0.0f && kVar.m5908a() < ((float) this.f3842a.m5810f()) && kVar.m5904b() > 0.0f && kVar.m5904b() < ((float) this.f3842a.m5812d());
    }

    /* renamed from: a */
    public static void m18830a(Map<ResultPoint, Integer> map, ResultPoint kVar) {
        Integer num = map.get(kVar);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(kVar, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static BitMatrix m18831a(BitMatrix bVar, ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return GridSampler.m5786a().mo5785a(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, kVar.m5908a(), kVar.m5904b(), kVar4.m5908a(), kVar4.m5904b(), kVar3.m5908a(), kVar3.m5904b(), kVar2.m5908a(), kVar2.m5904b());
    }

    /* renamed from: a */
    public final C1613b m18834a(ResultPoint kVar, ResultPoint kVar2) {
        int a = (int) kVar.m5908a();
        int b = (int) kVar.m5904b();
        int a2 = (int) kVar2.m5908a();
        int b2 = (int) kVar2.m5904b();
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
        boolean b3 = this.f3842a.m5816b(z ? b : a, z ? a : b);
        while (a != a2) {
            boolean b4 = this.f3842a.m5816b(z ? b : a, z ? a : b);
            if (b4 != b3) {
                i++;
                b3 = b4;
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
        return new C1613b(kVar, kVar2, i);
    }
}
