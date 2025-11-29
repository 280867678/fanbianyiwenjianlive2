package com.huantansheng.easyphotos.models.puzzle.p331g;

import android.graphics.PointF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.e */
/* loaded from: classes.dex */
public class C5200e {

    /* renamed from: a */
    private static final PointF f20087a = new PointF();

    /* renamed from: b */
    private static final PointF f20088b = new PointF();

    /* renamed from: c */
    private static final PointF f20089c = new PointF();

    /* renamed from: d */
    private static final PointF f20090d = new PointF();

    /* renamed from: e */
    private static final PointF f20091e = new PointF();

    /* renamed from: f */
    private static final PointF f20092f = new PointF();

    /* renamed from: g */
    private static final PointF f20093g = new PointF();

    /* renamed from: h */
    private static final PointF f20094h = new PointF();

    /* renamed from: i */
    private static final PointF f20095i = new PointF();

    /* renamed from: j */
    private static final PointF f20096j = new PointF();

    /* renamed from: k */
    private static final PointF f20097k = new PointF();

    /* renamed from: l */
    private static final PointF f20098l = new PointF();

    /* renamed from: a */
    static float m9132a(C5198c c5198c) {
        if (m9119n(c5198c)) {
            return 0.0f;
        }
        if (m9117p(c5198c)) {
            return Float.POSITIVE_INFINITY;
        }
        C5195a c5195a = c5198c.f20068a;
        float f = ((PointF) c5195a).y;
        C5195a c5195a2 = c5198c.f20069b;
        return (f - ((PointF) c5195a2).y) / (((PointF) c5195a).x - ((PointF) c5195a2).x);
    }

    /* renamed from: b */
    private static float m9131b(C5198c c5198c) {
        if (m9119n(c5198c)) {
            return ((PointF) c5198c.f20068a).y;
        }
        if (m9117p(c5198c)) {
            return Float.POSITIVE_INFINITY;
        }
        float m9132a = m9132a(c5198c);
        C5195a c5195a = c5198c.f20068a;
        return ((PointF) c5195a).y - (m9132a * ((PointF) c5195a).x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m9130c(C5196b c5196b, float f, float f2) {
        PointF pointF = f20091e;
        C5195a c5195a = c5196b.f20057g;
        float f3 = ((PointF) c5195a).x;
        C5195a c5195a2 = c5196b.f20055e;
        pointF.x = f3 - ((PointF) c5195a2).x;
        pointF.y = ((PointF) c5195a).y - ((PointF) c5195a2).y;
        PointF pointF2 = f20092f;
        pointF2.x = f - ((PointF) c5195a2).x;
        pointF2.y = f2 - ((PointF) c5195a2).y;
        PointF pointF3 = f20093g;
        C5195a c5195a3 = c5196b.f20058h;
        pointF3.x = ((PointF) c5195a3).x - ((PointF) c5195a).x;
        pointF3.y = ((PointF) c5195a3).y - ((PointF) c5195a).y;
        PointF pointF4 = f20094h;
        pointF4.x = f - ((PointF) c5195a).x;
        pointF4.y = f2 - ((PointF) c5195a).y;
        PointF pointF5 = f20095i;
        C5195a c5195a4 = c5196b.f20056f;
        pointF5.x = ((PointF) c5195a4).x - ((PointF) c5195a3).x;
        pointF5.y = ((PointF) c5195a4).y - ((PointF) c5195a3).y;
        PointF pointF6 = f20096j;
        pointF6.x = f - ((PointF) c5195a3).x;
        pointF6.y = f2 - ((PointF) c5195a3).y;
        PointF pointF7 = f20097k;
        pointF7.x = ((PointF) c5195a2).x - ((PointF) c5195a4).x;
        pointF7.y = ((PointF) c5195a2).y - ((PointF) c5195a4).y;
        PointF pointF8 = f20098l;
        pointF8.x = f - ((PointF) c5195a4).x;
        pointF8.y = f2 - ((PointF) c5195a4).y;
        return m9127f(pointF, pointF2) > 0.0f && m9127f(pointF3, pointF4) > 0.0f && m9127f(pointF5, pointF6) > 0.0f && m9127f(pointF7, pointF8) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m9129d(C5198c c5198c, float f, float f2, float f3) {
        C5195a c5195a = c5198c.f20068a;
        C5195a c5195a2 = c5198c.f20069b;
        if (c5198c.f20072e == AbstractC5186b.EnumC5187a.VERTICAL) {
            PointF pointF = f20087a;
            pointF.x = ((PointF) c5195a).x - f3;
            pointF.y = ((PointF) c5195a).y;
            PointF pointF2 = f20088b;
            pointF2.x = ((PointF) c5195a).x + f3;
            pointF2.y = ((PointF) c5195a).y;
            PointF pointF3 = f20089c;
            pointF3.x = ((PointF) c5195a2).x + f3;
            pointF3.y = ((PointF) c5195a2).y;
            PointF pointF4 = f20090d;
            pointF4.x = ((PointF) c5195a2).x - f3;
            pointF4.y = ((PointF) c5195a2).y;
        } else {
            PointF pointF5 = f20087a;
            pointF5.x = ((PointF) c5195a).x;
            pointF5.y = ((PointF) c5195a).y - f3;
            PointF pointF6 = f20088b;
            pointF6.x = ((PointF) c5195a2).x;
            pointF6.y = ((PointF) c5195a2).y - f3;
            PointF pointF7 = f20089c;
            pointF7.x = ((PointF) c5195a2).x;
            pointF7.y = ((PointF) c5195a2).y + f3;
            PointF pointF8 = f20090d;
            pointF8.x = ((PointF) c5195a).x;
            pointF8.y = ((PointF) c5195a).y + f3;
        }
        PointF pointF9 = f20091e;
        PointF pointF10 = f20088b;
        float f4 = pointF10.x;
        PointF pointF11 = f20087a;
        pointF9.x = f4 - pointF11.x;
        pointF9.y = pointF10.y - pointF11.y;
        PointF pointF12 = f20092f;
        pointF12.x = f - pointF11.x;
        pointF12.y = f2 - pointF11.y;
        PointF pointF13 = f20093g;
        PointF pointF14 = f20089c;
        pointF13.x = pointF14.x - pointF10.x;
        pointF13.y = pointF14.y - pointF10.y;
        PointF pointF15 = f20094h;
        pointF15.x = f - pointF10.x;
        pointF15.y = f2 - pointF10.y;
        PointF pointF16 = f20095i;
        PointF pointF17 = f20090d;
        pointF16.x = pointF17.x - pointF14.x;
        pointF16.y = pointF17.y - pointF14.y;
        PointF pointF18 = f20096j;
        pointF18.x = f - pointF14.x;
        pointF18.y = f2 - pointF14.y;
        PointF pointF19 = f20097k;
        pointF19.x = pointF11.x - pointF17.x;
        pointF19.y = pointF11.y - pointF17.y;
        PointF pointF20 = f20098l;
        pointF20.x = f - pointF17.x;
        pointF20.y = f2 - pointF17.y;
        return m9127f(pointF9, pointF12) > 0.0f && m9127f(pointF13, pointF15) > 0.0f && m9127f(pointF16, pointF18) > 0.0f && m9127f(pointF19, pointF20) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C5198c m9128e(C5196b c5196b, AbstractC5186b.EnumC5187a enumC5187a, float f, float f2) {
        C5198c c5198c;
        C5198c c5198c2 = new C5198c(enumC5187a);
        AbstractC5186b.EnumC5187a enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
        if (enumC5187a == enumC5187a2) {
            C5195a c5195a = c5196b.f20055e;
            C5195a c5195a2 = c5196b.f20056f;
            AbstractC5186b.EnumC5187a enumC5187a3 = AbstractC5186b.EnumC5187a.VERTICAL;
            c5198c2.f20068a = m9122k(c5195a, c5195a2, enumC5187a3, f);
            c5198c2.f20069b = m9122k(c5196b.f20057g, c5196b.f20058h, enumC5187a3, f2);
            c5198c2.f20073f = c5196b.f20051a;
            c5198c2.f20074g = c5196b.f20053c;
            c5198c2.f20075h = c5196b.f20054d;
            c5198c = c5196b.f20052b;
        } else {
            c5198c2.f20068a = m9122k(c5196b.f20055e, c5196b.f20057g, enumC5187a2, f);
            c5198c2.f20069b = m9122k(c5196b.f20056f, c5196b.f20058h, enumC5187a2, f2);
            c5198c2.f20073f = c5196b.f20052b;
            c5198c2.f20074g = c5196b.f20054d;
            c5198c2.f20075h = c5196b.f20053c;
            c5198c = c5196b.f20051a;
        }
        c5198c2.f20076i = c5198c;
        return c5198c2;
    }

    /* renamed from: f */
    private static float m9127f(PointF pointF, PointF pointF2) {
        return (pointF.x * pointF2.y) - (pointF2.x * pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static List<C5196b> m9126g(C5196b c5196b, C5198c c5198c, C5198c c5198c2) {
        ArrayList arrayList = new ArrayList();
        C5195a c5195a = new C5195a(c5198c, c5198c2);
        m9120m(c5195a, c5198c, c5198c2);
        C5196b c5196b2 = new C5196b(c5196b);
        c5196b2.f20054d = c5198c;
        c5196b2.f20053c = c5198c2;
        c5196b2.f20057g = c5198c2.f20068a;
        c5196b2.f20058h = c5195a;
        c5196b2.f20056f = c5198c.f20068a;
        arrayList.add(c5196b2);
        C5196b c5196b3 = new C5196b(c5196b);
        c5196b3.f20054d = c5198c;
        c5196b3.f20051a = c5198c2;
        c5196b3.f20055e = c5198c2.f20068a;
        c5196b3.f20058h = c5198c.f20069b;
        c5196b3.f20056f = c5195a;
        arrayList.add(c5196b3);
        C5196b c5196b4 = new C5196b(c5196b);
        c5196b4.f20052b = c5198c;
        c5196b4.f20053c = c5198c2;
        c5196b4.f20055e = c5198c.f20068a;
        c5196b4.f20057g = c5195a;
        c5196b4.f20058h = c5198c2.f20069b;
        arrayList.add(c5196b4);
        C5196b c5196b5 = new C5196b(c5196b);
        c5196b5.f20052b = c5198c;
        c5196b5.f20051a = c5198c2;
        c5196b5.f20055e = c5195a;
        c5196b5.f20057g = c5198c.f20069b;
        c5196b5.f20056f = c5198c2.f20069b;
        arrayList.add(c5196b5);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static Pair<List<C5198c>, List<C5196b>> m9125h(C5196b c5196b, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i);
        C5196b c5196b2 = new C5196b(c5196b);
        for (int i4 = i + 1; i4 > 1; i4--) {
            float f = (i4 - 1) / i4;
            C5198c m9128e = m9128e(c5196b2, AbstractC5186b.EnumC5187a.HORIZONTAL, f - 0.025f, f + 0.025f);
            arrayList2.add(m9128e);
            c5196b2.f20054d = m9128e;
            c5196b2.f20056f = m9128e.f20068a;
            c5196b2.f20058h = m9128e.f20069b;
        }
        ArrayList arrayList3 = new ArrayList();
        C5196b c5196b3 = new C5196b(c5196b);
        int i5 = i2 + 1;
        while (true) {
            i3 = 0;
            if (i5 > 1) {
                float f2 = (i5 - 1) / i5;
                C5198c m9128e2 = m9128e(c5196b3, AbstractC5186b.EnumC5187a.VERTICAL, f2 + 0.025f, f2 - 0.025f);
                arrayList3.add(m9128e2);
                C5196b c5196b4 = new C5196b(c5196b3);
                c5196b4.f20051a = m9128e2;
                c5196b4.f20055e = m9128e2.f20068a;
                c5196b4.f20056f = m9128e2.f20069b;
                while (i3 <= arrayList2.size()) {
                    C5196b c5196b5 = new C5196b(c5196b4);
                    if (i3 == 0) {
                        c5196b5.f20052b = (C5198c) arrayList2.get(i3);
                    } else if (i3 == arrayList2.size()) {
                        c5196b5.f20054d = (C5198c) arrayList2.get(i3 - 1);
                        C5195a c5195a = new C5195a(c5196b5.f20054d, c5196b5.f20051a);
                        m9120m(c5195a, c5196b5.f20054d, c5196b5.f20051a);
                        C5195a c5195a2 = new C5195a(c5196b5.f20054d, c5196b5.f20053c);
                        m9120m(c5195a2, c5196b5.f20054d, c5196b5.f20053c);
                        c5196b5.f20056f = c5195a;
                        c5196b5.f20058h = c5195a2;
                    } else {
                        c5196b5.f20052b = (C5198c) arrayList2.get(i3);
                        c5196b5.f20054d = (C5198c) arrayList2.get(i3 - 1);
                    }
                    C5195a c5195a3 = new C5195a(c5196b5.f20052b, c5196b5.f20051a);
                    m9120m(c5195a3, c5196b5.f20052b, c5196b5.f20051a);
                    C5195a c5195a4 = new C5195a(c5196b5.f20052b, c5196b5.f20053c);
                    m9120m(c5195a4, c5196b5.f20052b, c5196b5.f20053c);
                    c5196b5.f20055e = c5195a3;
                    c5196b5.f20057g = c5195a4;
                    arrayList.add(c5196b5);
                    i3++;
                }
                c5196b3.f20053c = m9128e2;
                c5196b3.f20057g = m9128e2.f20068a;
                c5196b3.f20058h = m9128e2.f20069b;
                i5--;
            }
        }
        while (i3 <= arrayList2.size()) {
            C5196b c5196b6 = new C5196b(c5196b3);
            if (i3 == 0) {
                c5196b6.f20052b = (C5198c) arrayList2.get(i3);
            } else if (i3 == arrayList2.size()) {
                c5196b6.f20054d = (C5198c) arrayList2.get(i3 - 1);
                C5195a c5195a5 = new C5195a(c5196b6.f20054d, c5196b6.f20051a);
                m9120m(c5195a5, c5196b6.f20054d, c5196b6.f20051a);
                C5195a c5195a6 = new C5195a(c5196b6.f20054d, c5196b6.f20053c);
                m9120m(c5195a6, c5196b6.f20054d, c5196b6.f20053c);
                c5196b6.f20056f = c5195a5;
                c5196b6.f20058h = c5195a6;
            } else {
                c5196b6.f20052b = (C5198c) arrayList2.get(i3);
                c5196b6.f20054d = (C5198c) arrayList2.get(i3 - 1);
            }
            C5195a c5195a7 = new C5195a(c5196b6.f20052b, c5196b6.f20051a);
            m9120m(c5195a7, c5196b6.f20052b, c5196b6.f20051a);
            C5195a c5195a8 = new C5195a(c5196b6.f20052b, c5196b6.f20053c);
            m9120m(c5195a8, c5196b6.f20052b, c5196b6.f20053c);
            c5196b6.f20055e = c5195a7;
            c5196b6.f20057g = c5195a8;
            arrayList.add(c5196b6);
            i3++;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return new Pair<>(arrayList4, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static List<C5196b> m9124i(C5196b c5196b, C5198c c5198c) {
        ArrayList arrayList = new ArrayList();
        C5196b c5196b2 = new C5196b(c5196b);
        C5196b c5196b3 = new C5196b(c5196b);
        if (c5198c.f20072e == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            c5196b2.f20054d = c5198c;
            C5195a c5195a = c5198c.f20068a;
            c5196b2.f20056f = c5195a;
            C5195a c5195a2 = c5198c.f20069b;
            c5196b2.f20058h = c5195a2;
            c5196b3.f20052b = c5198c;
            c5196b3.f20055e = c5195a;
            c5196b3.f20057g = c5195a2;
        } else {
            c5196b2.f20053c = c5198c;
            C5195a c5195a3 = c5198c.f20068a;
            c5196b2.f20057g = c5195a3;
            C5195a c5195a4 = c5198c.f20069b;
            c5196b2.f20058h = c5195a4;
            c5196b3.f20051a = c5198c;
            c5196b3.f20055e = c5195a3;
            c5196b3.f20056f = c5195a4;
        }
        arrayList.add(c5196b2);
        arrayList.add(c5196b3);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static float m9123j(PointF pointF, PointF pointF2) {
        return (float) Math.sqrt(Math.pow(pointF2.x - pointF.x, 2.0d) + Math.pow(pointF2.y - pointF.y, 2.0d));
    }

    /* renamed from: k */
    private static C5195a m9122k(PointF pointF, PointF pointF2, AbstractC5186b.EnumC5187a enumC5187a, float f) {
        C5195a c5195a = new C5195a();
        m9121l(c5195a, pointF, pointF2, enumC5187a, f);
        return c5195a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static void m9121l(PointF pointF, PointF pointF2, PointF pointF3, AbstractC5186b.EnumC5187a enumC5187a, float f) {
        float abs = Math.abs(pointF2.y - pointF3.y);
        float abs2 = Math.abs(pointF2.x - pointF3.x);
        float max = Math.max(pointF2.y, pointF3.y);
        float min = Math.min(pointF2.y, pointF3.y);
        float max2 = Math.max(pointF2.x, pointF3.x);
        float min2 = Math.min(pointF2.x, pointF3.x);
        if (enumC5187a == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            pointF.x = min2 + (abs2 * f);
            float f2 = f * abs;
            if (pointF2.y < pointF3.y) {
                pointF.y = min + f2;
                return;
            } else {
                pointF.y = max - f2;
                return;
            }
        }
        pointF.y = min + (abs * f);
        float f3 = f * abs2;
        if (pointF2.x < pointF3.x) {
            pointF.x = min2 + f3;
        } else {
            pointF.x = max2 - f3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public static void m9120m(C5195a c5195a, C5198c c5198c, C5198c c5198c2) {
        c5195a.f20049a = c5198c;
        c5195a.f20050b = c5198c2;
        if (m9118o(c5198c, c5198c2)) {
            c5195a.set(0.0f, 0.0f);
        } else if (m9119n(c5198c) && m9117p(c5198c2)) {
            c5195a.set(((PointF) c5198c2.f20068a).x, ((PointF) c5198c.f20068a).y);
        } else if (m9117p(c5198c) && m9119n(c5198c2)) {
            c5195a.set(((PointF) c5198c.f20068a).x, ((PointF) c5198c2.f20068a).y);
        } else if (m9119n(c5198c) && !m9117p(c5198c2)) {
            float m9132a = m9132a(c5198c2);
            float m9131b = m9131b(c5198c2);
            float f = ((PointF) c5198c.f20068a).y;
            ((PointF) c5195a).y = f;
            ((PointF) c5195a).x = (f - m9131b) / m9132a;
        } else if (m9117p(c5198c) && !m9119n(c5198c2)) {
            float m9132a2 = m9132a(c5198c2);
            float m9131b2 = m9131b(c5198c2);
            float f2 = ((PointF) c5198c.f20068a).x;
            ((PointF) c5195a).x = f2;
            ((PointF) c5195a).y = (m9132a2 * f2) + m9131b2;
        } else if (m9119n(c5198c2) && !m9117p(c5198c)) {
            float m9132a3 = m9132a(c5198c);
            float m9131b3 = m9131b(c5198c);
            float f3 = ((PointF) c5198c2.f20068a).y;
            ((PointF) c5195a).y = f3;
            ((PointF) c5195a).x = (f3 - m9131b3) / m9132a3;
        } else if (m9117p(c5198c2) && !m9119n(c5198c)) {
            float m9132a4 = m9132a(c5198c);
            float m9131b4 = m9131b(c5198c);
            float f4 = ((PointF) c5198c2.f20068a).x;
            ((PointF) c5195a).x = f4;
            ((PointF) c5195a).y = (m9132a4 * f4) + m9131b4;
        } else {
            float m9132a5 = m9132a(c5198c);
            float m9131b5 = m9131b(c5198c);
            float m9131b6 = (m9131b(c5198c2) - m9131b5) / (m9132a5 - m9132a(c5198c2));
            ((PointF) c5195a).x = m9131b6;
            ((PointF) c5195a).y = (m9131b6 * m9132a5) + m9131b5;
        }
    }

    /* renamed from: n */
    private static boolean m9119n(C5198c c5198c) {
        return ((PointF) c5198c.f20068a).y == ((PointF) c5198c.f20069b).y;
    }

    /* renamed from: o */
    private static boolean m9118o(C5198c c5198c, C5198c c5198c2) {
        return m9132a(c5198c) == m9132a(c5198c2);
    }

    /* renamed from: p */
    private static boolean m9117p(C5198c c5198c) {
        return ((PointF) c5198c.f20068a).x == ((PointF) c5198c.f20069b).x;
    }
}
