package a.d.a.i;

import a.a.k.w;
import a.d.a.i.c;
import a.d.a.i.d;
import a.d.a.i.m;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: ConstraintWidgetContainer.java */
/* loaded from: classes.dex */
public class e extends n {
    public m n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public boolean l0 = false;
    public a.d.a.e m0 = new a.d.a.e();
    public int s0 = 0;
    public int t0 = 0;
    public b[] u0 = new b[4];
    public b[] v0 = new b[4];
    public List<f> w0 = new ArrayList();
    public boolean x0 = false;
    public boolean y0 = false;
    public boolean z0 = false;
    public int A0 = 0;
    public int B0 = 0;
    public int C0 = 7;
    public boolean D0 = false;
    public boolean E0 = false;
    public boolean F0 = false;

    @Override // a.d.a.i.d
    public void a(int i) {
        super.a(i);
        int size = this.k0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.k0.get(i2).a(i);
        }
    }

    public boolean d(a.d.a.e eVar) {
        a(eVar);
        int size = this.k0.size();
        for (int i = 0; i < size; i++) {
            d dVar = this.k0.get(i);
            if (dVar instanceof e) {
                d.a[] aVarArr = dVar.C;
                d.a aVar = aVarArr[0];
                d.a aVar2 = aVarArr[1];
                if (aVar == d.a.WRAP_CONTENT) {
                    dVar.a(d.a.FIXED);
                }
                if (aVar2 == d.a.WRAP_CONTENT) {
                    dVar.b(d.a.FIXED);
                }
                dVar.a(eVar);
                if (aVar == d.a.WRAP_CONTENT) {
                    dVar.a(aVar);
                }
                if (aVar2 == d.a.WRAP_CONTENT) {
                    dVar.b(aVar2);
                }
            } else {
                i.a(this, eVar, dVar);
                dVar.a(eVar);
            }
        }
        if (this.s0 > 0) {
            w.a(this, eVar, 0);
        }
        if (this.t0 > 0) {
            w.a(this, eVar, 1);
        }
        return true;
    }

    public boolean g(int i) {
        return (this.C0 & i) == i;
    }

    @Override // a.d.a.i.n, a.d.a.i.d
    public void k() {
        this.m0.f();
        this.o0 = 0;
        this.q0 = 0;
        this.p0 = 0;
        this.r0 = 0;
        this.w0.clear();
        this.D0 = false;
        super.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020d  */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v17 */
    @Override // a.d.a.i.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p() {
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        boolean z4;
        int max;
        int max2;
        ?? r8;
        boolean z5;
        char c;
        boolean z6;
        boolean z7;
        List<d> list;
        int i5 = this.I;
        int i6 = this.J;
        int i7 = 0;
        int max3 = Math.max(0, h());
        int max4 = Math.max(0, c());
        this.E0 = false;
        this.F0 = false;
        if (this.D != null) {
            if (this.n0 == null) {
                this.n0 = new m(this);
            }
            this.n0.a(this);
            this.I = this.o0;
            this.J = this.p0;
            d dVar = this.D;
            if (dVar != null && (dVar instanceof e)) {
                e eVar = (e) dVar;
            }
            int size = this.B.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.B.get(i8).e();
            }
            a(this.m0.l);
        } else {
            this.I = 0;
            this.J = 0;
        }
        int i9 = 32;
        if (this.C0 != 0) {
            if (!g(8)) {
                q();
            }
            if (!g(32)) {
                if (!g(8)) {
                    a(this.C0);
                }
                s();
            }
            this.m0.g = true;
        } else {
            this.m0.g = false;
        }
        d.a[] aVarArr = this.C;
        d.a aVar = aVarArr[1];
        d.a aVar2 = aVarArr[0];
        r();
        if (this.w0.size() == 0) {
            this.w0.clear();
            this.w0.add(0, new f(this.k0));
        }
        int size2 = this.w0.size();
        ArrayList<d> arrayList = this.k0;
        boolean z8 = d() == d.a.WRAP_CONTENT || g() == d.a.WRAP_CONTENT;
        boolean z9 = false;
        int i10 = 0;
        while (i10 < size2 && !this.D0) {
            if (this.w0.get(i10).d) {
                i = i6;
                i2 = size2;
            } else {
                if (g(i9)) {
                    if (d() == d.a.FIXED && g() == d.a.FIXED) {
                        f fVar = this.w0.get(i10);
                        if (!fVar.j.isEmpty()) {
                            list = fVar.j;
                        } else {
                            int size3 = fVar.f814a.size();
                            while (i7 < size3) {
                                d dVar2 = fVar.f814a.get(i7);
                                int i11 = size3;
                                if (!dVar2.b0) {
                                    fVar.a((ArrayList) fVar.j, dVar2);
                                }
                                i7++;
                                size3 = i11;
                            }
                            fVar.k.clear();
                            fVar.k.addAll(fVar.f814a);
                            fVar.k.removeAll(fVar.j);
                            list = fVar.j;
                        }
                        this.k0 = (ArrayList) list;
                    } else {
                        this.k0 = (ArrayList) this.w0.get(i10).f814a;
                    }
                }
                r();
                int size4 = this.k0.size();
                for (int i12 = 0; i12 < size4; i12++) {
                    d dVar3 = this.k0.get(i12);
                    if (dVar3 instanceof n) {
                        ((n) dVar3).p();
                    }
                }
                boolean z10 = z9;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    boolean z12 = z10;
                    int i14 = i13 + 1;
                    try {
                        this.m0.f();
                        r();
                        b(this.m0);
                        int i15 = 0;
                        while (i15 < size4) {
                            z = z11;
                            try {
                                this.k0.get(i15).b(this.m0);
                                i15++;
                                z11 = z;
                            } catch (Exception e) {
                                e = e;
                                z6 = z;
                                e.printStackTrace();
                                PrintStream printStream = System.out;
                                z2 = z6;
                                StringBuilder sb = new StringBuilder();
                                i3 = size2;
                                sb.append("EXCEPTION : ");
                                sb.append(e);
                                printStream.println(sb.toString());
                                if (z2) {
                                }
                                if (z8) {
                                }
                                z3 = z12;
                                z4 = false;
                                max = Math.max(this.R, h());
                                if (max > h()) {
                                }
                                max2 = Math.max(this.S, c());
                                if (max2 > c()) {
                                }
                                if (!z3) {
                                }
                                boolean z13 = z3;
                                z11 = z4;
                                z5 = z13;
                                size2 = i3;
                                i6 = i4;
                                z10 = z5;
                                i13 = i14;
                            }
                        }
                        d(this.m0);
                    } catch (Exception e2) {
                        e = e2;
                        z = z11;
                    }
                    try {
                        a.d.a.e eVar2 = this.m0;
                        if (eVar2.g) {
                            int i16 = 0;
                            while (true) {
                                if (i16 >= eVar2.j) {
                                    z7 = true;
                                    break;
                                } else if (!eVar2.f[i16].e) {
                                    z7 = false;
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            if (!z7) {
                                eVar2.a(eVar2.c);
                            } else {
                                eVar2.a();
                            }
                        } else {
                            eVar2.a(eVar2.c);
                        }
                        i3 = size2;
                        z2 = true;
                    } catch (Exception e3) {
                        e = e3;
                        z6 = true;
                        e.printStackTrace();
                        PrintStream printStream2 = System.out;
                        z2 = z6;
                        StringBuilder sb2 = new StringBuilder();
                        i3 = size2;
                        sb2.append("EXCEPTION : ");
                        sb2.append(e);
                        printStream2.println(sb2.toString());
                        if (z2) {
                        }
                        if (z8) {
                        }
                        z3 = z12;
                        z4 = false;
                        max = Math.max(this.R, h());
                        if (max > h()) {
                        }
                        max2 = Math.max(this.S, c());
                        if (max2 > c()) {
                        }
                        if (!z3) {
                        }
                        boolean z132 = z3;
                        z11 = z4;
                        z5 = z132;
                        size2 = i3;
                        i6 = i4;
                        z10 = z5;
                        i13 = i14;
                    }
                    if (z2) {
                        a.d.a.e eVar3 = this.m0;
                        boolean[] zArr = i.f816a;
                        char c2 = 0;
                        zArr[2] = false;
                        c(eVar3);
                        int size5 = this.k0.size();
                        int i17 = 0;
                        while (i17 < size5) {
                            int i18 = size5;
                            d dVar4 = this.k0.get(i17);
                            dVar4.c(eVar3);
                            a.d.a.e eVar4 = eVar3;
                            int i19 = i6;
                            if (dVar4.C[c2] != d.a.MATCH_CONSTRAINT || dVar4.h() >= dVar4.T) {
                                c = 1;
                            } else {
                                c = 1;
                                zArr[2] = true;
                            }
                            if (dVar4.C[c] == d.a.MATCH_CONSTRAINT && dVar4.c() < dVar4.U) {
                                zArr[2] = true;
                            }
                            i17++;
                            size5 = i18;
                            eVar3 = eVar4;
                            i6 = i19;
                            c2 = 0;
                        }
                        i4 = i6;
                    } else {
                        i4 = i6;
                        c(this.m0);
                        int i20 = 0;
                        while (true) {
                            if (i20 >= size4) {
                                break;
                            }
                            d dVar5 = this.k0.get(i20);
                            if (dVar5.C[0] == d.a.MATCH_CONSTRAINT && dVar5.h() < dVar5.T) {
                                i.f816a[2] = true;
                                break;
                            } else if (dVar5.C[1] == d.a.MATCH_CONSTRAINT && dVar5.c() < dVar5.U) {
                                i.f816a[2] = true;
                                break;
                            } else {
                                i20++;
                            }
                        }
                    }
                    if (z8 || i14 >= 8 || !i.f816a[2]) {
                        z3 = z12;
                        z4 = false;
                    } else {
                        int i21 = 0;
                        int i22 = 0;
                        for (int i23 = 0; i23 < size4; i23++) {
                            d dVar6 = this.k0.get(i23);
                            i21 = Math.max(i21, dVar6.h() + dVar6.I);
                            i22 = Math.max(i22, dVar6.c() + dVar6.J);
                        }
                        int max5 = Math.max(this.R, i21);
                        int max6 = Math.max(this.S, i22);
                        if (aVar2 != d.a.WRAP_CONTENT || h() >= max5) {
                            z4 = false;
                        } else {
                            f(max5);
                            this.C[0] = d.a.WRAP_CONTENT;
                            z4 = true;
                            z12 = true;
                        }
                        if (aVar != d.a.WRAP_CONTENT || c() >= max6) {
                            z3 = z12;
                        } else {
                            e(max6);
                            this.C[1] = d.a.WRAP_CONTENT;
                            z4 = true;
                            z3 = true;
                        }
                    }
                    max = Math.max(this.R, h());
                    if (max > h()) {
                        f(max);
                        this.C[0] = d.a.FIXED;
                        z4 = true;
                        z3 = true;
                    }
                    max2 = Math.max(this.S, c());
                    if (max2 > c()) {
                        e(max2);
                        r8 = 1;
                        this.C[1] = d.a.FIXED;
                        z4 = true;
                        z3 = true;
                    } else {
                        r8 = 1;
                    }
                    if (!z3) {
                        if (this.C[0] == d.a.WRAP_CONTENT && max3 > 0 && h() > max3) {
                            this.E0 = r8;
                            this.C[0] = d.a.FIXED;
                            f(max3);
                            z4 = true;
                            z3 = true;
                        }
                        d.a[] aVarArr2 = this.C;
                        char c3 = r8 == true ? 1 : 0;
                        char c4 = r8 == true ? 1 : 0;
                        if (aVarArr2[c3] == d.a.WRAP_CONTENT && max4 > 0 && c() > max4) {
                            this.F0 = r8;
                            this.C[r8] = d.a.FIXED;
                            e(max4);
                            z5 = true;
                            z11 = true;
                            size2 = i3;
                            i6 = i4;
                            z10 = z5;
                            i13 = i14;
                        }
                    }
                    boolean z1322 = z3;
                    z11 = z4;
                    z5 = z1322;
                    size2 = i3;
                    i6 = i4;
                    z10 = z5;
                    i13 = i14;
                }
                i = i6;
                boolean z14 = z10;
                i2 = size2;
                f fVar2 = this.w0.get(i10);
                int size6 = fVar2.k.size();
                for (int i24 = 0; i24 < size6; i24++) {
                    fVar2.a(fVar2.k.get(i24));
                }
                z9 = z14;
            }
            i10++;
            size2 = i2;
            i6 = i;
            i7 = 0;
            i9 = 32;
        }
        int i25 = i6;
        this.k0 = arrayList;
        if (this.D != null) {
            int max7 = Math.max(this.R, h());
            int max8 = Math.max(this.S, c());
            m mVar = this.n0;
            this.I = mVar.f819a;
            this.J = mVar.f820b;
            f(mVar.c);
            e(mVar.d);
            int size7 = mVar.e.size();
            for (int i26 = 0; i26 < size7; i26++) {
                m.a aVar3 = mVar.e.get(i26);
                a(aVar3.f821a.c).a(aVar3.f822b, aVar3.c, -1, aVar3.d, aVar3.e, false);
            }
            f(max7 + this.o0 + this.q0);
            e(max8 + this.p0 + this.r0);
        } else {
            this.I = i5;
            this.J = i25;
        }
        if (z9) {
            d.a[] aVarArr3 = this.C;
            aVarArr3[0] = aVar2;
            aVarArr3[1] = aVar;
        }
        a(this.m0.l);
        d dVar7 = this.D;
        e eVar5 = this;
        while (dVar7 != null) {
            d dVar8 = dVar7.D;
            if (dVar7 instanceof e) {
                eVar5 = (e) dVar7;
            }
            dVar7 = dVar8;
        }
        if (this == eVar5) {
            n();
        }
    }

    public void q() {
        int size = this.k0.size();
        l();
        for (int i = 0; i < size; i++) {
            this.k0.get(i).l();
        }
    }

    public final void r() {
        this.s0 = 0;
        this.t0 = 0;
    }

    public void s() {
        j jVar = a(c.EnumC0004c.LEFT).f806a;
        j jVar2 = a(c.EnumC0004c.TOP).f806a;
        jVar.a((j) null, 0.0f);
        jVar2.a((j) null, 0.0f);
    }

    public void a(d dVar, int i) {
        if (i == 0) {
            int i2 = this.s0 + 1;
            b[] bVarArr = this.v0;
            if (i2 >= bVarArr.length) {
                this.v0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            this.v0[this.s0] = new b(dVar, 0, this.l0);
            this.s0++;
        } else if (i != 1) {
        } else {
            int i3 = this.t0 + 1;
            b[] bVarArr2 = this.u0;
            if (i3 >= bVarArr2.length) {
                this.u0 = (b[]) Arrays.copyOf(bVarArr2, bVarArr2.length * 2);
            }
            this.u0[this.t0] = new b(dVar, 1, this.l0);
            this.t0++;
        }
    }
}
