package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0950a;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;
import p006b.p021e.p024b.p025k.C0960g;
import p006b.p021e.p024b.p025k.C0962h;
import p006b.p021e.p024b.p025k.C0965j;
import p006b.p021e.p024b.p025k.p026n.C0970b;

/* renamed from: b.e.b.k.n.i */
/* loaded from: classes.dex */
public class C0980i {
    /* renamed from: a */
    public static C0988o m5700a(C0956e c0956e, int i, ArrayList<C0988o> arrayList, C0988o c0988o) {
        C0953d c0953d;
        int mo5740f1;
        int i2 = i == 0 ? c0956e.f5155L0 : c0956e.f5157M0;
        int i3 = 0;
        if (i2 != -1 && (c0988o == null || i2 != c0988o.f5377c)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                C0988o c0988o2 = arrayList.get(i4);
                if (c0988o2.mo5795c() == i2) {
                    if (c0988o != null) {
                        c0988o.mo5798g(i, c0988o2);
                        arrayList.remove(c0988o);
                    }
                    c0988o = c0988o2;
                } else {
                    i4++;
                }
            }
        } else if (i2 != -1) {
            return c0988o;
        }
        if (c0988o == null) {
            if ((c0956e instanceof C0965j) && (mo5740f1 = ((C0965j) c0956e).mo5740f1(i)) != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    C0988o c0988o3 = arrayList.get(i5);
                    if (c0988o3.mo5795c() == mo5740f1) {
                        c0988o = c0988o3;
                        break;
                    }
                    i5++;
                }
            }
            if (c0988o == null) {
                c0988o = new C0988o(i);
            }
            arrayList.add(c0988o);
        }
        if (c0988o.mo5793a(c0956e)) {
            if (c0956e instanceof C0962h) {
                C0962h c0962h = (C0962h) c0956e;
                C0953d mo5726e1 = c0962h.mo5726e1();
                if (c0962h.mo5727f1() == 0) {
                    i3 = 1;
                }
                mo5726e1.mo5555c(i3, arrayList, c0988o);
            }
            int mo5795c = c0988o.mo5795c();
            if (i == 0) {
                c0956e.f5155L0 = mo5795c;
                c0956e.f5152K.mo5555c(i, arrayList, c0988o);
                c0953d = c0956e.f5156M;
            } else {
                c0956e.f5157M0 = mo5795c;
                c0956e.f5154L.mo5555c(i, arrayList, c0988o);
                c0956e.f5159O.mo5555c(i, arrayList, c0988o);
                c0953d = c0956e.f5158N;
            }
            c0953d.mo5555c(i, arrayList, c0988o);
            c0956e.f5162R.mo5555c(i, arrayList, c0988o);
        }
        return c0988o;
    }

    /* renamed from: b */
    private static C0988o m5701b(ArrayList<C0988o> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0988o c0988o = arrayList.get(i2);
            if (i == c0988o.f5377c) {
                return c0988o;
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
    public static boolean m5702c(C0959f c0959f, C0970b.AbstractC0972b abstractC0972b) {
        C0988o c0988o;
        C0988o c0988o2;
        C0950a c0950a;
        ArrayList<C0956e> mo5762e1 = c0959f.mo5762e1();
        int size = mo5762e1.size();
        for (int i = 0; i < size; i++) {
            C0956e c0956e = mo5762e1.get(i);
            if (!m5703d(c0959f.mo5577B(), c0959f.mo5609R(), c0956e.mo5577B(), c0956e.mo5609R()) || (c0956e instanceof C0960g)) {
                return false;
            }
        }
        if (c0959f.f5228S0 == null) {
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            ArrayList arrayList3 = null;
            ArrayList arrayList4 = null;
            ArrayList arrayList5 = null;
            ArrayList arrayList6 = null;
            for (int i2 = 0; i2 < size; i2++) {
                C0956e c0956e2 = mo5762e1.get(i2);
                if (!m5703d(c0959f.mo5577B(), c0959f.mo5609R(), c0956e2.mo5577B(), c0956e2.mo5609R())) {
                    C0959f.m5506F1(c0956e2, abstractC0972b, c0959f.f5252q1, C0970b.C0971a.f5324a);
                }
                boolean z = c0956e2 instanceof C0962h;
                if (z) {
                    C0962h c0962h = (C0962h) c0956e2;
                    if (c0962h.mo5727f1() == 0) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(c0962h);
                    }
                    if (c0962h.mo5727f1() == 1) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c0962h);
                    }
                }
                if (c0956e2 instanceof C0965j) {
                    if (c0956e2 instanceof C0950a) {
                        C0950a c0950a2 = (C0950a) c0956e2;
                        if (c0950a2.mo5545k1() == 0) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c0950a2);
                        }
                        int mo5545k1 = c0950a2.mo5545k1();
                        c0950a = c0950a2;
                        if (mo5545k1 == 1) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                c0950a = c0950a2;
                            }
                        }
                    } else {
                        C0965j c0965j = (C0965j) c0956e2;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c0965j);
                        c0950a = c0965j;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            c0950a = c0965j;
                        }
                    }
                    arrayList4.add(c0950a);
                }
                if (c0956e2.f5152K.f5126f == null && c0956e2.f5156M.f5126f == null && !z && !(c0956e2 instanceof C0950a)) {
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                    }
                    arrayList5.add(c0956e2);
                }
                if (c0956e2.f5154L.f5126f == null && c0956e2.f5158N.f5126f == null && c0956e2.f5159O.f5126f == null && !z && !(c0956e2 instanceof C0950a)) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(c0956e2);
                }
            }
            ArrayList<C0988o> arrayList7 = new ArrayList<>();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m5700a((C0962h) it.next(), 0, arrayList7, null);
                }
            }
            int i3 = 0;
            C0988o c0988o3 = null;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C0965j c0965j2 = (C0965j) it2.next();
                    C0988o m5700a = m5700a(c0965j2, i3, arrayList7, c0988o3);
                    c0965j2.mo5739e1(arrayList7, i3, m5700a);
                    m5700a.mo5794b(arrayList7);
                    i3 = 0;
                    c0988o3 = null;
                }
            }
            C0953d mo5650p = c0959f.mo5650p(C0953d.EnumC0955b.LEFT);
            if (mo5650p.mo5556d() != null) {
                Iterator<C0953d> it3 = mo5650p.mo5556d().iterator();
                while (it3.hasNext()) {
                    m5700a(it3.next().f5124d, 0, arrayList7, null);
                }
            }
            C0953d mo5650p2 = c0959f.mo5650p(C0953d.EnumC0955b.RIGHT);
            if (mo5650p2.mo5556d() != null) {
                Iterator<C0953d> it4 = mo5650p2.mo5556d().iterator();
                while (it4.hasNext()) {
                    m5700a(it4.next().f5124d, 0, arrayList7, null);
                }
            }
            C0953d mo5650p3 = c0959f.mo5650p(C0953d.EnumC0955b.CENTER);
            if (mo5650p3.mo5556d() != null) {
                Iterator<C0953d> it5 = mo5650p3.mo5556d().iterator();
                while (it5.hasNext()) {
                    m5700a(it5.next().f5124d, 0, arrayList7, null);
                }
            }
            C0988o c0988o4 = null;
            if (arrayList5 != null) {
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    m5700a((C0956e) it6.next(), 0, arrayList7, null);
                }
            }
            if (arrayList3 != null) {
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    m5700a((C0962h) it7.next(), 1, arrayList7, null);
                }
            }
            if (arrayList4 != null) {
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    C0965j c0965j3 = (C0965j) it8.next();
                    C0988o m5700a2 = m5700a(c0965j3, 1, arrayList7, c0988o4);
                    c0965j3.mo5739e1(arrayList7, 1, m5700a2);
                    m5700a2.mo5794b(arrayList7);
                    c0988o4 = null;
                }
            }
            C0953d mo5650p4 = c0959f.mo5650p(C0953d.EnumC0955b.TOP);
            if (mo5650p4.mo5556d() != null) {
                Iterator<C0953d> it9 = mo5650p4.mo5556d().iterator();
                while (it9.hasNext()) {
                    m5700a(it9.next().f5124d, 1, arrayList7, null);
                }
            }
            C0953d mo5650p5 = c0959f.mo5650p(C0953d.EnumC0955b.BASELINE);
            if (mo5650p5.mo5556d() != null) {
                Iterator<C0953d> it10 = mo5650p5.mo5556d().iterator();
                while (it10.hasNext()) {
                    m5700a(it10.next().f5124d, 1, arrayList7, null);
                }
            }
            C0953d mo5650p6 = c0959f.mo5650p(C0953d.EnumC0955b.BOTTOM);
            if (mo5650p6.mo5556d() != null) {
                Iterator<C0953d> it11 = mo5650p6.mo5556d().iterator();
                while (it11.hasNext()) {
                    m5700a(it11.next().f5124d, 1, arrayList7, null);
                }
            }
            C0953d mo5650p7 = c0959f.mo5650p(C0953d.EnumC0955b.CENTER);
            if (mo5650p7.mo5556d() != null) {
                Iterator<C0953d> it12 = mo5650p7.mo5556d().iterator();
                while (it12.hasNext()) {
                    m5700a(it12.next().f5124d, 1, arrayList7, null);
                }
            }
            if (arrayList6 != null) {
                Iterator it13 = arrayList6.iterator();
                while (it13.hasNext()) {
                    m5700a((C0956e) it13.next(), 1, arrayList7, null);
                }
            }
            for (int i4 = 0; i4 < size; i4++) {
                C0956e c0956e3 = mo5762e1.get(i4);
                if (c0956e3.mo5640j0()) {
                    C0988o m5701b = m5701b(arrayList7, c0956e3.f5155L0);
                    C0988o m5701b2 = m5701b(arrayList7, c0956e3.f5157M0);
                    if (m5701b != null && m5701b2 != null) {
                        m5701b.mo5798g(0, m5701b2);
                        m5701b2.mo5800i(2);
                        arrayList7.remove(m5701b);
                    }
                }
            }
            if (arrayList7.size() <= 1) {
                return false;
            }
            if (c0959f.mo5577B() == C0956e.EnumC0958b.WRAP_CONTENT) {
                Iterator<C0988o> it14 = arrayList7.iterator();
                int i5 = 0;
                c0988o = null;
                while (it14.hasNext()) {
                    C0988o next = it14.next();
                    if (next.mo5796d() != 1) {
                        next.mo5799h(false);
                        int mo5797f = next.mo5797f(c0959f.mo5695x1(), 0);
                        if (mo5797f > i5) {
                            c0988o = next;
                            i5 = mo5797f;
                        }
                    }
                }
                if (c0988o != null) {
                    c0959f.mo5582D0(C0956e.EnumC0958b.FIXED);
                    c0959f.mo5624Y0(i5);
                    c0988o.mo5799h(true);
                    if (c0959f.mo5609R() != C0956e.EnumC0958b.WRAP_CONTENT) {
                        Iterator<C0988o> it15 = arrayList7.iterator();
                        C0988o c0988o5 = null;
                        int i6 = 0;
                        while (it15.hasNext()) {
                            C0988o next2 = it15.next();
                            if (next2.mo5796d() != 0) {
                                next2.mo5799h(false);
                                int mo5797f2 = next2.mo5797f(c0959f.mo5695x1(), 1);
                                if (mo5797f2 > i6) {
                                    c0988o5 = next2;
                                    i6 = mo5797f2;
                                }
                            }
                        }
                        if (c0988o5 != null) {
                            c0959f.mo5616U0(C0956e.EnumC0958b.FIXED);
                            c0959f.mo5671z0(i6);
                            c0988o5.mo5799h(true);
                            c0988o2 = c0988o5;
                            return c0988o == null || c0988o2 != null;
                        }
                    }
                    c0988o2 = null;
                    if (c0988o == null) {
                    }
                }
            }
            c0988o = null;
            if (c0959f.mo5609R() != C0956e.EnumC0958b.WRAP_CONTENT) {
            }
            c0988o2 = null;
            if (c0988o == null) {
            }
        }
        throw null;
    }

    /* renamed from: d */
    public static boolean m5703d(C0956e.EnumC0958b enumC0958b, C0956e.EnumC0958b enumC0958b2, C0956e.EnumC0958b enumC0958b3, C0956e.EnumC0958b enumC0958b4) {
        C0956e.EnumC0958b enumC0958b5;
        C0956e.EnumC0958b enumC0958b6;
        C0956e.EnumC0958b enumC0958b7 = C0956e.EnumC0958b.FIXED;
        return (enumC0958b3 == enumC0958b7 || enumC0958b3 == (enumC0958b6 = C0956e.EnumC0958b.WRAP_CONTENT) || (enumC0958b3 == C0956e.EnumC0958b.MATCH_PARENT && enumC0958b != enumC0958b6)) || (enumC0958b4 == enumC0958b7 || enumC0958b4 == (enumC0958b5 = C0956e.EnumC0958b.WRAP_CONTENT) || (enumC0958b4 == C0956e.EnumC0958b.MATCH_PARENT && enumC0958b2 != enumC0958b5));
    }
}
