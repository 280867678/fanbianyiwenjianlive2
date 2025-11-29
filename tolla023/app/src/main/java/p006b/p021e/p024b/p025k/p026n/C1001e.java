package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;
import p006b.p021e.p024b.p025k.C0988h;
import p006b.p021e.p024b.p025k.C0991j;
import p006b.p021e.p024b.p025k.p026n.C0996b;

/* renamed from: b.e.b.k.n.e */
/* loaded from: classes.dex */
public class C1001e {

    /* renamed from: a */
    private C0985f f5330a;

    /* renamed from: d */
    private C0985f f5333d;

    /* renamed from: b */
    private boolean f5331b = true;

    /* renamed from: c */
    private boolean f5332c = true;

    /* renamed from: e */
    private ArrayList<AbstractC1016p> f5334e = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C1011m> f5335f = new ArrayList<>();

    /* renamed from: g */
    private C0996b.AbstractC0998b f5336g = null;

    /* renamed from: h */
    private C0996b.C0997a f5337h = new C0996b.C0997a();

    /* renamed from: i */
    ArrayList<C1011m> f5338i = new ArrayList<>();

    public C1001e(C0985f c0985f) {
        this.f5330a = c0985f;
        this.f5333d = c0985f;
    }

    /* renamed from: a */
    private void m23136a(C1002f c1002f, int i, int i2, C1002f c1002f2, ArrayList<C1011m> arrayList, C1011m c1011m) {
        AbstractC1016p abstractC1016p = c1002f.f5342d;
        if (abstractC1016p.f5383c == null) {
            C0985f c0985f = this.f5330a;
            if (abstractC1016p == c0985f.f5171f || abstractC1016p == c0985f.f5173g) {
                return;
            }
            if (c1011m == null) {
                c1011m = new C1011m(abstractC1016p, i2);
                arrayList.add(c1011m);
            }
            abstractC1016p.f5383c = c1011m;
            c1011m.m23102a(abstractC1016p);
            for (AbstractC1000d abstractC1000d : abstractC1016p.f5388h.f5349k) {
                if (abstractC1000d instanceof C1002f) {
                    m23136a((C1002f) abstractC1000d, i, 0, c1002f2, arrayList, c1011m);
                }
            }
            for (AbstractC1000d abstractC1000d2 : abstractC1016p.f5389i.f5349k) {
                if (abstractC1000d2 instanceof C1002f) {
                    m23136a((C1002f) abstractC1000d2, i, 1, c1002f2, arrayList, c1011m);
                }
            }
            if (i == 1 && (abstractC1016p instanceof C1012n)) {
                for (AbstractC1000d abstractC1000d3 : ((C1012n) abstractC1016p).f5363k.f5349k) {
                    if (abstractC1000d3 instanceof C1002f) {
                        m23136a((C1002f) abstractC1000d3, i, 2, c1002f2, arrayList, c1011m);
                    }
                }
            }
            for (C1002f c1002f3 : abstractC1016p.f5388h.f5350l) {
                if (c1002f3 == c1002f2) {
                    c1011m.f5357c = true;
                }
                m23136a(c1002f3, i, 0, c1002f2, arrayList, c1011m);
            }
            for (C1002f c1002f4 : abstractC1016p.f5389i.f5350l) {
                if (c1002f4 == c1002f2) {
                    c1011m.f5357c = true;
                }
                m23136a(c1002f4, i, 1, c1002f2, arrayList, c1011m);
            }
            if (i != 1 || !(abstractC1016p instanceof C1012n)) {
                return;
            }
            for (C1002f c1002f5 : ((C1012n) abstractC1016p).f5363k.f5350l) {
                m23136a(c1002f5, i, 2, c1002f2, arrayList, c1011m);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
        if (r2.f5195r == 0) goto L30;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m23135b(C0985f c0985f) {
        int i;
        C0982e.EnumC0984b enumC0984b;
        int i2;
        C0982e.EnumC0984b enumC0984b2;
        C1001e c1001e;
        C0982e c0982e;
        C1004g c1004g;
        int m23289y;
        C0982e.EnumC0984b enumC0984b3;
        C0982e.EnumC0984b enumC0984b4;
        Iterator<C0982e> it = c0985f.f5311N0.iterator();
        while (it.hasNext()) {
            C0982e next = it.next();
            C0982e.EnumC0984b[] enumC0984bArr = next.f5157V;
            C0982e.EnumC0984b enumC0984b5 = enumC0984bArr[0];
            C0982e.EnumC0984b enumC0984b6 = enumC0984bArr[1];
            if (next.m23342T() != 8) {
                if (next.f5203v < 1.0f && enumC0984b5 == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    next.f5193q = 2;
                }
                if (next.f5209y < 1.0f && enumC0984b6 == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    next.f5195r = 2;
                }
                if (next.m23293w() > 0.0f) {
                    C0982e.EnumC0984b enumC0984b7 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                    if (enumC0984b5 == enumC0984b7 && (enumC0984b6 == C0982e.EnumC0984b.WRAP_CONTENT || enumC0984b6 == C0982e.EnumC0984b.FIXED)) {
                        next.f5193q = 3;
                    } else {
                        if (enumC0984b6 != enumC0984b7 || (enumC0984b5 != C0982e.EnumC0984b.WRAP_CONTENT && enumC0984b5 != C0982e.EnumC0984b.FIXED)) {
                            if (enumC0984b5 == enumC0984b7 && enumC0984b6 == enumC0984b7) {
                                if (next.f5193q == 0) {
                                    next.f5193q = 3;
                                }
                            }
                        }
                        next.f5195r = 3;
                    }
                }
                C0982e.EnumC0984b enumC0984b8 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (enumC0984b5 == enumC0984b8 && next.f5193q == 1 && (next.f5143K.f5117f == null || next.f5147M.f5117f == null)) {
                    enumC0984b5 = C0982e.EnumC0984b.WRAP_CONTENT;
                }
                C0982e.EnumC0984b enumC0984b9 = enumC0984b5;
                if (enumC0984b6 == enumC0984b8 && next.f5195r == 1 && (next.f5145L.f5117f == null || next.f5149N.f5117f == null)) {
                    enumC0984b6 = C0982e.EnumC0984b.WRAP_CONTENT;
                }
                C0982e.EnumC0984b enumC0984b10 = enumC0984b6;
                C1009l c1009l = next.f5171f;
                c1009l.f5384d = enumC0984b9;
                int i3 = next.f5193q;
                c1009l.f5381a = i3;
                C1012n c1012n = next.f5173g;
                c1012n.f5384d = enumC0984b10;
                int i4 = next.f5195r;
                c1012n.f5381a = i4;
                C0982e.EnumC0984b enumC0984b11 = C0982e.EnumC0984b.MATCH_PARENT;
                if ((enumC0984b9 == enumC0984b11 || enumC0984b9 == C0982e.EnumC0984b.FIXED || enumC0984b9 == C0982e.EnumC0984b.WRAP_CONTENT) && (enumC0984b10 == enumC0984b11 || enumC0984b10 == C0982e.EnumC0984b.FIXED || enumC0984b10 == C0982e.EnumC0984b.WRAP_CONTENT)) {
                    int m23340U = next.m23340U();
                    if (enumC0984b9 == enumC0984b11) {
                        i = (c0985f.m23340U() - next.f5143K.f5118g) - next.f5147M.f5118g;
                        enumC0984b = C0982e.EnumC0984b.FIXED;
                    } else {
                        i = m23340U;
                        enumC0984b = enumC0984b9;
                    }
                    int m23289y2 = next.m23289y();
                    if (enumC0984b10 == enumC0984b11) {
                        i2 = (c0985f.m23289y() - next.f5145L.f5118g) - next.f5149N.f5118g;
                        enumC0984b2 = C0982e.EnumC0984b.FIXED;
                    } else {
                        i2 = m23289y2;
                        enumC0984b2 = enumC0984b10;
                    }
                    c1001e = this;
                    c0982e = next;
                } else {
                    if (enumC0984b9 == enumC0984b8 && (enumC0984b10 == (enumC0984b4 = C0982e.EnumC0984b.WRAP_CONTENT) || enumC0984b10 == C0982e.EnumC0984b.FIXED)) {
                        if (i3 == 3) {
                            if (enumC0984b10 == enumC0984b4) {
                                m23125l(next, enumC0984b4, 0, enumC0984b4, 0);
                            }
                            i2 = next.m23289y();
                            i = (int) ((i2 * next.f5161Z) + 0.5f);
                            enumC0984b2 = C0982e.EnumC0984b.FIXED;
                            c1001e = this;
                            c0982e = next;
                            enumC0984b = enumC0984b2;
                        } else if (i3 == 1) {
                            m23125l(next, enumC0984b4, 0, enumC0984b10, 0);
                            c1004g = next.f5171f.f5385e;
                            m23289y = next.m23340U();
                            c1004g.f5351m = m23289y;
                        } else if (i3 == 2) {
                            C0982e.EnumC0984b[] enumC0984bArr2 = c0985f.f5157V;
                            C0982e.EnumC0984b enumC0984b12 = enumC0984bArr2[0];
                            C0982e.EnumC0984b enumC0984b13 = C0982e.EnumC0984b.FIXED;
                            if (enumC0984b12 == enumC0984b13 || enumC0984bArr2[0] == enumC0984b11) {
                                i2 = next.m23289y();
                                c1001e = this;
                                c0982e = next;
                                enumC0984b = enumC0984b13;
                                i = (int) ((next.f5203v * c0985f.m23340U()) + 0.5f);
                                enumC0984b2 = enumC0984b10;
                            }
                        } else {
                            C0979d[] c0979dArr = next.f5154S;
                            if (c0979dArr[0].f5117f == null || c0979dArr[1].f5117f == null) {
                                i = 0;
                                i2 = 0;
                                c1001e = this;
                                c0982e = next;
                                enumC0984b = enumC0984b4;
                                enumC0984b2 = enumC0984b10;
                            }
                        }
                    }
                    if (enumC0984b10 == enumC0984b8 && (enumC0984b9 == (enumC0984b3 = C0982e.EnumC0984b.WRAP_CONTENT) || enumC0984b9 == C0982e.EnumC0984b.FIXED)) {
                        if (i4 == 3) {
                            if (enumC0984b9 == enumC0984b3) {
                                m23125l(next, enumC0984b3, 0, enumC0984b3, 0);
                            }
                            i = next.m23340U();
                            float f = next.f5161Z;
                            if (next.m23291x() == -1) {
                                f = 1.0f / f;
                            }
                            i2 = (int) ((i * f) + 0.5f);
                            enumC0984b2 = C0982e.EnumC0984b.FIXED;
                            c1001e = this;
                            c0982e = next;
                            enumC0984b = enumC0984b2;
                        } else if (i4 == 1) {
                            m23125l(next, enumC0984b9, 0, enumC0984b3, 0);
                            c1004g = next.f5173g.f5385e;
                            m23289y = next.m23289y();
                            c1004g.f5351m = m23289y;
                        } else if (i4 == 2) {
                            C0982e.EnumC0984b[] enumC0984bArr3 = c0985f.f5157V;
                            C0982e.EnumC0984b enumC0984b14 = enumC0984bArr3[1];
                            C0982e.EnumC0984b enumC0984b15 = C0982e.EnumC0984b.FIXED;
                            if (enumC0984b14 == enumC0984b15 || enumC0984bArr3[1] == enumC0984b11) {
                                float f2 = next.f5209y;
                                i = next.m23340U();
                                i2 = (int) ((f2 * c0985f.m23289y()) + 0.5f);
                                c1001e = this;
                                c0982e = next;
                                enumC0984b = enumC0984b9;
                                enumC0984b2 = enumC0984b15;
                            }
                        } else {
                            C0979d[] c0979dArr2 = next.f5154S;
                            if (c0979dArr2[2].f5117f == null || c0979dArr2[3].f5117f == null) {
                                i = 0;
                                i2 = 0;
                                c1001e = this;
                                c0982e = next;
                                enumC0984b = enumC0984b3;
                                enumC0984b2 = enumC0984b10;
                            }
                        }
                    }
                    if (enumC0984b9 == enumC0984b8 && enumC0984b10 == enumC0984b8) {
                        if (i3 == 1 || i4 == 1) {
                            C0982e.EnumC0984b enumC0984b16 = C0982e.EnumC0984b.WRAP_CONTENT;
                            m23125l(next, enumC0984b16, 0, enumC0984b16, 0);
                            next.f5171f.f5385e.f5351m = next.m23340U();
                            c1004g = next.f5173g.f5385e;
                            m23289y = next.m23289y();
                            c1004g.f5351m = m23289y;
                        } else if (i4 == 2 && i3 == 2) {
                            C0982e.EnumC0984b[] enumC0984bArr4 = c0985f.f5157V;
                            C0982e.EnumC0984b enumC0984b17 = enumC0984bArr4[0];
                            enumC0984b2 = C0982e.EnumC0984b.FIXED;
                            if (enumC0984b17 == enumC0984b2 || enumC0984bArr4[0] == enumC0984b2) {
                                if (enumC0984bArr4[1] == enumC0984b2 || enumC0984bArr4[1] == enumC0984b2) {
                                    float f3 = next.f5203v;
                                    float f4 = next.f5209y;
                                    i = (int) ((f3 * c0985f.m23340U()) + 0.5f);
                                    i2 = (int) ((f4 * c0985f.m23289y()) + 0.5f);
                                    c1001e = this;
                                    c0982e = next;
                                    enumC0984b = enumC0984b2;
                                }
                            }
                        }
                    }
                }
                c1001e.m23125l(c0982e, enumC0984b, i, enumC0984b2, i2);
                next.f5171f.f5385e.mo23120d(next.m23340U());
                next.f5173g.f5385e.mo23120d(next.m23289y());
            }
            next.f5163b = true;
        }
        return false;
    }

    /* renamed from: e */
    private int m23132e(C0985f c0985f, int i) {
        int size = this.f5338i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, this.f5338i.get(i2).m23101b(c0985f, i));
        }
        return (int) j;
    }

    /* renamed from: i */
    private void m23128i(AbstractC1016p abstractC1016p, int i, ArrayList<C1011m> arrayList) {
        for (AbstractC1000d abstractC1000d : abstractC1016p.f5388h.f5349k) {
            if (abstractC1000d instanceof C1002f) {
                m23136a((C1002f) abstractC1000d, i, 0, abstractC1016p.f5389i, arrayList, null);
            } else if (abstractC1000d instanceof AbstractC1016p) {
                m23136a(((AbstractC1016p) abstractC1000d).f5388h, i, 0, abstractC1016p.f5389i, arrayList, null);
            }
        }
        for (AbstractC1000d abstractC1000d2 : abstractC1016p.f5389i.f5349k) {
            if (abstractC1000d2 instanceof C1002f) {
                m23136a((C1002f) abstractC1000d2, i, 1, abstractC1016p.f5388h, arrayList, null);
            } else if (abstractC1000d2 instanceof AbstractC1016p) {
                m23136a(((AbstractC1016p) abstractC1000d2).f5389i, i, 1, abstractC1016p.f5388h, arrayList, null);
            }
        }
        if (i == 1) {
            for (AbstractC1000d abstractC1000d3 : ((C1012n) abstractC1016p).f5363k.f5349k) {
                if (abstractC1000d3 instanceof C1002f) {
                    m23136a((C1002f) abstractC1000d3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    /* renamed from: l */
    private void m23125l(C0982e c0982e, C0982e.EnumC0984b enumC0984b, int i, C0982e.EnumC0984b enumC0984b2, int i2) {
        C0996b.C0997a c0997a = this.f5337h;
        c0997a.f5318d = enumC0984b;
        c0997a.f5319e = enumC0984b2;
        c0997a.f5320f = i;
        c0997a.f5321g = i2;
        this.f5336g.mo23140b(c0982e, c0997a);
        c0982e.m23331Y0(this.f5337h.f5322h);
        c0982e.m23286z0(this.f5337h.f5323i);
        c0982e.m23288y0(this.f5337h.f5325k);
        c0982e.m23307o0(this.f5337h.f5324j);
    }

    /* renamed from: c */
    public void m23134c() {
        m23133d(this.f5334e);
        this.f5338i.clear();
        C1011m.f5355a = 0;
        m23128i(this.f5330a.f5171f, 0, this.f5338i);
        m23128i(this.f5330a.f5173g, 1, this.f5338i);
        this.f5331b = false;
    }

    /* renamed from: d */
    public void m23133d(ArrayList<AbstractC1016p> arrayList) {
        AbstractC1016p c1007j;
        arrayList.clear();
        this.f5333d.f5171f.mo23082f();
        this.f5333d.f5173g.mo23082f();
        arrayList.add(this.f5333d.f5171f);
        arrayList.add(this.f5333d.f5173g);
        Iterator<C0982e> it = this.f5333d.f5311N0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C0982e next = it.next();
            if (next instanceof C0988h) {
                c1007j = new C1007j(next);
            } else {
                if (next.m23324c0()) {
                    if (next.f5167d == null) {
                        next.f5167d = new C0999c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f5167d);
                } else {
                    arrayList.add(next.f5171f);
                }
                if (next.m23320e0()) {
                    if (next.f5169e == null) {
                        next.f5169e = new C0999c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f5169e);
                } else {
                    arrayList.add(next.f5173g);
                }
                if (next instanceof C0991j) {
                    c1007j = new C1008k(next);
                }
            }
            arrayList.add(c1007j);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC1016p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo23082f();
        }
        Iterator<AbstractC1016p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC1016p next2 = it3.next();
            if (next2.f5382b != this.f5333d) {
                next2.mo23084d();
            }
        }
    }

    /* renamed from: f */
    public boolean m23131f(boolean z) {
        boolean z2;
        boolean z3 = true;
        boolean z4 = z & true;
        if (this.f5331b || this.f5332c) {
            Iterator<C0982e> it = this.f5330a.f5311N0.iterator();
            while (it.hasNext()) {
                C0982e next = it.next();
                next.m23308o();
                next.f5163b = false;
                next.f5171f.m23103r();
                next.f5173g.m23098q();
            }
            this.f5330a.m23308o();
            C0985f c0985f = this.f5330a;
            c0985f.f5163b = false;
            c0985f.f5171f.m23103r();
            this.f5330a.f5173g.m23098q();
            this.f5332c = false;
        }
        if (m23135b(this.f5333d)) {
            return false;
        }
        this.f5330a.m23329Z0(0);
        this.f5330a.m23327a1(0);
        C0982e.EnumC0984b m23295v = this.f5330a.m23295v(0);
        C0982e.EnumC0984b m23295v2 = this.f5330a.m23295v(1);
        if (this.f5331b) {
            m23134c();
        }
        int m23338V = this.f5330a.m23338V();
        int m23336W = this.f5330a.m23336W();
        this.f5330a.f5171f.f5388h.mo23120d(m23338V);
        this.f5330a.f5173g.f5388h.mo23120d(m23336W);
        m23124m();
        C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.WRAP_CONTENT;
        if (m23295v == enumC0984b || m23295v2 == enumC0984b) {
            if (z4) {
                Iterator<AbstractC1016p> it2 = this.f5334e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().mo23075m()) {
                            z4 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z4 && m23295v == C0982e.EnumC0984b.WRAP_CONTENT) {
                this.f5330a.m23373D0(C0982e.EnumC0984b.FIXED);
                C0985f c0985f2 = this.f5330a;
                c0985f2.m23331Y0(m23132e(c0985f2, 0));
                C0985f c0985f3 = this.f5330a;
                c0985f3.f5171f.f5385e.mo23120d(c0985f3.m23340U());
            }
            if (z4 && m23295v2 == C0982e.EnumC0984b.WRAP_CONTENT) {
                this.f5330a.m23339U0(C0982e.EnumC0984b.FIXED);
                C0985f c0985f4 = this.f5330a;
                c0985f4.m23286z0(m23132e(c0985f4, 1));
                C0985f c0985f5 = this.f5330a;
                c0985f5.f5173g.f5385e.mo23120d(c0985f5.m23289y());
            }
        }
        C0985f c0985f6 = this.f5330a;
        C0982e.EnumC0984b[] enumC0984bArr = c0985f6.f5157V;
        C0982e.EnumC0984b enumC0984b2 = enumC0984bArr[0];
        C0982e.EnumC0984b enumC0984b3 = C0982e.EnumC0984b.FIXED;
        if (enumC0984b2 == enumC0984b3 || enumC0984bArr[0] == C0982e.EnumC0984b.MATCH_PARENT) {
            int m23340U = c0985f6.m23340U() + m23338V;
            this.f5330a.f5171f.f5389i.mo23120d(m23340U);
            this.f5330a.f5171f.f5385e.mo23120d(m23340U - m23338V);
            m23124m();
            C0985f c0985f7 = this.f5330a;
            C0982e.EnumC0984b[] enumC0984bArr2 = c0985f7.f5157V;
            if (enumC0984bArr2[1] == enumC0984b3 || enumC0984bArr2[1] == C0982e.EnumC0984b.MATCH_PARENT) {
                int m23289y = c0985f7.m23289y() + m23336W;
                this.f5330a.f5173g.f5389i.mo23120d(m23289y);
                this.f5330a.f5173g.f5385e.mo23120d(m23289y - m23336W);
            }
            m23124m();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<AbstractC1016p> it3 = this.f5334e.iterator();
        while (it3.hasNext()) {
            AbstractC1016p next2 = it3.next();
            if (next2.f5382b != this.f5330a || next2.f5387g) {
                next2.mo23083e();
            }
        }
        Iterator<AbstractC1016p> it4 = this.f5334e.iterator();
        while (it4.hasNext()) {
            AbstractC1016p next3 = it4.next();
            if (z2 || next3.f5382b != this.f5330a) {
                if (!next3.f5388h.f5348j || ((!next3.f5389i.f5348j && !(next3 instanceof C1007j)) || (!next3.f5385e.f5348j && !(next3 instanceof C0999c) && !(next3 instanceof C1007j)))) {
                    z3 = false;
                    break;
                }
            }
        }
        this.f5330a.m23373D0(m23295v);
        this.f5330a.m23339U0(m23295v2);
        return z3;
    }

    /* renamed from: g */
    public boolean m23130g(boolean z) {
        if (this.f5331b) {
            Iterator<C0982e> it = this.f5330a.f5311N0.iterator();
            while (it.hasNext()) {
                C0982e next = it.next();
                next.m23308o();
                next.f5163b = false;
                C1009l c1009l = next.f5171f;
                c1009l.f5385e.f5348j = false;
                c1009l.f5387g = false;
                c1009l.m23103r();
                C1012n c1012n = next.f5173g;
                c1012n.f5385e.f5348j = false;
                c1012n.f5387g = false;
                c1012n.m23098q();
            }
            this.f5330a.m23308o();
            C0985f c0985f = this.f5330a;
            c0985f.f5163b = false;
            C1009l c1009l2 = c0985f.f5171f;
            c1009l2.f5385e.f5348j = false;
            c1009l2.f5387g = false;
            c1009l2.m23103r();
            C1012n c1012n2 = this.f5330a.f5173g;
            c1012n2.f5385e.f5348j = false;
            c1012n2.f5387g = false;
            c1012n2.m23098q();
            m23134c();
        }
        if (m23135b(this.f5333d)) {
            return false;
        }
        this.f5330a.m23329Z0(0);
        this.f5330a.m23327a1(0);
        this.f5330a.f5171f.f5388h.mo23120d(0);
        this.f5330a.f5173g.f5388h.mo23120d(0);
        return true;
    }

    /* renamed from: h */
    public boolean m23129h(boolean z, int i) {
        boolean z2;
        C0982e.EnumC0984b enumC0984b;
        C1004g c1004g;
        int m23289y;
        boolean z3 = true;
        boolean z4 = z & true;
        C0982e.EnumC0984b m23295v = this.f5330a.m23295v(0);
        C0982e.EnumC0984b m23295v2 = this.f5330a.m23295v(1);
        int m23338V = this.f5330a.m23338V();
        int m23336W = this.f5330a.m23336W();
        if (z4 && (m23295v == (enumC0984b = C0982e.EnumC0984b.WRAP_CONTENT) || m23295v2 == enumC0984b)) {
            Iterator<AbstractC1016p> it = this.f5334e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC1016p next = it.next();
                if (next.f5386f == i && !next.mo23075m()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && m23295v == C0982e.EnumC0984b.WRAP_CONTENT) {
                    this.f5330a.m23373D0(C0982e.EnumC0984b.FIXED);
                    C0985f c0985f = this.f5330a;
                    c0985f.m23331Y0(m23132e(c0985f, 0));
                    C0985f c0985f2 = this.f5330a;
                    c1004g = c0985f2.f5171f.f5385e;
                    m23289y = c0985f2.m23340U();
                    c1004g.mo23120d(m23289y);
                }
            } else if (z4 && m23295v2 == C0982e.EnumC0984b.WRAP_CONTENT) {
                this.f5330a.m23339U0(C0982e.EnumC0984b.FIXED);
                C0985f c0985f3 = this.f5330a;
                c0985f3.m23286z0(m23132e(c0985f3, 1));
                C0985f c0985f4 = this.f5330a;
                c1004g = c0985f4.f5173g.f5385e;
                m23289y = c0985f4.m23289y();
                c1004g.mo23120d(m23289y);
            }
        }
        C0985f c0985f5 = this.f5330a;
        if (i == 0) {
            C0982e.EnumC0984b[] enumC0984bArr = c0985f5.f5157V;
            if (enumC0984bArr[0] == C0982e.EnumC0984b.FIXED || enumC0984bArr[0] == C0982e.EnumC0984b.MATCH_PARENT) {
                int m23340U = c0985f5.m23340U() + m23338V;
                this.f5330a.f5171f.f5389i.mo23120d(m23340U);
                this.f5330a.f5171f.f5385e.mo23120d(m23340U - m23338V);
                z2 = true;
            }
            z2 = false;
        } else {
            C0982e.EnumC0984b[] enumC0984bArr2 = c0985f5.f5157V;
            if (enumC0984bArr2[1] == C0982e.EnumC0984b.FIXED || enumC0984bArr2[1] == C0982e.EnumC0984b.MATCH_PARENT) {
                int m23289y2 = c0985f5.m23289y() + m23336W;
                this.f5330a.f5173g.f5389i.mo23120d(m23289y2);
                this.f5330a.f5173g.f5385e.mo23120d(m23289y2 - m23336W);
                z2 = true;
            }
            z2 = false;
        }
        m23124m();
        Iterator<AbstractC1016p> it2 = this.f5334e.iterator();
        while (it2.hasNext()) {
            AbstractC1016p next2 = it2.next();
            if (next2.f5386f == i && (next2.f5382b != this.f5330a || next2.f5387g)) {
                next2.mo23083e();
            }
        }
        Iterator<AbstractC1016p> it3 = this.f5334e.iterator();
        while (it3.hasNext()) {
            AbstractC1016p next3 = it3.next();
            if (next3.f5386f == i && (z2 || next3.f5382b != this.f5330a)) {
                if (!next3.f5388h.f5348j || !next3.f5389i.f5348j || (!(next3 instanceof C0999c) && !next3.f5385e.f5348j)) {
                    z3 = false;
                    break;
                }
            }
        }
        this.f5330a.m23373D0(m23295v);
        this.f5330a.m23339U0(m23295v2);
        return z3;
    }

    /* renamed from: j */
    public void m23127j() {
        this.f5331b = true;
    }

    /* renamed from: k */
    public void m23126k() {
        this.f5332c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m23124m() {
        C1004g c1004g;
        int m23340U;
        C1004g c1004g2;
        int m23340U2;
        C1004g c1004g3;
        Iterator<C0982e> it = this.f5330a.f5311N0.iterator();
        while (it.hasNext()) {
            C0982e next = it.next();
            if (!next.f5163b) {
                C0982e.EnumC0984b[] enumC0984bArr = next.f5157V;
                boolean z = false;
                C0982e.EnumC0984b enumC0984b = enumC0984bArr[0];
                C0982e.EnumC0984b enumC0984b2 = enumC0984bArr[1];
                int i = next.f5193q;
                int i2 = next.f5195r;
                C0982e.EnumC0984b enumC0984b3 = C0982e.EnumC0984b.WRAP_CONTENT;
                boolean z2 = enumC0984b == enumC0984b3 || (enumC0984b == C0982e.EnumC0984b.MATCH_CONSTRAINT && i == 1);
                if (enumC0984b2 == enumC0984b3 || (enumC0984b2 == C0982e.EnumC0984b.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                C1004g c1004g4 = next.f5171f.f5385e;
                boolean z3 = c1004g4.f5348j;
                C1004g c1004g5 = next.f5173g.f5385e;
                boolean z4 = c1004g5.f5348j;
                if (z3 && z4) {
                    C0982e.EnumC0984b enumC0984b4 = C0982e.EnumC0984b.FIXED;
                    m23125l(next, enumC0984b4, c1004g4.f5345g, enumC0984b4, c1004g5.f5345g);
                } else if (!z3 || !z) {
                    if (z4 && z2) {
                        m23125l(next, enumC0984b3, c1004g4.f5345g, C0982e.EnumC0984b.FIXED, c1004g5.f5345g);
                        if (enumC0984b == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                            c1004g2 = next.f5171f.f5385e;
                            m23340U2 = next.m23340U();
                            c1004g2.f5351m = m23340U2;
                        } else {
                            c1004g = next.f5171f.f5385e;
                            m23340U = next.m23340U();
                            c1004g.mo23120d(m23340U);
                        }
                    }
                    if (!next.f5163b && (c1004g3 = next.f5173g.f5364l) != null) {
                        c1004g3.mo23120d(next.m23305q());
                    }
                } else {
                    m23125l(next, C0982e.EnumC0984b.FIXED, c1004g4.f5345g, enumC0984b3, c1004g5.f5345g);
                    if (enumC0984b2 == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                        c1004g2 = next.f5173g.f5385e;
                        m23340U2 = next.m23289y();
                        c1004g2.f5351m = m23340U2;
                        if (!next.f5163b) {
                            c1004g3.mo23120d(next.m23305q());
                        }
                    } else {
                        c1004g = next.f5173g.f5385e;
                        m23340U = next.m23289y();
                        c1004g.mo23120d(m23340U);
                    }
                }
                next.f5163b = true;
                if (!next.f5163b) {
                }
            }
        }
    }

    /* renamed from: n */
    public void m23123n(C0996b.AbstractC0998b abstractC0998b) {
        this.f5336g = abstractC0998b;
    }
}
