package com.huantansheng.easyphotos.models.puzzle.p327g;

import android.graphics.PointF;
import android.util.Pair;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huantansheng.easyphotos.models.puzzle.g.e */
/* loaded from: classes.dex */
public class C5102e {

    /* renamed from: a */
    private static final PointF f19901a = new PointF();

    /* renamed from: b */
    private static final PointF f19902b = new PointF();

    /* renamed from: c */
    private static final PointF f19903c = new PointF();

    /* renamed from: d */
    private static final PointF f19904d = new PointF();

    /* renamed from: e */
    private static final PointF f19905e = new PointF();

    /* renamed from: f */
    private static final PointF f19906f = new PointF();

    /* renamed from: g */
    private static final PointF f19907g = new PointF();

    /* renamed from: h */
    private static final PointF f19908h = new PointF();

    /* renamed from: i */
    private static final PointF f19909i = new PointF();

    /* renamed from: j */
    private static final PointF f19910j = new PointF();

    /* renamed from: k */
    private static final PointF f19911k = new PointF();

    /* renamed from: l */
    private static final PointF f19912l = new PointF();

    /* renamed from: a */
    static float m22971a(C5100c c5100c) {
        if (m22984n(c5100c)) {
            return 0.0f;
        }
        if (m22986p(c5100c)) {
            return Float.POSITIVE_INFINITY;
        }
        C5097a c5097a = c5100c.f19882a;
        float f = ((PointF) c5097a).y;
        C5097a c5097a2 = c5100c.f19883b;
        return (f - ((PointF) c5097a2).y) / (((PointF) c5097a).x - ((PointF) c5097a2).x);
    }

    /* renamed from: b */
    private static float m22972b(C5100c c5100c) {
        if (m22984n(c5100c)) {
            return ((PointF) c5100c.f19882a).y;
        }
        if (m22986p(c5100c)) {
            return Float.POSITIVE_INFINITY;
        }
        float m22971a = m22971a(c5100c);
        C5097a c5097a = c5100c.f19882a;
        return ((PointF) c5097a).y - (m22971a * ((PointF) c5097a).x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m22973c(C5098b c5098b, float f, float f2) {
        PointF pointF = f19905e;
        C5097a c5097a = c5098b.f19871g;
        float f3 = ((PointF) c5097a).x;
        C5097a c5097a2 = c5098b.f19869e;
        pointF.x = f3 - ((PointF) c5097a2).x;
        pointF.y = ((PointF) c5097a).y - ((PointF) c5097a2).y;
        PointF pointF2 = f19906f;
        pointF2.x = f - ((PointF) c5097a2).x;
        pointF2.y = f2 - ((PointF) c5097a2).y;
        PointF pointF3 = f19907g;
        C5097a c5097a3 = c5098b.f19872h;
        pointF3.x = ((PointF) c5097a3).x - ((PointF) c5097a).x;
        pointF3.y = ((PointF) c5097a3).y - ((PointF) c5097a).y;
        PointF pointF4 = f19908h;
        pointF4.x = f - ((PointF) c5097a).x;
        pointF4.y = f2 - ((PointF) c5097a).y;
        PointF pointF5 = f19909i;
        C5097a c5097a4 = c5098b.f19870f;
        pointF5.x = ((PointF) c5097a4).x - ((PointF) c5097a3).x;
        pointF5.y = ((PointF) c5097a4).y - ((PointF) c5097a3).y;
        PointF pointF6 = f19910j;
        pointF6.x = f - ((PointF) c5097a3).x;
        pointF6.y = f2 - ((PointF) c5097a3).y;
        PointF pointF7 = f19911k;
        pointF7.x = ((PointF) c5097a2).x - ((PointF) c5097a4).x;
        pointF7.y = ((PointF) c5097a2).y - ((PointF) c5097a4).y;
        PointF pointF8 = f19912l;
        pointF8.x = f - ((PointF) c5097a4).x;
        pointF8.y = f2 - ((PointF) c5097a4).y;
        return m22976f(pointF, pointF2) > 0.0f && m22976f(pointF3, pointF4) > 0.0f && m22976f(pointF5, pointF6) > 0.0f && m22976f(pointF7, pointF8) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m22974d(C5100c c5100c, float f, float f2, float f3) {
        C5097a c5097a = c5100c.f19882a;
        C5097a c5097a2 = c5100c.f19883b;
        if (c5100c.f19886e == AbstractC5088b.EnumC5089a.VERTICAL) {
            PointF pointF = f19901a;
            pointF.x = ((PointF) c5097a).x - f3;
            pointF.y = ((PointF) c5097a).y;
            PointF pointF2 = f19902b;
            pointF2.x = ((PointF) c5097a).x + f3;
            pointF2.y = ((PointF) c5097a).y;
            PointF pointF3 = f19903c;
            pointF3.x = ((PointF) c5097a2).x + f3;
            pointF3.y = ((PointF) c5097a2).y;
            PointF pointF4 = f19904d;
            pointF4.x = ((PointF) c5097a2).x - f3;
            pointF4.y = ((PointF) c5097a2).y;
        } else {
            PointF pointF5 = f19901a;
            pointF5.x = ((PointF) c5097a).x;
            pointF5.y = ((PointF) c5097a).y - f3;
            PointF pointF6 = f19902b;
            pointF6.x = ((PointF) c5097a2).x;
            pointF6.y = ((PointF) c5097a2).y - f3;
            PointF pointF7 = f19903c;
            pointF7.x = ((PointF) c5097a2).x;
            pointF7.y = ((PointF) c5097a2).y + f3;
            PointF pointF8 = f19904d;
            pointF8.x = ((PointF) c5097a).x;
            pointF8.y = ((PointF) c5097a).y + f3;
        }
        PointF pointF9 = f19905e;
        PointF pointF10 = f19902b;
        float f4 = pointF10.x;
        PointF pointF11 = f19901a;
        pointF9.x = f4 - pointF11.x;
        pointF9.y = pointF10.y - pointF11.y;
        PointF pointF12 = f19906f;
        pointF12.x = f - pointF11.x;
        pointF12.y = f2 - pointF11.y;
        PointF pointF13 = f19907g;
        PointF pointF14 = f19903c;
        pointF13.x = pointF14.x - pointF10.x;
        pointF13.y = pointF14.y - pointF10.y;
        PointF pointF15 = f19908h;
        pointF15.x = f - pointF10.x;
        pointF15.y = f2 - pointF10.y;
        PointF pointF16 = f19909i;
        PointF pointF17 = f19904d;
        pointF16.x = pointF17.x - pointF14.x;
        pointF16.y = pointF17.y - pointF14.y;
        PointF pointF18 = f19910j;
        pointF18.x = f - pointF14.x;
        pointF18.y = f2 - pointF14.y;
        PointF pointF19 = f19911k;
        pointF19.x = pointF11.x - pointF17.x;
        pointF19.y = pointF11.y - pointF17.y;
        PointF pointF20 = f19912l;
        pointF20.x = f - pointF17.x;
        pointF20.y = f2 - pointF17.y;
        return m22976f(pointF9, pointF12) > 0.0f && m22976f(pointF13, pointF15) > 0.0f && m22976f(pointF16, pointF18) > 0.0f && m22976f(pointF19, pointF20) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C5100c m22975e(C5098b c5098b, AbstractC5088b.EnumC5089a enumC5089a, float f, float f2) {
        C5100c c5100c;
        C5100c c5100c2 = new C5100c(enumC5089a);
        AbstractC5088b.EnumC5089a enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
        if (enumC5089a == enumC5089a2) {
            C5097a c5097a = c5098b.f19869e;
            C5097a c5097a2 = c5098b.f19870f;
            AbstractC5088b.EnumC5089a enumC5089a3 = AbstractC5088b.EnumC5089a.VERTICAL;
            c5100c2.f19882a = m22981k(c5097a, c5097a2, enumC5089a3, f);
            c5100c2.f19883b = m22981k(c5098b.f19871g, c5098b.f19872h, enumC5089a3, f2);
            c5100c2.f19887f = c5098b.f19865a;
            c5100c2.f19888g = c5098b.f19867c;
            c5100c2.f19889h = c5098b.f19868d;
            c5100c = c5098b.f19866b;
        } else {
            c5100c2.f19882a = m22981k(c5098b.f19869e, c5098b.f19871g, enumC5089a2, f);
            c5100c2.f19883b = m22981k(c5098b.f19870f, c5098b.f19872h, enumC5089a2, f2);
            c5100c2.f19887f = c5098b.f19866b;
            c5100c2.f19888g = c5098b.f19868d;
            c5100c2.f19889h = c5098b.f19867c;
            c5100c = c5098b.f19865a;
        }
        c5100c2.f19890i = c5100c;
        return c5100c2;
    }

    /* renamed from: f */
    private static float m22976f(PointF pointF, PointF pointF2) {
        return (pointF.x * pointF2.y) - (pointF2.x * pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static List<C5098b> m22977g(C5098b c5098b, C5100c c5100c, C5100c c5100c2) {
        ArrayList arrayList = new ArrayList();
        C5097a c5097a = new C5097a(c5100c, c5100c2);
        m22983m(c5097a, c5100c, c5100c2);
        C5098b c5098b2 = new C5098b(c5098b);
        c5098b2.f19868d = c5100c;
        c5098b2.f19867c = c5100c2;
        c5098b2.f19871g = c5100c2.f19882a;
        c5098b2.f19872h = c5097a;
        c5098b2.f19870f = c5100c.f19882a;
        arrayList.add(c5098b2);
        C5098b c5098b3 = new C5098b(c5098b);
        c5098b3.f19868d = c5100c;
        c5098b3.f19865a = c5100c2;
        c5098b3.f19869e = c5100c2.f19882a;
        c5098b3.f19872h = c5100c.f19883b;
        c5098b3.f19870f = c5097a;
        arrayList.add(c5098b3);
        C5098b c5098b4 = new C5098b(c5098b);
        c5098b4.f19866b = c5100c;
        c5098b4.f19867c = c5100c2;
        c5098b4.f19869e = c5100c.f19882a;
        c5098b4.f19871g = c5097a;
        c5098b4.f19872h = c5100c2.f19883b;
        arrayList.add(c5098b4);
        C5098b c5098b5 = new C5098b(c5098b);
        c5098b5.f19866b = c5100c;
        c5098b5.f19865a = c5100c2;
        c5098b5.f19869e = c5097a;
        c5098b5.f19871g = c5100c.f19883b;
        c5098b5.f19870f = c5100c2.f19883b;
        arrayList.add(c5098b5);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static Pair<List<C5100c>, List<C5098b>> m22978h(C5098b c5098b, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(i);
        C5098b c5098b2 = new C5098b(c5098b);
        for (int i4 = i + 1; i4 > 1; i4--) {
            float f = (i4 - 1) / i4;
            C5100c m22975e = m22975e(c5098b2, AbstractC5088b.EnumC5089a.HORIZONTAL, f - 0.025f, f + 0.025f);
            arrayList2.add(m22975e);
            c5098b2.f19868d = m22975e;
            c5098b2.f19870f = m22975e.f19882a;
            c5098b2.f19872h = m22975e.f19883b;
        }
        ArrayList arrayList3 = new ArrayList();
        C5098b c5098b3 = new C5098b(c5098b);
        int i5 = i2 + 1;
        while (true) {
            i3 = 0;
            if (i5 > 1) {
                float f2 = (i5 - 1) / i5;
                C5100c m22975e2 = m22975e(c5098b3, AbstractC5088b.EnumC5089a.VERTICAL, f2 + 0.025f, f2 - 0.025f);
                arrayList3.add(m22975e2);
                C5098b c5098b4 = new C5098b(c5098b3);
                c5098b4.f19865a = m22975e2;
                c5098b4.f19869e = m22975e2.f19882a;
                c5098b4.f19870f = m22975e2.f19883b;
                while (i3 <= arrayList2.size()) {
                    C5098b c5098b5 = new C5098b(c5098b4);
                    if (i3 == 0) {
                        c5098b5.f19866b = (C5100c) arrayList2.get(i3);
                    } else if (i3 == arrayList2.size()) {
                        c5098b5.f19868d = (C5100c) arrayList2.get(i3 - 1);
                        C5097a c5097a = new C5097a(c5098b5.f19868d, c5098b5.f19865a);
                        m22983m(c5097a, c5098b5.f19868d, c5098b5.f19865a);
                        C5097a c5097a2 = new C5097a(c5098b5.f19868d, c5098b5.f19867c);
                        m22983m(c5097a2, c5098b5.f19868d, c5098b5.f19867c);
                        c5098b5.f19870f = c5097a;
                        c5098b5.f19872h = c5097a2;
                    } else {
                        c5098b5.f19866b = (C5100c) arrayList2.get(i3);
                        c5098b5.f19868d = (C5100c) arrayList2.get(i3 - 1);
                    }
                    C5097a c5097a3 = new C5097a(c5098b5.f19866b, c5098b5.f19865a);
                    m22983m(c5097a3, c5098b5.f19866b, c5098b5.f19865a);
                    C5097a c5097a4 = new C5097a(c5098b5.f19866b, c5098b5.f19867c);
                    m22983m(c5097a4, c5098b5.f19866b, c5098b5.f19867c);
                    c5098b5.f19869e = c5097a3;
                    c5098b5.f19871g = c5097a4;
                    arrayList.add(c5098b5);
                    i3++;
                }
                c5098b3.f19867c = m22975e2;
                c5098b3.f19871g = m22975e2.f19882a;
                c5098b3.f19872h = m22975e2.f19883b;
                i5--;
            }
        }
        while (i3 <= arrayList2.size()) {
            C5098b c5098b6 = new C5098b(c5098b3);
            if (i3 == 0) {
                c5098b6.f19866b = (C5100c) arrayList2.get(i3);
            } else if (i3 == arrayList2.size()) {
                c5098b6.f19868d = (C5100c) arrayList2.get(i3 - 1);
                C5097a c5097a5 = new C5097a(c5098b6.f19868d, c5098b6.f19865a);
                m22983m(c5097a5, c5098b6.f19868d, c5098b6.f19865a);
                C5097a c5097a6 = new C5097a(c5098b6.f19868d, c5098b6.f19867c);
                m22983m(c5097a6, c5098b6.f19868d, c5098b6.f19867c);
                c5098b6.f19870f = c5097a5;
                c5098b6.f19872h = c5097a6;
            } else {
                c5098b6.f19866b = (C5100c) arrayList2.get(i3);
                c5098b6.f19868d = (C5100c) arrayList2.get(i3 - 1);
            }
            C5097a c5097a7 = new C5097a(c5098b6.f19866b, c5098b6.f19865a);
            m22983m(c5097a7, c5098b6.f19866b, c5098b6.f19865a);
            C5097a c5097a8 = new C5097a(c5098b6.f19866b, c5098b6.f19867c);
            m22983m(c5097a8, c5098b6.f19866b, c5098b6.f19867c);
            c5098b6.f19869e = c5097a7;
            c5098b6.f19871g = c5097a8;
            arrayList.add(c5098b6);
            i3++;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        return new Pair<>(arrayList4, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static List<C5098b> m22979i(C5098b c5098b, C5100c c5100c) {
        ArrayList arrayList = new ArrayList();
        C5098b c5098b2 = new C5098b(c5098b);
        C5098b c5098b3 = new C5098b(c5098b);
        if (c5100c.f19886e == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            c5098b2.f19868d = c5100c;
            C5097a c5097a = c5100c.f19882a;
            c5098b2.f19870f = c5097a;
            C5097a c5097a2 = c5100c.f19883b;
            c5098b2.f19872h = c5097a2;
            c5098b3.f19866b = c5100c;
            c5098b3.f19869e = c5097a;
            c5098b3.f19871g = c5097a2;
        } else {
            c5098b2.f19867c = c5100c;
            C5097a c5097a3 = c5100c.f19882a;
            c5098b2.f19871g = c5097a3;
            C5097a c5097a4 = c5100c.f19883b;
            c5098b2.f19872h = c5097a4;
            c5098b3.f19865a = c5100c;
            c5098b3.f19869e = c5097a3;
            c5098b3.f19870f = c5097a4;
        }
        arrayList.add(c5098b2);
        arrayList.add(c5098b3);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static float m22980j(PointF pointF, PointF pointF2) {
        return (float) Math.sqrt(Math.pow(pointF2.x - pointF.x, 2.0d) + Math.pow(pointF2.y - pointF.y, 2.0d));
    }

    /* renamed from: k */
    private static C5097a m22981k(PointF pointF, PointF pointF2, AbstractC5088b.EnumC5089a enumC5089a, float f) {
        C5097a c5097a = new C5097a();
        m22982l(c5097a, pointF, pointF2, enumC5089a, f);
        return c5097a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static void m22982l(PointF pointF, PointF pointF2, PointF pointF3, AbstractC5088b.EnumC5089a enumC5089a, float f) {
        float abs = Math.abs(pointF2.y - pointF3.y);
        float abs2 = Math.abs(pointF2.x - pointF3.x);
        float max = Math.max(pointF2.y, pointF3.y);
        float min = Math.min(pointF2.y, pointF3.y);
        float max2 = Math.max(pointF2.x, pointF3.x);
        float min2 = Math.min(pointF2.x, pointF3.x);
        if (enumC5089a == AbstractC5088b.EnumC5089a.HORIZONTAL) {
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
    public static void m22983m(C5097a c5097a, C5100c c5100c, C5100c c5100c2) {
        c5097a.f19863a = c5100c;
        c5097a.f19864b = c5100c2;
        if (m22985o(c5100c, c5100c2)) {
            c5097a.set(0.0f, 0.0f);
        } else if (m22984n(c5100c) && m22986p(c5100c2)) {
            c5097a.set(((PointF) c5100c2.f19882a).x, ((PointF) c5100c.f19882a).y);
        } else if (m22986p(c5100c) && m22984n(c5100c2)) {
            c5097a.set(((PointF) c5100c.f19882a).x, ((PointF) c5100c2.f19882a).y);
        } else if (m22984n(c5100c) && !m22986p(c5100c2)) {
            float m22971a = m22971a(c5100c2);
            float m22972b = m22972b(c5100c2);
            float f = ((PointF) c5100c.f19882a).y;
            ((PointF) c5097a).y = f;
            ((PointF) c5097a).x = (f - m22972b) / m22971a;
        } else if (m22986p(c5100c) && !m22984n(c5100c2)) {
            float m22971a2 = m22971a(c5100c2);
            float m22972b2 = m22972b(c5100c2);
            float f2 = ((PointF) c5100c.f19882a).x;
            ((PointF) c5097a).x = f2;
            ((PointF) c5097a).y = (m22971a2 * f2) + m22972b2;
        } else if (m22984n(c5100c2) && !m22986p(c5100c)) {
            float m22971a3 = m22971a(c5100c);
            float m22972b3 = m22972b(c5100c);
            float f3 = ((PointF) c5100c2.f19882a).y;
            ((PointF) c5097a).y = f3;
            ((PointF) c5097a).x = (f3 - m22972b3) / m22971a3;
        } else if (m22986p(c5100c2) && !m22984n(c5100c)) {
            float m22971a4 = m22971a(c5100c);
            float m22972b4 = m22972b(c5100c);
            float f4 = ((PointF) c5100c2.f19882a).x;
            ((PointF) c5097a).x = f4;
            ((PointF) c5097a).y = (m22971a4 * f4) + m22972b4;
        } else {
            float m22971a5 = m22971a(c5100c);
            float m22972b5 = m22972b(c5100c);
            float m22972b6 = (m22972b(c5100c2) - m22972b5) / (m22971a5 - m22971a(c5100c2));
            ((PointF) c5097a).x = m22972b6;
            ((PointF) c5097a).y = (m22972b6 * m22971a5) + m22972b5;
        }
    }

    /* renamed from: n */
    private static boolean m22984n(C5100c c5100c) {
        return ((PointF) c5100c.f19882a).y == ((PointF) c5100c.f19883b).y;
    }

    /* renamed from: o */
    private static boolean m22985o(C5100c c5100c, C5100c c5100c2) {
        return m22971a(c5100c) == m22971a(c5100c2);
    }

    /* renamed from: p */
    private static boolean m22986p(C5100c c5100c) {
        return ((PointF) c5100c.f19882a).x == ((PointF) c5100c.f19883b).x;
    }
}
