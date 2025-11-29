package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;

/* renamed from: b.e.b.k.n.c */
/* loaded from: classes.dex */
public class C0991c extends AbstractC1008p {

    /* renamed from: k */
    ArrayList<AbstractC1008p> f5343k = new ArrayList<>();

    /* renamed from: l */
    private int f5344l;

    public C0991c(C0974e c0974e, int i) {
        super(c0974e);
        this.f5401f = i;
        m22094q();
    }

    /* renamed from: q */
    private void m22094q() {
        C0974e c0974e;
        C0974e c0974e2 = this.f5397b;
        do {
            c0974e = c0974e2;
            c0974e2 = c0974e2.m22311M(this.f5401f);
        } while (c0974e2 != null);
        this.f5397b = c0974e;
        this.f5343k.add(c0974e.m22307O(this.f5401f));
        C0974e m22315K = c0974e.m22315K(this.f5401f);
        while (m22315K != null) {
            this.f5343k.add(m22315K.m22307O(this.f5401f));
            m22315K = m22315K.m22315K(this.f5401f);
        }
        Iterator<AbstractC1008p> it = this.f5343k.iterator();
        while (it.hasNext()) {
            AbstractC1008p next = it.next();
            int i = this.f5401f;
            if (i == 0) {
                next.f5397b.f5182d = this;
            } else if (i == 1) {
                next.f5397b.f5184e = this;
            }
        }
        if ((this.f5401f == 0 && ((C0977f) this.f5397b.m22313L()).m22238C1()) && this.f5343k.size() > 1) {
            ArrayList<AbstractC1008p> arrayList = this.f5343k;
            this.f5397b = arrayList.get(arrayList.size() - 1).f5397b;
        }
        this.f5344l = this.f5401f == 0 ? this.f5397b.m22335A() : this.f5397b.m22303Q();
    }

    /* renamed from: r */
    private C0974e m22093r() {
        for (int i = 0; i < this.f5343k.size(); i++) {
            AbstractC1008p abstractC1008p = this.f5343k.get(i);
            if (abstractC1008p.f5397b.m22297T() != 8) {
                return abstractC1008p.f5397b;
            }
        }
        return null;
    }

    /* renamed from: s */
    private C0974e m22092s() {
        for (int size = this.f5343k.size() - 1; size >= 0; size--) {
            AbstractC1008p abstractC1008p = this.f5343k.get(size);
            if (abstractC1008p.f5397b.m22297T() != 8) {
                return abstractC1008p.f5397b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a0, code lost:
        if (r1 != r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01cb, code lost:
        r9.f5400e.mo22075d(r7);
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
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p, p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22042a(AbstractC0992d abstractC0992d) {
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
        if (!this.f5403h.f5363j || !this.f5404i.f5363j) {
            return;
        }
        C0974e m22313L = this.f5397b.m22313L();
        boolean m22238C1 = (m22313L == null || !(m22313L instanceof C0977f)) ? false : ((C0977f) m22313L).m22238C1();
        int i14 = this.f5404i.f5360g - this.f5403h.f5360g;
        int size = this.f5343k.size();
        int i15 = 0;
        while (true) {
            i = -1;
            i2 = 8;
            if (i15 >= size) {
                i15 = -1;
                break;
            } else if (this.f5343k.get(i15).f5397b.m22297T() != 8) {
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
            if (this.f5343k.get(i17).f5397b.m22297T() != 8) {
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
                AbstractC1008p abstractC1008p = this.f5343k.get(i19);
                if (abstractC1008p.f5397b.m22297T() != i2) {
                    i20++;
                    if (i19 > 0 && i19 >= i15) {
                        i4 += abstractC1008p.f5403h.f5359f;
                    }
                    C0996g c0996g = abstractC1008p.f5400e;
                    int i21 = c0996g.f5360g;
                    boolean z3 = abstractC1008p.f5399d != C0974e.EnumC0976b.MATCH_CONSTRAINT;
                    if (z3) {
                        int i22 = this.f5401f;
                        if (i22 == 0 && !abstractC1008p.f5397b.f5186f.f5400e.f5363j) {
                            return;
                        }
                        if (i22 == 1 && !abstractC1008p.f5397b.f5188g.f5400e.f5363j) {
                            return;
                        }
                        i12 = i21;
                    } else {
                        i12 = i21;
                        if (abstractC1008p.f5396a == 1 && i18 == 0) {
                            i13 = c0996g.f5366m;
                            i5++;
                        } else if (c0996g.f5363j) {
                            i13 = i12;
                        }
                        z3 = true;
                        if (z3) {
                            i5++;
                            float f3 = abstractC1008p.f5397b.f5151G0[this.f5401f];
                            if (f3 >= 0.0f) {
                                f += f3;
                            }
                        } else {
                            i4 += i13;
                        }
                        if (i19 < i16 && i19 < i) {
                            i4 += -abstractC1008p.f5404i.f5359f;
                        }
                    }
                    i13 = i12;
                    if (z3) {
                    }
                    if (i19 < i16) {
                        i4 += -abstractC1008p.f5404i.f5359f;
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
        int i23 = this.f5403h.f5360g;
        if (m22238C1) {
            i23 = this.f5404i.f5360g;
        }
        if (i4 > i14) {
            int i24 = (int) (((i4 - i14) / 2.0f) + 0.5f);
            i23 = m22238C1 ? i23 + i24 : i23 - i24;
        }
        if (i5 > 0) {
            float f4 = i14 - i4;
            int i25 = (int) ((f4 / i5) + 0.5f);
            int i26 = 0;
            int i27 = 0;
            while (i26 < size) {
                AbstractC1008p abstractC1008p2 = this.f5343k.get(i26);
                int i28 = i25;
                int i29 = i4;
                if (abstractC1008p2.f5397b.m22297T() != 8 && abstractC1008p2.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    C0996g c0996g2 = abstractC1008p2.f5400e;
                    if (!c0996g2.f5363j) {
                        if (f > 0.0f) {
                            i10 = i23;
                            i11 = (int) (((abstractC1008p2.f5397b.f5151G0[this.f5401f] * f4) / f) + 0.5f);
                        } else {
                            i10 = i23;
                            i11 = i28;
                        }
                        if (this.f5401f == 0) {
                            C0974e c0974e = abstractC1008p2.f5397b;
                            f2 = f4;
                            int i30 = c0974e.f5216u;
                            z2 = m22238C1;
                            i9 = i3;
                            max = Math.max(c0974e.f5214t, abstractC1008p2.f5396a == 1 ? Math.min(i11, c0996g2.f5366m) : i11);
                            if (i30 > 0) {
                                max = Math.min(i30, max);
                            }
                        } else {
                            z2 = m22238C1;
                            i9 = i3;
                            f2 = f4;
                            C0974e c0974e2 = abstractC1008p2.f5397b;
                            int i31 = c0974e2.f5222x;
                            max = Math.max(c0974e2.f5220w, abstractC1008p2.f5396a == 1 ? Math.min(i11, c0996g2.f5366m) : i11);
                            if (i31 > 0) {
                                max = Math.min(i31, max);
                            }
                        }
                    }
                }
                z2 = m22238C1;
                i9 = i3;
                i10 = i23;
                f2 = f4;
                i26++;
                i25 = i28;
                i4 = i29;
                i23 = i10;
                f4 = f2;
                m22238C1 = z2;
                i3 = i9;
            }
            z = m22238C1;
            i6 = i3;
            i7 = i23;
            int i32 = i4;
            if (i27 > 0) {
                i5 -= i27;
                int i33 = 0;
                for (int i34 = 0; i34 < size; i34++) {
                    AbstractC1008p abstractC1008p3 = this.f5343k.get(i34);
                    if (abstractC1008p3.f5397b.m22297T() != 8) {
                        if (i34 > 0 && i34 >= i15) {
                            i33 += abstractC1008p3.f5403h.f5359f;
                        }
                        i33 += abstractC1008p3.f5400e.f5360g;
                        if (i34 < i16 && i34 < i) {
                            i33 += -abstractC1008p3.f5404i.f5359f;
                        }
                    }
                }
                i4 = i33;
            } else {
                i4 = i32;
            }
            i8 = 2;
            if (this.f5344l == 2 && i27 == 0) {
                this.f5344l = 0;
            }
        } else {
            z = m22238C1;
            i6 = i3;
            i7 = i23;
            i8 = 2;
        }
        if (i4 > i14) {
            this.f5344l = i8;
        }
        if (i6 > 0 && i5 == 0 && i15 == i) {
            this.f5344l = i8;
        }
        int i35 = this.f5344l;
        int i36 = i6;
        if (i35 == 1) {
            int i37 = i36 > 1 ? (i14 - i4) / (i36 - 1) : i36 == 1 ? (i14 - i4) / 2 : 0;
            if (i5 > 0) {
                i37 = 0;
            }
            int i38 = i7;
            for (int i39 = 0; i39 < size; i39++) {
                AbstractC1008p abstractC1008p4 = this.f5343k.get(z ? size - (i39 + 1) : i39);
                if (abstractC1008p4.f5397b.m22297T() == 8) {
                    abstractC1008p4.f5403h.mo22075d(i38);
                    abstractC1008p4.f5404i.mo22075d(i38);
                } else {
                    if (i39 > 0) {
                        i38 = z ? i38 - i37 : i38 + i37;
                    }
                    if (i39 > 0 && i39 >= i15) {
                        int i40 = abstractC1008p4.f5403h.f5359f;
                        i38 = z ? i38 - i40 : i38 + i40;
                    }
                    (z ? abstractC1008p4.f5404i : abstractC1008p4.f5403h).mo22075d(i38);
                    C0996g c0996g3 = abstractC1008p4.f5400e;
                    int i41 = c0996g3.f5360g;
                    if (abstractC1008p4.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT && abstractC1008p4.f5396a == 1) {
                        i41 = c0996g3.f5366m;
                    }
                    i38 = z ? i38 - i41 : i38 + i41;
                    (z ? abstractC1008p4.f5403h : abstractC1008p4.f5404i).mo22075d(i38);
                    abstractC1008p4.f5402g = true;
                    if (i39 < i16 && i39 < i) {
                        int i42 = -abstractC1008p4.f5404i.f5359f;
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
                AbstractC1008p abstractC1008p5 = this.f5343k.get(z ? size - (i45 + 1) : i45);
                if (abstractC1008p5.f5397b.m22297T() == 8) {
                    abstractC1008p5.f5403h.mo22075d(i44);
                    abstractC1008p5.f5404i.mo22075d(i44);
                } else {
                    int i46 = z ? i44 - i43 : i44 + i43;
                    if (i45 > 0 && i45 >= i15) {
                        int i47 = abstractC1008p5.f5403h.f5359f;
                        i46 = z ? i46 - i47 : i46 + i47;
                    }
                    (z ? abstractC1008p5.f5404i : abstractC1008p5.f5403h).mo22075d(i46);
                    C0996g c0996g4 = abstractC1008p5.f5400e;
                    int i48 = c0996g4.f5360g;
                    if (abstractC1008p5.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT && abstractC1008p5.f5396a == 1) {
                        i48 = Math.min(i48, c0996g4.f5366m);
                    }
                    i44 = z ? i46 - i48 : i46 + i48;
                    (z ? abstractC1008p5.f5403h : abstractC1008p5.f5404i).mo22075d(i44);
                    if (i45 < i16 && i45 < i) {
                        int i49 = -abstractC1008p5.f5404i.f5359f;
                        i44 = z ? i44 - i49 : i44 + i49;
                    }
                }
            }
        } else if (i35 == 2) {
            float m22242z = this.f5401f == 0 ? this.f5397b.m22242z() : this.f5397b.m22305P();
            if (z) {
                m22242z = 1.0f - m22242z;
            }
            int i50 = (int) (((i14 - i4) * m22242z) + 0.5f);
            if (i50 < 0 || i5 > 0) {
                i50 = 0;
            }
            int i51 = z ? i7 - i50 : i7 + i50;
            for (int i52 = 0; i52 < size; i52++) {
                AbstractC1008p abstractC1008p6 = this.f5343k.get(z ? size - (i52 + 1) : i52);
                if (abstractC1008p6.f5397b.m22297T() == 8) {
                    abstractC1008p6.f5403h.mo22075d(i51);
                    abstractC1008p6.f5404i.mo22075d(i51);
                } else {
                    if (i52 > 0 && i52 >= i15) {
                        int i53 = abstractC1008p6.f5403h.f5359f;
                        i51 = z ? i51 - i53 : i51 + i53;
                    }
                    (z ? abstractC1008p6.f5404i : abstractC1008p6.f5403h).mo22075d(i51);
                    C0996g c0996g5 = abstractC1008p6.f5400e;
                    int i54 = c0996g5.f5360g;
                    if (abstractC1008p6.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT && abstractC1008p6.f5396a == 1) {
                        i54 = c0996g5.f5366m;
                    }
                    i51 += i54;
                    (z ? abstractC1008p6.f5403h : abstractC1008p6.f5404i).mo22075d(i51);
                    if (i52 < i16 && i52 < i) {
                        int i55 = -abstractC1008p6.f5404i.f5359f;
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
        m22041b(r5.f5404i, r1, -r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
        if (r1 != null) goto L23;
     */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22039d() {
        C0994f m22034i;
        int m22351f;
        Iterator<AbstractC1008p> it = this.f5343k.iterator();
        while (it.hasNext()) {
            it.next().mo22039d();
        }
        int size = this.f5343k.size();
        if (size < 1) {
            return;
        }
        C0974e c0974e = this.f5343k.get(0).f5397b;
        C0974e c0974e2 = this.f5343k.get(size - 1).f5397b;
        if (this.f5401f == 0) {
            C0971d c0971d = c0974e.f5158K;
            C0971d c0971d2 = c0974e2.f5162M;
            C0994f m22034i2 = m22034i(c0971d, 0);
            int m22351f2 = c0971d.m22351f();
            C0974e m22093r = m22093r();
            if (m22093r != null) {
                m22351f2 = m22093r.f5158K.m22351f();
            }
            if (m22034i2 != null) {
                m22041b(this.f5403h, m22034i2, m22351f2);
            }
            m22034i = m22034i(c0971d2, 0);
            m22351f = c0971d2.m22351f();
            C0974e m22092s = m22092s();
            if (m22092s != null) {
                m22351f = m22092s.f5162M.m22351f();
            }
        } else {
            C0971d c0971d3 = c0974e.f5160L;
            C0971d c0971d4 = c0974e2.f5164N;
            C0994f m22034i3 = m22034i(c0971d3, 1);
            int m22351f3 = c0971d3.m22351f();
            C0974e m22093r2 = m22093r();
            if (m22093r2 != null) {
                m22351f3 = m22093r2.f5160L.m22351f();
            }
            if (m22034i3 != null) {
                m22041b(this.f5403h, m22034i3, m22351f3);
            }
            m22034i = m22034i(c0971d4, 1);
            m22351f = c0971d4.m22351f();
            C0974e m22092s2 = m22092s();
            if (m22092s2 != null) {
                m22351f = m22092s2.f5164N.m22351f();
            }
        }
        this.f5403h.f5354a = this;
        this.f5404i.f5354a = this;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: e */
    public void mo22038e() {
        for (int i = 0; i < this.f5343k.size(); i++) {
            this.f5343k.get(i).mo22038e();
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: f */
    public void mo22037f() {
        this.f5398c = null;
        Iterator<AbstractC1008p> it = this.f5343k.iterator();
        while (it.hasNext()) {
            it.next().mo22037f();
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: j */
    public long mo22033j() {
        int size = this.f5343k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            AbstractC1008p abstractC1008p = this.f5343k.get(i);
            j = j + abstractC1008p.f5403h.f5359f + abstractC1008p.mo22033j() + abstractC1008p.f5404i.f5359f;
        }
        return j;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: m */
    public boolean mo22030m() {
        int size = this.f5343k.size();
        for (int i = 0; i < size; i++) {
            if (!this.f5343k.get(i).mo22030m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        Iterator<AbstractC1008p> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f5401f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.f5343k.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }
}
