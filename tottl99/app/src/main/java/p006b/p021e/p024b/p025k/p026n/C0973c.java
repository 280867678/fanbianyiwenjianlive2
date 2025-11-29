package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;

/* renamed from: b.e.b.k.n.c */
/* loaded from: classes.dex */
public class C0973c extends AbstractC0990p {

    /* renamed from: k */
    ArrayList<AbstractC0990p> f5337k = new ArrayList<>();

    /* renamed from: l */
    private int f5338l;

    public C0973c(C0956e c0956e, int i) {
        super(c0956e);
        this.f5395f = i;
        m5662q();
    }

    /* renamed from: q */
    private void m5662q() {
        C0956e c0956e;
        C0956e c0956e2 = this.f5391b;
        do {
            c0956e = c0956e2;
            c0956e2 = c0956e2.mo5599M(this.f5395f);
        } while (c0956e2 != null);
        this.f5391b = c0956e;
        this.f5337k.add(c0956e.mo5603O(this.f5395f));
        C0956e mo5595K = c0956e.mo5595K(this.f5395f);
        while (mo5595K != null) {
            this.f5337k.add(mo5595K.mo5603O(this.f5395f));
            mo5595K = mo5595K.mo5595K(this.f5395f);
        }
        Iterator<AbstractC0990p> it = this.f5337k.iterator();
        while (it.hasNext()) {
            AbstractC0990p next = it.next();
            int i = this.f5395f;
            if (i == 0) {
                next.f5391b.f5176d = this;
            } else if (i == 1) {
                next.f5391b.f5178e = this;
            }
        }
        if ((this.f5395f == 0 && ((C0959f) this.f5391b.mo5597L()).mo5674C1()) && this.f5337k.size() > 1) {
            ArrayList<AbstractC0990p> arrayList = this.f5337k;
            this.f5391b = arrayList.get(arrayList.size() - 1).f5391b;
        }
        this.f5338l = this.f5395f == 0 ? this.f5391b.mo5575A() : this.f5391b.mo5607Q();
    }

    /* renamed from: r */
    private C0956e m5663r() {
        for (int i = 0; i < this.f5337k.size(); i++) {
            AbstractC0990p abstractC0990p = this.f5337k.get(i);
            if (abstractC0990p.f5391b.mo5613T() != 8) {
                return abstractC0990p.f5391b;
            }
        }
        return null;
    }

    /* renamed from: s */
    private C0956e m5664s() {
        for (int size = this.f5337k.size() - 1; size >= 0; size--) {
            AbstractC0990p abstractC0990p = this.f5337k.get(size);
            if (abstractC0990p.f5391b.mo5613T() != 8) {
                return abstractC0990p.f5391b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a0, code lost:
        if (r1 != r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01cb, code lost:
        r9.f5394e.mo5785d(r7);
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
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p, p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5767a(AbstractC0974d abstractC0974d) {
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
        if (!this.f5397h.f5357j || !this.f5398i.f5357j) {
            return;
        }
        C0956e mo5597L = this.f5391b.mo5597L();
        boolean mo5674C1 = (mo5597L == null || !(mo5597L instanceof C0959f)) ? false : ((C0959f) mo5597L).mo5674C1();
        int i14 = this.f5398i.f5354g - this.f5397h.f5354g;
        int size = this.f5337k.size();
        int i15 = 0;
        while (true) {
            i = -1;
            i2 = 8;
            if (i15 >= size) {
                i15 = -1;
                break;
            } else if (this.f5337k.get(i15).f5391b.mo5613T() != 8) {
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
            if (this.f5337k.get(i17).f5391b.mo5613T() != 8) {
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
                AbstractC0990p abstractC0990p = this.f5337k.get(i19);
                if (abstractC0990p.f5391b.mo5613T() != i2) {
                    i20++;
                    if (i19 > 0 && i19 >= i15) {
                        i4 += abstractC0990p.f5397h.f5353f;
                    }
                    C0978g c0978g = abstractC0990p.f5394e;
                    int i21 = c0978g.f5354g;
                    boolean z3 = abstractC0990p.f5393d != C0956e.EnumC0958b.MATCH_CONSTRAINT;
                    if (z3) {
                        int i22 = this.f5395f;
                        if (i22 == 0 && !abstractC0990p.f5391b.f5180f.f5394e.f5357j) {
                            return;
                        }
                        if (i22 == 1 && !abstractC0990p.f5391b.f5182g.f5394e.f5357j) {
                            return;
                        }
                        i12 = i21;
                    } else {
                        i12 = i21;
                        if (abstractC0990p.f5390a == 1 && i18 == 0) {
                            i13 = c0978g.f5360m;
                            i5++;
                        } else if (c0978g.f5357j) {
                            i13 = i12;
                        }
                        z3 = true;
                        if (z3) {
                            i5++;
                            float f3 = abstractC0990p.f5391b.f5145G0[this.f5395f];
                            if (f3 >= 0.0f) {
                                f += f3;
                            }
                        } else {
                            i4 += i13;
                        }
                        if (i19 < i16 && i19 < i) {
                            i4 += -abstractC0990p.f5398i.f5353f;
                        }
                    }
                    i13 = i12;
                    if (z3) {
                    }
                    if (i19 < i16) {
                        i4 += -abstractC0990p.f5398i.f5353f;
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
        int i23 = this.f5397h.f5354g;
        if (mo5674C1) {
            i23 = this.f5398i.f5354g;
        }
        if (i4 > i14) {
            int i24 = (int) (((i4 - i14) / 2.0f) + 0.5f);
            i23 = mo5674C1 ? i23 + i24 : i23 - i24;
        }
        if (i5 > 0) {
            float f4 = i14 - i4;
            int i25 = (int) ((f4 / i5) + 0.5f);
            int i26 = 0;
            int i27 = 0;
            while (i26 < size) {
                AbstractC0990p abstractC0990p2 = this.f5337k.get(i26);
                int i28 = i25;
                int i29 = i4;
                if (abstractC0990p2.f5391b.mo5613T() != 8 && abstractC0990p2.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    C0978g c0978g2 = abstractC0990p2.f5394e;
                    if (!c0978g2.f5357j) {
                        if (f > 0.0f) {
                            i10 = i23;
                            i11 = (int) (((abstractC0990p2.f5391b.f5145G0[this.f5395f] * f4) / f) + 0.5f);
                        } else {
                            i10 = i23;
                            i11 = i28;
                        }
                        if (this.f5395f == 0) {
                            C0956e c0956e = abstractC0990p2.f5391b;
                            f2 = f4;
                            int i30 = c0956e.f5210u;
                            z2 = mo5674C1;
                            i9 = i3;
                            max = Math.max(c0956e.f5208t, abstractC0990p2.f5390a == 1 ? Math.min(i11, c0978g2.f5360m) : i11);
                            if (i30 > 0) {
                                max = Math.min(i30, max);
                            }
                        } else {
                            z2 = mo5674C1;
                            i9 = i3;
                            f2 = f4;
                            C0956e c0956e2 = abstractC0990p2.f5391b;
                            int i31 = c0956e2.f5216x;
                            max = Math.max(c0956e2.f5214w, abstractC0990p2.f5390a == 1 ? Math.min(i11, c0978g2.f5360m) : i11);
                            if (i31 > 0) {
                                max = Math.min(i31, max);
                            }
                        }
                    }
                }
                z2 = mo5674C1;
                i9 = i3;
                i10 = i23;
                f2 = f4;
                i26++;
                i25 = i28;
                i4 = i29;
                i23 = i10;
                f4 = f2;
                mo5674C1 = z2;
                i3 = i9;
            }
            z = mo5674C1;
            i6 = i3;
            i7 = i23;
            int i32 = i4;
            if (i27 > 0) {
                i5 -= i27;
                int i33 = 0;
                for (int i34 = 0; i34 < size; i34++) {
                    AbstractC0990p abstractC0990p3 = this.f5337k.get(i34);
                    if (abstractC0990p3.f5391b.mo5613T() != 8) {
                        if (i34 > 0 && i34 >= i15) {
                            i33 += abstractC0990p3.f5397h.f5353f;
                        }
                        i33 += abstractC0990p3.f5394e.f5354g;
                        if (i34 < i16 && i34 < i) {
                            i33 += -abstractC0990p3.f5398i.f5353f;
                        }
                    }
                }
                i4 = i33;
            } else {
                i4 = i32;
            }
            i8 = 2;
            if (this.f5338l == 2 && i27 == 0) {
                this.f5338l = 0;
            }
        } else {
            z = mo5674C1;
            i6 = i3;
            i7 = i23;
            i8 = 2;
        }
        if (i4 > i14) {
            this.f5338l = i8;
        }
        if (i6 > 0 && i5 == 0 && i15 == i) {
            this.f5338l = i8;
        }
        int i35 = this.f5338l;
        int i36 = i6;
        if (i35 == 1) {
            int i37 = i36 > 1 ? (i14 - i4) / (i36 - 1) : i36 == 1 ? (i14 - i4) / 2 : 0;
            if (i5 > 0) {
                i37 = 0;
            }
            int i38 = i7;
            for (int i39 = 0; i39 < size; i39++) {
                AbstractC0990p abstractC0990p4 = this.f5337k.get(z ? size - (i39 + 1) : i39);
                if (abstractC0990p4.f5391b.mo5613T() == 8) {
                    abstractC0990p4.f5397h.mo5785d(i38);
                    abstractC0990p4.f5398i.mo5785d(i38);
                } else {
                    if (i39 > 0) {
                        i38 = z ? i38 - i37 : i38 + i37;
                    }
                    if (i39 > 0 && i39 >= i15) {
                        int i40 = abstractC0990p4.f5397h.f5353f;
                        i38 = z ? i38 - i40 : i38 + i40;
                    }
                    (z ? abstractC0990p4.f5398i : abstractC0990p4.f5397h).mo5785d(i38);
                    C0978g c0978g3 = abstractC0990p4.f5394e;
                    int i41 = c0978g3.f5354g;
                    if (abstractC0990p4.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT && abstractC0990p4.f5390a == 1) {
                        i41 = c0978g3.f5360m;
                    }
                    i38 = z ? i38 - i41 : i38 + i41;
                    (z ? abstractC0990p4.f5397h : abstractC0990p4.f5398i).mo5785d(i38);
                    abstractC0990p4.f5396g = true;
                    if (i39 < i16 && i39 < i) {
                        int i42 = -abstractC0990p4.f5398i.f5353f;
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
                AbstractC0990p abstractC0990p5 = this.f5337k.get(z ? size - (i45 + 1) : i45);
                if (abstractC0990p5.f5391b.mo5613T() == 8) {
                    abstractC0990p5.f5397h.mo5785d(i44);
                    abstractC0990p5.f5398i.mo5785d(i44);
                } else {
                    int i46 = z ? i44 - i43 : i44 + i43;
                    if (i45 > 0 && i45 >= i15) {
                        int i47 = abstractC0990p5.f5397h.f5353f;
                        i46 = z ? i46 - i47 : i46 + i47;
                    }
                    (z ? abstractC0990p5.f5398i : abstractC0990p5.f5397h).mo5785d(i46);
                    C0978g c0978g4 = abstractC0990p5.f5394e;
                    int i48 = c0978g4.f5354g;
                    if (abstractC0990p5.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT && abstractC0990p5.f5390a == 1) {
                        i48 = Math.min(i48, c0978g4.f5360m);
                    }
                    i44 = z ? i46 - i48 : i46 + i48;
                    (z ? abstractC0990p5.f5397h : abstractC0990p5.f5398i).mo5785d(i44);
                    if (i45 < i16 && i45 < i) {
                        int i49 = -abstractC0990p5.f5398i.f5353f;
                        i44 = z ? i44 - i49 : i44 + i49;
                    }
                }
            }
        } else if (i35 == 2) {
            float mo5670z = this.f5395f == 0 ? this.f5391b.mo5670z() : this.f5391b.mo5605P();
            if (z) {
                mo5670z = 1.0f - mo5670z;
            }
            int i50 = (int) (((i14 - i4) * mo5670z) + 0.5f);
            if (i50 < 0 || i5 > 0) {
                i50 = 0;
            }
            int i51 = z ? i7 - i50 : i7 + i50;
            for (int i52 = 0; i52 < size; i52++) {
                AbstractC0990p abstractC0990p6 = this.f5337k.get(z ? size - (i52 + 1) : i52);
                if (abstractC0990p6.f5391b.mo5613T() == 8) {
                    abstractC0990p6.f5397h.mo5785d(i51);
                    abstractC0990p6.f5398i.mo5785d(i51);
                } else {
                    if (i52 > 0 && i52 >= i15) {
                        int i53 = abstractC0990p6.f5397h.f5353f;
                        i51 = z ? i51 - i53 : i51 + i53;
                    }
                    (z ? abstractC0990p6.f5398i : abstractC0990p6.f5397h).mo5785d(i51);
                    C0978g c0978g5 = abstractC0990p6.f5394e;
                    int i54 = c0978g5.f5354g;
                    if (abstractC0990p6.f5393d == C0956e.EnumC0958b.MATCH_CONSTRAINT && abstractC0990p6.f5390a == 1) {
                        i54 = c0978g5.f5360m;
                    }
                    i51 += i54;
                    (z ? abstractC0990p6.f5397h : abstractC0990p6.f5398i).mo5785d(i51);
                    if (i52 < i16 && i52 < i) {
                        int i55 = -abstractC0990p6.f5398i.f5353f;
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
        mo5802b(r5.f5398i, r1, -r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
        if (r1 != null) goto L23;
     */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5768d() {
        C0976f mo5806i;
        int mo5558f;
        Iterator<AbstractC0990p> it = this.f5337k.iterator();
        while (it.hasNext()) {
            it.next().mo5768d();
        }
        int size = this.f5337k.size();
        if (size < 1) {
            return;
        }
        C0956e c0956e = this.f5337k.get(0).f5391b;
        C0956e c0956e2 = this.f5337k.get(size - 1).f5391b;
        if (this.f5395f == 0) {
            C0953d c0953d = c0956e.f5152K;
            C0953d c0953d2 = c0956e2.f5156M;
            C0976f mo5806i2 = mo5806i(c0953d, 0);
            int mo5558f2 = c0953d.mo5558f();
            C0956e m5663r = m5663r();
            if (m5663r != null) {
                mo5558f2 = m5663r.f5152K.mo5558f();
            }
            if (mo5806i2 != null) {
                mo5802b(this.f5397h, mo5806i2, mo5558f2);
            }
            mo5806i = mo5806i(c0953d2, 0);
            mo5558f = c0953d2.mo5558f();
            C0956e m5664s = m5664s();
            if (m5664s != null) {
                mo5558f = m5664s.f5156M.mo5558f();
            }
        } else {
            C0953d c0953d3 = c0956e.f5154L;
            C0953d c0953d4 = c0956e2.f5158N;
            C0976f mo5806i3 = mo5806i(c0953d3, 1);
            int mo5558f3 = c0953d3.mo5558f();
            C0956e m5663r2 = m5663r();
            if (m5663r2 != null) {
                mo5558f3 = m5663r2.f5154L.mo5558f();
            }
            if (mo5806i3 != null) {
                mo5802b(this.f5397h, mo5806i3, mo5558f3);
            }
            mo5806i = mo5806i(c0953d4, 1);
            mo5558f = c0953d4.mo5558f();
            C0956e m5664s2 = m5664s();
            if (m5664s2 != null) {
                mo5558f = m5664s2.f5158N.mo5558f();
            }
        }
        this.f5397h.f5348a = this;
        this.f5398i.f5348a = this;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: e */
    public void mo5769e() {
        for (int i = 0; i < this.f5337k.size(); i++) {
            this.f5337k.get(i).mo5769e();
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: f */
    public void mo5770f() {
        this.f5392c = null;
        Iterator<AbstractC0990p> it = this.f5337k.iterator();
        while (it.hasNext()) {
            it.next().mo5770f();
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: j */
    public long mo5771j() {
        int size = this.f5337k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            AbstractC0990p abstractC0990p = this.f5337k.get(i);
            j = j + abstractC0990p.f5397h.f5353f + abstractC0990p.mo5771j() + abstractC0990p.f5398i.f5353f;
        }
        return j;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0990p
    /* renamed from: m */
    public boolean mo5772m() {
        int size = this.f5337k.size();
        for (int i = 0; i < size; i++) {
            if (!this.f5337k.get(i).mo5772m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        Iterator<AbstractC0990p> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f5395f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.f5337k.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }
}
