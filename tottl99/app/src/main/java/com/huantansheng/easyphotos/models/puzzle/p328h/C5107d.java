package com.huantansheng.easyphotos.models.puzzle.p328h;

import android.graphics.PointF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.d */
/* loaded from: classes.dex */
public class C5107d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C5105b m23048a(C5103a c5103a, AbstractC5088b.EnumC5089a enumC5089a, float f) {
        C5105b c5105b;
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        AbstractC5088b.EnumC5089a enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
        if (enumC5089a == enumC5089a2) {
            pointF.x = c5103a.mo18548i();
            pointF.y = (c5103a.mo18629p() * f) + c5103a.mo18551l();
            pointF2.x = c5103a.mo18552m();
            pointF2.y = (c5103a.mo18629p() * f) + c5103a.mo18551l();
        } else if (enumC5089a == AbstractC5088b.EnumC5089a.VERTICAL) {
            pointF.x = (c5103a.mo18631r() * f) + c5103a.mo18548i();
            pointF.y = c5103a.mo18551l();
            pointF2.x = (c5103a.mo18631r() * f) + c5103a.mo18548i();
            pointF2.y = c5103a.mo18554o();
        }
        C5105b c5105b2 = new C5105b(pointF, pointF2);
        if (enumC5089a != enumC5089a2) {
            if (enumC5089a == AbstractC5088b.EnumC5089a.VERTICAL) {
                c5105b2.f19930f = c5103a.f19914b;
                c5105b2.f19931g = c5103a.f19916d;
                c5105b2.mo18555a(c5103a.f19915c);
                c5105b = c5103a.f19913a;
            }
            return c5105b2;
        }
        c5105b2.f19930f = c5103a.f19913a;
        c5105b2.f19931g = c5103a.f19915c;
        c5105b2.mo18555a(c5103a.f19916d);
        c5105b = c5103a.f19914b;
        c5105b2.mo18564j(c5105b);
        return c5105b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Pair<List<C5105b>, List<C5103a>> m23049b(C5103a c5103a, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i);
        C5103a c5103a2 = new C5103a(c5103a);
        for (int i4 = i + 1; i4 > 1; i4--) {
            C5105b m23048a = m23048a(c5103a2, AbstractC5088b.EnumC5089a.HORIZONTAL, (i4 - 1) / i4);
            arrayList2.add(m23048a);
            c5103a2.f19916d = m23048a;
        }
        ArrayList arrayList3 = new ArrayList();
        C5103a c5103a3 = new C5103a(c5103a);
        int i5 = i2 + 1;
        while (true) {
            i3 = 0;
            if (i5 > 1) {
                C5105b m23048a2 = m23048a(c5103a3, AbstractC5088b.EnumC5089a.VERTICAL, (i5 - 1) / i5);
                arrayList3.add(m23048a2);
                C5103a c5103a4 = new C5103a(c5103a3);
                c5103a4.f19913a = m23048a2;
                while (i3 <= arrayList2.size()) {
                    C5103a c5103a5 = new C5103a(c5103a4);
                    if (i3 == 0) {
                        c5103a5.f19914b = (C5105b) arrayList2.get(i3);
                    } else {
                        if (i3 != arrayList2.size()) {
                            c5103a5.f19914b = (C5105b) arrayList2.get(i3);
                        }
                        c5103a5.f19916d = (C5105b) arrayList2.get(i3 - 1);
                    }
                    arrayList.add(c5103a5);
                    i3++;
                }
                c5103a3.f19915c = m23048a2;
                i5--;
            }
        }
        while (i3 <= arrayList2.size()) {
            C5103a c5103a6 = new C5103a(c5103a3);
            if (i3 == 0) {
                c5103a6.f19914b = (C5105b) arrayList2.get(i3);
            } else {
                if (i3 != arrayList2.size()) {
                    c5103a6.f19914b = (C5105b) arrayList2.get(i3);
                }
                c5103a6.f19916d = (C5105b) arrayList2.get(i3 - 1);
            }
            arrayList.add(c5103a6);
            i3++;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return new Pair<>(arrayList4, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<C5103a> m23050c(C5103a c5103a, C5105b c5105b) {
        C5103a c5103a2;
        ArrayList arrayList = new ArrayList();
        if (c5105b.mo18565k() != AbstractC5088b.EnumC5089a.HORIZONTAL) {
            if (c5105b.mo18565k() == AbstractC5088b.EnumC5089a.VERTICAL) {
                C5103a c5103a3 = new C5103a(c5103a);
                c5103a3.f19915c = c5105b;
                arrayList.add(c5103a3);
                c5103a2 = new C5103a(c5103a);
                c5103a2.f19913a = c5105b;
            }
            return arrayList;
        }
        C5103a c5103a4 = new C5103a(c5103a);
        c5103a4.f19916d = c5105b;
        arrayList.add(c5103a4);
        c5103a2 = new C5103a(c5103a);
        c5103a2.f19914b = c5105b;
        arrayList.add(c5103a2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static List<C5103a> m23051d(C5103a c5103a, C5105b c5105b, C5105b c5105b2) {
        ArrayList arrayList = new ArrayList();
        C5103a c5103a2 = new C5103a(c5103a);
        c5103a2.f19916d = c5105b;
        c5103a2.f19915c = c5105b2;
        arrayList.add(c5103a2);
        C5103a c5103a3 = new C5103a(c5103a);
        c5103a3.f19916d = c5105b;
        c5103a3.f19913a = c5105b2;
        arrayList.add(c5103a3);
        C5103a c5103a4 = new C5103a(c5103a);
        c5103a4.f19914b = c5105b;
        c5103a4.f19915c = c5105b2;
        arrayList.add(c5103a4);
        C5103a c5103a5 = new C5103a(c5103a);
        c5103a5.f19914b = c5105b;
        c5103a5.f19913a = c5105b2;
        arrayList.add(c5103a5);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static Pair<List<C5105b>, List<C5103a>> m23052e(C5103a c5103a) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float mo18631r = c5103a.mo18631r();
        float mo18629p = c5103a.mo18629p();
        float mo18548i = c5103a.mo18548i();
        float mo18551l = c5103a.mo18551l();
        float f = mo18629p / 3.0f;
        float f2 = mo18551l + f;
        PointF pointF = new PointF(mo18548i, f2);
        float f3 = mo18631r / 3.0f;
        float f4 = (f3 * 2.0f) + mo18548i;
        PointF pointF2 = new PointF(f4, mo18551l);
        float f5 = (f * 2.0f) + mo18551l;
        PointF pointF3 = new PointF(mo18631r + mo18548i, f5);
        float f6 = mo18548i + f3;
        PointF pointF4 = new PointF(f6, mo18551l + mo18629p);
        PointF pointF5 = new PointF(f6, f2);
        PointF pointF6 = new PointF(f4, f2);
        PointF pointF7 = new PointF(f4, f5);
        PointF pointF8 = new PointF(f6, f5);
        C5105b c5105b = new C5105b(pointF, pointF6);
        C5105b c5105b2 = new C5105b(pointF2, pointF7);
        C5105b c5105b3 = new C5105b(pointF8, pointF3);
        C5105b c5105b4 = new C5105b(pointF5, pointF4);
        c5105b.mo18636t(c5103a.f19913a);
        c5105b.mo18635s(c5105b2);
        c5105b.mo18564j(c5103a.f19914b);
        c5105b.mo18555a(c5105b3);
        c5105b2.mo18636t(c5103a.f19914b);
        c5105b2.mo18635s(c5105b3);
        c5105b2.mo18564j(c5105b4);
        c5105b2.mo18555a(c5103a.f19915c);
        c5105b3.mo18636t(c5105b4);
        c5105b3.mo18635s(c5103a.f19915c);
        c5105b3.mo18564j(c5105b);
        c5105b3.mo18555a(c5103a.f19916d);
        c5105b4.mo18636t(c5105b);
        c5105b4.mo18635s(c5103a.f19916d);
        c5105b4.mo18564j(c5103a.f19913a);
        c5105b4.mo18555a(c5105b2);
        arrayList.add(c5105b);
        arrayList.add(c5105b2);
        arrayList.add(c5105b3);
        arrayList.add(c5105b4);
        C5103a c5103a2 = new C5103a(c5103a);
        c5103a2.f19915c = c5105b2;
        c5103a2.f19916d = c5105b;
        arrayList2.add(c5103a2);
        C5103a c5103a3 = new C5103a(c5103a);
        c5103a3.f19913a = c5105b2;
        c5103a3.f19916d = c5105b3;
        arrayList2.add(c5103a3);
        C5103a c5103a4 = new C5103a(c5103a);
        c5103a4.f19915c = c5105b4;
        c5103a4.f19914b = c5105b;
        arrayList2.add(c5103a4);
        C5103a c5103a5 = new C5103a(c5103a);
        c5103a5.f19914b = c5105b;
        c5103a5.f19915c = c5105b2;
        c5103a5.f19913a = c5105b4;
        c5103a5.f19916d = c5105b3;
        arrayList2.add(c5103a5);
        C5103a c5103a6 = new C5103a(c5103a);
        c5103a6.f19913a = c5105b4;
        c5103a6.f19914b = c5105b3;
        arrayList2.add(c5103a6);
        return new Pair<>(arrayList, arrayList2);
    }
}
