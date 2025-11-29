package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;
import p006b.p021e.p024b.p025k.C0962h;
import p006b.p021e.p024b.p025k.C0965j;
import p006b.p021e.p024b.p025k.p026n.C0970b;

/* renamed from: b.e.b.k.n.e */
/* loaded from: classes.dex */
public class C0975e {

    /* renamed from: a */
    private C0959f f5339a;

    /* renamed from: d */
    private C0959f f5342d;

    /* renamed from: b */
    private boolean f5340b = true;

    /* renamed from: c */
    private boolean f5341c = true;

    /* renamed from: e */
    private ArrayList<AbstractC0990p> f5343e = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C0985m> f5344f = new ArrayList<>();

    /* renamed from: g */
    private C0970b.AbstractC0972b f5345g = null;

    /* renamed from: h */
    private C0970b.C0971a f5346h = new C0970b.C0971a();

    /* renamed from: i */
    ArrayList<C0985m> f5347i = new ArrayList<>();

    public C0975e(C0959f c0959f) {
        this.f5339a = c0959f;
        this.f5342d = c0959f;
    }

    /* renamed from: a */
    private void m5672a(C0976f c0976f, int i, int i2, C0976f c0976f2, ArrayList<C0985m> arrayList, C0985m c0985m) {
        AbstractC0990p abstractC0990p = c0976f.f5351d;
        if (abstractC0990p.f5392c == null) {
            C0959f c0959f = this.f5339a;
            if (abstractC0990p == c0959f.f5180f || abstractC0990p == c0959f.f5182g) {
                return;
            }
            if (c0985m == null) {
                c0985m = new C0985m(abstractC0990p, i2);
                arrayList.add(c0985m);
            }
            abstractC0990p.f5392c = c0985m;
            c0985m.mo5789a(abstractC0990p);
            for (AbstractC0974d abstractC0974d : abstractC0990p.f5397h.f5358k) {
                if (abstractC0974d instanceof C0976f) {
                    m5672a((C0976f) abstractC0974d, i, 0, c0976f2, arrayList, c0985m);
                }
            }
            for (AbstractC0974d abstractC0974d2 : abstractC0990p.f5398i.f5358k) {
                if (abstractC0974d2 instanceof C0976f) {
                    m5672a((C0976f) abstractC0974d2, i, 1, c0976f2, arrayList, c0985m);
                }
            }
            if (i == 1 && (abstractC0990p instanceof C0986n)) {
                for (AbstractC0974d abstractC0974d3 : ((C0986n) abstractC0990p).f5372k.f5358k) {
                    if (abstractC0974d3 instanceof C0976f) {
                        m5672a((C0976f) abstractC0974d3, i, 2, c0976f2, arrayList, c0985m);
                    }
                }
            }
            for (C0976f c0976f3 : abstractC0990p.f5397h.f5359l) {
                if (c0976f3 == c0976f2) {
                    c0985m.f5366c = true;
                }
                m5672a(c0976f3, i, 0, c0976f2, arrayList, c0985m);
            }
            for (C0976f c0976f4 : abstractC0990p.f5398i.f5359l) {
                if (c0976f4 == c0976f2) {
                    c0985m.f5366c = true;
                }
                m5672a(c0976f4, i, 1, c0976f2, arrayList, c0985m);
            }
            if (i != 1 || !(abstractC0990p instanceof C0986n)) {
                return;
            }
            for (C0976f c0976f5 : ((C0986n) abstractC0990p).f5372k.f5359l) {
                m5672a(c0976f5, i, 2, c0976f2, arrayList, c0985m);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
        if (r2.f5204r == 0) goto L30;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m5673b(C0959f c0959f) {
        int i;
        C0956e.EnumC0958b enumC0958b;
        int i2;
        C0956e.EnumC0958b enumC0958b2;
        C0975e c0975e;
        C0956e c0956e;
        C0978g c0978g;
        int mo5668y;
        C0956e.EnumC0958b enumC0958b3;
        C0956e.EnumC0958b enumC0958b4;
        Iterator<C0956e> it = c0959f.f5320N0.iterator();
        while (it.hasNext()) {
            C0956e next = it.next();
            C0956e.EnumC0958b[] enumC0958bArr = next.f5166V;
            C0956e.EnumC0958b enumC0958b5 = enumC0958bArr[0];
            C0956e.EnumC0958b enumC0958b6 = enumC0958bArr[1];
            if (next.mo5613T() != 8) {
                if (next.f5212v < 1.0f && enumC0958b5 == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    next.f5202q = 2;
                }
                if (next.f5218y < 1.0f && enumC0958b6 == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    next.f5204r = 2;
                }
                if (next.mo5664w() > 0.0f) {
                    C0956e.EnumC0958b enumC0958b7 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                    if (enumC0958b5 == enumC0958b7 && (enumC0958b6 == C0956e.EnumC0958b.WRAP_CONTENT || enumC0958b6 == C0956e.EnumC0958b.FIXED)) {
                        next.f5202q = 3;
                    } else {
                        if (enumC0958b6 != enumC0958b7 || (enumC0958b5 != C0956e.EnumC0958b.WRAP_CONTENT && enumC0958b5 != C0956e.EnumC0958b.FIXED)) {
                            if (enumC0958b5 == enumC0958b7 && enumC0958b6 == enumC0958b7) {
                                if (next.f5202q == 0) {
                                    next.f5202q = 3;
                                }
                            }
                        }
                        next.f5204r = 3;
                    }
                }
                C0956e.EnumC0958b enumC0958b8 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (enumC0958b5 == enumC0958b8 && next.f5202q == 1 && (next.f5152K.f5126f == null || next.f5156M.f5126f == null)) {
                    enumC0958b5 = C0956e.EnumC0958b.WRAP_CONTENT;
                }
                C0956e.EnumC0958b enumC0958b9 = enumC0958b5;
                if (enumC0958b6 == enumC0958b8 && next.f5204r == 1 && (next.f5154L.f5126f == null || next.f5158N.f5126f == null)) {
                    enumC0958b6 = C0956e.EnumC0958b.WRAP_CONTENT;
                }
                C0956e.EnumC0958b enumC0958b10 = enumC0958b6;
                C0983l c0983l = next.f5180f;
                c0983l.f5393d = enumC0958b9;
                int i3 = next.f5202q;
                c0983l.f5390a = i3;
                C0986n c0986n = next.f5182g;
                c0986n.f5393d = enumC0958b10;
                int i4 = next.f5204r;
                c0986n.f5390a = i4;
                C0956e.EnumC0958b enumC0958b11 = C0956e.EnumC0958b.MATCH_PARENT;
                if ((enumC0958b9 == enumC0958b11 || enumC0958b9 == C0956e.EnumC0958b.FIXED || enumC0958b9 == C0956e.EnumC0958b.WRAP_CONTENT) && (enumC0958b10 == enumC0958b11 || enumC0958b10 == C0956e.EnumC0958b.FIXED || enumC0958b10 == C0956e.EnumC0958b.WRAP_CONTENT)) {
                    int mo5615U = next.mo5615U();
                    if (enumC0958b9 == enumC0958b11) {
                        i = (c0959f.mo5615U() - next.f5152K.f5127g) - next.f5156M.f5127g;
                        enumC0958b = C0956e.EnumC0958b.FIXED;
                    } else {
                        i = mo5615U;
                        enumC0958b = enumC0958b9;
                    }
                    int mo5668y2 = next.mo5668y();
                    if (enumC0958b10 == enumC0958b11) {
                        i2 = (c0959f.mo5668y() - next.f5154L.f5127g) - next.f5158N.f5127g;
                        enumC0958b2 = C0956e.EnumC0958b.FIXED;
                    } else {
                        i2 = mo5668y2;
                        enumC0958b2 = enumC0958b10;
                    }
                    c0975e = this;
                    c0956e = next;
                } else {
                    if (enumC0958b9 == enumC0958b8 && (enumC0958b10 == (enumC0958b4 = C0956e.EnumC0958b.WRAP_CONTENT) || enumC0958b10 == C0956e.EnumC0958b.FIXED)) {
                        if (i3 == 3) {
                            if (enumC0958b10 == enumC0958b4) {
                                m5676l(next, enumC0958b4, 0, enumC0958b4, 0);
                            }
                            i2 = next.mo5668y();
                            i = (int) ((i2 * next.f5170Z) + 0.5f);
                            enumC0958b2 = C0956e.EnumC0958b.FIXED;
                            c0975e = this;
                            c0956e = next;
                            enumC0958b = enumC0958b2;
                        } else if (i3 == 1) {
                            m5676l(next, enumC0958b4, 0, enumC0958b10, 0);
                            c0978g = next.f5180f.f5394e;
                            mo5668y = next.mo5615U();
                            c0978g.f5360m = mo5668y;
                        } else if (i3 == 2) {
                            C0956e.EnumC0958b[] enumC0958bArr2 = c0959f.f5166V;
                            C0956e.EnumC0958b enumC0958b12 = enumC0958bArr2[0];
                            C0956e.EnumC0958b enumC0958b13 = C0956e.EnumC0958b.FIXED;
                            if (enumC0958b12 == enumC0958b13 || enumC0958bArr2[0] == enumC0958b11) {
                                i2 = next.mo5668y();
                                c0975e = this;
                                c0956e = next;
                                enumC0958b = enumC0958b13;
                                i = (int) ((next.f5212v * c0959f.mo5615U()) + 0.5f);
                                enumC0958b2 = enumC0958b10;
                            }
                        } else {
                            C0953d[] c0953dArr = next.f5163S;
                            if (c0953dArr[0].f5126f == null || c0953dArr[1].f5126f == null) {
                                i = 0;
                                i2 = 0;
                                c0975e = this;
                                c0956e = next;
                                enumC0958b = enumC0958b4;
                                enumC0958b2 = enumC0958b10;
                            }
                        }
                    }
                    if (enumC0958b10 == enumC0958b8 && (enumC0958b9 == (enumC0958b3 = C0956e.EnumC0958b.WRAP_CONTENT) || enumC0958b9 == C0956e.EnumC0958b.FIXED)) {
                        if (i4 == 3) {
                            if (enumC0958b9 == enumC0958b3) {
                                m5676l(next, enumC0958b3, 0, enumC0958b3, 0);
                            }
                            i = next.mo5615U();
                            float f = next.f5170Z;
                            if (next.mo5666x() == -1) {
                                f = 1.0f / f;
                            }
                            i2 = (int) ((i * f) + 0.5f);
                            enumC0958b2 = C0956e.EnumC0958b.FIXED;
                            c0975e = this;
                            c0956e = next;
                            enumC0958b = enumC0958b2;
                        } else if (i4 == 1) {
                            m5676l(next, enumC0958b9, 0, enumC0958b3, 0);
                            c0978g = next.f5182g.f5394e;
                            mo5668y = next.mo5668y();
                            c0978g.f5360m = mo5668y;
                        } else if (i4 == 2) {
                            C0956e.EnumC0958b[] enumC0958bArr3 = c0959f.f5166V;
                            C0956e.EnumC0958b enumC0958b14 = enumC0958bArr3[1];
                            C0956e.EnumC0958b enumC0958b15 = C0956e.EnumC0958b.FIXED;
                            if (enumC0958b14 == enumC0958b15 || enumC0958bArr3[1] == enumC0958b11) {
                                float f2 = next.f5218y;
                                i = next.mo5615U();
                                i2 = (int) ((f2 * c0959f.mo5668y()) + 0.5f);
                                c0975e = this;
                                c0956e = next;
                                enumC0958b = enumC0958b9;
                                enumC0958b2 = enumC0958b15;
                            }
                        } else {
                            C0953d[] c0953dArr2 = next.f5163S;
                            if (c0953dArr2[2].f5126f == null || c0953dArr2[3].f5126f == null) {
                                i = 0;
                                i2 = 0;
                                c0975e = this;
                                c0956e = next;
                                enumC0958b = enumC0958b3;
                                enumC0958b2 = enumC0958b10;
                            }
                        }
                    }
                    if (enumC0958b9 == enumC0958b8 && enumC0958b10 == enumC0958b8) {
                        if (i3 == 1 || i4 == 1) {
                            C0956e.EnumC0958b enumC0958b16 = C0956e.EnumC0958b.WRAP_CONTENT;
                            m5676l(next, enumC0958b16, 0, enumC0958b16, 0);
                            next.f5180f.f5394e.f5360m = next.mo5615U();
                            c0978g = next.f5182g.f5394e;
                            mo5668y = next.mo5668y();
                            c0978g.f5360m = mo5668y;
                        } else if (i4 == 2 && i3 == 2) {
                            C0956e.EnumC0958b[] enumC0958bArr4 = c0959f.f5166V;
                            C0956e.EnumC0958b enumC0958b17 = enumC0958bArr4[0];
                            enumC0958b2 = C0956e.EnumC0958b.FIXED;
                            if (enumC0958b17 == enumC0958b2 || enumC0958bArr4[0] == enumC0958b2) {
                                if (enumC0958bArr4[1] == enumC0958b2 || enumC0958bArr4[1] == enumC0958b2) {
                                    float f3 = next.f5212v;
                                    float f4 = next.f5218y;
                                    i = (int) ((f3 * c0959f.mo5615U()) + 0.5f);
                                    i2 = (int) ((f4 * c0959f.mo5668y()) + 0.5f);
                                    c0975e = this;
                                    c0956e = next;
                                    enumC0958b = enumC0958b2;
                                }
                            }
                        }
                    }
                }
                c0975e.m5676l(c0956e, enumC0958b, i, enumC0958b2, i2);
                next.f5180f.f5394e.mo5785d(next.mo5615U());
                next.f5182g.f5394e.mo5785d(next.mo5668y());
            }
            next.f5172b = true;
        }
        return false;
    }

    /* renamed from: e */
    private int m5674e(C0959f c0959f, int i) {
        int size = this.f5347i.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = Math.max(j, this.f5347i.get(i2).mo5790b(c0959f, i));
        }
        return (int) j;
    }

    /* renamed from: i */
    private void m5675i(AbstractC0990p abstractC0990p, int i, ArrayList<C0985m> arrayList) {
        for (AbstractC0974d abstractC0974d : abstractC0990p.f5397h.f5358k) {
            if (abstractC0974d instanceof C0976f) {
                m5672a((C0976f) abstractC0974d, i, 0, abstractC0990p.f5398i, arrayList, null);
            } else if (abstractC0974d instanceof AbstractC0990p) {
                m5672a(((AbstractC0990p) abstractC0974d).f5397h, i, 0, abstractC0990p.f5398i, arrayList, null);
            }
        }
        for (AbstractC0974d abstractC0974d2 : abstractC0990p.f5398i.f5358k) {
            if (abstractC0974d2 instanceof C0976f) {
                m5672a((C0976f) abstractC0974d2, i, 1, abstractC0990p.f5397h, arrayList, null);
            } else if (abstractC0974d2 instanceof AbstractC0990p) {
                m5672a(((AbstractC0990p) abstractC0974d2).f5398i, i, 1, abstractC0990p.f5397h, arrayList, null);
            }
        }
        if (i == 1) {
            for (AbstractC0974d abstractC0974d3 : ((C0986n) abstractC0990p).f5372k.f5358k) {
                if (abstractC0974d3 instanceof C0976f) {
                    m5672a((C0976f) abstractC0974d3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    /* renamed from: l */
    private void m5676l(C0956e c0956e, C0956e.EnumC0958b enumC0958b, int i, C0956e.EnumC0958b enumC0958b2, int i2) {
        C0970b.C0971a c0971a = this.f5346h;
        c0971a.f5327d = enumC0958b;
        c0971a.f5328e = enumC0958b2;
        c0971a.f5329f = i;
        c0971a.f5330g = i2;
        this.f5345g.mo2414b(c0956e, c0971a);
        c0956e.mo5624Y0(this.f5346h.f5331h);
        c0956e.mo5671z0(this.f5346h.f5332i);
        c0956e.mo5669y0(this.f5346h.f5334k);
        c0956e.mo5649o0(this.f5346h.f5333j);
    }

    /* renamed from: c */
    public void mo5774c() {
        mo5775d(this.f5343e);
        this.f5347i.clear();
        C0985m.f5364a = 0;
        m5675i(this.f5339a.f5180f, 0, this.f5347i);
        m5675i(this.f5339a.f5182g, 1, this.f5347i);
        this.f5340b = false;
    }

    /* renamed from: d */
    public void mo5775d(ArrayList<AbstractC0990p> arrayList) {
        AbstractC0990p c0981j;
        arrayList.clear();
        this.f5342d.f5180f.mo5770f();
        this.f5342d.f5182g.mo5770f();
        arrayList.add(this.f5342d.f5180f);
        arrayList.add(this.f5342d.f5182g);
        Iterator<C0956e> it = this.f5342d.f5320N0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C0956e next = it.next();
            if (next instanceof C0962h) {
                c0981j = new C0981j(next);
            } else {
                if (next.mo5630c0()) {
                    if (next.f5176d == null) {
                        next.f5176d = new C0973c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f5176d);
                } else {
                    arrayList.add(next.f5180f);
                }
                if (next.mo5635e0()) {
                    if (next.f5178e == null) {
                        next.f5178e = new C0973c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f5178e);
                } else {
                    arrayList.add(next.f5182g);
                }
                if (next instanceof C0965j) {
                    c0981j = new C0982k(next);
                }
            }
            arrayList.add(c0981j);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<AbstractC0990p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo5770f();
        }
        Iterator<AbstractC0990p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC0990p next2 = it3.next();
            if (next2.f5391b != this.f5342d) {
                next2.mo5768d();
            }
        }
    }

    /* renamed from: f */
    public boolean mo5776f(boolean z) {
        boolean z2;
        boolean z3 = true;
        boolean z4 = z & true;
        if (this.f5340b || this.f5341c) {
            Iterator<C0956e> it = this.f5339a.f5320N0.iterator();
            while (it.hasNext()) {
                C0956e next = it.next();
                next.mo5648o();
                next.f5172b = false;
                next.f5180f.mo5787r();
                next.f5182g.mo5791q();
            }
            this.f5339a.mo5648o();
            C0959f c0959f = this.f5339a;
            c0959f.f5172b = false;
            c0959f.f5180f.mo5787r();
            this.f5339a.f5182g.mo5791q();
            this.f5341c = false;
        }
        if (m5673b(this.f5342d)) {
            return false;
        }
        this.f5339a.mo5626Z0(0);
        this.f5339a.mo5628a1(0);
        C0956e.EnumC0958b mo5662v = this.f5339a.mo5662v(0);
        C0956e.EnumC0958b mo5662v2 = this.f5339a.mo5662v(1);
        if (this.f5340b) {
            mo5774c();
        }
        int mo5617V = this.f5339a.mo5617V();
        int mo5619W = this.f5339a.mo5619W();
        this.f5339a.f5180f.f5397h.mo5785d(mo5617V);
        this.f5339a.f5182g.f5397h.mo5785d(mo5619W);
        mo5781m();
        C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.WRAP_CONTENT;
        if (mo5662v == enumC0958b || mo5662v2 == enumC0958b) {
            if (z4) {
                Iterator<AbstractC0990p> it2 = this.f5343e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().mo5772m()) {
                            z4 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z4 && mo5662v == C0956e.EnumC0958b.WRAP_CONTENT) {
                this.f5339a.mo5582D0(C0956e.EnumC0958b.FIXED);
                C0959f c0959f2 = this.f5339a;
                c0959f2.mo5624Y0(m5674e(c0959f2, 0));
                C0959f c0959f3 = this.f5339a;
                c0959f3.f5180f.f5394e.mo5785d(c0959f3.mo5615U());
            }
            if (z4 && mo5662v2 == C0956e.EnumC0958b.WRAP_CONTENT) {
                this.f5339a.mo5616U0(C0956e.EnumC0958b.FIXED);
                C0959f c0959f4 = this.f5339a;
                c0959f4.mo5671z0(m5674e(c0959f4, 1));
                C0959f c0959f5 = this.f5339a;
                c0959f5.f5182g.f5394e.mo5785d(c0959f5.mo5668y());
            }
        }
        C0959f c0959f6 = this.f5339a;
        C0956e.EnumC0958b[] enumC0958bArr = c0959f6.f5166V;
        C0956e.EnumC0958b enumC0958b2 = enumC0958bArr[0];
        C0956e.EnumC0958b enumC0958b3 = C0956e.EnumC0958b.FIXED;
        if (enumC0958b2 == enumC0958b3 || enumC0958bArr[0] == C0956e.EnumC0958b.MATCH_PARENT) {
            int mo5615U = c0959f6.mo5615U() + mo5617V;
            this.f5339a.f5180f.f5398i.mo5785d(mo5615U);
            this.f5339a.f5180f.f5394e.mo5785d(mo5615U - mo5617V);
            mo5781m();
            C0959f c0959f7 = this.f5339a;
            C0956e.EnumC0958b[] enumC0958bArr2 = c0959f7.f5166V;
            if (enumC0958bArr2[1] == enumC0958b3 || enumC0958bArr2[1] == C0956e.EnumC0958b.MATCH_PARENT) {
                int mo5668y = c0959f7.mo5668y() + mo5619W;
                this.f5339a.f5182g.f5398i.mo5785d(mo5668y);
                this.f5339a.f5182g.f5394e.mo5785d(mo5668y - mo5619W);
            }
            mo5781m();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<AbstractC0990p> it3 = this.f5343e.iterator();
        while (it3.hasNext()) {
            AbstractC0990p next2 = it3.next();
            if (next2.f5391b != this.f5339a || next2.f5396g) {
                next2.mo5769e();
            }
        }
        Iterator<AbstractC0990p> it4 = this.f5343e.iterator();
        while (it4.hasNext()) {
            AbstractC0990p next3 = it4.next();
            if (z2 || next3.f5391b != this.f5339a) {
                if (!next3.f5397h.f5357j || ((!next3.f5398i.f5357j && !(next3 instanceof C0981j)) || (!next3.f5394e.f5357j && !(next3 instanceof C0973c) && !(next3 instanceof C0981j)))) {
                    z3 = false;
                    break;
                }
            }
        }
        this.f5339a.mo5582D0(mo5662v);
        this.f5339a.mo5616U0(mo5662v2);
        return z3;
    }

    /* renamed from: g */
    public boolean mo5777g(boolean z) {
        if (this.f5340b) {
            Iterator<C0956e> it = this.f5339a.f5320N0.iterator();
            while (it.hasNext()) {
                C0956e next = it.next();
                next.mo5648o();
                next.f5172b = false;
                C0983l c0983l = next.f5180f;
                c0983l.f5394e.f5357j = false;
                c0983l.f5396g = false;
                c0983l.mo5787r();
                C0986n c0986n = next.f5182g;
                c0986n.f5394e.f5357j = false;
                c0986n.f5396g = false;
                c0986n.mo5791q();
            }
            this.f5339a.mo5648o();
            C0959f c0959f = this.f5339a;
            c0959f.f5172b = false;
            C0983l c0983l2 = c0959f.f5180f;
            c0983l2.f5394e.f5357j = false;
            c0983l2.f5396g = false;
            c0983l2.mo5787r();
            C0986n c0986n2 = this.f5339a.f5182g;
            c0986n2.f5394e.f5357j = false;
            c0986n2.f5396g = false;
            c0986n2.mo5791q();
            mo5774c();
        }
        if (m5673b(this.f5342d)) {
            return false;
        }
        this.f5339a.mo5626Z0(0);
        this.f5339a.mo5628a1(0);
        this.f5339a.f5180f.f5397h.mo5785d(0);
        this.f5339a.f5182g.f5397h.mo5785d(0);
        return true;
    }

    /* renamed from: h */
    public boolean mo5778h(boolean z, int i) {
        boolean z2;
        C0956e.EnumC0958b enumC0958b;
        C0978g c0978g;
        int mo5668y;
        boolean z3 = true;
        boolean z4 = z & true;
        C0956e.EnumC0958b mo5662v = this.f5339a.mo5662v(0);
        C0956e.EnumC0958b mo5662v2 = this.f5339a.mo5662v(1);
        int mo5617V = this.f5339a.mo5617V();
        int mo5619W = this.f5339a.mo5619W();
        if (z4 && (mo5662v == (enumC0958b = C0956e.EnumC0958b.WRAP_CONTENT) || mo5662v2 == enumC0958b)) {
            Iterator<AbstractC0990p> it = this.f5343e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC0990p next = it.next();
                if (next.f5395f == i && !next.mo5772m()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && mo5662v == C0956e.EnumC0958b.WRAP_CONTENT) {
                    this.f5339a.mo5582D0(C0956e.EnumC0958b.FIXED);
                    C0959f c0959f = this.f5339a;
                    c0959f.mo5624Y0(m5674e(c0959f, 0));
                    C0959f c0959f2 = this.f5339a;
                    c0978g = c0959f2.f5180f.f5394e;
                    mo5668y = c0959f2.mo5615U();
                    c0978g.mo5785d(mo5668y);
                }
            } else if (z4 && mo5662v2 == C0956e.EnumC0958b.WRAP_CONTENT) {
                this.f5339a.mo5616U0(C0956e.EnumC0958b.FIXED);
                C0959f c0959f3 = this.f5339a;
                c0959f3.mo5671z0(m5674e(c0959f3, 1));
                C0959f c0959f4 = this.f5339a;
                c0978g = c0959f4.f5182g.f5394e;
                mo5668y = c0959f4.mo5668y();
                c0978g.mo5785d(mo5668y);
            }
        }
        C0959f c0959f5 = this.f5339a;
        if (i == 0) {
            C0956e.EnumC0958b[] enumC0958bArr = c0959f5.f5166V;
            if (enumC0958bArr[0] == C0956e.EnumC0958b.FIXED || enumC0958bArr[0] == C0956e.EnumC0958b.MATCH_PARENT) {
                int mo5615U = c0959f5.mo5615U() + mo5617V;
                this.f5339a.f5180f.f5398i.mo5785d(mo5615U);
                this.f5339a.f5180f.f5394e.mo5785d(mo5615U - mo5617V);
                z2 = true;
            }
            z2 = false;
        } else {
            C0956e.EnumC0958b[] enumC0958bArr2 = c0959f5.f5166V;
            if (enumC0958bArr2[1] == C0956e.EnumC0958b.FIXED || enumC0958bArr2[1] == C0956e.EnumC0958b.MATCH_PARENT) {
                int mo5668y2 = c0959f5.mo5668y() + mo5619W;
                this.f5339a.f5182g.f5398i.mo5785d(mo5668y2);
                this.f5339a.f5182g.f5394e.mo5785d(mo5668y2 - mo5619W);
                z2 = true;
            }
            z2 = false;
        }
        mo5781m();
        Iterator<AbstractC0990p> it2 = this.f5343e.iterator();
        while (it2.hasNext()) {
            AbstractC0990p next2 = it2.next();
            if (next2.f5395f == i && (next2.f5391b != this.f5339a || next2.f5396g)) {
                next2.mo5769e();
            }
        }
        Iterator<AbstractC0990p> it3 = this.f5343e.iterator();
        while (it3.hasNext()) {
            AbstractC0990p next3 = it3.next();
            if (next3.f5395f == i && (z2 || next3.f5391b != this.f5339a)) {
                if (!next3.f5397h.f5357j || !next3.f5398i.f5357j || (!(next3 instanceof C0973c) && !next3.f5394e.f5357j)) {
                    z3 = false;
                    break;
                }
            }
        }
        this.f5339a.mo5582D0(mo5662v);
        this.f5339a.mo5616U0(mo5662v2);
        return z3;
    }

    /* renamed from: j */
    public void mo5779j() {
        this.f5340b = true;
    }

    /* renamed from: k */
    public void mo5780k() {
        this.f5341c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5781m() {
        C0978g c0978g;
        int mo5615U;
        C0978g c0978g2;
        int mo5615U2;
        C0978g c0978g3;
        Iterator<C0956e> it = this.f5339a.f5320N0.iterator();
        while (it.hasNext()) {
            C0956e next = it.next();
            if (!next.f5172b) {
                C0956e.EnumC0958b[] enumC0958bArr = next.f5166V;
                boolean z = false;
                C0956e.EnumC0958b enumC0958b = enumC0958bArr[0];
                C0956e.EnumC0958b enumC0958b2 = enumC0958bArr[1];
                int i = next.f5202q;
                int i2 = next.f5204r;
                C0956e.EnumC0958b enumC0958b3 = C0956e.EnumC0958b.WRAP_CONTENT;
                boolean z2 = enumC0958b == enumC0958b3 || (enumC0958b == C0956e.EnumC0958b.MATCH_CONSTRAINT && i == 1);
                if (enumC0958b2 == enumC0958b3 || (enumC0958b2 == C0956e.EnumC0958b.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                C0978g c0978g4 = next.f5180f.f5394e;
                boolean z3 = c0978g4.f5357j;
                C0978g c0978g5 = next.f5182g.f5394e;
                boolean z4 = c0978g5.f5357j;
                if (z3 && z4) {
                    C0956e.EnumC0958b enumC0958b4 = C0956e.EnumC0958b.FIXED;
                    m5676l(next, enumC0958b4, c0978g4.f5354g, enumC0958b4, c0978g5.f5354g);
                } else if (!z3 || !z) {
                    if (z4 && z2) {
                        m5676l(next, enumC0958b3, c0978g4.f5354g, C0956e.EnumC0958b.FIXED, c0978g5.f5354g);
                        if (enumC0958b == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                            c0978g2 = next.f5180f.f5394e;
                            mo5615U2 = next.mo5615U();
                            c0978g2.f5360m = mo5615U2;
                        } else {
                            c0978g = next.f5180f.f5394e;
                            mo5615U = next.mo5615U();
                            c0978g.mo5785d(mo5615U);
                        }
                    }
                    if (!next.f5172b && (c0978g3 = next.f5182g.f5373l) != null) {
                        c0978g3.mo5785d(next.mo5652q());
                    }
                } else {
                    m5676l(next, C0956e.EnumC0958b.FIXED, c0978g4.f5354g, enumC0958b3, c0978g5.f5354g);
                    if (enumC0958b2 == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                        c0978g2 = next.f5182g.f5394e;
                        mo5615U2 = next.mo5668y();
                        c0978g2.f5360m = mo5615U2;
                        if (!next.f5172b) {
                            c0978g3.mo5785d(next.mo5652q());
                        }
                    } else {
                        c0978g = next.f5182g.f5394e;
                        mo5615U = next.mo5668y();
                        c0978g.mo5785d(mo5615U);
                    }
                }
                next.f5172b = true;
                if (!next.f5172b) {
                }
            }
        }
    }

    /* renamed from: n */
    public void mo5782n(C0970b.AbstractC0972b abstractC0972b) {
        this.f5345g = abstractC0972b;
    }
}
