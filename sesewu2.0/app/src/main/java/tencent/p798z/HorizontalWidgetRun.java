package tencent.p798z;

import tencent.p583s1.outline;
import tencent.p767y.ConstraintAnchor;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.Helper;
import tencent.p798z.DependencyNode;
import tencent.p798z.WidgetRun;

/* renamed from: tencent.z.j */
/* loaded from: classes.dex */
public class HorizontalWidgetRun extends WidgetRun {

    /* renamed from: k */
    public static int[] f26811k = new int[2];

    public HorizontalWidgetRun(ConstraintWidget dVar) {
        super(dVar);
        this.f26824h.f26793e = DependencyNode.EnumC7117a.LEFT;
        this.f26825i.f26793e = DependencyNode.EnumC7117a.RIGHT;
        this.f26822f = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x028c, code lost:
        if (r15 != 1) goto L124;
     */
    @Override // tencent.p798z.WidgetRun, tencent.p798z.AbstractC7116d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo453a(tencent.p798z.AbstractC7116d r18) {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p798z.HorizontalWidgetRun.mo453a(tencent.z.d):void");
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: d */
    public void mo450d() {
        ConstraintWidget dVar;
        ConstraintWidget dVar2;
        ConstraintWidget dVar3;
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.MATCH_PARENT;
        ConstraintWidget.EnumC6848a aVar3 = ConstraintWidget.EnumC6848a.FIXED;
        ConstraintWidget dVar4 = this.f26818b;
        if (dVar4.f25677a) {
            this.f26821e.mo461c(dVar4.m1153t());
        }
        if (!this.f26821e.f26798j) {
            ConstraintWidget.EnumC6848a o = this.f26818b.m1158o();
            this.f26820d = o;
            if (o != aVar) {
                if (o == aVar2 && (((dVar3 = this.f26818b.f25663M) != null && dVar3.m1158o() == aVar3) || dVar3.m1158o() == aVar2)) {
                    int t = (dVar3.m1153t() - this.f26818b.f25649A.m1181c()) - this.f26818b.f25653C.m1181c();
                    m452b(this.f26824h, dVar3.f25683d.f26824h, this.f26818b.f25649A.m1181c());
                    m452b(this.f26825i, dVar3.f25683d.f26825i, -this.f26818b.f25653C.m1181c());
                    this.f26821e.mo461c(t);
                    return;
                } else if (this.f26820d == aVar3) {
                    this.f26821e.mo461c(this.f26818b.m1153t());
                }
            }
        } else if (this.f26820d == aVar2 && (((dVar2 = this.f26818b.f25663M) != null && dVar2.m1158o() == aVar3) || dVar2.m1158o() == aVar2)) {
            m452b(this.f26824h, dVar2.f25683d.f26824h, this.f26818b.f25649A.m1181c());
            m452b(this.f26825i, dVar2.f25683d.f26825i, -this.f26818b.f25653C.m1181c());
            return;
        }
        DimensionDependency gVar = this.f26821e;
        if (gVar.f26798j) {
            ConstraintWidget dVar5 = this.f26818b;
            if (dVar5.f25677a) {
                ConstraintAnchor[] cVarArr = dVar5.f25659I;
                if (cVarArr[0].f25635d == null || cVarArr[1].f25635d == null) {
                    if (cVarArr[0].f25635d != null) {
                        DependencyNode h = m446h(cVarArr[0]);
                        if (h != null) {
                            DependencyNode fVar = this.f26824h;
                            int c = this.f26818b.f25659I[0].m1181c();
                            fVar.f26800l.add(h);
                            fVar.f26794f = c;
                            h.f26799k.add(fVar);
                            m452b(this.f26825i, this.f26824h, this.f26821e.f26795g);
                            return;
                        }
                        return;
                    } else if (cVarArr[1].f25635d != null) {
                        DependencyNode h2 = m446h(cVarArr[1]);
                        if (h2 != null) {
                            DependencyNode fVar2 = this.f26825i;
                            fVar2.f26800l.add(h2);
                            fVar2.f26794f = -this.f26818b.f25659I[1].m1181c();
                            h2.f26799k.add(fVar2);
                            m452b(this.f26824h, this.f26825i, -this.f26821e.f26795g);
                            return;
                        }
                        return;
                    } else if (!(dVar5 instanceof Helper) && dVar5.f25663M != null && dVar5.mo1127k(ConstraintAnchor.EnumC6847a.CENTER).f25635d == null) {
                        ConstraintWidget dVar6 = this.f26818b;
                        m452b(this.f26824h, dVar6.f25663M.f25683d.f26824h, dVar6.m1152u());
                        m452b(this.f26825i, this.f26824h, this.f26821e.f26795g);
                        return;
                    } else {
                        return;
                    }
                } else if (dVar5.m1149x()) {
                    this.f26824h.f26794f = this.f26818b.f25659I[0].m1181c();
                    this.f26825i.f26794f = -this.f26818b.f25659I[1].m1181c();
                    return;
                } else {
                    DependencyNode h3 = m446h(this.f26818b.f25659I[0]);
                    if (h3 != null) {
                        DependencyNode fVar3 = this.f26824h;
                        int c2 = this.f26818b.f25659I[0].m1181c();
                        fVar3.f26800l.add(h3);
                        fVar3.f26794f = c2;
                        h3.f26799k.add(fVar3);
                    }
                    DependencyNode h4 = m446h(this.f26818b.f25659I[1]);
                    if (h4 != null) {
                        DependencyNode fVar4 = this.f26825i;
                        fVar4.f26800l.add(h4);
                        fVar4.f26794f = -this.f26818b.f25659I[1].m1181c();
                        h4.f26799k.add(fVar4);
                    }
                    this.f26824h.f26790b = true;
                    this.f26825i.f26790b = true;
                    return;
                }
            }
        }
        if (this.f26820d == aVar) {
            ConstraintWidget dVar7 = this.f26818b;
            int i = dVar7.f25695j;
            if (i == 2) {
                ConstraintWidget dVar8 = dVar7.f25663M;
                if (dVar8 != null) {
                    DimensionDependency gVar2 = dVar8.f25685e.f26821e;
                    gVar.f26800l.add(gVar2);
                    gVar2.f26799k.add(this.f26821e);
                    DimensionDependency gVar3 = this.f26821e;
                    gVar3.f26790b = true;
                    gVar3.f26799k.add(this.f26824h);
                    this.f26821e.f26799k.add(this.f26825i);
                }
            } else if (i == 3) {
                if (dVar7.f25697k == 3) {
                    this.f26824h.f26789a = this;
                    this.f26825i.f26789a = this;
                    VerticalWidgetRun lVar = dVar7.f25685e;
                    lVar.f26824h.f26789a = this;
                    lVar.f26825i.f26789a = this;
                    gVar.f26789a = this;
                    if (dVar7.m1148y()) {
                        this.f26821e.f26800l.add(this.f26818b.f25685e.f26821e);
                        this.f26818b.f25685e.f26821e.f26799k.add(this.f26821e);
                        VerticalWidgetRun lVar2 = this.f26818b.f25685e;
                        lVar2.f26821e.f26789a = this;
                        this.f26821e.f26800l.add(lVar2.f26824h);
                        this.f26821e.f26800l.add(this.f26818b.f25685e.f26825i);
                        this.f26818b.f25685e.f26824h.f26799k.add(this.f26821e);
                        this.f26818b.f25685e.f26825i.f26799k.add(this.f26821e);
                    } else if (this.f26818b.m1149x()) {
                        this.f26818b.f25685e.f26821e.f26800l.add(this.f26821e);
                        this.f26821e.f26799k.add(this.f26818b.f25685e.f26821e);
                    } else {
                        this.f26818b.f25685e.f26821e.f26800l.add(this.f26821e);
                    }
                } else {
                    DimensionDependency gVar4 = dVar7.f25685e.f26821e;
                    gVar.f26800l.add(gVar4);
                    gVar4.f26799k.add(this.f26821e);
                    this.f26818b.f25685e.f26824h.f26799k.add(this.f26821e);
                    this.f26818b.f25685e.f26825i.f26799k.add(this.f26821e);
                    DimensionDependency gVar5 = this.f26821e;
                    gVar5.f26790b = true;
                    gVar5.f26799k.add(this.f26824h);
                    this.f26821e.f26799k.add(this.f26825i);
                    this.f26824h.f26800l.add(this.f26821e);
                    this.f26825i.f26800l.add(this.f26821e);
                }
            }
        }
        ConstraintWidget dVar9 = this.f26818b;
        ConstraintAnchor[] cVarArr2 = dVar9.f25659I;
        if (cVarArr2[0].f25635d == null || cVarArr2[1].f25635d == null) {
            if (cVarArr2[0].f25635d != null) {
                DependencyNode h5 = m446h(cVarArr2[0]);
                if (h5 != null) {
                    DependencyNode fVar5 = this.f26824h;
                    int c3 = this.f26818b.f25659I[0].m1181c();
                    fVar5.f26800l.add(h5);
                    fVar5.f26794f = c3;
                    h5.f26799k.add(fVar5);
                    m451c(this.f26825i, this.f26824h, 1, this.f26821e);
                }
            } else if (cVarArr2[1].f25635d != null) {
                DependencyNode h6 = m446h(cVarArr2[1]);
                if (h6 != null) {
                    DependencyNode fVar6 = this.f26825i;
                    fVar6.f26800l.add(h6);
                    fVar6.f26794f = -this.f26818b.f25659I[1].m1181c();
                    h6.f26799k.add(fVar6);
                    m451c(this.f26824h, this.f26825i, -1, this.f26821e);
                }
            } else if (!(dVar9 instanceof Helper) && (dVar = dVar9.f25663M) != null) {
                m452b(this.f26824h, dVar.f25683d.f26824h, dVar9.m1152u());
                m451c(this.f26825i, this.f26824h, 1, this.f26821e);
            }
        } else if (dVar9.m1149x()) {
            this.f26824h.f26794f = this.f26818b.f25659I[0].m1181c();
            this.f26825i.f26794f = -this.f26818b.f25659I[1].m1181c();
        } else {
            DependencyNode h7 = m446h(this.f26818b.f25659I[0]);
            DependencyNode h8 = m446h(this.f26818b.f25659I[1]);
            h7.f26799k.add(this);
            if (h7.f26798j) {
                mo453a(this);
            }
            h8.f26799k.add(this);
            if (h8.f26798j) {
                mo453a(this);
            }
            this.f26826j = WidgetRun.EnumC7118a.CENTER;
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: e */
    public void mo449e() {
        DependencyNode fVar = this.f26824h;
        if (fVar.f26798j) {
            this.f26818b.f25668R = fVar.f26795g;
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: f */
    public void mo448f() {
        this.f26819c = null;
        this.f26824h.m462b();
        this.f26825i.m462b();
        this.f26821e.m462b();
        this.f26823g = false;
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: k */
    public boolean mo443k() {
        return this.f26820d != ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT || this.f26818b.f25695j == 0;
    }

    /* renamed from: m */
    public final void m458m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 == -1) {
            int i8 = (int) ((i7 * f) + 0.5f);
            int i9 = (int) ((i6 / f) + 0.5f);
            if (i8 <= i6 && i7 <= i7) {
                iArr[0] = i8;
                iArr[1] = i7;
            } else if (i6 <= i6 && i9 <= i7) {
                iArr[0] = i6;
                iArr[1] = i9;
            }
        } else if (i5 == 0) {
            iArr[0] = (int) ((i7 * f) + 0.5f);
            iArr[1] = i7;
        } else if (i5 == 1) {
            iArr[0] = i6;
            iArr[1] = (int) ((i6 * f) + 0.5f);
        }
    }

    /* renamed from: n */
    public void m457n() {
        this.f26823g = false;
        this.f26824h.m462b();
        this.f26824h.f26798j = false;
        this.f26825i.m462b();
        this.f26825i.f26798j = false;
        this.f26821e.f26798j = false;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HorizontalRun ");
        T.append(this.f26818b.f25688f0);
        return T.toString();
    }
}
