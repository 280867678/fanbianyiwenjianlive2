package a.f.a.h;

import a.b.a;
import a.f.a.h.c;
import a.f.a.h.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class e extends n {
    public m l0;
    public boolean j0 = false;
    public a.f.a.e k0 = new a.f.a.e();
    public int m0 = 0;
    public int n0 = 0;
    public b[] o0 = new b[4];
    public b[] p0 = new b[4];
    public List<f> q0 = new ArrayList();
    public boolean r0 = false;
    public boolean s0 = false;
    public boolean t0 = false;
    public int u0 = 0;
    public int v0 = 0;
    public int w0 = 7;
    public boolean x0 = false;
    public boolean y0 = false;
    public boolean z0 = false;

    /* JADX WARN: Removed duplicated region for block: B:110:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b2  */
    /* JADX WARN: Type inference failed for: r2v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // a.f.a.h.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F() {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.h.e.F():void");
    }

    public void G(d dVar, int i) {
        if (i == 0) {
            int i2 = this.m0 + 1;
            b[] bVarArr = this.p0;
            if (i2 >= bVarArr.length) {
                this.p0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.p0;
            int i3 = this.m0;
            bVarArr2[i3] = new b(dVar, 0, this.j0);
            this.m0 = i3 + 1;
        } else if (i == 1) {
            int i4 = this.n0 + 1;
            b[] bVarArr3 = this.o0;
            if (i4 >= bVarArr3.length) {
                this.o0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.o0;
            int i5 = this.n0;
            bVarArr4[i5] = new b(dVar, 1, this.j0);
            this.n0 = i5 + 1;
        }
    }

    public boolean H(a.f.a.e eVar) {
        d.a aVar = d.a.FIXED;
        d.a aVar2 = d.a.WRAP_CONTENT;
        a(eVar);
        int size = this.i0.size();
        for (int i = 0; i < size; i++) {
            d dVar = this.i0.get(i);
            if (dVar instanceof e) {
                d.a[] aVarArr = dVar.C;
                d.a aVar3 = aVarArr[0];
                d.a aVar4 = aVarArr[1];
                if (aVar3 == aVar2) {
                    dVar.y(aVar);
                }
                if (aVar4 == aVar2) {
                    dVar.B(aVar);
                }
                dVar.a(eVar);
                if (aVar3 == aVar2) {
                    dVar.y(aVar3);
                }
                if (aVar4 == aVar2) {
                    dVar.B(aVar4);
                }
            } else {
                d.a aVar5 = d.a.MATCH_PARENT;
                if (this.C[0] != aVar2 && dVar.C[0] == aVar5) {
                    int i2 = dVar.s.f654e;
                    int n = n() - dVar.u.f654e;
                    c cVar = dVar.s;
                    cVar.i = eVar.l(cVar);
                    c cVar2 = dVar.u;
                    cVar2.i = eVar.l(cVar2);
                    eVar.e(dVar.s.i, i2);
                    eVar.e(dVar.u.i, n);
                    dVar.f667a = 2;
                    dVar.x(i2, n);
                }
                if (this.C[1] != aVar2 && dVar.C[1] == aVar5) {
                    int i3 = dVar.t.f654e;
                    int h = h() - dVar.v.f654e;
                    c cVar3 = dVar.t;
                    cVar3.i = eVar.l(cVar3);
                    c cVar4 = dVar.v;
                    cVar4.i = eVar.l(cVar4);
                    eVar.e(dVar.t.i, i3);
                    eVar.e(dVar.v.i, h);
                    if (dVar.Q > 0 || dVar.Y == 8) {
                        c cVar5 = dVar.w;
                        cVar5.i = eVar.l(cVar5);
                        eVar.e(dVar.w.i, dVar.Q + i3);
                    }
                    dVar.f668b = 2;
                    dVar.A(i3, h);
                }
                dVar.a(eVar);
            }
        }
        if (this.m0 > 0) {
            a.a(this, eVar, 0);
        }
        if (this.n0 > 0) {
            a.a(this, eVar, 1);
        }
        return true;
    }

    public boolean I(int i) {
        return (this.w0 & i) == i;
    }

    public void J() {
        int size = this.i0.size();
        s();
        for (int i = 0; i < size; i++) {
            this.i0.get(i).s();
        }
    }

    public final void K() {
        this.m0 = 0;
        this.n0 = 0;
    }

    public void L() {
        j jVar = f(c.b.LEFT).f650a;
        j jVar2 = f(c.b.TOP).f650a;
        jVar.j(null, 0.0f);
        jVar2.j(null, 0.0f);
    }

    @Override // a.f.a.h.d
    public void c(int i) {
        super.c(i);
        int size = this.i0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.i0.get(i2).c(i);
        }
    }

    @Override // a.f.a.h.n, a.f.a.h.d
    public void r() {
        this.k0.t();
        this.q0.clear();
        this.x0 = false;
        super.r();
    }
}
