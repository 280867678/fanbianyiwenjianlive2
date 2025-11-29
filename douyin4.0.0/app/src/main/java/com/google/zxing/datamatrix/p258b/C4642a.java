package com.google.zxing.datamatrix.p258b;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.p252a.C4629a;
import com.google.zxing.common.p252a.WhiteRectangleDetector;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Detector.java */
/* renamed from: com.google.zxing.datamatrix.b.a */
/* loaded from: classes2.dex */
public final class C4642a {

    /* renamed from: a */
    private final BitMatrix f26200a;

    /* renamed from: b */
    private final WhiteRectangleDetector f26201b;

    public C4642a(BitMatrix bVar) throws NotFoundException {
        this.f26200a = bVar;
        this.f26201b = new WhiteRectangleDetector(bVar);
    }

    /* renamed from: a */
    public DetectorResult m15374a() throws NotFoundException {
        ResultPoint lVar;
        ResultPoint lVar2;
        BitMatrix bVar;
        ResultPoint lVar3;
        ResultPoint[] a = this.f26201b.m15694a();
        ResultPoint lVar4 = a[0];
        ResultPoint lVar5 = a[1];
        ResultPoint lVar6 = a[2];
        ResultPoint lVar7 = a[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m15367b(lVar4, lVar5));
        arrayList.add(m15367b(lVar4, lVar6));
        arrayList.add(m15367b(lVar5, lVar7));
        arrayList.add(m15367b(lVar6, lVar7));
        ResultPoint lVar8 = null;
        Collections.sort(arrayList, new C4645b());
        C4644a aVar = (C4644a) arrayList.get(0);
        C4644a aVar2 = (C4644a) arrayList.get(1);
        HashMap hashMap = new HashMap();
        m15368a(hashMap, aVar.m15366a());
        m15368a(hashMap, aVar.m15365b());
        m15368a(hashMap, aVar2.m15366a());
        m15368a(hashMap, aVar2.m15365b());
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
        ResultPoint.m15250a(lVarArr);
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
        int c = m15367b(lVar14, lVar).m15364c();
        int c2 = m15367b(lVar12, lVar).m15364c();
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
            lVar3 = m15369a(lVar13, lVar12, lVar14, lVar, i, i2);
            if (lVar3 == null) {
                lVar3 = lVar;
            }
            int c3 = m15367b(lVar2, lVar3).m15364c();
            int c4 = m15367b(lVar12, lVar3).m15364c();
            bVar = m15373a(this.f26200a, lVar2, lVar13, lVar12, lVar3, (c3 & 1) == 1 ? c3 + 1 : c3, (c4 & 1) == 1 ? c4 + 1 : c4);
        } else {
            lVar3 = m15370a(lVar13, lVar12, lVar14, lVar, Math.min(i2, i));
            if (lVar3 == null) {
                lVar3 = lVar;
            }
            int max = Math.max(m15367b(lVar14, lVar3).m15364c(), m15367b(lVar12, lVar3).m15364c()) + 1;
            int i3 = (max & 1) == 1 ? max + 1 : max;
            bVar = m15373a(this.f26200a, lVar14, lVar13, lVar12, lVar3, i3, i3);
            lVar2 = lVar14;
        }
        return new DetectorResult(bVar, new ResultPoint[]{lVar2, lVar13, lVar12, lVar3});
    }

    /* renamed from: a */
    private ResultPoint m15369a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i, int i2) {
        float a = m15371a(lVar, lVar2) / i;
        float a2 = m15371a(lVar3, lVar4);
        ResultPoint lVar5 = new ResultPoint(lVar4.m15253a() + (((lVar4.m15253a() - lVar3.m15253a()) / a2) * a), lVar4.m15249b() + (a * ((lVar4.m15249b() - lVar3.m15249b()) / a2)));
        float a3 = m15371a(lVar, lVar3) / i2;
        float a4 = m15371a(lVar2, lVar4);
        ResultPoint lVar6 = new ResultPoint(lVar4.m15253a() + (((lVar4.m15253a() - lVar2.m15253a()) / a4) * a3), lVar4.m15249b() + (a3 * ((lVar4.m15249b() - lVar2.m15249b()) / a4)));
        if (m15372a(lVar5)) {
            return (m15372a(lVar6) && Math.abs(i - m15367b(lVar3, lVar5).m15364c()) + Math.abs(i2 - m15367b(lVar2, lVar5).m15364c()) > Math.abs(i - m15367b(lVar3, lVar6).m15364c()) + Math.abs(i2 - m15367b(lVar2, lVar6).m15364c())) ? lVar6 : lVar5;
        }
        if (m15372a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    /* renamed from: a */
    private ResultPoint m15370a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i) {
        float f = i;
        float a = m15371a(lVar, lVar2) / f;
        float a2 = m15371a(lVar3, lVar4);
        ResultPoint lVar5 = new ResultPoint(lVar4.m15253a() + (((lVar4.m15253a() - lVar3.m15253a()) / a2) * a), lVar4.m15249b() + (a * ((lVar4.m15249b() - lVar3.m15249b()) / a2)));
        float a3 = m15371a(lVar, lVar3) / f;
        float a4 = m15371a(lVar2, lVar4);
        ResultPoint lVar6 = new ResultPoint(lVar4.m15253a() + (((lVar4.m15253a() - lVar2.m15253a()) / a4) * a3), lVar4.m15249b() + (a3 * ((lVar4.m15249b() - lVar2.m15249b()) / a4)));
        if (m15372a(lVar5)) {
            return (m15372a(lVar6) && Math.abs(m15367b(lVar3, lVar5).m15364c() - m15367b(lVar2, lVar5).m15364c()) > Math.abs(m15367b(lVar3, lVar6).m15364c() - m15367b(lVar2, lVar6).m15364c())) ? lVar6 : lVar5;
        }
        if (m15372a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m15372a(ResultPoint lVar) {
        return lVar.m15253a() >= 0.0f && lVar.m15253a() < ((float) this.f26200a.m15672f()) && lVar.m15249b() > 0.0f && lVar.m15249b() < ((float) this.f26200a.m15671g());
    }

    /* renamed from: a */
    private static int m15371a(ResultPoint lVar, ResultPoint lVar2) {
        return C4629a.m15701a(ResultPoint.m15252a(lVar, lVar2));
    }

    /* renamed from: a */
    private static void m15368a(Map<ResultPoint, Integer> map, ResultPoint lVar) {
        Integer num = map.get(lVar);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(lVar, Integer.valueOf(i));
    }

    /* renamed from: a */
    private static BitMatrix m15373a(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return GridSampler.m15644a().mo15643a(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, lVar.m15253a(), lVar.m15249b(), lVar4.m15253a(), lVar4.m15249b(), lVar3.m15253a(), lVar3.m15249b(), lVar2.m15253a(), lVar2.m15249b());
    }

    /* renamed from: b */
    private C4644a m15367b(ResultPoint lVar, ResultPoint lVar2) {
        int a = (int) lVar.m15253a();
        int b = (int) lVar.m15249b();
        int a2 = (int) lVar2.m15253a();
        int b2 = (int) lVar2.m15249b();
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
        boolean a3 = this.f26200a.m15689a(z ? b : a, z ? a : b);
        while (a != a2) {
            boolean a4 = this.f26200a.m15689a(z ? b : a, z ? a : b);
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
        return new C4644a(lVar, lVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.datamatrix.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C4644a {

        /* renamed from: a */
        private final ResultPoint f26202a;

        /* renamed from: b */
        private final ResultPoint f26203b;

        /* renamed from: c */
        private final int f26204c;

        private C4644a(ResultPoint lVar, ResultPoint lVar2, int i) {
            this.f26202a = lVar;
            this.f26203b = lVar2;
            this.f26204c = i;
        }

        /* renamed from: a */
        ResultPoint m15366a() {
            return this.f26202a;
        }

        /* renamed from: b */
        ResultPoint m15365b() {
            return this.f26203b;
        }

        /* renamed from: c */
        int m15364c() {
            return this.f26204c;
        }

        public String toString() {
            return this.f26202a + "/" + this.f26203b + '/' + this.f26204c;
        }
    }

    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.datamatrix.b.a$b */
    /* loaded from: classes2.dex */
    private static final class C4645b implements Serializable, Comparator<C4644a> {
        private C4645b() {
        }

        /* renamed from: a */
        public int compare(C4644a aVar, C4644a aVar2) {
            return aVar.m15364c() - aVar2.m15364c();
        }
    }
}
