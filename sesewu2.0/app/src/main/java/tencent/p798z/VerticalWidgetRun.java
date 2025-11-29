package tencent.p798z;

import tencent.p583s1.outline;
import tencent.p767y.ConstraintAnchor;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.Helper;
import tencent.p798z.DependencyNode;
import tencent.p798z.WidgetRun;

/* renamed from: tencent.z.l */
/* loaded from: classes.dex */
public class VerticalWidgetRun extends WidgetRun {

    /* renamed from: k */
    public DependencyNode f26815k;

    /* renamed from: l */
    public DimensionDependency f26816l = null;

    public VerticalWidgetRun(ConstraintWidget dVar) {
        super(dVar);
        DependencyNode fVar = new DependencyNode(this);
        this.f26815k = fVar;
        this.f26824h.f26793e = DependencyNode.EnumC7117a.TOP;
        this.f26825i.f26793e = DependencyNode.EnumC7117a.BOTTOM;
        fVar.f26793e = DependencyNode.EnumC7117a.BASELINE;
        this.f26822f = 1;
    }

    @Override // tencent.p798z.WidgetRun, tencent.p798z.AbstractC7116d
    /* renamed from: a */
    public void mo453a(AbstractC7116d dVar) {
        DimensionDependency gVar;
        int i;
        float f;
        float f2;
        float f3;
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        int ordinal = this.f26826j.ordinal();
        if (ordinal == 1 || ordinal == 2 || ordinal != 3) {
            DimensionDependency gVar2 = this.f26821e;
            if (gVar2.f26791c && !gVar2.f26798j && this.f26820d == aVar) {
                ConstraintWidget dVar2 = this.f26818b;
                int i2 = dVar2.f25697k;
                if (i2 == 2) {
                    ConstraintWidget dVar3 = dVar2.f25663M;
                    if (dVar3 != null) {
                        if (dVar3.f25685e.f26821e.f26798j) {
                            gVar2.mo461c((int) ((gVar.f26795g * dVar2.f25711r) + 0.5f));
                        }
                    }
                } else if (i2 == 3) {
                    DimensionDependency gVar3 = dVar2.f25683d.f26821e;
                    if (gVar3.f26798j) {
                        int i3 = dVar2.f25667Q;
                        if (i3 == -1) {
                            f3 = gVar3.f26795g;
                            f2 = dVar2.f25666P;
                        } else if (i3 == 0) {
                            f = gVar3.f26795g * dVar2.f25666P;
                            i = (int) (f + 0.5f);
                            gVar2.mo461c(i);
                        } else if (i3 != 1) {
                            i = 0;
                            gVar2.mo461c(i);
                        } else {
                            f3 = gVar3.f26795g;
                            f2 = dVar2.f25666P;
                        }
                        f = f3 / f2;
                        i = (int) (f + 0.5f);
                        gVar2.mo461c(i);
                    }
                }
            }
            DependencyNode fVar = this.f26824h;
            if (fVar.f26791c) {
                DependencyNode fVar2 = this.f26825i;
                if (fVar2.f26791c) {
                    if (!fVar.f26798j || !fVar2.f26798j || !this.f26821e.f26798j) {
                        if (!this.f26821e.f26798j && this.f26820d == aVar) {
                            ConstraintWidget dVar4 = this.f26818b;
                            if (dVar4.f25695j == 0 && !dVar4.m1148y()) {
                                int i4 = this.f26824h.f26800l.get(0).f26795g;
                                DependencyNode fVar3 = this.f26824h;
                                int i5 = i4 + fVar3.f26794f;
                                int i6 = this.f26825i.f26800l.get(0).f26795g + this.f26825i.f26794f;
                                fVar3.mo461c(i5);
                                this.f26825i.mo461c(i6);
                                this.f26821e.mo461c(i6 - i5);
                                return;
                            }
                        }
                        if (!this.f26821e.f26798j && this.f26820d == aVar && this.f26817a == 1 && this.f26824h.f26800l.size() > 0 && this.f26825i.f26800l.size() > 0) {
                            int i7 = (this.f26825i.f26800l.get(0).f26795g + this.f26825i.f26794f) - (this.f26824h.f26800l.get(0).f26795g + this.f26824h.f26794f);
                            DimensionDependency gVar4 = this.f26821e;
                            int i8 = gVar4.f26810m;
                            if (i7 < i8) {
                                gVar4.mo461c(i7);
                            } else {
                                gVar4.mo461c(i8);
                            }
                        }
                        if (this.f26821e.f26798j && this.f26824h.f26800l.size() > 0 && this.f26825i.f26800l.size() > 0) {
                            DependencyNode fVar4 = this.f26824h.f26800l.get(0);
                            DependencyNode fVar5 = this.f26825i.f26800l.get(0);
                            int i9 = fVar4.f26795g;
                            DependencyNode fVar6 = this.f26824h;
                            i9 = fVar6.f26794f + i9;
                            int i10 = fVar5.f26795g;
                            i10 = this.f26825i.f26794f + i10;
                            float f4 = this.f26818b.f25680b0;
                            if (fVar4 == fVar5) {
                                f4 = 0.5f;
                            }
                            fVar6.mo461c((int) ((((i10 - i9) - this.f26821e.f26795g) * f4) + i9 + 0.5f));
                            this.f26825i.mo461c(this.f26824h.f26795g + this.f26821e.f26795g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ConstraintWidget dVar5 = this.f26818b;
        m442l(dVar5.f25651B, dVar5.f25654D, 1);
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: d */
    public void mo450d() {
        ConstraintWidget dVar;
        ConstraintWidget dVar2;
        ConstraintWidget dVar3;
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_PARENT;
        ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.FIXED;
        ConstraintWidget.EnumC6848a aVar3 = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        ConstraintWidget dVar4 = this.f26818b;
        if (dVar4.f25677a) {
            this.f26821e.mo461c(dVar4.m1159n());
        }
        if (!this.f26821e.f26798j) {
            this.f26820d = this.f26818b.m1154s();
            if (this.f26818b.f25725y) {
                this.f26816l = new BaselineDimensionDependency(this);
            }
            ConstraintWidget.EnumC6848a aVar4 = this.f26820d;
            if (aVar4 != aVar3) {
                if (aVar4 == aVar && (dVar3 = this.f26818b.f25663M) != null && dVar3.m1154s() == aVar2) {
                    int n = (dVar3.m1159n() - this.f26818b.f25651B.m1181c()) - this.f26818b.f25654D.m1181c();
                    m452b(this.f26824h, dVar3.f25685e.f26824h, this.f26818b.f25651B.m1181c());
                    m452b(this.f26825i, dVar3.f25685e.f26825i, -this.f26818b.f25654D.m1181c());
                    this.f26821e.mo461c(n);
                    return;
                } else if (this.f26820d == aVar2) {
                    this.f26821e.mo461c(this.f26818b.m1159n());
                }
            }
        } else if (this.f26820d == aVar && (dVar2 = this.f26818b.f25663M) != null && dVar2.m1154s() == aVar2) {
            m452b(this.f26824h, dVar2.f25685e.f26824h, this.f26818b.f25651B.m1181c());
            m452b(this.f26825i, dVar2.f25685e.f26825i, -this.f26818b.f25654D.m1181c());
            return;
        }
        DimensionDependency gVar = this.f26821e;
        boolean z = gVar.f26798j;
        if (z) {
            ConstraintWidget dVar5 = this.f26818b;
            if (dVar5.f25677a) {
                ConstraintAnchor[] cVarArr = dVar5.f25659I;
                if (cVarArr[2].f25635d != null && cVarArr[3].f25635d != null) {
                    if (dVar5.m1148y()) {
                        this.f26824h.f26794f = this.f26818b.f25659I[2].m1181c();
                        this.f26825i.f26794f = -this.f26818b.f25659I[3].m1181c();
                    } else {
                        DependencyNode h = m446h(this.f26818b.f25659I[2]);
                        if (h != null) {
                            DependencyNode fVar = this.f26824h;
                            int c = this.f26818b.f25659I[2].m1181c();
                            fVar.f26800l.add(h);
                            fVar.f26794f = c;
                            h.f26799k.add(fVar);
                        }
                        DependencyNode h2 = m446h(this.f26818b.f25659I[3]);
                        if (h2 != null) {
                            DependencyNode fVar2 = this.f26825i;
                            fVar2.f26800l.add(h2);
                            fVar2.f26794f = -this.f26818b.f25659I[3].m1181c();
                            h2.f26799k.add(fVar2);
                        }
                        this.f26824h.f26790b = true;
                        this.f26825i.f26790b = true;
                    }
                    ConstraintWidget dVar6 = this.f26818b;
                    if (dVar6.f25725y) {
                        m452b(this.f26815k, this.f26824h, dVar6.f25674X);
                        return;
                    }
                    return;
                } else if (cVarArr[2].f25635d != null) {
                    DependencyNode h3 = m446h(cVarArr[2]);
                    if (h3 != null) {
                        DependencyNode fVar3 = this.f26824h;
                        int c2 = this.f26818b.f25659I[2].m1181c();
                        fVar3.f26800l.add(h3);
                        fVar3.f26794f = c2;
                        h3.f26799k.add(fVar3);
                        m452b(this.f26825i, this.f26824h, this.f26821e.f26795g);
                        ConstraintWidget dVar7 = this.f26818b;
                        if (dVar7.f25725y) {
                            m452b(this.f26815k, this.f26824h, dVar7.f25674X);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (cVarArr[3].f25635d != null) {
                    DependencyNode h4 = m446h(cVarArr[3]);
                    if (h4 != null) {
                        DependencyNode fVar4 = this.f26825i;
                        fVar4.f26800l.add(h4);
                        fVar4.f26794f = -this.f26818b.f25659I[3].m1181c();
                        h4.f26799k.add(fVar4);
                        m452b(this.f26824h, this.f26825i, -this.f26821e.f26795g);
                    }
                    ConstraintWidget dVar8 = this.f26818b;
                    if (dVar8.f25725y) {
                        m452b(this.f26815k, this.f26824h, dVar8.f25674X);
                        return;
                    }
                    return;
                } else if (cVarArr[4].f25635d != null) {
                    DependencyNode h5 = m446h(cVarArr[4]);
                    if (h5 != null) {
                        DependencyNode fVar5 = this.f26815k;
                        fVar5.f26800l.add(h5);
                        fVar5.f26794f = 0;
                        h5.f26799k.add(fVar5);
                        m452b(this.f26824h, this.f26815k, -this.f26818b.f25674X);
                        m452b(this.f26825i, this.f26824h, this.f26821e.f26795g);
                        return;
                    }
                    return;
                } else if (!(dVar5 instanceof Helper) && dVar5.f25663M != null && dVar5.mo1127k(ConstraintAnchor.EnumC6847a.CENTER).f25635d == null) {
                    ConstraintWidget dVar9 = this.f26818b;
                    m452b(this.f26824h, dVar9.f25663M.f25685e.f26824h, dVar9.m1151v());
                    m452b(this.f26825i, this.f26824h, this.f26821e.f26795g);
                    ConstraintWidget dVar10 = this.f26818b;
                    if (dVar10.f25725y) {
                        m452b(this.f26815k, this.f26824h, dVar10.f25674X);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        if (z || this.f26820d != aVar3) {
            gVar.f26799k.add(this);
            if (gVar.f26798j) {
                mo453a(this);
            }
        } else {
            ConstraintWidget dVar11 = this.f26818b;
            int i = dVar11.f25697k;
            if (i == 2) {
                ConstraintWidget dVar12 = dVar11.f25663M;
                if (dVar12 != null) {
                    DimensionDependency gVar2 = dVar12.f25685e.f26821e;
                    gVar.f26800l.add(gVar2);
                    gVar2.f26799k.add(this.f26821e);
                    DimensionDependency gVar3 = this.f26821e;
                    gVar3.f26790b = true;
                    gVar3.f26799k.add(this.f26824h);
                    this.f26821e.f26799k.add(this.f26825i);
                }
            } else if (i == 3 && !dVar11.m1148y()) {
                ConstraintWidget dVar13 = this.f26818b;
                if (dVar13.f25695j != 3) {
                    DimensionDependency gVar4 = dVar13.f25683d.f26821e;
                    this.f26821e.f26800l.add(gVar4);
                    gVar4.f26799k.add(this.f26821e);
                    DimensionDependency gVar5 = this.f26821e;
                    gVar5.f26790b = true;
                    gVar5.f26799k.add(this.f26824h);
                    this.f26821e.f26799k.add(this.f26825i);
                }
            }
        }
        ConstraintWidget dVar14 = this.f26818b;
        ConstraintAnchor[] cVarArr2 = dVar14.f25659I;
        if (cVarArr2[2].f25635d != null && cVarArr2[3].f25635d != null) {
            if (dVar14.m1148y()) {
                this.f26824h.f26794f = this.f26818b.f25659I[2].m1181c();
                this.f26825i.f26794f = -this.f26818b.f25659I[3].m1181c();
            } else {
                DependencyNode h6 = m446h(this.f26818b.f25659I[2]);
                DependencyNode h7 = m446h(this.f26818b.f25659I[3]);
                h6.f26799k.add(this);
                if (h6.f26798j) {
                    mo453a(this);
                }
                h7.f26799k.add(this);
                if (h7.f26798j) {
                    mo453a(this);
                }
                this.f26826j = WidgetRun.EnumC7118a.CENTER;
            }
            if (this.f26818b.f25725y) {
                m451c(this.f26815k, this.f26824h, 1, this.f26816l);
            }
        } else if (cVarArr2[2].f25635d != null) {
            DependencyNode h8 = m446h(cVarArr2[2]);
            if (h8 != null) {
                DependencyNode fVar6 = this.f26824h;
                int c3 = this.f26818b.f25659I[2].m1181c();
                fVar6.f26800l.add(h8);
                fVar6.f26794f = c3;
                h8.f26799k.add(fVar6);
                m451c(this.f26825i, this.f26824h, 1, this.f26821e);
                if (this.f26818b.f25725y) {
                    m451c(this.f26815k, this.f26824h, 1, this.f26816l);
                }
                if (this.f26820d == aVar3) {
                    ConstraintWidget dVar15 = this.f26818b;
                    if (dVar15.f25666P > 0.0f) {
                        HorizontalWidgetRun jVar = dVar15.f25683d;
                        if (jVar.f26820d == aVar3) {
                            jVar.f26821e.f26799k.add(this.f26821e);
                            this.f26821e.f26800l.add(this.f26818b.f25683d.f26821e);
                            this.f26821e.f26789a = this;
                        }
                    }
                }
            }
        } else if (cVarArr2[3].f25635d != null) {
            DependencyNode h9 = m446h(cVarArr2[3]);
            if (h9 != null) {
                DependencyNode fVar7 = this.f26825i;
                fVar7.f26800l.add(h9);
                fVar7.f26794f = -this.f26818b.f25659I[3].m1181c();
                h9.f26799k.add(fVar7);
                m451c(this.f26824h, this.f26825i, -1, this.f26821e);
                if (this.f26818b.f25725y) {
                    m451c(this.f26815k, this.f26824h, 1, this.f26816l);
                }
            }
        } else if (cVarArr2[4].f25635d != null) {
            DependencyNode h10 = m446h(cVarArr2[4]);
            if (h10 != null) {
                DependencyNode fVar8 = this.f26815k;
                fVar8.f26800l.add(h10);
                fVar8.f26794f = 0;
                h10.f26799k.add(fVar8);
                m451c(this.f26824h, this.f26815k, -1, this.f26816l);
                m451c(this.f26825i, this.f26824h, 1, this.f26821e);
            }
        } else if (!(dVar14 instanceof Helper) && (dVar = dVar14.f25663M) != null) {
            m452b(this.f26824h, dVar.f25685e.f26824h, dVar14.m1151v());
            m451c(this.f26825i, this.f26824h, 1, this.f26821e);
            if (this.f26818b.f25725y) {
                m451c(this.f26815k, this.f26824h, 1, this.f26816l);
            }
            if (this.f26820d == aVar3) {
                ConstraintWidget dVar16 = this.f26818b;
                if (dVar16.f25666P > 0.0f) {
                    HorizontalWidgetRun jVar2 = dVar16.f25683d;
                    if (jVar2.f26820d == aVar3) {
                        jVar2.f26821e.f26799k.add(this.f26821e);
                        this.f26821e.f26800l.add(this.f26818b.f25683d.f26821e);
                        this.f26821e.f26789a = this;
                    }
                }
            }
        }
        if (this.f26821e.f26800l.size() == 0) {
            this.f26821e.f26791c = true;
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: e */
    public void mo449e() {
        DependencyNode fVar = this.f26824h;
        if (fVar.f26798j) {
            this.f26818b.f25669S = fVar.f26795g;
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: f */
    public void mo448f() {
        this.f26819c = null;
        this.f26824h.m462b();
        this.f26825i.m462b();
        this.f26815k.m462b();
        this.f26821e.m462b();
        this.f26823g = false;
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: k */
    public boolean mo443k() {
        return this.f26820d != ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT || this.f26818b.f25697k == 0;
    }

    /* renamed from: m */
    public void m454m() {
        this.f26823g = false;
        this.f26824h.m462b();
        this.f26824h.f26798j = false;
        this.f26825i.m462b();
        this.f26825i.f26798j = false;
        this.f26815k.m462b();
        this.f26815k.f26798j = false;
        this.f26821e.f26798j = false;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("VerticalRun ");
        T.append(this.f26818b.f25688f0);
        return T.toString();
    }
}
