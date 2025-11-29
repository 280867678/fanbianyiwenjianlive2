package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0968a;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;
import p006b.p021e.p024b.p025k.C0978g;
import p006b.p021e.p024b.p025k.C0980h;
import p006b.p021e.p024b.p025k.C0983j;
import p006b.p021e.p024b.p025k.p026n.C0988b;

/* renamed from: b.e.b.k.n.i */
/* loaded from: classes.dex */
public class C0998i {
    /* renamed from: a */
    public static C1006o m22065a(C0974e c0974e, int i, ArrayList<C1006o> arrayList, C1006o c1006o) {
        C0971d c0971d;
        int m22134f1;
        int i2 = i == 0 ? c0974e.f5161L0 : c0974e.f5163M0;
        int i3 = 0;
        if (i2 != -1 && (c1006o == null || i2 != c1006o.f5383c)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                C1006o c1006o2 = arrayList.get(i4);
                if (c1006o2.m22050c() == i2) {
                    if (c1006o != null) {
                        c1006o.m22046g(i, c1006o2);
                        arrayList.remove(c1006o);
                    }
                    c1006o = c1006o2;
                } else {
                    i4++;
                }
            }
        } else if (i2 != -1) {
            return c1006o;
        }
        if (c1006o == null) {
            if ((c0974e instanceof C0983j) && (m22134f1 = ((C0983j) c0974e).m22134f1(i)) != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    C1006o c1006o3 = arrayList.get(i5);
                    if (c1006o3.m22050c() == m22134f1) {
                        c1006o = c1006o3;
                        break;
                    }
                    i5++;
                }
            }
            if (c1006o == null) {
                c1006o = new C1006o(i);
            }
            arrayList.add(c1006o);
        }
        if (c1006o.m22052a(c0974e)) {
            if (c0974e instanceof C0980h) {
                C0980h c0980h = (C0980h) c0974e;
                C0971d m22152e1 = c0980h.m22152e1();
                if (c0980h.m22151f1() == 0) {
                    i3 = 1;
                }
                m22152e1.m22354c(i3, arrayList, c1006o);
            }
            int m22050c = c1006o.m22050c();
            if (i == 0) {
                c0974e.f5161L0 = m22050c;
                c0974e.f5158K.m22354c(i, arrayList, c1006o);
                c0971d = c0974e.f5162M;
            } else {
                c0974e.f5163M0 = m22050c;
                c0974e.f5160L.m22354c(i, arrayList, c1006o);
                c0974e.f5165O.m22354c(i, arrayList, c1006o);
                c0971d = c0974e.f5164N;
            }
            c0971d.m22354c(i, arrayList, c1006o);
            c0974e.f5168R.m22354c(i, arrayList, c1006o);
        }
        return c1006o;
    }

    /* renamed from: b */
    private static C1006o m22064b(ArrayList<C1006o> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1006o c1006o = arrayList.get(i2);
            if (i == c1006o.f5383c) {
                return c1006o;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0386 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0382  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m22063c(C0977f c0977f, C0988b.AbstractC0990b abstractC0990b) {
        C1006o c1006o;
        C1006o c1006o2;
        C0968a c0968a;
        ArrayList<C0974e> m22107e1 = c0977f.m22107e1();
        int size = m22107e1.size();
        for (int i = 0; i < size; i++) {
            C0974e c0974e = m22107e1.get(i);
            if (!m22062d(c0977f.m22333B(), c0977f.m22301R(), c0974e.m22333B(), c0974e.m22301R()) || (c0974e instanceof C0978g)) {
                return false;
            }
        }
        if (c0977f.f5234S0 == null) {
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            ArrayList arrayList3 = null;
            ArrayList arrayList4 = null;
            ArrayList arrayList5 = null;
            ArrayList arrayList6 = null;
            for (int i2 = 0; i2 < size; i2++) {
                C0974e c0974e2 = m22107e1.get(i2);
                if (!m22062d(c0977f.m22333B(), c0977f.m22301R(), c0974e2.m22333B(), c0974e2.m22301R())) {
                    C0977f.m22235F1(c0974e2, abstractC0990b, c0977f.f5258q1, C0988b.C0989a.f5330a);
                }
                boolean z = c0974e2 instanceof C0980h;
                if (z) {
                    C0980h c0980h = (C0980h) c0974e2;
                    if (c0980h.m22151f1() == 0) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(c0980h);
                    }
                    if (c0980h.m22151f1() == 1) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c0980h);
                    }
                }
                if (c0974e2 instanceof C0983j) {
                    if (c0974e2 instanceof C0968a) {
                        C0968a c0968a2 = (C0968a) c0974e2;
                        if (c0968a2.m22366k1() == 0) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c0968a2);
                        }
                        int m22366k1 = c0968a2.m22366k1();
                        c0968a = c0968a2;
                        if (m22366k1 == 1) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                c0968a = c0968a2;
                            }
                        }
                    } else {
                        C0983j c0983j = (C0983j) c0974e2;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c0983j);
                        c0968a = c0983j;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            c0968a = c0983j;
                        }
                    }
                    arrayList4.add(c0968a);
                }
                if (c0974e2.f5158K.f5132f == null && c0974e2.f5162M.f5132f == null && !z && !(c0974e2 instanceof C0968a)) {
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                    }
                    arrayList5.add(c0974e2);
                }
                if (c0974e2.f5160L.f5132f == null && c0974e2.f5164N.f5132f == null && c0974e2.f5165O.f5132f == null && !z && !(c0974e2 instanceof C0968a)) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(c0974e2);
                }
            }
            ArrayList<C1006o> arrayList7 = new ArrayList<>();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m22065a((C0980h) it.next(), 0, arrayList7, null);
                }
            }
            int i3 = 0;
            C1006o c1006o3 = null;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C0983j c0983j2 = (C0983j) it2.next();
                    C1006o m22065a = m22065a(c0983j2, i3, arrayList7, c1006o3);
                    c0983j2.m22135e1(arrayList7, i3, m22065a);
                    m22065a.m22051b(arrayList7);
                    i3 = 0;
                    c1006o3 = null;
                }
            }
            C0971d mo22138p = c0977f.mo22138p(C0971d.EnumC0973b.LEFT);
            if (mo22138p.m22353d() != null) {
                Iterator<C0971d> it3 = mo22138p.m22353d().iterator();
                while (it3.hasNext()) {
                    m22065a(it3.next().f5130d, 0, arrayList7, null);
                }
            }
            C0971d mo22138p2 = c0977f.mo22138p(C0971d.EnumC0973b.RIGHT);
            if (mo22138p2.m22353d() != null) {
                Iterator<C0971d> it4 = mo22138p2.m22353d().iterator();
                while (it4.hasNext()) {
                    m22065a(it4.next().f5130d, 0, arrayList7, null);
                }
            }
            C0971d mo22138p3 = c0977f.mo22138p(C0971d.EnumC0973b.CENTER);
            if (mo22138p3.m22353d() != null) {
                Iterator<C0971d> it5 = mo22138p3.m22353d().iterator();
                while (it5.hasNext()) {
                    m22065a(it5.next().f5130d, 0, arrayList7, null);
                }
            }
            C1006o c1006o4 = null;
            if (arrayList5 != null) {
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    m22065a((C0974e) it6.next(), 0, arrayList7, null);
                }
            }
            if (arrayList3 != null) {
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    m22065a((C0980h) it7.next(), 1, arrayList7, null);
                }
            }
            if (arrayList4 != null) {
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    C0983j c0983j3 = (C0983j) it8.next();
                    C1006o m22065a2 = m22065a(c0983j3, 1, arrayList7, c1006o4);
                    c0983j3.m22135e1(arrayList7, 1, m22065a2);
                    m22065a2.m22051b(arrayList7);
                    c1006o4 = null;
                }
            }
            C0971d mo22138p4 = c0977f.mo22138p(C0971d.EnumC0973b.TOP);
            if (mo22138p4.m22353d() != null) {
                Iterator<C0971d> it9 = mo22138p4.m22353d().iterator();
                while (it9.hasNext()) {
                    m22065a(it9.next().f5130d, 1, arrayList7, null);
                }
            }
            C0971d mo22138p5 = c0977f.mo22138p(C0971d.EnumC0973b.BASELINE);
            if (mo22138p5.m22353d() != null) {
                Iterator<C0971d> it10 = mo22138p5.m22353d().iterator();
                while (it10.hasNext()) {
                    m22065a(it10.next().f5130d, 1, arrayList7, null);
                }
            }
            C0971d mo22138p6 = c0977f.mo22138p(C0971d.EnumC0973b.BOTTOM);
            if (mo22138p6.m22353d() != null) {
                Iterator<C0971d> it11 = mo22138p6.m22353d().iterator();
                while (it11.hasNext()) {
                    m22065a(it11.next().f5130d, 1, arrayList7, null);
                }
            }
            C0971d mo22138p7 = c0977f.mo22138p(C0971d.EnumC0973b.CENTER);
            if (mo22138p7.m22353d() != null) {
                Iterator<C0971d> it12 = mo22138p7.m22353d().iterator();
                while (it12.hasNext()) {
                    m22065a(it12.next().f5130d, 1, arrayList7, null);
                }
            }
            if (arrayList6 != null) {
                Iterator it13 = arrayList6.iterator();
                while (it13.hasNext()) {
                    m22065a((C0974e) it13.next(), 1, arrayList7, null);
                }
            }
            for (int i4 = 0; i4 < size; i4++) {
                C0974e c0974e3 = m22107e1.get(i4);
                if (c0974e3.m22269j0()) {
                    C1006o m22064b = m22064b(arrayList7, c0974e3.f5161L0);
                    C1006o m22064b2 = m22064b(arrayList7, c0974e3.f5163M0);
                    if (m22064b != null && m22064b2 != null) {
                        m22064b.m22046g(0, m22064b2);
                        m22064b2.m22044i(2);
                        arrayList7.remove(m22064b);
                    }
                }
            }
            if (arrayList7.size() <= 1) {
                return false;
            }
            if (c0977f.m22333B() == C0974e.EnumC0976b.WRAP_CONTENT) {
                Iterator<C1006o> it14 = arrayList7.iterator();
                int i5 = 0;
                c1006o = null;
                while (it14.hasNext()) {
                    C1006o next = it14.next();
                    if (next.m22049d() != 1) {
                        next.m22045h(false);
                        int m22047f = next.m22047f(c0977f.m22211x1(), 0);
                        if (m22047f > i5) {
                            c1006o = next;
                            i5 = m22047f;
                        }
                    }
                }
                if (c1006o != null) {
                    c0977f.m22328D0(C0974e.EnumC0976b.FIXED);
                    c0977f.m22286Y0(i5);
                    c1006o.m22045h(true);
                    if (c0977f.m22301R() != C0974e.EnumC0976b.WRAP_CONTENT) {
                        Iterator<C1006o> it15 = arrayList7.iterator();
                        C1006o c1006o5 = null;
                        int i6 = 0;
                        while (it15.hasNext()) {
                            C1006o next2 = it15.next();
                            if (next2.m22049d() != 0) {
                                next2.m22045h(false);
                                int m22047f2 = next2.m22047f(c0977f.m22211x1(), 1);
                                if (m22047f2 > i6) {
                                    c1006o5 = next2;
                                    i6 = m22047f2;
                                }
                            }
                        }
                        if (c1006o5 != null) {
                            c0977f.m22294U0(C0974e.EnumC0976b.FIXED);
                            c0977f.m22241z0(i6);
                            c1006o5.m22045h(true);
                            c1006o2 = c1006o5;
                            return c1006o == null || c1006o2 != null;
                        }
                    }
                    c1006o2 = null;
                    if (c1006o == null) {
                    }
                }
            }
            c1006o = null;
            if (c0977f.m22301R() != C0974e.EnumC0976b.WRAP_CONTENT) {
            }
            c1006o2 = null;
            if (c1006o == null) {
            }
        }
        throw null;
    }

    /* renamed from: d */
    public static boolean m22062d(C0974e.EnumC0976b enumC0976b, C0974e.EnumC0976b enumC0976b2, C0974e.EnumC0976b enumC0976b3, C0974e.EnumC0976b enumC0976b4) {
        C0974e.EnumC0976b enumC0976b5;
        C0974e.EnumC0976b enumC0976b6;
        C0974e.EnumC0976b enumC0976b7 = C0974e.EnumC0976b.FIXED;
        return (enumC0976b3 == enumC0976b7 || enumC0976b3 == (enumC0976b6 = C0974e.EnumC0976b.WRAP_CONTENT) || (enumC0976b3 == C0974e.EnumC0976b.MATCH_PARENT && enumC0976b != enumC0976b6)) || (enumC0976b4 == enumC0976b7 || enumC0976b4 == (enumC0976b5 = C0974e.EnumC0976b.WRAP_CONTENT) || (enumC0976b4 == C0974e.EnumC0976b.MATCH_PARENT && enumC0976b2 != enumC0976b5));
    }
}
