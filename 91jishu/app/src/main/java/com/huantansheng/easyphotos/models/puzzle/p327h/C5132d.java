package com.huantansheng.easyphotos.models.puzzle.p327h;

import android.graphics.PointF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.d */
/* loaded from: classes.dex */
public class C5132d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C5130b m8145a(C5128a c5128a, AbstractC5113b.EnumC5114a enumC5114a, float f) {
        C5130b c5130b;
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        AbstractC5113b.EnumC5114a enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
        if (enumC5114a == enumC5114a2) {
            pointF.x = c5128a.mo8198i();
            pointF.y = (c5128a.m8191p() * f) + c5128a.mo8195l();
            pointF2.x = c5128a.mo8194m();
            pointF2.y = (c5128a.m8191p() * f) + c5128a.mo8195l();
        } else if (enumC5114a == AbstractC5113b.EnumC5114a.VERTICAL) {
            pointF.x = (c5128a.m8189r() * f) + c5128a.mo8198i();
            pointF.y = c5128a.mo8195l();
            pointF2.x = (c5128a.m8189r() * f) + c5128a.mo8198i();
            pointF2.y = c5128a.mo8192o();
        }
        C5130b c5130b2 = new C5130b(pointF, pointF2);
        if (enumC5114a != enumC5114a2) {
            if (enumC5114a == AbstractC5113b.EnumC5114a.VERTICAL) {
                c5130b2.f19943f = c5128a.f19927b;
                c5130b2.f19944g = c5128a.f19929d;
                c5130b2.mo8187a(c5128a.f19928c);
                c5130b = c5128a.f19926a;
            }
            return c5130b2;
        }
        c5130b2.f19943f = c5128a.f19926a;
        c5130b2.f19944g = c5128a.f19928c;
        c5130b2.mo8187a(c5128a.f19929d);
        c5130b = c5128a.f19927b;
        c5130b2.mo8178j(c5130b);
        return c5130b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Pair<List<C5130b>, List<C5128a>> m8144b(C5128a c5128a, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i);
        C5128a c5128a2 = new C5128a(c5128a);
        for (int i4 = i + 1; i4 > 1; i4--) {
            C5130b m8145a = m8145a(c5128a2, AbstractC5113b.EnumC5114a.HORIZONTAL, (i4 - 1) / i4);
            arrayList2.add(m8145a);
            c5128a2.f19929d = m8145a;
        }
        ArrayList arrayList3 = new ArrayList();
        C5128a c5128a3 = new C5128a(c5128a);
        int i5 = i2 + 1;
        while (true) {
            i3 = 0;
            if (i5 > 1) {
                C5130b m8145a2 = m8145a(c5128a3, AbstractC5113b.EnumC5114a.VERTICAL, (i5 - 1) / i5);
                arrayList3.add(m8145a2);
                C5128a c5128a4 = new C5128a(c5128a3);
                c5128a4.f19926a = m8145a2;
                while (i3 <= arrayList2.size()) {
                    C5128a c5128a5 = new C5128a(c5128a4);
                    if (i3 == 0) {
                        c5128a5.f19927b = (C5130b) arrayList2.get(i3);
                    } else {
                        if (i3 != arrayList2.size()) {
                            c5128a5.f19927b = (C5130b) arrayList2.get(i3);
                        }
                        c5128a5.f19929d = (C5130b) arrayList2.get(i3 - 1);
                    }
                    arrayList.add(c5128a5);
                    i3++;
                }
                c5128a3.f19928c = m8145a2;
                i5--;
            }
        }
        while (i3 <= arrayList2.size()) {
            C5128a c5128a6 = new C5128a(c5128a3);
            if (i3 == 0) {
                c5128a6.f19927b = (C5130b) arrayList2.get(i3);
            } else {
                if (i3 != arrayList2.size()) {
                    c5128a6.f19927b = (C5130b) arrayList2.get(i3);
                }
                c5128a6.f19929d = (C5130b) arrayList2.get(i3 - 1);
            }
            arrayList.add(c5128a6);
            i3++;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return new Pair<>(arrayList4, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<C5128a> m8143c(C5128a c5128a, C5130b c5130b) {
        C5128a c5128a2;
        ArrayList arrayList = new ArrayList();
        if (c5130b.mo8177k() != AbstractC5113b.EnumC5114a.HORIZONTAL) {
            if (c5130b.mo8177k() == AbstractC5113b.EnumC5114a.VERTICAL) {
                C5128a c5128a3 = new C5128a(c5128a);
                c5128a3.f19928c = c5130b;
                arrayList.add(c5128a3);
                c5128a2 = new C5128a(c5128a);
                c5128a2.f19926a = c5130b;
            }
            return arrayList;
        }
        C5128a c5128a4 = new C5128a(c5128a);
        c5128a4.f19929d = c5130b;
        arrayList.add(c5128a4);
        c5128a2 = new C5128a(c5128a);
        c5128a2.f19927b = c5130b;
        arrayList.add(c5128a2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static List<C5128a> m8142d(C5128a c5128a, C5130b c5130b, C5130b c5130b2) {
        ArrayList arrayList = new ArrayList();
        C5128a c5128a2 = new C5128a(c5128a);
        c5128a2.f19929d = c5130b;
        c5128a2.f19928c = c5130b2;
        arrayList.add(c5128a2);
        C5128a c5128a3 = new C5128a(c5128a);
        c5128a3.f19929d = c5130b;
        c5128a3.f19926a = c5130b2;
        arrayList.add(c5128a3);
        C5128a c5128a4 = new C5128a(c5128a);
        c5128a4.f19927b = c5130b;
        c5128a4.f19928c = c5130b2;
        arrayList.add(c5128a4);
        C5128a c5128a5 = new C5128a(c5128a);
        c5128a5.f19927b = c5130b;
        c5128a5.f19926a = c5130b2;
        arrayList.add(c5128a5);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static Pair<List<C5130b>, List<C5128a>> m8141e(C5128a c5128a) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float m8189r = c5128a.m8189r();
        float m8191p = c5128a.m8191p();
        float mo8198i = c5128a.mo8198i();
        float mo8195l = c5128a.mo8195l();
        float f = m8191p / 3.0f;
        float f2 = mo8195l + f;
        PointF pointF = new PointF(mo8198i, f2);
        float f3 = m8189r / 3.0f;
        float f4 = (f3 * 2.0f) + mo8198i;
        PointF pointF2 = new PointF(f4, mo8195l);
        float f5 = (f * 2.0f) + mo8195l;
        PointF pointF3 = new PointF(m8189r + mo8198i, f5);
        float f6 = mo8198i + f3;
        PointF pointF4 = new PointF(f6, mo8195l + m8191p);
        PointF pointF5 = new PointF(f6, f2);
        PointF pointF6 = new PointF(f4, f2);
        PointF pointF7 = new PointF(f4, f5);
        PointF pointF8 = new PointF(f6, f5);
        C5130b c5130b = new C5130b(pointF, pointF6);
        C5130b c5130b2 = new C5130b(pointF2, pointF7);
        C5130b c5130b3 = new C5130b(pointF8, pointF3);
        C5130b c5130b4 = new C5130b(pointF5, pointF4);
        c5130b.m8168t(c5128a.f19926a);
        c5130b.m8169s(c5130b2);
        c5130b.mo8178j(c5128a.f19927b);
        c5130b.mo8187a(c5130b3);
        c5130b2.m8168t(c5128a.f19927b);
        c5130b2.m8169s(c5130b3);
        c5130b2.mo8178j(c5130b4);
        c5130b2.mo8187a(c5128a.f19928c);
        c5130b3.m8168t(c5130b4);
        c5130b3.m8169s(c5128a.f19928c);
        c5130b3.mo8178j(c5130b);
        c5130b3.mo8187a(c5128a.f19929d);
        c5130b4.m8168t(c5130b);
        c5130b4.m8169s(c5128a.f19929d);
        c5130b4.mo8178j(c5128a.f19926a);
        c5130b4.mo8187a(c5130b2);
        arrayList.add(c5130b);
        arrayList.add(c5130b2);
        arrayList.add(c5130b3);
        arrayList.add(c5130b4);
        C5128a c5128a2 = new C5128a(c5128a);
        c5128a2.f19928c = c5130b2;
        c5128a2.f19929d = c5130b;
        arrayList2.add(c5128a2);
        C5128a c5128a3 = new C5128a(c5128a);
        c5128a3.f19926a = c5130b2;
        c5128a3.f19929d = c5130b3;
        arrayList2.add(c5128a3);
        C5128a c5128a4 = new C5128a(c5128a);
        c5128a4.f19928c = c5130b4;
        c5128a4.f19927b = c5130b;
        arrayList2.add(c5128a4);
        C5128a c5128a5 = new C5128a(c5128a);
        c5128a5.f19927b = c5130b;
        c5128a5.f19928c = c5130b2;
        c5128a5.f19926a = c5130b4;
        c5128a5.f19929d = c5130b3;
        arrayList2.add(c5128a5);
        C5128a c5128a6 = new C5128a(c5128a);
        c5128a6.f19926a = c5130b4;
        c5128a6.f19927b = c5130b3;
        arrayList2.add(c5128a6);
        return new Pair<>(arrayList, arrayList2);
    }
}
