package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;

/* renamed from: b.e.b.k.n.c */
/* loaded from: classes.dex */
public class C0999c extends AbstractC1016p {

    /* renamed from: k */
    ArrayList<AbstractC1016p> f5328k = new ArrayList<>();

    /* renamed from: l */
    private int f5329l;

    public C0999c(C0982e c0982e, int i) {
        super(c0982e);
        this.f5386f = i;
        m23139q();
    }

    /* renamed from: q */
    private void m23139q() {
        C0982e c0982e;
        C0982e c0982e2 = this.f5382b;
        do {
            c0982e = c0982e2;
            c0982e2 = c0982e2.m23356M(this.f5386f);
        } while (c0982e2 != null);
        this.f5382b = c0982e;
        this.f5328k.add(c0982e.m23352O(this.f5386f));
        C0982e m23360K = c0982e.m23360K(this.f5386f);
        while (m23360K != null) {
            this.f5328k.add(m23360K.m23352O(this.f5386f));
            m23360K = m23360K.m23360K(this.f5386f);
        }
        Iterator<AbstractC1016p> it = this.f5328k.iterator();
        while (it.hasNext()) {
            AbstractC1016p next = it.next();
            int i = this.f5386f;
            if (i == 0) {
                next.f5382b.f5167d = this;
            } else if (i == 1) {
                next.f5382b.f5169e = this;
            }
        }
        if ((this.f5386f == 0 && ((C0985f) this.f5382b.m23358L()).m23283C1()) && this.f5328k.size() > 1) {
            ArrayList<AbstractC1016p> arrayList = this.f5328k;
            this.f5382b = arrayList.get(arrayList.size() - 1).f5382b;
        }
        this.f5329l = this.f5386f == 0 ? this.f5382b.m23380A() : this.f5382b.m23348Q();
    }

    /* renamed from: r */
    private C0982e m23138r() {
        for (int i = 0; i < this.f5328k.size(); i++) {
            AbstractC1016p abstractC1016p = this.f5328k.get(i);
            if (abstractC1016p.f5382b.m23342T() != 8) {
                return abstractC1016p.f5382b;
            }
        }
        return null;
    }

    /* renamed from: s */
    private C0982e m23137s() {
        for (int size = this.f5328k.size() - 1; size >= 0; size--) {
            AbstractC1016p abstractC1016p = this.f5328k.get(size);
            if (abstractC1016p.f5382b.m23342T() != 8) {
                return abstractC1016p.f5382b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a0, code lost:
        if (r1 != r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01cb, code lost:
        r9.f5385e.mo23120d(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01c8, code lost:
        r13 = r13 + 1;
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01c6, code lost:
        if (r1 != r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x03eb, code lost:
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00eb  */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p, p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo23087a(AbstractC1000d abstractC1000d) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        boolean z;
        int i6;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        float f2;
        int i11;
        int max;
        int i12;
        int i13;
        if (!this.f5388h.f5348j || !this.f5389i.f5348j) {
            return;
        }
        C0982e m23358L = this.f5382b.m23358L();
        boolean m23283C1 = (m23358L == null || !(m23358L instanceof C0985f)) ? false : ((C0985f) m23358L).m23283C1();
        int i14 = this.f5389i.f5345g - this.f5388h.f5345g;
        int size = this.f5328k.size();
        int i15 = 0;
        while (true) {
            i = -1;
            i2 = 8;
            if (i15 >= size) {
                i15 = -1;
                break;
            } else if (this.f5328k.get(i15).f5382b.m23342T() != 8) {
                break;
            } else {
                i15++;
            }
        }
        int i16 = size - 1;
        int i17 = i16;
        while (true) {
            if (i17 < 0) {
                break;
            }
            if (this.f5328k.get(i17).f5382b.m23342T() != 8) {
                i = i17;
                break;
            }
            i17--;
        }
        int i18 = 0;
        while (i18 < 2) {
            int i19 = 0;
            i4 = 0;
            i5 = 0;
            int i20 = 0;
            f = 0.0f;
            while (i19 < size) {
                AbstractC1016p abstractC1016p = this.f5328k.get(i19);
                if (abstractC1016p.f5382b.m23342T() != i2) {
                    i20++;
                    if (i19 > 0 && i19 >= i15) {
                        i4 += abstractC1016p.f5388h.f5344f;
                    }
                    C1004g c1004g = abstractC1016p.f5385e;
                    int i21 = c1004g.f5345g;
                    boolean z3 = abstractC1016p.f5384d != C0982e.EnumC0984b.MATCH_CONSTRAINT;
                    if (z3) {
                        int i22 = this.f5386f;
                        if (i22 == 0 && !abstractC1016p.f5382b.f5171f.f5385e.f5348j) {
                            return;
                        }
                        if (i22 == 1 && !abstractC1016p.f5382b.f5173g.f5385e.f5348j) {
                            return;
                        }
                        i12 = i21;
                    } else {
                        i12 = i21;
                        if (abstractC1016p.f5381a == 1 && i18 == 0) {
                            i13 = c1004g.f5351m;
                            i5++;
                        } else if (c1004g.f5348j) {
                            i13 = i12;
                        }
                        z3 = true;
                        if (z3) {
                            i5++;
                            float f3 = abstractC1016p.f5382b.f5136G0[this.f5386f];
                            if (f3 >= 0.0f) {
                                f += f3;
                            }
                        } else {
                            i4 += i13;
                        }
                        if (i19 < i16 && i19 < i) {
                            i4 += -abstractC1016p.f5389i.f5344f;
                        }
                    }
                    i13 = i12;
                    if (z3) {
                    }
                    if (i19 < i16) {
                        i4 += -abstractC1016p.f5389i.f5344f;
                    }
                }
                i19++;
                i2 = 8;
            }
            if (i4 < i14 || i5 == 0) {
                i3 = i20;
                break;
            } else {
                i18++;
                i2 = 8;
            }
        }
        i3 = 0;
        i4 = 0;
        i5 = 0;
        f = 0.0f;
        int i23 = this.f5388h.f5345g;
        if (m23283C1) {
            i23 = this.f5389i.f5345g;
        }
        if (i4 > i14) {
            int i24 = (int) (((i4 - i14) / 2.0f) + 0.5f);
            i23 = m23283C1 ? i23 + i24 : i23 - i24;
        }
        if (i5 > 0) {
            float f4 = i14 - i4;
            int i25 = (int) ((f4 / i5) + 0.5f);
            int i26 = 0;
            int i27 = 0;
            while (i26 < size) {
                AbstractC1016p abstractC1016p2 = this.f5328k.get(i26);
                int i28 = i25;
                int i29 = i4;
                if (abstractC1016p2.f5382b.m23342T() != 8 && abstractC1016p2.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    C1004g c1004g2 = abstractC1016p2.f5385e;
                    if (!c1004g2.f5348j) {
                        if (f > 0.0f) {
                            i10 = i23;
                            i11 = (int) (((abstractC1016p2.f5382b.f5136G0[this.f5386f] * f4) / f) + 0.5f);
                        } else {
                            i10 = i23;
                            i11 = i28;
                        }
                        if (this.f5386f == 0) {
                            C0982e c0982e = abstractC1016p2.f5382b;
                            f2 = f4;
                            int i30 = c0982e.f5201u;
                            z2 = m23283C1;
                            i9 = i3;
                            max = Math.max(c0982e.f5199t, abstractC1016p2.f5381a == 1 ? Math.min(i11, c1004g2.f5351m) : i11);
                            if (i30 > 0) {
                                max = Math.min(i30, max);
                            }
                        } else {
                            z2 = m23283C1;
                            i9 = i3;
                            f2 = f4;
                            C0982e c0982e2 = abstractC1016p2.f5382b;
                            int i31 = c0982e2.f5207x;
                            max = Math.max(c0982e2.f5205w, abstractC1016p2.f5381a == 1 ? Math.min(i11, c1004g2.f5351m) : i11);
                            if (i31 > 0) {
                                max = Math.min(i31, max);
                            }
                        }
                    }
                }
                z2 = m23283C1;
                i9 = i3;
                i10 = i23;
                f2 = f4;
                i26++;
                i25 = i28;
                i4 = i29;
                i23 = i10;
                f4 = f2;
                m23283C1 = z2;
                i3 = i9;
            }
            z = m23283C1;
            i6 = i3;
            i7 = i23;
            int i32 = i4;
            if (i27 > 0) {
                i5 -= i27;
                int i33 = 0;
                for (int i34 = 0; i34 < size; i34++) {
                    AbstractC1016p abstractC1016p3 = this.f5328k.get(i34);
                    if (abstractC1016p3.f5382b.m23342T() != 8) {
                        if (i34 > 0 && i34 >= i15) {
                            i33 += abstractC1016p3.f5388h.f5344f;
                        }
                        i33 += abstractC1016p3.f5385e.f5345g;
                        if (i34 < i16 && i34 < i) {
                            i33 += -abstractC1016p3.f5389i.f5344f;
                        }
                    }
                }
                i4 = i33;
            } else {
                i4 = i32;
            }
            i8 = 2;
            if (this.f5329l == 2 && i27 == 0) {
                this.f5329l = 0;
            }
        } else {
            z = m23283C1;
            i6 = i3;
            i7 = i23;
            i8 = 2;
        }
        if (i4 > i14) {
            this.f5329l = i8;
        }
        if (i6 > 0 && i5 == 0 && i15 == i) {
            this.f5329l = i8;
        }
        int i35 = this.f5329l;
        int i36 = i6;
        if (i35 == 1) {
            int i37 = i36 > 1 ? (i14 - i4) / (i36 - 1) : i36 == 1 ? (i14 - i4) / 2 : 0;
            if (i5 > 0) {
                i37 = 0;
            }
            int i38 = i7;
            for (int i39 = 0; i39 < size; i39++) {
                AbstractC1016p abstractC1016p4 = this.f5328k.get(z ? size - (i39 + 1) : i39);
                if (abstractC1016p4.f5382b.m23342T() == 8) {
                    abstractC1016p4.f5388h.mo23120d(i38);
                    abstractC1016p4.f5389i.mo23120d(i38);
                } else {
                    if (i39 > 0) {
                        i38 = z ? i38 - i37 : i38 + i37;
                    }
                    if (i39 > 0 && i39 >= i15) {
                        int i40 = abstractC1016p4.f5388h.f5344f;
                        i38 = z ? i38 - i40 : i38 + i40;
                    }
                    (z ? abstractC1016p4.f5389i : abstractC1016p4.f5388h).mo23120d(i38);
                    C1004g c1004g3 = abstractC1016p4.f5385e;
                    int i41 = c1004g3.f5345g;
                    if (abstractC1016p4.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT && abstractC1016p4.f5381a == 1) {
                        i41 = c1004g3.f5351m;
                    }
                    i38 = z ? i38 - i41 : i38 + i41;
                    (z ? abstractC1016p4.f5388h : abstractC1016p4.f5389i).mo23120d(i38);
                    abstractC1016p4.f5387g = true;
                    if (i39 < i16 && i39 < i) {
                        int i42 = -abstractC1016p4.f5389i.f5344f;
                        i38 = z ? i38 - i42 : i38 + i42;
                    }
                }
            }
        } else if (i35 == 0) {
            int i43 = (i14 - i4) / (i36 + 1);
            if (i5 > 0) {
                i43 = 0;
            }
            int i44 = i7;
            for (int i45 = 0; i45 < size; i45++) {
                AbstractC1016p abstractC1016p5 = this.f5328k.get(z ? size - (i45 + 1) : i45);
                if (abstractC1016p5.f5382b.m23342T() == 8) {
                    abstractC1016p5.f5388h.mo23120d(i44);
                    abstractC1016p5.f5389i.mo23120d(i44);
                } else {
                    int i46 = z ? i44 - i43 : i44 + i43;
                    if (i45 > 0 && i45 >= i15) {
                        int i47 = abstractC1016p5.f5388h.f5344f;
                        i46 = z ? i46 - i47 : i46 + i47;
                    }
                    (z ? abstractC1016p5.f5389i : abstractC1016p5.f5388h).mo23120d(i46);
                    C1004g c1004g4 = abstractC1016p5.f5385e;
                    int i48 = c1004g4.f5345g;
                    if (abstractC1016p5.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT && abstractC1016p5.f5381a == 1) {
                        i48 = Math.min(i48, c1004g4.f5351m);
                    }
                    i44 = z ? i46 - i48 : i46 + i48;
                    (z ? abstractC1016p5.f5388h : abstractC1016p5.f5389i).mo23120d(i44);
                    if (i45 < i16 && i45 < i) {
                        int i49 = -abstractC1016p5.f5389i.f5344f;
                        i44 = z ? i44 - i49 : i44 + i49;
                    }
                }
            }
        } else if (i35 == 2) {
            float m23287z = this.f5386f == 0 ? this.f5382b.m23287z() : this.f5382b.m23350P();
            if (z) {
                m23287z = 1.0f - m23287z;
            }
            int i50 = (int) (((i14 - i4) * m23287z) + 0.5f);
            if (i50 < 0 || i5 > 0) {
                i50 = 0;
            }
            int i51 = z ? i7 - i50 : i7 + i50;
            for (int i52 = 0; i52 < size; i52++) {
                AbstractC1016p abstractC1016p6 = this.f5328k.get(z ? size - (i52 + 1) : i52);
                if (abstractC1016p6.f5382b.m23342T() == 8) {
                    abstractC1016p6.f5388h.mo23120d(i51);
                    abstractC1016p6.f5389i.mo23120d(i51);
                } else {
                    if (i52 > 0 && i52 >= i15) {
                        int i53 = abstractC1016p6.f5388h.f5344f;
                        i51 = z ? i51 - i53 : i51 + i53;
                    }
                    (z ? abstractC1016p6.f5389i : abstractC1016p6.f5388h).mo23120d(i51);
                    C1004g c1004g5 = abstractC1016p6.f5385e;
                    int i54 = c1004g5.f5345g;
                    if (abstractC1016p6.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT && abstractC1016p6.f5381a == 1) {
                        i54 = c1004g5.f5351m;
                    }
                    i51 += i54;
                    (z ? abstractC1016p6.f5388h : abstractC1016p6.f5389i).mo23120d(i51);
                    if (i52 < i16 && i52 < i) {
                        int i55 = -abstractC1016p6.f5389i.f5344f;
                        i51 = z ? i51 - i55 : i51 + i55;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        m23086b(r5.f5389i, r1, -r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
        if (r1 != null) goto L23;
     */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo23084d() {
        C1002f m23079i;
        int m23396f;
        Iterator<AbstractC1016p> it = this.f5328k.iterator();
        while (it.hasNext()) {
            it.next().mo23084d();
        }
        int size = this.f5328k.size();
        if (size < 1) {
            return;
        }
        C0982e c0982e = this.f5328k.get(0).f5382b;
        C0982e c0982e2 = this.f5328k.get(size - 1).f5382b;
        if (this.f5386f == 0) {
            C0979d c0979d = c0982e.f5143K;
            C0979d c0979d2 = c0982e2.f5147M;
            C1002f m23079i2 = m23079i(c0979d, 0);
            int m23396f2 = c0979d.m23396f();
            C0982e m23138r = m23138r();
            if (m23138r != null) {
                m23396f2 = m23138r.f5143K.m23396f();
            }
            if (m23079i2 != null) {
                m23086b(this.f5388h, m23079i2, m23396f2);
            }
            m23079i = m23079i(c0979d2, 0);
            m23396f = c0979d2.m23396f();
            C0982e m23137s = m23137s();
            if (m23137s != null) {
                m23396f = m23137s.f5147M.m23396f();
            }
        } else {
            C0979d c0979d3 = c0982e.f5145L;
            C0979d c0979d4 = c0982e2.f5149N;
            C1002f m23079i3 = m23079i(c0979d3, 1);
            int m23396f3 = c0979d3.m23396f();
            C0982e m23138r2 = m23138r();
            if (m23138r2 != null) {
                m23396f3 = m23138r2.f5145L.m23396f();
            }
            if (m23079i3 != null) {
                m23086b(this.f5388h, m23079i3, m23396f3);
            }
            m23079i = m23079i(c0979d4, 1);
            m23396f = c0979d4.m23396f();
            C0982e m23137s2 = m23137s();
            if (m23137s2 != null) {
                m23396f = m23137s2.f5149N.m23396f();
            }
        }
        this.f5388h.f5339a = this;
        this.f5389i.f5339a = this;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: e */
    public void mo23083e() {
        for (int i = 0; i < this.f5328k.size(); i++) {
            this.f5328k.get(i).mo23083e();
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: f */
    public void mo23082f() {
        this.f5383c = null;
        Iterator<AbstractC1016p> it = this.f5328k.iterator();
        while (it.hasNext()) {
            it.next().mo23082f();
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: j */
    public long mo23078j() {
        int size = this.f5328k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            AbstractC1016p abstractC1016p = this.f5328k.get(i);
            j = j + abstractC1016p.f5388h.f5344f + abstractC1016p.mo23078j() + abstractC1016p.f5389i.f5344f;
        }
        return j;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: m */
    public boolean mo23075m() {
        int size = this.f5328k.size();
        for (int i = 0; i < size; i++) {
            if (!this.f5328k.get(i).mo23075m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        Iterator<AbstractC1016p> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f5386f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.f5328k.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }
}
