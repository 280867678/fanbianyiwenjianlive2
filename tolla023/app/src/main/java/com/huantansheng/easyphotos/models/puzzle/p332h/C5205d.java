package com.huantansheng.easyphotos.models.puzzle.p332h;

import android.graphics.PointF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.h.d */
/* loaded from: classes.dex */
public class C5205d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C5203b m9055a(C5201a c5201a, AbstractC5186b.EnumC5187a enumC5187a, float f) {
        C5203b c5203b;
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        AbstractC5186b.EnumC5187a enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
        if (enumC5187a == enumC5187a2) {
            pointF.x = c5201a.mo9108i();
            pointF.y = (c5201a.m9101p() * f) + c5201a.mo9105l();
            pointF2.x = c5201a.mo9104m();
            pointF2.y = (c5201a.m9101p() * f) + c5201a.mo9105l();
        } else if (enumC5187a == AbstractC5186b.EnumC5187a.VERTICAL) {
            pointF.x = (c5201a.m9099r() * f) + c5201a.mo9108i();
            pointF.y = c5201a.mo9105l();
            pointF2.x = (c5201a.m9099r() * f) + c5201a.mo9108i();
            pointF2.y = c5201a.mo9102o();
        }
        C5203b c5203b2 = new C5203b(pointF, pointF2);
        if (enumC5187a != enumC5187a2) {
            if (enumC5187a == AbstractC5186b.EnumC5187a.VERTICAL) {
                c5203b2.f20116f = c5201a.f20100b;
                c5203b2.f20117g = c5201a.f20102d;
                c5203b2.mo9097a(c5201a.f20101c);
                c5203b = c5201a.f20099a;
            }
            return c5203b2;
        }
        c5203b2.f20116f = c5201a.f20099a;
        c5203b2.f20117g = c5201a.f20101c;
        c5203b2.mo9097a(c5201a.f20102d);
        c5203b = c5201a.f20100b;
        c5203b2.mo9088j(c5203b);
        return c5203b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Pair<List<C5203b>, List<C5201a>> m9054b(C5201a c5201a, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i);
        C5201a c5201a2 = new C5201a(c5201a);
        for (int i4 = i + 1; i4 > 1; i4--) {
            C5203b m9055a = m9055a(c5201a2, AbstractC5186b.EnumC5187a.HORIZONTAL, (i4 - 1) / i4);
            arrayList2.add(m9055a);
            c5201a2.f20102d = m9055a;
        }
        ArrayList arrayList3 = new ArrayList();
        C5201a c5201a3 = new C5201a(c5201a);
        int i5 = i2 + 1;
        while (true) {
            i3 = 0;
            if (i5 > 1) {
                C5203b m9055a2 = m9055a(c5201a3, AbstractC5186b.EnumC5187a.VERTICAL, (i5 - 1) / i5);
                arrayList3.add(m9055a2);
                C5201a c5201a4 = new C5201a(c5201a3);
                c5201a4.f20099a = m9055a2;
                while (i3 <= arrayList2.size()) {
                    C5201a c5201a5 = new C5201a(c5201a4);
                    if (i3 == 0) {
                        c5201a5.f20100b = (C5203b) arrayList2.get(i3);
                    } else {
                        if (i3 != arrayList2.size()) {
                            c5201a5.f20100b = (C5203b) arrayList2.get(i3);
                        }
                        c5201a5.f20102d = (C5203b) arrayList2.get(i3 - 1);
                    }
                    arrayList.add(c5201a5);
                    i3++;
                }
                c5201a3.f20101c = m9055a2;
                i5--;
            }
        }
        while (i3 <= arrayList2.size()) {
            C5201a c5201a6 = new C5201a(c5201a3);
            if (i3 == 0) {
                c5201a6.f20100b = (C5203b) arrayList2.get(i3);
            } else {
                if (i3 != arrayList2.size()) {
                    c5201a6.f20100b = (C5203b) arrayList2.get(i3);
                }
                c5201a6.f20102d = (C5203b) arrayList2.get(i3 - 1);
            }
            arrayList.add(c5201a6);
            i3++;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return new Pair<>(arrayList4, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<C5201a> m9053c(C5201a c5201a, C5203b c5203b) {
        C5201a c5201a2;
        ArrayList arrayList = new ArrayList();
        if (c5203b.mo9087k() != AbstractC5186b.EnumC5187a.HORIZONTAL) {
            if (c5203b.mo9087k() == AbstractC5186b.EnumC5187a.VERTICAL) {
                C5201a c5201a3 = new C5201a(c5201a);
                c5201a3.f20101c = c5203b;
                arrayList.add(c5201a3);
                c5201a2 = new C5201a(c5201a);
                c5201a2.f20099a = c5203b;
            }
            return arrayList;
        }
        C5201a c5201a4 = new C5201a(c5201a);
        c5201a4.f20102d = c5203b;
        arrayList.add(c5201a4);
        c5201a2 = new C5201a(c5201a);
        c5201a2.f20100b = c5203b;
        arrayList.add(c5201a2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static List<C5201a> m9052d(C5201a c5201a, C5203b c5203b, C5203b c5203b2) {
        ArrayList arrayList = new ArrayList();
        C5201a c5201a2 = new C5201a(c5201a);
        c5201a2.f20102d = c5203b;
        c5201a2.f20101c = c5203b2;
        arrayList.add(c5201a2);
        C5201a c5201a3 = new C5201a(c5201a);
        c5201a3.f20102d = c5203b;
        c5201a3.f20099a = c5203b2;
        arrayList.add(c5201a3);
        C5201a c5201a4 = new C5201a(c5201a);
        c5201a4.f20100b = c5203b;
        c5201a4.f20101c = c5203b2;
        arrayList.add(c5201a4);
        C5201a c5201a5 = new C5201a(c5201a);
        c5201a5.f20100b = c5203b;
        c5201a5.f20099a = c5203b2;
        arrayList.add(c5201a5);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static Pair<List<C5203b>, List<C5201a>> m9051e(C5201a c5201a) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float m9099r = c5201a.m9099r();
        float m9101p = c5201a.m9101p();
        float mo9108i = c5201a.mo9108i();
        float mo9105l = c5201a.mo9105l();
        float f = m9101p / 3.0f;
        float f2 = mo9105l + f;
        PointF pointF = new PointF(mo9108i, f2);
        float f3 = m9099r / 3.0f;
        float f4 = (f3 * 2.0f) + mo9108i;
        PointF pointF2 = new PointF(f4, mo9105l);
        float f5 = (f * 2.0f) + mo9105l;
        PointF pointF3 = new PointF(m9099r + mo9108i, f5);
        float f6 = mo9108i + f3;
        PointF pointF4 = new PointF(f6, mo9105l + m9101p);
        PointF pointF5 = new PointF(f6, f2);
        PointF pointF6 = new PointF(f4, f2);
        PointF pointF7 = new PointF(f4, f5);
        PointF pointF8 = new PointF(f6, f5);
        C5203b c5203b = new C5203b(pointF, pointF6);
        C5203b c5203b2 = new C5203b(pointF2, pointF7);
        C5203b c5203b3 = new C5203b(pointF8, pointF3);
        C5203b c5203b4 = new C5203b(pointF5, pointF4);
        c5203b.m9078t(c5201a.f20099a);
        c5203b.m9079s(c5203b2);
        c5203b.mo9088j(c5201a.f20100b);
        c5203b.mo9097a(c5203b3);
        c5203b2.m9078t(c5201a.f20100b);
        c5203b2.m9079s(c5203b3);
        c5203b2.mo9088j(c5203b4);
        c5203b2.mo9097a(c5201a.f20101c);
        c5203b3.m9078t(c5203b4);
        c5203b3.m9079s(c5201a.f20101c);
        c5203b3.mo9088j(c5203b);
        c5203b3.mo9097a(c5201a.f20102d);
        c5203b4.m9078t(c5203b);
        c5203b4.m9079s(c5201a.f20102d);
        c5203b4.mo9088j(c5201a.f20099a);
        c5203b4.mo9097a(c5203b2);
        arrayList.add(c5203b);
        arrayList.add(c5203b2);
        arrayList.add(c5203b3);
        arrayList.add(c5203b4);
        C5201a c5201a2 = new C5201a(c5201a);
        c5201a2.f20101c = c5203b2;
        c5201a2.f20102d = c5203b;
        arrayList2.add(c5201a2);
        C5201a c5201a3 = new C5201a(c5201a);
        c5201a3.f20099a = c5203b2;
        c5201a3.f20102d = c5203b3;
        arrayList2.add(c5201a3);
        C5201a c5201a4 = new C5201a(c5201a);
        c5201a4.f20101c = c5203b4;
        c5201a4.f20100b = c5203b;
        arrayList2.add(c5201a4);
        C5201a c5201a5 = new C5201a(c5201a);
        c5201a5.f20100b = c5203b;
        c5201a5.f20101c = c5203b2;
        c5201a5.f20099a = c5203b4;
        c5201a5.f20102d = c5203b3;
        arrayList2.add(c5201a5);
        C5201a c5201a6 = new C5201a(c5201a);
        c5201a6.f20099a = c5203b4;
        c5201a6.f20100b = c5203b3;
        arrayList2.add(c5201a6);
        return new Pair<>(arrayList, arrayList2);
    }
}
