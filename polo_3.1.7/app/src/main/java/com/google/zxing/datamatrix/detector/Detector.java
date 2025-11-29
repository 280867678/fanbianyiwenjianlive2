package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.tencent.qcloud.core.util.IOUtils;
import e.j.b.k;
import e.j.b.o.f;
import e.j.b.o.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Detector {

    /* renamed from: a  reason: collision with root package name */
    public final e.j.b.o.b f2725a;

    /* renamed from: b  reason: collision with root package name */
    public final e.j.b.o.l.b f2726b;

    /* loaded from: classes.dex */
    public static final class ResultPointsAndTransitionsComparator implements Serializable, Comparator<b> {
        public ResultPointsAndTransitionsComparator() {
        }

        public int compare(b bVar, b bVar2) {
            return bVar.c() - bVar2.c();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final k f2727a;

        /* renamed from: b  reason: collision with root package name */
        public final k f2728b;

        /* renamed from: c  reason: collision with root package name */
        public final int f2729c;

        public k a() {
            return this.f2727a;
        }

        public k b() {
            return this.f2728b;
        }

        public int c() {
            return this.f2729c;
        }

        public String toString() {
            return this.f2727a + "/" + this.f2728b + IOUtils.DIR_SEPARATOR_UNIX + this.f2729c;
        }

        public b(k kVar, k kVar2, int i2) {
            this.f2727a = kVar;
            this.f2728b = kVar2;
            this.f2729c = i2;
        }
    }

    public Detector(e.j.b.o.b bVar) throws NotFoundException {
        this.f2725a = bVar;
        this.f2726b = new e.j.b.o.l.b(bVar);
    }

    public static int b(k kVar, k kVar2) {
        return e.j.b.o.l.a.a(k.a(kVar, kVar2));
    }

    public f a() throws NotFoundException {
        k kVar;
        k kVar2;
        e.j.b.o.b bVar;
        k kVar3;
        k[] a2 = this.f2726b.a();
        k kVar4 = a2[0];
        k kVar5 = a2[1];
        k kVar6 = a2[2];
        k kVar7 = a2[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(a(kVar4, kVar5));
        arrayList.add(a(kVar4, kVar6));
        arrayList.add(a(kVar5, kVar7));
        arrayList.add(a(kVar6, kVar7));
        k kVar8 = null;
        Collections.sort(arrayList, new ResultPointsAndTransitionsComparator());
        b bVar2 = (b) arrayList.get(0);
        b bVar3 = (b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        a(hashMap, bVar2.a());
        a(hashMap, bVar2.b());
        a(hashMap, bVar3.a());
        a(hashMap, bVar3.b());
        k kVar9 = null;
        k kVar10 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            k kVar11 = (k) entry.getKey();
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
        k[] kVarArr = {kVar8, kVar9, kVar10};
        k.a(kVarArr);
        k kVar12 = kVarArr[0];
        k kVar13 = kVarArr[1];
        k kVar14 = kVarArr[2];
        if (!hashMap.containsKey(kVar4)) {
            kVar = kVar4;
        } else if (!hashMap.containsKey(kVar5)) {
            kVar = kVar5;
        } else {
            kVar = !hashMap.containsKey(kVar6) ? kVar6 : kVar7;
        }
        int c2 = a(kVar14, kVar).c();
        int c3 = a(kVar12, kVar).c();
        if ((c2 & 1) == 1) {
            c2++;
        }
        int i2 = c2 + 2;
        if ((c3 & 1) == 1) {
            c3++;
        }
        int i3 = c3 + 2;
        if (i2 * 4 >= i3 * 7 || i3 * 4 >= i2 * 7) {
            kVar2 = kVar14;
            kVar3 = a(kVar13, kVar12, kVar14, kVar, i2, i3);
            if (kVar3 == null) {
                kVar3 = kVar;
            }
            int c4 = a(kVar2, kVar3).c();
            int c5 = a(kVar12, kVar3).c();
            if ((c4 & 1) == 1) {
                c4++;
            }
            if ((c5 & 1) == 1) {
                c5++;
            }
            bVar = a(this.f2725a, kVar2, kVar13, kVar12, kVar3, c4, c5);
        } else {
            kVar3 = a(kVar13, kVar12, kVar14, kVar, Math.min(i3, i2));
            if (kVar3 == null) {
                kVar3 = kVar;
            }
            int max = Math.max(a(kVar14, kVar3).c(), a(kVar12, kVar3).c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            bVar = a(this.f2725a, kVar14, kVar13, kVar12, kVar3, max, max);
            kVar2 = kVar14;
        }
        return new f(bVar, new k[]{kVar2, kVar13, kVar12, kVar3});
    }

    public final k a(k kVar, k kVar2, k kVar3, k kVar4, int i2, int i3) {
        float b2 = b(kVar, kVar2) / i2;
        float b3 = b(kVar3, kVar4);
        k kVar5 = new k(kVar4.a() + (((kVar4.a() - kVar3.a()) / b3) * b2), kVar4.b() + (b2 * ((kVar4.b() - kVar3.b()) / b3)));
        float b4 = b(kVar, kVar3) / i3;
        float b5 = b(kVar2, kVar4);
        k kVar6 = new k(kVar4.a() + (((kVar4.a() - kVar2.a()) / b5) * b4), kVar4.b() + (b4 * ((kVar4.b() - kVar2.b()) / b5)));
        if (a(kVar5)) {
            return (a(kVar6) && Math.abs(i2 - a(kVar3, kVar5).c()) + Math.abs(i3 - a(kVar2, kVar5).c()) > Math.abs(i2 - a(kVar3, kVar6).c()) + Math.abs(i3 - a(kVar2, kVar6).c())) ? kVar6 : kVar5;
        }
        if (a(kVar6)) {
            return kVar6;
        }
        return null;
    }

    public final k a(k kVar, k kVar2, k kVar3, k kVar4, int i2) {
        float f2 = i2;
        float b2 = b(kVar, kVar2) / f2;
        float b3 = b(kVar3, kVar4);
        k kVar5 = new k(kVar4.a() + (((kVar4.a() - kVar3.a()) / b3) * b2), kVar4.b() + (b2 * ((kVar4.b() - kVar3.b()) / b3)));
        float b4 = b(kVar, kVar3) / f2;
        float b5 = b(kVar2, kVar4);
        k kVar6 = new k(kVar4.a() + (((kVar4.a() - kVar2.a()) / b5) * b4), kVar4.b() + (b4 * ((kVar4.b() - kVar2.b()) / b5)));
        if (a(kVar5)) {
            return (a(kVar6) && Math.abs(a(kVar3, kVar5).c() - a(kVar2, kVar5).c()) > Math.abs(a(kVar3, kVar6).c() - a(kVar2, kVar6).c())) ? kVar6 : kVar5;
        }
        if (a(kVar6)) {
            return kVar6;
        }
        return null;
    }

    public final boolean a(k kVar) {
        return kVar.a() >= 0.0f && kVar.a() < ((float) this.f2725a.f()) && kVar.b() > 0.0f && kVar.b() < ((float) this.f2725a.d());
    }

    public static void a(Map<k, Integer> map, k kVar) {
        Integer num = map.get(kVar);
        int i2 = 1;
        if (num != null) {
            i2 = 1 + num.intValue();
        }
        map.put(kVar, Integer.valueOf(i2));
    }

    public static e.j.b.o.b a(e.j.b.o.b bVar, k kVar, k kVar2, k kVar3, k kVar4, int i2, int i3) throws NotFoundException {
        float f2 = i2 - 0.5f;
        float f3 = i3 - 0.5f;
        return h.a().a(bVar, i2, i3, 0.5f, 0.5f, f2, 0.5f, f2, f3, 0.5f, f3, kVar.a(), kVar.b(), kVar4.a(), kVar4.b(), kVar3.a(), kVar3.b(), kVar2.a(), kVar2.b());
    }

    public final b a(k kVar, k kVar2) {
        int a2 = (int) kVar.a();
        int b2 = (int) kVar.b();
        int a3 = (int) kVar2.a();
        int b3 = (int) kVar2.b();
        int i2 = 0;
        int i3 = 1;
        boolean z = Math.abs(b3 - b2) > Math.abs(a3 - a2);
        if (z) {
            b2 = a2;
            a2 = b2;
            b3 = a3;
            a3 = b3;
        }
        int abs = Math.abs(a3 - a2);
        int abs2 = Math.abs(b3 - b2);
        int i4 = (-abs) / 2;
        int i5 = b2 < b3 ? 1 : -1;
        if (a2 >= a3) {
            i3 = -1;
        }
        boolean b4 = this.f2725a.b(z ? b2 : a2, z ? a2 : b2);
        while (a2 != a3) {
            boolean b5 = this.f2725a.b(z ? b2 : a2, z ? a2 : b2);
            if (b5 != b4) {
                i2++;
                b4 = b5;
            }
            i4 += abs2;
            if (i4 > 0) {
                if (b2 == b3) {
                    break;
                }
                b2 += i5;
                i4 -= abs;
            }
            a2 += i3;
        }
        return new b(kVar, kVar2, i2);
    }
}
