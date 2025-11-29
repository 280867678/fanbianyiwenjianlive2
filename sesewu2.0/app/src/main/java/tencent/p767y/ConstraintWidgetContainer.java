package tencent.p767y;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import tencent.p581s.C5249a;
import tencent.p736x.LinearSystem;
import tencent.p767y.ConstraintWidget;
import tencent.p798z.BasicMeasure;
import tencent.p798z.ChainRun;
import tencent.p798z.DependencyGraph;
import tencent.p798z.WidgetRun;

/* renamed from: tencent.y.e */
/* loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* renamed from: I0 */
    public int f25739I0;

    /* renamed from: J0 */
    public int f25740J0;

    /* renamed from: D0 */
    public BasicMeasure f25734D0 = new BasicMeasure(this);

    /* renamed from: E0 */
    public DependencyGraph f25735E0 = new DependencyGraph(this);

    /* renamed from: F0 */
    public BasicMeasure.AbstractC7115b f25736F0 = null;

    /* renamed from: G0 */
    public boolean f25737G0 = false;

    /* renamed from: H0 */
    public LinearSystem f25738H0 = new LinearSystem();

    /* renamed from: K0 */
    public int f25741K0 = 0;

    /* renamed from: L0 */
    public int f25742L0 = 0;

    /* renamed from: M0 */
    public ChainHead[] f25743M0 = new ChainHead[4];

    /* renamed from: N0 */
    public ChainHead[] f25744N0 = new ChainHead[4];

    /* renamed from: O0 */
    public int f25745O0 = 263;

    /* renamed from: P0 */
    public boolean f25746P0 = false;

    /* renamed from: Q0 */
    public boolean f25747Q0 = false;

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: J */
    public void mo1147J(boolean z, boolean z2) {
        super.mo1147J(z, z2);
        int size = this.f25809C0.size();
        for (int i = 0; i < size; i++) {
            this.f25809C0.get(i).mo1147J(z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e5  */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // tencent.p767y.WidgetContainer
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1118L() {
        /*
            Method dump skipped, instructions count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p767y.ConstraintWidgetContainer.mo1118L():void");
    }

    /* renamed from: M */
    public void m1146M(ConstraintWidget dVar, int i) {
        if (i == 0) {
            int i2 = this.f25741K0 + 1;
            ChainHead[] bVarArr = this.f25744N0;
            if (i2 >= bVarArr.length) {
                this.f25744N0 = (ChainHead[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            ChainHead[] bVarArr2 = this.f25744N0;
            int i3 = this.f25741K0;
            bVarArr2[i3] = new ChainHead(dVar, 0, this.f25737G0);
            this.f25741K0 = i3 + 1;
        } else if (i == 1) {
            int i4 = this.f25742L0 + 1;
            ChainHead[] bVarArr3 = this.f25743M0;
            if (i4 >= bVarArr3.length) {
                this.f25743M0 = (ChainHead[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            ChainHead[] bVarArr4 = this.f25743M0;
            int i5 = this.f25742L0;
            bVarArr4[i5] = new ChainHead(dVar, 1, this.f25737G0);
            this.f25742L0 = i5 + 1;
        }
    }

    /* renamed from: N */
    public boolean m1145N(LinearSystem dVar) {
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.FIXED;
        ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.WRAP_CONTENT;
        mo1129d(dVar);
        int size = this.f25809C0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ConstraintWidget dVar2 = this.f25809C0.get(i);
            boolean[] zArr = dVar2.f25661K;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar2 instanceof Barrier) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintWidget dVar3 = this.f25809C0.get(i2);
                if (dVar3 instanceof Barrier) {
                    Barrier aVar3 = (Barrier) dVar3;
                    for (int i3 = 0; i3 < aVar3.f25796D0; i3++) {
                        ConstraintWidget dVar4 = aVar3.f25795C0[i3];
                        int i4 = aVar3.f25609E0;
                        if (i4 == 0 || i4 == 1) {
                            dVar4.f25661K[0] = true;
                        } else if (i4 == 2 || i4 == 3) {
                            dVar4.f25661K[1] = true;
                        }
                    }
                }
            }
        }
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget dVar5 = this.f25809C0.get(i5);
            Objects.requireNonNull(dVar5);
            if ((dVar5 instanceof VirtualLayout) || (dVar5 instanceof Guideline)) {
                dVar5.mo1129d(dVar);
            }
        }
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget dVar6 = this.f25809C0.get(i6);
            if (dVar6 instanceof ConstraintWidgetContainer) {
                ConstraintWidget.EnumC6848a[] aVarArr = dVar6.f25662L;
                ConstraintWidget.EnumC6848a aVar4 = aVarArr[0];
                ConstraintWidget.EnumC6848a aVar5 = aVarArr[1];
                if (aVar4 == aVar2) {
                    aVarArr[0] = aVar;
                }
                if (aVar5 == aVar2) {
                    aVarArr[1] = aVar;
                }
                dVar6.mo1129d(dVar);
                if (aVar4 == aVar2) {
                    dVar6.m1170E(aVar4);
                }
                if (aVar5 == aVar2) {
                    dVar6.m1167H(aVar5);
                }
            } else {
                ConstraintWidget.EnumC6848a aVar6 = ConstraintWidget.EnumC6848a.MATCH_PARENT;
                dVar6.f25691h = -1;
                dVar6.f25693i = -1;
                if (this.f25662L[0] != aVar2 && dVar6.f25662L[0] == aVar6) {
                    int i7 = dVar6.f25649A.f25636e;
                    int t = m1153t() - dVar6.f25653C.f25636e;
                    ConstraintAnchor cVar = dVar6.f25649A;
                    cVar.f25638g = dVar.m1680l(cVar);
                    ConstraintAnchor cVar2 = dVar6.f25653C;
                    cVar2.f25638g = dVar.m1680l(cVar2);
                    dVar.m1687e(dVar6.f25649A.f25638g, i7);
                    dVar.m1687e(dVar6.f25653C.f25638g, t);
                    dVar6.f25691h = 2;
                    dVar6.f25668R = i7;
                    int i8 = t - i7;
                    dVar6.f25664N = i8;
                    int i9 = dVar6.f25675Y;
                    if (i8 < i9) {
                        dVar6.f25664N = i9;
                    }
                }
                if (this.f25662L[1] != aVar2 && dVar6.f25662L[1] == aVar6) {
                    int i10 = dVar6.f25651B.f25636e;
                    int n = m1159n() - dVar6.f25654D.f25636e;
                    ConstraintAnchor cVar3 = dVar6.f25651B;
                    cVar3.f25638g = dVar.m1680l(cVar3);
                    ConstraintAnchor cVar4 = dVar6.f25654D;
                    cVar4.f25638g = dVar.m1680l(cVar4);
                    dVar.m1687e(dVar6.f25651B.f25638g, i10);
                    dVar.m1687e(dVar6.f25654D.f25638g, n);
                    if (dVar6.f25674X > 0 || dVar6.f25686e0 == 8) {
                        ConstraintAnchor cVar5 = dVar6.f25655E;
                        cVar5.f25638g = dVar.m1680l(cVar5);
                        dVar.m1687e(dVar6.f25655E.f25638g, dVar6.f25674X + i10);
                    }
                    dVar6.f25693i = 2;
                    dVar6.f25669S = i10;
                    int i11 = n - i10;
                    dVar6.f25665O = i11;
                    int i12 = dVar6.f25676Z;
                    if (i11 < i12) {
                        dVar6.f25665O = i12;
                    }
                }
                if (!((dVar6 instanceof VirtualLayout) || (dVar6 instanceof Guideline))) {
                    dVar6.mo1129d(dVar);
                }
            }
        }
        if (this.f25741K0 > 0) {
            C5249a.m3674a(this, dVar, 0);
        }
        if (this.f25742L0 > 0) {
            C5249a.m3674a(this, dVar, 1);
        }
        return true;
    }

    /* renamed from: O */
    public boolean m1144O(boolean z, int i) {
        boolean z2;
        DependencyGraph eVar = this.f25735E0;
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_PARENT;
        ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.WRAP_CONTENT;
        ConstraintWidget.EnumC6848a aVar3 = ConstraintWidget.EnumC6848a.FIXED;
        boolean z3 = true;
        boolean z4 = z & true;
        ConstraintWidget.EnumC6848a m = eVar.f26781a.m1160m(0);
        ConstraintWidget.EnumC6848a m2 = eVar.f26781a.m1160m(1);
        int u = eVar.f26781a.m1152u();
        int v = eVar.f26781a.m1151v();
        if (z4 && (m == aVar2 || m2 == aVar2)) {
            Iterator<WidgetRun> it = eVar.f26785e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun next = it.next();
                if (next.f26822f == i && !next.mo443k()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && m == aVar2) {
                    ConstraintWidgetContainer eVar2 = eVar.f26781a;
                    eVar2.f25662L[0] = aVar3;
                    eVar2.m1166I(eVar.m466d(eVar2, 0));
                    ConstraintWidgetContainer eVar3 = eVar.f26781a;
                    eVar3.f25683d.f26821e.mo461c(eVar3.m1153t());
                }
            } else if (z4 && m2 == aVar2) {
                ConstraintWidgetContainer eVar4 = eVar.f26781a;
                eVar4.f25662L[1] = aVar3;
                eVar4.m1171D(eVar.m466d(eVar4, 1));
                ConstraintWidgetContainer eVar5 = eVar.f26781a;
                eVar5.f25685e.f26821e.mo461c(eVar5.m1159n());
            }
        }
        if (i == 0) {
            ConstraintWidgetContainer eVar6 = eVar.f26781a;
            ConstraintWidget.EnumC6848a[] aVarArr = eVar6.f25662L;
            if (aVarArr[0] == aVar3 || aVarArr[0] == aVar) {
                int t = eVar6.m1153t() + u;
                eVar.f26781a.f25683d.f26825i.mo461c(t);
                eVar.f26781a.f25683d.f26821e.mo461c(t - u);
                z2 = true;
            }
            z2 = false;
        } else {
            ConstraintWidgetContainer eVar7 = eVar.f26781a;
            ConstraintWidget.EnumC6848a[] aVarArr2 = eVar7.f25662L;
            if (aVarArr2[1] == aVar3 || aVarArr2[1] == aVar) {
                int n = eVar7.m1159n() + v;
                eVar.f26781a.f25685e.f26825i.mo461c(n);
                eVar.f26781a.f25685e.f26821e.mo461c(n - v);
                z2 = true;
            }
            z2 = false;
        }
        eVar.m463g();
        Iterator<WidgetRun> it2 = eVar.f26785e.iterator();
        while (it2.hasNext()) {
            WidgetRun next2 = it2.next();
            if (next2.f26822f == i && (next2.f26818b != eVar.f26781a || next2.f26823g)) {
                next2.mo449e();
            }
        }
        Iterator<WidgetRun> it3 = eVar.f26785e.iterator();
        while (it3.hasNext()) {
            WidgetRun next3 = it3.next();
            if (next3.f26822f == i && (z2 || next3.f26818b != eVar.f26781a)) {
                if (!next3.f26824h.f26798j || !next3.f26825i.f26798j || (!(next3 instanceof ChainRun) && !next3.f26821e.f26798j)) {
                    z3 = false;
                    break;
                }
            }
        }
        eVar.f26781a.m1170E(m);
        eVar.f26781a.m1167H(m2);
        return z3;
    }

    /* renamed from: P */
    public void m1143P() {
        this.f25735E0.f26782b = true;
    }

    /* renamed from: Q */
    public void m1142Q(BasicMeasure.AbstractC7115b bVar) {
        this.f25736F0 = bVar;
        this.f25735E0.f26786f = bVar;
    }

    /* renamed from: R */
    public void m1141R(int i) {
        this.f25745O0 = i;
        LinearSystem.f24031p = Optimizer.m1123a(i, 256);
    }

    /* renamed from: S */
    public void m1140S() {
        BasicMeasure bVar = this.f25734D0;
        bVar.f26766a.clear();
        int size = this.f25809C0.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget dVar = this.f25809C0.get(i);
            ConstraintWidget.EnumC6848a o = dVar.m1158o();
            ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
            if (o != aVar) {
                ConstraintWidget.EnumC6848a o2 = dVar.m1158o();
                ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.MATCH_PARENT;
                if (!(o2 == aVar2 || dVar.m1154s() == aVar || dVar.m1154s() == aVar2)) {
                }
            }
            bVar.f26766a.add(dVar);
        }
        m1143P();
    }

    @Override // tencent.p767y.WidgetContainer, tencent.p767y.ConstraintWidget
    /* renamed from: z */
    public void mo1116z() {
        this.f25738H0.m1672t();
        this.f25739I0 = 0;
        this.f25740J0 = 0;
        super.mo1116z();
    }
}
