package com.huantansheng.easyphotos.models.puzzle.p326g;

import android.graphics.PointF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.e */
/* loaded from: classes.dex */
public class C5127e {

    /* renamed from: a */
    private static final PointF f19914a = new PointF();

    /* renamed from: b */
    private static final PointF f19915b = new PointF();

    /* renamed from: c */
    private static final PointF f19916c = new PointF();

    /* renamed from: d */
    private static final PointF f19917d = new PointF();

    /* renamed from: e */
    private static final PointF f19918e = new PointF();

    /* renamed from: f */
    private static final PointF f19919f = new PointF();

    /* renamed from: g */
    private static final PointF f19920g = new PointF();

    /* renamed from: h */
    private static final PointF f19921h = new PointF();

    /* renamed from: i */
    private static final PointF f19922i = new PointF();

    /* renamed from: j */
    private static final PointF f19923j = new PointF();

    /* renamed from: k */
    private static final PointF f19924k = new PointF();

    /* renamed from: l */
    private static final PointF f19925l = new PointF();

    /* renamed from: a */
    static float m8222a(C5125c c5125c) {
        if (m8209n(c5125c)) {
            return 0.0f;
        }
        if (m8207p(c5125c)) {
            return Float.POSITIVE_INFINITY;
        }
        C5122a c5122a = c5125c.f19895a;
        float f = ((PointF) c5122a).y;
        C5122a c5122a2 = c5125c.f19896b;
        return (f - ((PointF) c5122a2).y) / (((PointF) c5122a).x - ((PointF) c5122a2).x);
    }

    /* renamed from: b */
    private static float m8221b(C5125c c5125c) {
        if (m8209n(c5125c)) {
            return ((PointF) c5125c.f19895a).y;
        }
        if (m8207p(c5125c)) {
            return Float.POSITIVE_INFINITY;
        }
        float m8222a = m8222a(c5125c);
        C5122a c5122a = c5125c.f19895a;
        return ((PointF) c5122a).y - (m8222a * ((PointF) c5122a).x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m8220c(C5123b c5123b, float f, float f2) {
        PointF pointF = f19918e;
        C5122a c5122a = c5123b.f19884g;
        float f3 = ((PointF) c5122a).x;
        C5122a c5122a2 = c5123b.f19882e;
        pointF.x = f3 - ((PointF) c5122a2).x;
        pointF.y = ((PointF) c5122a).y - ((PointF) c5122a2).y;
        PointF pointF2 = f19919f;
        pointF2.x = f - ((PointF) c5122a2).x;
        pointF2.y = f2 - ((PointF) c5122a2).y;
        PointF pointF3 = f19920g;
        C5122a c5122a3 = c5123b.f19885h;
        pointF3.x = ((PointF) c5122a3).x - ((PointF) c5122a).x;
        pointF3.y = ((PointF) c5122a3).y - ((PointF) c5122a).y;
        PointF pointF4 = f19921h;
        pointF4.x = f - ((PointF) c5122a).x;
        pointF4.y = f2 - ((PointF) c5122a).y;
        PointF pointF5 = f19922i;
        C5122a c5122a4 = c5123b.f19883f;
        pointF5.x = ((PointF) c5122a4).x - ((PointF) c5122a3).x;
        pointF5.y = ((PointF) c5122a4).y - ((PointF) c5122a3).y;
        PointF pointF6 = f19923j;
        pointF6.x = f - ((PointF) c5122a3).x;
        pointF6.y = f2 - ((PointF) c5122a3).y;
        PointF pointF7 = f19924k;
        pointF7.x = ((PointF) c5122a2).x - ((PointF) c5122a4).x;
        pointF7.y = ((PointF) c5122a2).y - ((PointF) c5122a4).y;
        PointF pointF8 = f19925l;
        pointF8.x = f - ((PointF) c5122a4).x;
        pointF8.y = f2 - ((PointF) c5122a4).y;
        return m8217f(pointF, pointF2) > 0.0f && m8217f(pointF3, pointF4) > 0.0f && m8217f(pointF5, pointF6) > 0.0f && m8217f(pointF7, pointF8) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m8219d(C5125c c5125c, float f, float f2, float f3) {
        C5122a c5122a = c5125c.f19895a;
        C5122a c5122a2 = c5125c.f19896b;
        if (c5125c.f19899e == AbstractC5113b.EnumC5114a.VERTICAL) {
            PointF pointF = f19914a;
            pointF.x = ((PointF) c5122a).x - f3;
            pointF.y = ((PointF) c5122a).y;
            PointF pointF2 = f19915b;
            pointF2.x = ((PointF) c5122a).x + f3;
            pointF2.y = ((PointF) c5122a).y;
            PointF pointF3 = f19916c;
            pointF3.x = ((PointF) c5122a2).x + f3;
            pointF3.y = ((PointF) c5122a2).y;
            PointF pointF4 = f19917d;
            pointF4.x = ((PointF) c5122a2).x - f3;
            pointF4.y = ((PointF) c5122a2).y;
        } else {
            PointF pointF5 = f19914a;
            pointF5.x = ((PointF) c5122a).x;
            pointF5.y = ((PointF) c5122a).y - f3;
            PointF pointF6 = f19915b;
            pointF6.x = ((PointF) c5122a2).x;
            pointF6.y = ((PointF) c5122a2).y - f3;
            PointF pointF7 = f19916c;
            pointF7.x = ((PointF) c5122a2).x;
            pointF7.y = ((PointF) c5122a2).y + f3;
            PointF pointF8 = f19917d;
            pointF8.x = ((PointF) c5122a).x;
            pointF8.y = ((PointF) c5122a).y + f3;
        }
        PointF pointF9 = f19918e;
        PointF pointF10 = f19915b;
        float f4 = pointF10.x;
        PointF pointF11 = f19914a;
        pointF9.x = f4 - pointF11.x;
        pointF9.y = pointF10.y - pointF11.y;
        PointF pointF12 = f19919f;
        pointF12.x = f - pointF11.x;
        pointF12.y = f2 - pointF11.y;
        PointF pointF13 = f19920g;
        PointF pointF14 = f19916c;
        pointF13.x = pointF14.x - pointF10.x;
        pointF13.y = pointF14.y - pointF10.y;
        PointF pointF15 = f19921h;
        pointF15.x = f - pointF10.x;
        pointF15.y = f2 - pointF10.y;
        PointF pointF16 = f19922i;
        PointF pointF17 = f19917d;
        pointF16.x = pointF17.x - pointF14.x;
        pointF16.y = pointF17.y - pointF14.y;
        PointF pointF18 = f19923j;
        pointF18.x = f - pointF14.x;
        pointF18.y = f2 - pointF14.y;
        PointF pointF19 = f19924k;
        pointF19.x = pointF11.x - pointF17.x;
        pointF19.y = pointF11.y - pointF17.y;
        PointF pointF20 = f19925l;
        pointF20.x = f - pointF17.x;
        pointF20.y = f2 - pointF17.y;
        return m8217f(pointF9, pointF12) > 0.0f && m8217f(pointF13, pointF15) > 0.0f && m8217f(pointF16, pointF18) > 0.0f && m8217f(pointF19, pointF20) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C5125c m8218e(C5123b c5123b, AbstractC5113b.EnumC5114a enumC5114a, float f, float f2) {
        C5125c c5125c;
        C5125c c5125c2 = new C5125c(enumC5114a);
        AbstractC5113b.EnumC5114a enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
        if (enumC5114a == enumC5114a2) {
            C5122a c5122a = c5123b.f19882e;
            C5122a c5122a2 = c5123b.f19883f;
            AbstractC5113b.EnumC5114a enumC5114a3 = AbstractC5113b.EnumC5114a.VERTICAL;
            c5125c2.f19895a = m8212k(c5122a, c5122a2, enumC5114a3, f);
            c5125c2.f19896b = m8212k(c5123b.f19884g, c5123b.f19885h, enumC5114a3, f2);
            c5125c2.f19900f = c5123b.f19878a;
            c5125c2.f19901g = c5123b.f19880c;
            c5125c2.f19902h = c5123b.f19881d;
            c5125c = c5123b.f19879b;
        } else {
            c5125c2.f19895a = m8212k(c5123b.f19882e, c5123b.f19884g, enumC5114a2, f);
            c5125c2.f19896b = m8212k(c5123b.f19883f, c5123b.f19885h, enumC5114a2, f2);
            c5125c2.f19900f = c5123b.f19879b;
            c5125c2.f19901g = c5123b.f19881d;
            c5125c2.f19902h = c5123b.f19880c;
            c5125c = c5123b.f19878a;
        }
        c5125c2.f19903i = c5125c;
        return c5125c2;
    }

    /* renamed from: f */
    private static float m8217f(PointF pointF, PointF pointF2) {
        return (pointF.x * pointF2.y) - (pointF2.x * pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static List<C5123b> m8216g(C5123b c5123b, C5125c c5125c, C5125c c5125c2) {
        ArrayList arrayList = new ArrayList();
        C5122a c5122a = new C5122a(c5125c, c5125c2);
        m8210m(c5122a, c5125c, c5125c2);
        C5123b c5123b2 = new C5123b(c5123b);
        c5123b2.f19881d = c5125c;
        c5123b2.f19880c = c5125c2;
        c5123b2.f19884g = c5125c2.f19895a;
        c5123b2.f19885h = c5122a;
        c5123b2.f19883f = c5125c.f19895a;
        arrayList.add(c5123b2);
        C5123b c5123b3 = new C5123b(c5123b);
        c5123b3.f19881d = c5125c;
        c5123b3.f19878a = c5125c2;
        c5123b3.f19882e = c5125c2.f19895a;
        c5123b3.f19885h = c5125c.f19896b;
        c5123b3.f19883f = c5122a;
        arrayList.add(c5123b3);
        C5123b c5123b4 = new C5123b(c5123b);
        c5123b4.f19879b = c5125c;
        c5123b4.f19880c = c5125c2;
        c5123b4.f19882e = c5125c.f19895a;
        c5123b4.f19884g = c5122a;
        c5123b4.f19885h = c5125c2.f19896b;
        arrayList.add(c5123b4);
        C5123b c5123b5 = new C5123b(c5123b);
        c5123b5.f19879b = c5125c;
        c5123b5.f19878a = c5125c2;
        c5123b5.f19882e = c5122a;
        c5123b5.f19884g = c5125c.f19896b;
        c5123b5.f19883f = c5125c2.f19896b;
        arrayList.add(c5123b5);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static Pair<List<C5125c>, List<C5123b>> m8215h(C5123b c5123b, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i);
        C5123b c5123b2 = new C5123b(c5123b);
        for (int i4 = i + 1; i4 > 1; i4--) {
            float f = (i4 - 1) / i4;
            C5125c m8218e = m8218e(c5123b2, AbstractC5113b.EnumC5114a.HORIZONTAL, f - 0.025f, f + 0.025f);
            arrayList2.add(m8218e);
            c5123b2.f19881d = m8218e;
            c5123b2.f19883f = m8218e.f19895a;
            c5123b2.f19885h = m8218e.f19896b;
        }
        ArrayList arrayList3 = new ArrayList();
        C5123b c5123b3 = new C5123b(c5123b);
        int i5 = i2 + 1;
        while (true) {
            i3 = 0;
            if (i5 > 1) {
                float f2 = (i5 - 1) / i5;
                C5125c m8218e2 = m8218e(c5123b3, AbstractC5113b.EnumC5114a.VERTICAL, f2 + 0.025f, f2 - 0.025f);
                arrayList3.add(m8218e2);
                C5123b c5123b4 = new C5123b(c5123b3);
                c5123b4.f19878a = m8218e2;
                c5123b4.f19882e = m8218e2.f19895a;
                c5123b4.f19883f = m8218e2.f19896b;
                while (i3 <= arrayList2.size()) {
                    C5123b c5123b5 = new C5123b(c5123b4);
                    if (i3 == 0) {
                        c5123b5.f19879b = (C5125c) arrayList2.get(i3);
                    } else if (i3 == arrayList2.size()) {
                        c5123b5.f19881d = (C5125c) arrayList2.get(i3 - 1);
                        C5122a c5122a = new C5122a(c5123b5.f19881d, c5123b5.f19878a);
                        m8210m(c5122a, c5123b5.f19881d, c5123b5.f19878a);
                        C5122a c5122a2 = new C5122a(c5123b5.f19881d, c5123b5.f19880c);
                        m8210m(c5122a2, c5123b5.f19881d, c5123b5.f19880c);
                        c5123b5.f19883f = c5122a;
                        c5123b5.f19885h = c5122a2;
                    } else {
                        c5123b5.f19879b = (C5125c) arrayList2.get(i3);
                        c5123b5.f19881d = (C5125c) arrayList2.get(i3 - 1);
                    }
                    C5122a c5122a3 = new C5122a(c5123b5.f19879b, c5123b5.f19878a);
                    m8210m(c5122a3, c5123b5.f19879b, c5123b5.f19878a);
                    C5122a c5122a4 = new C5122a(c5123b5.f19879b, c5123b5.f19880c);
                    m8210m(c5122a4, c5123b5.f19879b, c5123b5.f19880c);
                    c5123b5.f19882e = c5122a3;
                    c5123b5.f19884g = c5122a4;
                    arrayList.add(c5123b5);
                    i3++;
                }
                c5123b3.f19880c = m8218e2;
                c5123b3.f19884g = m8218e2.f19895a;
                c5123b3.f19885h = m8218e2.f19896b;
                i5--;
            }
        }
        while (i3 <= arrayList2.size()) {
            C5123b c5123b6 = new C5123b(c5123b3);
            if (i3 == 0) {
                c5123b6.f19879b = (C5125c) arrayList2.get(i3);
            } else if (i3 == arrayList2.size()) {
                c5123b6.f19881d = (C5125c) arrayList2.get(i3 - 1);
                C5122a c5122a5 = new C5122a(c5123b6.f19881d, c5123b6.f19878a);
                m8210m(c5122a5, c5123b6.f19881d, c5123b6.f19878a);
                C5122a c5122a6 = new C5122a(c5123b6.f19881d, c5123b6.f19880c);
                m8210m(c5122a6, c5123b6.f19881d, c5123b6.f19880c);
                c5123b6.f19883f = c5122a5;
                c5123b6.f19885h = c5122a6;
            } else {
                c5123b6.f19879b = (C5125c) arrayList2.get(i3);
                c5123b6.f19881d = (C5125c) arrayList2.get(i3 - 1);
            }
            C5122a c5122a7 = new C5122a(c5123b6.f19879b, c5123b6.f19878a);
            m8210m(c5122a7, c5123b6.f19879b, c5123b6.f19878a);
            C5122a c5122a8 = new C5122a(c5123b6.f19879b, c5123b6.f19880c);
            m8210m(c5122a8, c5123b6.f19879b, c5123b6.f19880c);
            c5123b6.f19882e = c5122a7;
            c5123b6.f19884g = c5122a8;
            arrayList.add(c5123b6);
            i3++;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return new Pair<>(arrayList4, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static List<C5123b> m8214i(C5123b c5123b, C5125c c5125c) {
        ArrayList arrayList = new ArrayList();
        C5123b c5123b2 = new C5123b(c5123b);
        C5123b c5123b3 = new C5123b(c5123b);
        if (c5125c.f19899e == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            c5123b2.f19881d = c5125c;
            C5122a c5122a = c5125c.f19895a;
            c5123b2.f19883f = c5122a;
            C5122a c5122a2 = c5125c.f19896b;
            c5123b2.f19885h = c5122a2;
            c5123b3.f19879b = c5125c;
            c5123b3.f19882e = c5122a;
            c5123b3.f19884g = c5122a2;
        } else {
            c5123b2.f19880c = c5125c;
            C5122a c5122a3 = c5125c.f19895a;
            c5123b2.f19884g = c5122a3;
            C5122a c5122a4 = c5125c.f19896b;
            c5123b2.f19885h = c5122a4;
            c5123b3.f19878a = c5125c;
            c5123b3.f19882e = c5122a3;
            c5123b3.f19883f = c5122a4;
        }
        arrayList.add(c5123b2);
        arrayList.add(c5123b3);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static float m8213j(PointF pointF, PointF pointF2) {
        return (float) Math.sqrt(Math.pow(pointF2.x - pointF.x, 2.0d) + Math.pow(pointF2.y - pointF.y, 2.0d));
    }

    /* renamed from: k */
    private static C5122a m8212k(PointF pointF, PointF pointF2, AbstractC5113b.EnumC5114a enumC5114a, float f) {
        C5122a c5122a = new C5122a();
        m8211l(c5122a, pointF, pointF2, enumC5114a, f);
        return c5122a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static void m8211l(PointF pointF, PointF pointF2, PointF pointF3, AbstractC5113b.EnumC5114a enumC5114a, float f) {
        float abs = Math.abs(pointF2.y - pointF3.y);
        float abs2 = Math.abs(pointF2.x - pointF3.x);
        float max = Math.max(pointF2.y, pointF3.y);
        float min = Math.min(pointF2.y, pointF3.y);
        float max2 = Math.max(pointF2.x, pointF3.x);
        float min2 = Math.min(pointF2.x, pointF3.x);
        if (enumC5114a == AbstractC5113b.EnumC5114a.HORIZONTAL) {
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
    public static void m8210m(C5122a c5122a, C5125c c5125c, C5125c c5125c2) {
        c5122a.f19876a = c5125c;
        c5122a.f19877b = c5125c2;
        if (m8208o(c5125c, c5125c2)) {
            c5122a.set(0.0f, 0.0f);
        } else if (m8209n(c5125c) && m8207p(c5125c2)) {
            c5122a.set(((PointF) c5125c2.f19895a).x, ((PointF) c5125c.f19895a).y);
        } else if (m8207p(c5125c) && m8209n(c5125c2)) {
            c5122a.set(((PointF) c5125c.f19895a).x, ((PointF) c5125c2.f19895a).y);
        } else if (m8209n(c5125c) && !m8207p(c5125c2)) {
            float m8222a = m8222a(c5125c2);
            float m8221b = m8221b(c5125c2);
            float f = ((PointF) c5125c.f19895a).y;
            ((PointF) c5122a).y = f;
            ((PointF) c5122a).x = (f - m8221b) / m8222a;
        } else if (m8207p(c5125c) && !m8209n(c5125c2)) {
            float m8222a2 = m8222a(c5125c2);
            float m8221b2 = m8221b(c5125c2);
            float f2 = ((PointF) c5125c.f19895a).x;
            ((PointF) c5122a).x = f2;
            ((PointF) c5122a).y = (m8222a2 * f2) + m8221b2;
        } else if (m8209n(c5125c2) && !m8207p(c5125c)) {
            float m8222a3 = m8222a(c5125c);
            float m8221b3 = m8221b(c5125c);
            float f3 = ((PointF) c5125c2.f19895a).y;
            ((PointF) c5122a).y = f3;
            ((PointF) c5122a).x = (f3 - m8221b3) / m8222a3;
        } else if (m8207p(c5125c2) && !m8209n(c5125c)) {
            float m8222a4 = m8222a(c5125c);
            float m8221b4 = m8221b(c5125c);
            float f4 = ((PointF) c5125c2.f19895a).x;
            ((PointF) c5122a).x = f4;
            ((PointF) c5122a).y = (m8222a4 * f4) + m8221b4;
        } else {
            float m8222a5 = m8222a(c5125c);
            float m8221b5 = m8221b(c5125c);
            float m8221b6 = (m8221b(c5125c2) - m8221b5) / (m8222a5 - m8222a(c5125c2));
            ((PointF) c5122a).x = m8221b6;
            ((PointF) c5122a).y = (m8221b6 * m8222a5) + m8221b5;
        }
    }

    /* renamed from: n */
    private static boolean m8209n(C5125c c5125c) {
        return ((PointF) c5125c.f19895a).y == ((PointF) c5125c.f19896b).y;
    }

    /* renamed from: o */
    private static boolean m8208o(C5125c c5125c, C5125c c5125c2) {
        return m8222a(c5125c) == m8222a(c5125c2);
    }

    /* renamed from: p */
    private static boolean m8207p(C5125c c5125c) {
        return ((PointF) c5125c.f19895a).x == ((PointF) c5125c.f19896b).x;
    }
}
