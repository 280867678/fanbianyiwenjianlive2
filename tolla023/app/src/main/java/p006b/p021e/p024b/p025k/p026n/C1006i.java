package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0976a;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;
import p006b.p021e.p024b.p025k.C0986g;
import p006b.p021e.p024b.p025k.C0988h;
import p006b.p021e.p024b.p025k.C0991j;
import p006b.p021e.p024b.p025k.p026n.C0996b;

/* renamed from: b.e.b.k.n.i */
/* loaded from: classes.dex */
public class C1006i {
    /* renamed from: a */
    public static C1014o m23110a(C0982e c0982e, int i, ArrayList<C1014o> arrayList, C1014o c1014o) {
        C0979d c0979d;
        int m23179f1;
        int i2 = i == 0 ? c0982e.f5146L0 : c0982e.f5148M0;
        int i3 = 0;
        if (i2 != -1 && (c1014o == null || i2 != c1014o.f5368c)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                C1014o c1014o2 = arrayList.get(i4);
                if (c1014o2.m23095c() == i2) {
                    if (c1014o != null) {
                        c1014o.m23091g(i, c1014o2);
                        arrayList.remove(c1014o);
                    }
                    c1014o = c1014o2;
                } else {
                    i4++;
                }
            }
        } else if (i2 != -1) {
            return c1014o;
        }
        if (c1014o == null) {
            if ((c0982e instanceof C0991j) && (m23179f1 = ((C0991j) c0982e).m23179f1(i)) != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    C1014o c1014o3 = arrayList.get(i5);
                    if (c1014o3.m23095c() == m23179f1) {
                        c1014o = c1014o3;
                        break;
                    }
                    i5++;
                }
            }
            if (c1014o == null) {
                c1014o = new C1014o(i);
            }
            arrayList.add(c1014o);
        }
        if (c1014o.m23097a(c0982e)) {
            if (c0982e instanceof C0988h) {
                C0988h c0988h = (C0988h) c0982e;
                C0979d m23197e1 = c0988h.m23197e1();
                if (c0988h.m23196f1() == 0) {
                    i3 = 1;
                }
                m23197e1.m23399c(i3, arrayList, c1014o);
            }
            int m23095c = c1014o.m23095c();
            if (i == 0) {
                c0982e.f5146L0 = m23095c;
                c0982e.f5143K.m23399c(i, arrayList, c1014o);
                c0979d = c0982e.f5147M;
            } else {
                c0982e.f5148M0 = m23095c;
                c0982e.f5145L.m23399c(i, arrayList, c1014o);
                c0982e.f5150O.m23399c(i, arrayList, c1014o);
                c0979d = c0982e.f5149N;
            }
            c0979d.m23399c(i, arrayList, c1014o);
            c0982e.f5153R.m23399c(i, arrayList, c1014o);
        }
        return c1014o;
    }

    /* renamed from: b */
    private static C1014o m23109b(ArrayList<C1014o> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1014o c1014o = arrayList.get(i2);
            if (i == c1014o.f5368c) {
                return c1014o;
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
    public static boolean m23108c(C0985f c0985f, C0996b.AbstractC0998b abstractC0998b) {
        C1014o c1014o;
        C1014o c1014o2;
        C0976a c0976a;
        ArrayList<C0982e> m23152e1 = c0985f.m23152e1();
        int size = m23152e1.size();
        for (int i = 0; i < size; i++) {
            C0982e c0982e = m23152e1.get(i);
            if (!m23107d(c0985f.m23378B(), c0985f.m23346R(), c0982e.m23378B(), c0982e.m23346R()) || (c0982e instanceof C0986g)) {
                return false;
            }
        }
        if (c0985f.f5219S0 == null) {
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            ArrayList arrayList3 = null;
            ArrayList arrayList4 = null;
            ArrayList arrayList5 = null;
            ArrayList arrayList6 = null;
            for (int i2 = 0; i2 < size; i2++) {
                C0982e c0982e2 = m23152e1.get(i2);
                if (!m23107d(c0985f.m23378B(), c0985f.m23346R(), c0982e2.m23378B(), c0982e2.m23346R())) {
                    C0985f.m23280F1(c0982e2, abstractC0998b, c0985f.f5243q1, C0996b.C0997a.f5315a);
                }
                boolean z = c0982e2 instanceof C0988h;
                if (z) {
                    C0988h c0988h = (C0988h) c0982e2;
                    if (c0988h.m23196f1() == 0) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(c0988h);
                    }
                    if (c0988h.m23196f1() == 1) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c0988h);
                    }
                }
                if (c0982e2 instanceof C0991j) {
                    if (c0982e2 instanceof C0976a) {
                        C0976a c0976a2 = (C0976a) c0982e2;
                        if (c0976a2.m23411k1() == 0) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c0976a2);
                        }
                        int m23411k1 = c0976a2.m23411k1();
                        c0976a = c0976a2;
                        if (m23411k1 == 1) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                c0976a = c0976a2;
                            }
                        }
                    } else {
                        C0991j c0991j = (C0991j) c0982e2;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c0991j);
                        c0976a = c0991j;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            c0976a = c0991j;
                        }
                    }
                    arrayList4.add(c0976a);
                }
                if (c0982e2.f5143K.f5117f == null && c0982e2.f5147M.f5117f == null && !z && !(c0982e2 instanceof C0976a)) {
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                    }
                    arrayList5.add(c0982e2);
                }
                if (c0982e2.f5145L.f5117f == null && c0982e2.f5149N.f5117f == null && c0982e2.f5150O.f5117f == null && !z && !(c0982e2 instanceof C0976a)) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(c0982e2);
                }
            }
            ArrayList<C1014o> arrayList7 = new ArrayList<>();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m23110a((C0988h) it.next(), 0, arrayList7, null);
                }
            }
            int i3 = 0;
            C1014o c1014o3 = null;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C0991j c0991j2 = (C0991j) it2.next();
                    C1014o m23110a = m23110a(c0991j2, i3, arrayList7, c1014o3);
                    c0991j2.m23180e1(arrayList7, i3, m23110a);
                    m23110a.m23096b(arrayList7);
                    i3 = 0;
                    c1014o3 = null;
                }
            }
            C0979d mo23183p = c0985f.mo23183p(C0979d.EnumC0981b.LEFT);
            if (mo23183p.m23398d() != null) {
                Iterator<C0979d> it3 = mo23183p.m23398d().iterator();
                while (it3.hasNext()) {
                    m23110a(it3.next().f5115d, 0, arrayList7, null);
                }
            }
            C0979d mo23183p2 = c0985f.mo23183p(C0979d.EnumC0981b.RIGHT);
            if (mo23183p2.m23398d() != null) {
                Iterator<C0979d> it4 = mo23183p2.m23398d().iterator();
                while (it4.hasNext()) {
                    m23110a(it4.next().f5115d, 0, arrayList7, null);
                }
            }
            C0979d mo23183p3 = c0985f.mo23183p(C0979d.EnumC0981b.CENTER);
            if (mo23183p3.m23398d() != null) {
                Iterator<C0979d> it5 = mo23183p3.m23398d().iterator();
                while (it5.hasNext()) {
                    m23110a(it5.next().f5115d, 0, arrayList7, null);
                }
            }
            C1014o c1014o4 = null;
            if (arrayList5 != null) {
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    m23110a((C0982e) it6.next(), 0, arrayList7, null);
                }
            }
            if (arrayList3 != null) {
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    m23110a((C0988h) it7.next(), 1, arrayList7, null);
                }
            }
            if (arrayList4 != null) {
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    C0991j c0991j3 = (C0991j) it8.next();
                    C1014o m23110a2 = m23110a(c0991j3, 1, arrayList7, c1014o4);
                    c0991j3.m23180e1(arrayList7, 1, m23110a2);
                    m23110a2.m23096b(arrayList7);
                    c1014o4 = null;
                }
            }
            C0979d mo23183p4 = c0985f.mo23183p(C0979d.EnumC0981b.TOP);
            if (mo23183p4.m23398d() != null) {
                Iterator<C0979d> it9 = mo23183p4.m23398d().iterator();
                while (it9.hasNext()) {
                    m23110a(it9.next().f5115d, 1, arrayList7, null);
                }
            }
            C0979d mo23183p5 = c0985f.mo23183p(C0979d.EnumC0981b.BASELINE);
            if (mo23183p5.m23398d() != null) {
                Iterator<C0979d> it10 = mo23183p5.m23398d().iterator();
                while (it10.hasNext()) {
                    m23110a(it10.next().f5115d, 1, arrayList7, null);
                }
            }
            C0979d mo23183p6 = c0985f.mo23183p(C0979d.EnumC0981b.BOTTOM);
            if (mo23183p6.m23398d() != null) {
                Iterator<C0979d> it11 = mo23183p6.m23398d().iterator();
                while (it11.hasNext()) {
                    m23110a(it11.next().f5115d, 1, arrayList7, null);
                }
            }
            C0979d mo23183p7 = c0985f.mo23183p(C0979d.EnumC0981b.CENTER);
            if (mo23183p7.m23398d() != null) {
                Iterator<C0979d> it12 = mo23183p7.m23398d().iterator();
                while (it12.hasNext()) {
                    m23110a(it12.next().f5115d, 1, arrayList7, null);
                }
            }
            if (arrayList6 != null) {
                Iterator it13 = arrayList6.iterator();
                while (it13.hasNext()) {
                    m23110a((C0982e) it13.next(), 1, arrayList7, null);
                }
            }
            for (int i4 = 0; i4 < size; i4++) {
                C0982e c0982e3 = m23152e1.get(i4);
                if (c0982e3.m23314j0()) {
                    C1014o m23109b = m23109b(arrayList7, c0982e3.f5146L0);
                    C1014o m23109b2 = m23109b(arrayList7, c0982e3.f5148M0);
                    if (m23109b != null && m23109b2 != null) {
                        m23109b.m23091g(0, m23109b2);
                        m23109b2.m23089i(2);
                        arrayList7.remove(m23109b);
                    }
                }
            }
            if (arrayList7.size() <= 1) {
                return false;
            }
            if (c0985f.m23378B() == C0982e.EnumC0984b.WRAP_CONTENT) {
                Iterator<C1014o> it14 = arrayList7.iterator();
                int i5 = 0;
                c1014o = null;
                while (it14.hasNext()) {
                    C1014o next = it14.next();
                    if (next.m23094d() != 1) {
                        next.m23090h(false);
                        int m23092f = next.m23092f(c0985f.m23256x1(), 0);
                        if (m23092f > i5) {
                            c1014o = next;
                            i5 = m23092f;
                        }
                    }
                }
                if (c1014o != null) {
                    c0985f.m23373D0(C0982e.EnumC0984b.FIXED);
                    c0985f.m23331Y0(i5);
                    c1014o.m23090h(true);
                    if (c0985f.m23346R() != C0982e.EnumC0984b.WRAP_CONTENT) {
                        Iterator<C1014o> it15 = arrayList7.iterator();
                        C1014o c1014o5 = null;
                        int i6 = 0;
                        while (it15.hasNext()) {
                            C1014o next2 = it15.next();
                            if (next2.m23094d() != 0) {
                                next2.m23090h(false);
                                int m23092f2 = next2.m23092f(c0985f.m23256x1(), 1);
                                if (m23092f2 > i6) {
                                    c1014o5 = next2;
                                    i6 = m23092f2;
                                }
                            }
                        }
                        if (c1014o5 != null) {
                            c0985f.m23339U0(C0982e.EnumC0984b.FIXED);
                            c0985f.m23286z0(i6);
                            c1014o5.m23090h(true);
                            c1014o2 = c1014o5;
                            return c1014o == null || c1014o2 != null;
                        }
                    }
                    c1014o2 = null;
                    if (c1014o == null) {
                    }
                }
            }
            c1014o = null;
            if (c0985f.m23346R() != C0982e.EnumC0984b.WRAP_CONTENT) {
            }
            c1014o2 = null;
            if (c1014o == null) {
            }
        }
        throw null;
    }

    /* renamed from: d */
    public static boolean m23107d(C0982e.EnumC0984b enumC0984b, C0982e.EnumC0984b enumC0984b2, C0982e.EnumC0984b enumC0984b3, C0982e.EnumC0984b enumC0984b4) {
        C0982e.EnumC0984b enumC0984b5;
        C0982e.EnumC0984b enumC0984b6;
        C0982e.EnumC0984b enumC0984b7 = C0982e.EnumC0984b.FIXED;
        return (enumC0984b3 == enumC0984b7 || enumC0984b3 == (enumC0984b6 = C0982e.EnumC0984b.WRAP_CONTENT) || (enumC0984b3 == C0982e.EnumC0984b.MATCH_PARENT && enumC0984b != enumC0984b6)) || (enumC0984b4 == enumC0984b7 || enumC0984b4 == (enumC0984b5 = C0982e.EnumC0984b.WRAP_CONTENT) || (enumC0984b4 == C0982e.EnumC0984b.MATCH_PARENT && enumC0984b2 != enumC0984b5));
    }
}
