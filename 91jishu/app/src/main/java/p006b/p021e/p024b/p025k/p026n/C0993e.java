package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;
import p006b.p021e.p024b.p025k.C0980h;
import p006b.p021e.p024b.p025k.C0983j;
import p006b.p021e.p024b.p025k.p026n.C0988b;

/* renamed from: b.e.b.k.n.e */
/* loaded from: classes.dex */
public class C0993e {

    /* renamed from: a */
    private C0977f f5345a;

    /* renamed from: d */
    private C0977f f5348d;

    /* renamed from: b */
    private boolean f5346b = true;

    /* renamed from: c */
    private boolean f5347c = true;

    /* renamed from: e */
    private ArrayList<AbstractC1008p> f5349e = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C1003m> f5350f = new ArrayList<>();

    /* renamed from: g */
    private C0988b.AbstractC0990b f5351g = null;

    /* renamed from: h */
    private C0988b.C0989a f5352h = new C0988b.C0989a();

    /* renamed from: i */
    ArrayList<C1003m> f5353i = new ArrayList<>();

    public C0993e(C0977f c0977f) {
        this.f5345a = c0977f;
        this.f5348d = c0977f;
    }

    /* renamed from: a */
    private void m22091a(C0994f c0994f, int i, int i2, C0994f c0994f2, ArrayList<C1003m> arrayList, C1003m c1003m) {
        AbstractC1008p abstractC1008p = c0994f.f5357d;
        if (abstractC1008p.f5398c == null) {
            C0977f c0977f = this.f5345a;
            if (abstractC1008p == c0977f.f5186f || abstractC1008p == c0977f.f5188g) {
                return;
            }
            if (c1003m == null) {
                c1003m = new C1003m(abstractC1008p, i2);
                arrayList.add(c1003m);
            }
            abstractC1008p.f5398c = c1003m;
            c1003m.m22057a(abstractC1008p);
            for (AbstractC0992d abstractC0992d : abstractC1008p.f5403h.f5364k) {
                if (abstractC0992d instanceof C0994f) {
                    m22091a((C0994f) abstractC0992d, i, 0, c0994f2, arrayList, c1003m);
                }
            }
            for (AbstractC0992d abstractC0992d2 : abstractC1008p.f5404i.f5364k) {
                if (abstractC0992d2 instanceof C0994f) {
                    m22091a((C0994f) abstractC0992d2, i, 1, c0994f2, arrayList, c1003m);
                }
            }
            if (i == 1 && (abstractC1008p instanceof C1004n)) {
                for (AbstractC0992d abstractC0992d3 : ((C1004n) abstractC1008p).f5378k.f5364k) {
                    if (abstractC0992d3 instanceof C0994f) {
                        m22091a((C0994f) abstractC0992d3, i, 2, c0994f2, arrayList, c1003m);
                    }
                }
            }
            for (C0994f c0994f3 : abstractC1008p.f5403h.f5365l) {
                if (c0994f3 == c0994f2) {
                    c1003m.f5372c = true;
                }
                m22091a(c0994f3, i, 0, c0994f2, arrayList, c1003m);
            }
            for (C0994f c0994f4 : abstractC1008p.f5404i.f5365l) {
                if (c0994f4 == c0994f2) {
                    c1003m.f5372c = true;
                }
                m22091a(c0994f4, i, 1, c0994f2, arrayList, c1003m);
            }
            if (i != 1 || !(abstractC1008p instanceof C1004n)) {
                return;
            }
            for (C0994f c0994f5 : ((C1004n) abstractC1008p).f5378k.f5365l) {
                m22091a(c0994f5, i, 2, c0994f2, arrayList, c1003m);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
        if (r2.f5210r == 0) goto L30;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m22090b(C0977f c0977f) {
        int i;
        C0974e.EnumC0976b enumC0976b;
        int i2;
        C0974e.EnumC0976b enumC0976b2;
        C0993e c0993e;
        C0974e c0974e;
        C0996g c0996g;
        int m22244y;
        C0974e.EnumC0976b enumC0976b3;
        C0974e.EnumC0976b enumC0976b4;
        Iterator<C0974e> it = c0977f.f5326N0.iterator();
        while (it.hasNext()) {
            C0974e next = it.next();
            C0974e.EnumC0976b[] enumC0976bArr = next.f5172V;
            C0974e.EnumC0976b enumC0976b5 = enumC0976bArr[0];
            C0974e.EnumC0976b enumC0976b6 = enumC0976bArr[1];
            if (next.m22297T() != 8) {
                if (next.f5218v < 1.0f && enumC0976b5 == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    next.f5208q = 2;
                }
                if (next.f5224y < 1.0f && enumC0976b6 == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    next.f5210r = 2;
                }
                if (next.m22248w() > 0.0f) {
                    C0974e.EnumC0976b enumC0976b7 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                    if (enumC0976b5 == enumC0976b7 && (enumC0976b6 == C0974e.EnumC0976b.WRAP_CONTENT || enumC0976b6 == C0974e.EnumC0976b.FIXED)) {
                        next.f5208q = 3;
                    } else {
                        if (enumC0976b6 != enumC0976b7 || (enumC0976b5 != C0974e.EnumC0976b.WRAP_CONTENT && enumC0976b5 != C0974e.EnumC0976b.FIXED)) {
                            if (enumC0976b5 == enumC0976b7 && enumC0976b6 == enumC0976b7) {
                                if (next.f5208q == 0) {
                                    next.f5208q = 3;
                                }
                            }
                        }
                        next.f5210r = 3;
                    }
                }
                C0974e.EnumC0976b enumC0976b8 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (enumC0976b5 == enumC0976b8 && next.f5208q == 1 && (next.f5158K.f5132f == null || next.f5162M.f5132f == null)) {
                    enumC0976b5 = C0974e.EnumC0976b.WRAP_CONTENT;
                }
                C0974e.EnumC0976b enumC0976b9 = enumC0976b5;
                if (enumC0976b6 == enumC0976b8 && next.f5210r == 1 && (next.f5160L.f5132f == null || next.f5164N.f5132f == null)) {
                    enumC0976b6 = C0974e.EnumC0976b.WRAP_CONTENT;
                }
                C0974e.EnumC0976b enumC0976b10 = enumC0976b6;
                C1001l c1001l = next.f5186f;
                c1001l.f5399d = enumC0976b9;
                int i3 = next.f5208q;
                c1001l.f5396a = i3;
                C1004n c1004n = next.f5188g;
                c1004n.f5399d = enumC0976b10;
                int i4 = next.f5210r;
                c1004n.f5396a = i4;
                C0974e.EnumC0976b enumC0976b11 = C0974e.EnumC0976b.MATCH_PARENT;
                if ((enumC0976b9 == enumC0976b11 || enumC0976b9 == C0974e.EnumC0976b.FIXED || enumC0976b9 == C0974e.EnumC0976b.WRAP_CONTENT) && (enumC0976b10 == enumC0976b11 || enumC0976b10 == C0974e.EnumC0976b.FIXED || enumC0976b10 == C0974e.EnumC0976b.WRAP_CONTENT)) {
                    int m22295U = next.m22295U();
                    if (enumC0976b9 == enumC0976b11) {
                        i = (c0977f.m22295U() - next.f5158K.f5133g) - next.f5162M.f5133g;
                        enumC0976b = C0974e.EnumC0976b.FIXED;
                    } else {
                        i = m22295U;
                        enumC0976b = enumC0976b9;
                    }
                    int m22244y2 = next.m22244y();
                    if (enumC0976b10 == enumC0976b11) {
                        i2 = (c0977f.m22244y() - next.f5160L.f5133g) - next.f5164N.f5133g;
                        enumC0976b2 = C0974e.EnumC0976b.FIXED;
                    } else {
                        i2 = m22244y2;
                        enumC0976b2 = enumC0976b10;
                    }
                    c0993e = this;
                    c0974e = next;
                } else {
                    if (enumC0976b9 == enumC0976b8 && (enumC0976b10 == (enumC0976b4 = C0974e.EnumC0976b.WRAP_CONTENT) || enumC0976b10 == C0974e.EnumC0976b.FIXED)) {
                        if (i3 == 3) {
                            if (enumC0976b10 == enumC0976b4) {
                                m22080l(next, enumC0976b4, 0, enumC0976b4, 0);
                            }
                            i2 = next.m22244y();
                            i = (int) ((i2 * next.f5176Z) + 0.5f);
                            enumC0976b2 = C0974e.EnumC0976b.FIXED;
                            c0993e = this;
                            c0974e = next;
                            enumC0976b = enumC0976b2;
                        } else if (i3 == 1) {
                            m22080l(next, enumC0976b4, 0, enumC0976b10, 0);
                            c0996g = next.f5186f.f5400e;
                            m22244y = next.m22295U();
                            c0996g.f5366m = m22244y;
                        } else if (i3 == 2) {
                            C0974e.EnumC0976b[] enumC0976bArr2 = c0977f.f5172V;
                            C0974e.EnumC0976b enumC0976b12 = enumC0976bArr2[0];
                            C0974e.EnumC0976b enumC0976b13 = C0974e.EnumC0976b.FIXED;
                            if (enumC0976b12 == enumC0976b13 || enumC0976bArr2[0] == enumC0976b11) {
                                i2 = next.m22244y();
                                c0993e = this;
                                c0974e = next;
                                enumC0976b = enumC0976b13;
                                i = (int) ((next.f5218v * c0977f.m22295U()) + 0.5f);
                                enumC0976b2 = enumC0976b10;
                            }
                        } else {
                            C0971d[] c0971dArr = next.f5169S;
                            if (c0971dArr[0].f5132f == null || c0971dArr[1].f5132f == null) {
                                i = 0;
                                i2 = 0;
                                c0993e = this;
                                c0974e = next;
                                enumC0976b = enumC0976b4;
                                enumC0976b2 = enumC0976b10;
                            }
                        }
                    }
                    if (enumC0976b10 == enumC0976b8 && (enumC0976b9 == (enumC0976b3 = C0974e.EnumC0976b.WRAP_CONTENT) || enumC0976b9 == C0974e.EnumC0976b.FIXED)) {
                        if (i4 == 3) {
                            if (enumC0976b9 == enumC0976b3) {
                                m22080l(next, enumC0976b3, 0, enumC0976b3, 0);
                            }
                            i = next.m22295U();
                            float f = next.f5176Z;
                            if (next.m22246x() == -1) {
                                f = 1.0f / f;
                            }
                            i2 = (int) ((i * f) + 0.5f);
                            enumC0976b2 = C0974e.EnumC0976b.FIXED;
                            c0993e = this;
                            c0974e = next;
                            enumC0976b = enumC0976b2;
                        } else if (i4 == 1) {
                            m22080l(next, enumC0976b9, 0, enumC0976b3, 0);
                            c0996g = next.f5188g.f5400e;
                            m22244y = next.m22244y();
                            c0996g.f5366m = m22244y;
                        } else if (i4 == 2) {
                            C0974e.EnumC0976b[] enumC0976bArr3 = c0977f.f5172V;
                            C0974e.EnumC0976b enumC0976b14 = enumC0976bArr3[1];
                            C0974e.EnumC0976b enumC0976b15 = C0974e.EnumC0976b.FIXED;
                            if (enumC0976b14 == enumC0976b15 || enumC0976bArr3[1] == enumC0976b11) {
                                float f2 = next.f5224y;
                                i = next.m22295U();
                                i2 = (int) ((f2 * c0977f.m22244y()) + 0.5f);
                                c0993e = this;
                                c0974e = next;
                                enumC0976b = enumC0976b9;
                                enumC0976b2 = enumC0976b15;
                            }
                        } else {
                            C0971d[] c0971dArr2 = next.f5169S;
                            if (c0971dArr2[2].f5132f == null || c0971dArr2[3].f5132f == null) {
                                i = 0;
                                i2 = 0;
                                c0993e = this;
                                c0974e = next;
                                enumC0976b = enumC0976b3;
                                enumC0976b2 = enumC0976b10;
                            }
                        }
                    }
                    if (enumC0976b9 == enumC0976b8 && enumC0976b10 == enumC0976b8) {
                        if (i3 == 1 || i4 == 1) {
                            C0974e.EnumC0976b enumC0976b16 = C0974e.EnumC0976b.WRAP_CONTENT;
                            m22080l(next, enumC0976b16, 0, enumC0976b16, 0);
                            next.f5186f.f5400e.f5366m = next.m22295U();
                            c0996g = next.f5188g.f5400e;
                            m22244y = next.m22244y();
                            c0996g.f5366m = m22244y;
                        } else if (i4 == 2 && i3 == 2) {
                            C0974e.EnumC0976b[] enumC0976bArr4 = c0977f.f5172V;
                            C0974e.EnumC0976b enumC0976b17 = enumC0976bArr4[0];
                            enumC0976b2 = C0974e.EnumC0976b.FIXED;
                            if (enumC0976b17 == enumC0976b2 || enumC0976bArr4[0] == enumC0976b2) {
                                if (enumC0976bArr4[1] == enumC0976b2 || enumC0976bArr4[1] == enumC0976b2) {
                                    float f3 = next.f5218v;
                                    float f4 = next.f5224y;
                                    i = (int) ((f3 * c0977f.m22295U()) + 0.5f);
                                    i2 = (int) ((f4 * c0977f.m22244y()) + 0.5f);
                                    c0993e = this;
                                    c0974e = next;
                                    enumC0976b = enumC0976b2;
                                }
                            }
                        }
                    }
                }
                c0993e.m22080l(c0974e, enumC0976b, i, enumC0976b2, i2);
                next.f5186f.f5400e.mo22075d(next.m22295U());
                next.f5188g.f5400e.mo22075d(next.m22244y());
            }
            next.f5178b = true;
        }
        return false;
    }

    /* renamed from: e */
    private int m22087e(C0977f c0977f, int i) {
        int size = this.f5353i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, this.f5353i.get(i2).m22056b(c0977f, i));
        }
        return (int) j;
    }

    /* renamed from: i */
    private void m22083i(AbstractC1008p abstractC1008p, int i, ArrayList<C1003m> arrayList) {
        for (AbstractC0992d abstractC0992d : abstractC1008p.f5403h.f5364k) {
            if (abstractC0992d instanceof C0994f) {
                m22091a((C0994f) abstractC0992d, i, 0, abstractC1008p.f5404i, arrayList, null);
            } else if (abstractC0992d instanceof AbstractC1008p) {
                m22091a(((AbstractC1008p) abstractC0992d).f5403h, i, 0, abstractC1008p.f5404i, arrayList, null);
            }
        }
        for (AbstractC0992d abstractC0992d2 : abstractC1008p.f5404i.f5364k) {
            if (abstractC0992d2 instanceof C0994f) {
                m22091a((C0994f) abstractC0992d2, i, 1, abstractC1008p.f5403h, arrayList, null);
            } else if (abstractC0992d2 instanceof AbstractC1008p) {
                m22091a(((AbstractC1008p) abstractC0992d2).f5404i, i, 1, abstractC1008p.f5403h, arrayList, null);
            }
        }
        if (i == 1) {
            for (AbstractC0992d abstractC0992d3 : ((C1004n) abstractC1008p).f5378k.f5364k) {
                if (abstractC0992d3 instanceof C0994f) {
                    m22091a((C0994f) abstractC0992d3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    /* renamed from: l */
    private void m22080l(C0974e c0974e, C0974e.EnumC0976b enumC0976b, int i, C0974e.EnumC0976b enumC0976b2, int i2) {
        C0988b.C0989a c0989a = this.f5352h;
        c0989a.f5333d = enumC0976b;
        c0989a.f5334e = enumC0976b2;
        c0989a.f5335f = i;
        c0989a.f5336g = i2;
        this.f5351g.mo22095b(c0974e, c0989a);
        c0974e.m22286Y0(this.f5352h.f5337h);
        c0974e.m22241z0(this.f5352h.f5338i);
        c0974e.m22243y0(this.f5352h.f5340k);
        c0974e.m22262o0(this.f5352h.f5339j);
    }

    /* renamed from: c */
    public void m22089c() {
        m22088d(this.f5349e);
        this.f5353i.clear();
        C1003m.f5370a = 0;
        m22083i(this.f5345a.f5186f, 0, this.f5353i);
        m22083i(this.f5345a.f5188g, 1, this.f5353i);
        this.f5346b = false;
    }

    /* renamed from: d */
    public void m22088d(ArrayList<AbstractC1008p> arrayList) {
        AbstractC1008p c0999j;
        arrayList.clear();
        this.f5348d.f5186f.mo22037f();
        this.f5348d.f5188g.mo22037f();
        arrayList.add(this.f5348d.f5186f);
        arrayList.add(this.f5348d.f5188g);
        Iterator<C0974e> it = this.f5348d.f5326N0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C0974e next = it.next();
            if (next instanceof C0980h) {
                c0999j = new C0999j(next);
            } else {
                if (next.m22279c0()) {
                    if (next.f5182d == null) {
                        next.f5182d = new C0991c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f5182d);
                } else {
                    arrayList.add(next.f5186f);
                }
                if (next.m22275e0()) {
                    if (next.f5184e == null) {
                        next.f5184e = new C0991c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f5184e);
                } else {
                    arrayList.add(next.f5188g);
                }
                if (next instanceof C0983j) {
                    c0999j = new C1000k(next);
                }
            }
            arrayList.add(c0999j);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC1008p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo22037f();
        }
        Iterator<AbstractC1008p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC1008p next2 = it3.next();
            if (next2.f5397b != this.f5348d) {
                next2.mo22039d();
            }
        }
    }

    /* renamed from: f */
    public boolean m22086f(boolean z) {
        boolean z2;
        boolean z3 = true;
        boolean z4 = z & true;
        if (this.f5346b || this.f5347c) {
            Iterator<C0974e> it = this.f5345a.f5326N0.iterator();
            while (it.hasNext()) {
                C0974e next = it.next();
                next.m22263o();
                next.f5178b = false;
                next.f5186f.m22058r();
                next.f5188g.m22053q();
            }
            this.f5345a.m22263o();
            C0977f c0977f = this.f5345a;
            c0977f.f5178b = false;
            c0977f.f5186f.m22058r();
            this.f5345a.f5188g.m22053q();
            this.f5347c = false;
        }
        if (m22090b(this.f5348d)) {
            return false;
        }
        this.f5345a.m22284Z0(0);
        this.f5345a.m22282a1(0);
        C0974e.EnumC0976b m22250v = this.f5345a.m22250v(0);
        C0974e.EnumC0976b m22250v2 = this.f5345a.m22250v(1);
        if (this.f5346b) {
            m22089c();
        }
        int m22293V = this.f5345a.m22293V();
        int m22291W = this.f5345a.m22291W();
        this.f5345a.f5186f.f5403h.mo22075d(m22293V);
        this.f5345a.f5188g.f5403h.mo22075d(m22291W);
        m22079m();
        C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.WRAP_CONTENT;
        if (m22250v == enumC0976b || m22250v2 == enumC0976b) {
            if (z4) {
                Iterator<AbstractC1008p> it2 = this.f5349e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().mo22030m()) {
                            z4 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z4 && m22250v == C0974e.EnumC0976b.WRAP_CONTENT) {
                this.f5345a.m22328D0(C0974e.EnumC0976b.FIXED);
                C0977f c0977f2 = this.f5345a;
                c0977f2.m22286Y0(m22087e(c0977f2, 0));
                C0977f c0977f3 = this.f5345a;
                c0977f3.f5186f.f5400e.mo22075d(c0977f3.m22295U());
            }
            if (z4 && m22250v2 == C0974e.EnumC0976b.WRAP_CONTENT) {
                this.f5345a.m22294U0(C0974e.EnumC0976b.FIXED);
                C0977f c0977f4 = this.f5345a;
                c0977f4.m22241z0(m22087e(c0977f4, 1));
                C0977f c0977f5 = this.f5345a;
                c0977f5.f5188g.f5400e.mo22075d(c0977f5.m22244y());
            }
        }
        C0977f c0977f6 = this.f5345a;
        C0974e.EnumC0976b[] enumC0976bArr = c0977f6.f5172V;
        C0974e.EnumC0976b enumC0976b2 = enumC0976bArr[0];
        C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.FIXED;
        if (enumC0976b2 == enumC0976b3 || enumC0976bArr[0] == C0974e.EnumC0976b.MATCH_PARENT) {
            int m22295U = c0977f6.m22295U() + m22293V;
            this.f5345a.f5186f.f5404i.mo22075d(m22295U);
            this.f5345a.f5186f.f5400e.mo22075d(m22295U - m22293V);
            m22079m();
            C0977f c0977f7 = this.f5345a;
            C0974e.EnumC0976b[] enumC0976bArr2 = c0977f7.f5172V;
            if (enumC0976bArr2[1] == enumC0976b3 || enumC0976bArr2[1] == C0974e.EnumC0976b.MATCH_PARENT) {
                int m22244y = c0977f7.m22244y() + m22291W;
                this.f5345a.f5188g.f5404i.mo22075d(m22244y);
                this.f5345a.f5188g.f5400e.mo22075d(m22244y - m22291W);
            }
            m22079m();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<AbstractC1008p> it3 = this.f5349e.iterator();
        while (it3.hasNext()) {
            AbstractC1008p next2 = it3.next();
            if (next2.f5397b != this.f5345a || next2.f5402g) {
                next2.mo22038e();
            }
        }
        Iterator<AbstractC1008p> it4 = this.f5349e.iterator();
        while (it4.hasNext()) {
            AbstractC1008p next3 = it4.next();
            if (z2 || next3.f5397b != this.f5345a) {
                if (!next3.f5403h.f5363j || ((!next3.f5404i.f5363j && !(next3 instanceof C0999j)) || (!next3.f5400e.f5363j && !(next3 instanceof C0991c) && !(next3 instanceof C0999j)))) {
                    z3 = false;
                    break;
                }
            }
        }
        this.f5345a.m22328D0(m22250v);
        this.f5345a.m22294U0(m22250v2);
        return z3;
    }

    /* renamed from: g */
    public boolean m22085g(boolean z) {
        if (this.f5346b) {
            Iterator<C0974e> it = this.f5345a.f5326N0.iterator();
            while (it.hasNext()) {
                C0974e next = it.next();
                next.m22263o();
                next.f5178b = false;
                C1001l c1001l = next.f5186f;
                c1001l.f5400e.f5363j = false;
                c1001l.f5402g = false;
                c1001l.m22058r();
                C1004n c1004n = next.f5188g;
                c1004n.f5400e.f5363j = false;
                c1004n.f5402g = false;
                c1004n.m22053q();
            }
            this.f5345a.m22263o();
            C0977f c0977f = this.f5345a;
            c0977f.f5178b = false;
            C1001l c1001l2 = c0977f.f5186f;
            c1001l2.f5400e.f5363j = false;
            c1001l2.f5402g = false;
            c1001l2.m22058r();
            C1004n c1004n2 = this.f5345a.f5188g;
            c1004n2.f5400e.f5363j = false;
            c1004n2.f5402g = false;
            c1004n2.m22053q();
            m22089c();
        }
        if (m22090b(this.f5348d)) {
            return false;
        }
        this.f5345a.m22284Z0(0);
        this.f5345a.m22282a1(0);
        this.f5345a.f5186f.f5403h.mo22075d(0);
        this.f5345a.f5188g.f5403h.mo22075d(0);
        return true;
    }

    /* renamed from: h */
    public boolean m22084h(boolean z, int i) {
        boolean z2;
        C0974e.EnumC0976b enumC0976b;
        C0996g c0996g;
        int m22244y;
        boolean z3 = true;
        boolean z4 = z & true;
        C0974e.EnumC0976b m22250v = this.f5345a.m22250v(0);
        C0974e.EnumC0976b m22250v2 = this.f5345a.m22250v(1);
        int m22293V = this.f5345a.m22293V();
        int m22291W = this.f5345a.m22291W();
        if (z4 && (m22250v == (enumC0976b = C0974e.EnumC0976b.WRAP_CONTENT) || m22250v2 == enumC0976b)) {
            Iterator<AbstractC1008p> it = this.f5349e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC1008p next = it.next();
                if (next.f5401f == i && !next.mo22030m()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && m22250v == C0974e.EnumC0976b.WRAP_CONTENT) {
                    this.f5345a.m22328D0(C0974e.EnumC0976b.FIXED);
                    C0977f c0977f = this.f5345a;
                    c0977f.m22286Y0(m22087e(c0977f, 0));
                    C0977f c0977f2 = this.f5345a;
                    c0996g = c0977f2.f5186f.f5400e;
                    m22244y = c0977f2.m22295U();
                    c0996g.mo22075d(m22244y);
                }
            } else if (z4 && m22250v2 == C0974e.EnumC0976b.WRAP_CONTENT) {
                this.f5345a.m22294U0(C0974e.EnumC0976b.FIXED);
                C0977f c0977f3 = this.f5345a;
                c0977f3.m22241z0(m22087e(c0977f3, 1));
                C0977f c0977f4 = this.f5345a;
                c0996g = c0977f4.f5188g.f5400e;
                m22244y = c0977f4.m22244y();
                c0996g.mo22075d(m22244y);
            }
        }
        C0977f c0977f5 = this.f5345a;
        if (i == 0) {
            C0974e.EnumC0976b[] enumC0976bArr = c0977f5.f5172V;
            if (enumC0976bArr[0] == C0974e.EnumC0976b.FIXED || enumC0976bArr[0] == C0974e.EnumC0976b.MATCH_PARENT) {
                int m22295U = c0977f5.m22295U() + m22293V;
                this.f5345a.f5186f.f5404i.mo22075d(m22295U);
                this.f5345a.f5186f.f5400e.mo22075d(m22295U - m22293V);
                z2 = true;
            }
            z2 = false;
        } else {
            C0974e.EnumC0976b[] enumC0976bArr2 = c0977f5.f5172V;
            if (enumC0976bArr2[1] == C0974e.EnumC0976b.FIXED || enumC0976bArr2[1] == C0974e.EnumC0976b.MATCH_PARENT) {
                int m22244y2 = c0977f5.m22244y() + m22291W;
                this.f5345a.f5188g.f5404i.mo22075d(m22244y2);
                this.f5345a.f5188g.f5400e.mo22075d(m22244y2 - m22291W);
                z2 = true;
            }
            z2 = false;
        }
        m22079m();
        Iterator<AbstractC1008p> it2 = this.f5349e.iterator();
        while (it2.hasNext()) {
            AbstractC1008p next2 = it2.next();
            if (next2.f5401f == i && (next2.f5397b != this.f5345a || next2.f5402g)) {
                next2.mo22038e();
            }
        }
        Iterator<AbstractC1008p> it3 = this.f5349e.iterator();
        while (it3.hasNext()) {
            AbstractC1008p next3 = it3.next();
            if (next3.f5401f == i && (z2 || next3.f5397b != this.f5345a)) {
                if (!next3.f5403h.f5363j || !next3.f5404i.f5363j || (!(next3 instanceof C0991c) && !next3.f5400e.f5363j)) {
                    z3 = false;
                    break;
                }
            }
        }
        this.f5345a.m22328D0(m22250v);
        this.f5345a.m22294U0(m22250v2);
        return z3;
    }

    /* renamed from: j */
    public void m22082j() {
        this.f5346b = true;
    }

    /* renamed from: k */
    public void m22081k() {
        this.f5347c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m22079m() {
        C0996g c0996g;
        int m22295U;
        C0996g c0996g2;
        int m22295U2;
        C0996g c0996g3;
        Iterator<C0974e> it = this.f5345a.f5326N0.iterator();
        while (it.hasNext()) {
            C0974e next = it.next();
            if (!next.f5178b) {
                C0974e.EnumC0976b[] enumC0976bArr = next.f5172V;
                boolean z = false;
                C0974e.EnumC0976b enumC0976b = enumC0976bArr[0];
                C0974e.EnumC0976b enumC0976b2 = enumC0976bArr[1];
                int i = next.f5208q;
                int i2 = next.f5210r;
                C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.WRAP_CONTENT;
                boolean z2 = enumC0976b == enumC0976b3 || (enumC0976b == C0974e.EnumC0976b.MATCH_CONSTRAINT && i == 1);
                if (enumC0976b2 == enumC0976b3 || (enumC0976b2 == C0974e.EnumC0976b.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                C0996g c0996g4 = next.f5186f.f5400e;
                boolean z3 = c0996g4.f5363j;
                C0996g c0996g5 = next.f5188g.f5400e;
                boolean z4 = c0996g5.f5363j;
                if (z3 && z4) {
                    C0974e.EnumC0976b enumC0976b4 = C0974e.EnumC0976b.FIXED;
                    m22080l(next, enumC0976b4, c0996g4.f5360g, enumC0976b4, c0996g5.f5360g);
                } else if (!z3 || !z) {
                    if (z4 && z2) {
                        m22080l(next, enumC0976b3, c0996g4.f5360g, C0974e.EnumC0976b.FIXED, c0996g5.f5360g);
                        if (enumC0976b == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                            c0996g2 = next.f5186f.f5400e;
                            m22295U2 = next.m22295U();
                            c0996g2.f5366m = m22295U2;
                        } else {
                            c0996g = next.f5186f.f5400e;
                            m22295U = next.m22295U();
                            c0996g.mo22075d(m22295U);
                        }
                    }
                    if (!next.f5178b && (c0996g3 = next.f5188g.f5379l) != null) {
                        c0996g3.mo22075d(next.m22260q());
                    }
                } else {
                    m22080l(next, C0974e.EnumC0976b.FIXED, c0996g4.f5360g, enumC0976b3, c0996g5.f5360g);
                    if (enumC0976b2 == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                        c0996g2 = next.f5188g.f5400e;
                        m22295U2 = next.m22244y();
                        c0996g2.f5366m = m22295U2;
                        if (!next.f5178b) {
                            c0996g3.mo22075d(next.m22260q());
                        }
                    } else {
                        c0996g = next.f5188g.f5400e;
                        m22295U = next.m22244y();
                        c0996g.mo22075d(m22295U);
                    }
                }
                next.f5178b = true;
                if (!next.f5178b) {
                }
            }
        }
    }

    /* renamed from: n */
    public void m22078n(C0988b.AbstractC0990b abstractC0990b) {
        this.f5351g = abstractC0990b;
    }
}
