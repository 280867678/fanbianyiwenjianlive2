package tencent.p798z;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import tencent.p767y.ConstraintAnchor;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.ConstraintWidgetContainer;
import tencent.p767y.Guideline;
import tencent.p767y.HelperWidget;
import tencent.p798z.BasicMeasure;

/* renamed from: tencent.z.e */
/* loaded from: classes.dex */
public class DependencyGraph {

    /* renamed from: a */
    public ConstraintWidgetContainer f26781a;

    /* renamed from: d */
    public ConstraintWidgetContainer f26784d;

    /* renamed from: b */
    public boolean f26782b = true;

    /* renamed from: c */
    public boolean f26783c = true;

    /* renamed from: e */
    public ArrayList<WidgetRun> f26785e = new ArrayList<>();

    /* renamed from: f */
    public BasicMeasure.AbstractC7115b f26786f = null;

    /* renamed from: g */
    public BasicMeasure.C7114a f26787g = new BasicMeasure.C7114a();

    /* renamed from: h */
    public ArrayList<RunGroup> f26788h = new ArrayList<>();

    public DependencyGraph(ConstraintWidgetContainer eVar) {
        new ArrayList();
        this.f26781a = eVar;
        this.f26784d = eVar;
    }

    /* renamed from: a */
    public final void m469a(DependencyNode fVar, int i, int i2, DependencyNode fVar2, ArrayList<RunGroup> arrayList, RunGroup kVar) {
        WidgetRun mVar = fVar.f26792d;
        if (mVar.f26819c == null) {
            ConstraintWidgetContainer eVar = this.f26781a;
            if (!(mVar == eVar.f25683d || mVar == eVar.f25685e)) {
                if (kVar == null) {
                    kVar = new RunGroup(mVar, i2);
                    arrayList.add(kVar);
                }
                mVar.f26819c = kVar;
                kVar.f26814b.add(mVar);
                for (AbstractC7116d dVar : mVar.f26824h.f26799k) {
                    if (dVar instanceof DependencyNode) {
                        m469a((DependencyNode) dVar, i, 0, fVar2, arrayList, kVar);
                    }
                }
                for (AbstractC7116d dVar2 : mVar.f26825i.f26799k) {
                    if (dVar2 instanceof DependencyNode) {
                        m469a((DependencyNode) dVar2, i, 1, fVar2, arrayList, kVar);
                    }
                }
                if (i == 1 && (mVar instanceof VerticalWidgetRun)) {
                    for (AbstractC7116d dVar3 : ((VerticalWidgetRun) mVar).f26815k.f26799k) {
                        if (dVar3 instanceof DependencyNode) {
                            m469a((DependencyNode) dVar3, i, 2, fVar2, arrayList, kVar);
                        }
                    }
                }
                for (DependencyNode fVar3 : mVar.f26824h.f26800l) {
                    m469a(fVar3, i, 0, fVar2, arrayList, kVar);
                }
                for (DependencyNode fVar4 : mVar.f26825i.f26800l) {
                    m469a(fVar4, i, 1, fVar2, arrayList, kVar);
                }
                if (i == 1 && (mVar instanceof VerticalWidgetRun)) {
                    for (DependencyNode fVar5 : ((VerticalWidgetRun) mVar).f26815k.f26800l) {
                        m469a(fVar5, i, 2, fVar2, arrayList, kVar);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m468b(ConstraintWidgetContainer eVar) {
        int i;
        ConstraintWidget.EnumC6848a aVar;
        int i2;
        ConstraintWidget.EnumC6848a aVar2;
        ConstraintWidget.EnumC6848a aVar3 = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        ConstraintWidget.EnumC6848a aVar4 = ConstraintWidget.EnumC6848a.WRAP_CONTENT;
        ConstraintWidget.EnumC6848a aVar5 = ConstraintWidget.EnumC6848a.FIXED;
        Iterator<ConstraintWidget> it = eVar.f25809C0.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            ConstraintWidget.EnumC6848a[] aVarArr = next.f25662L;
            ConstraintWidget.EnumC6848a aVar6 = aVarArr[0];
            ConstraintWidget.EnumC6848a aVar7 = aVarArr[1];
            if (next.f25686e0 == 8) {
                next.f25677a = true;
            } else {
                float f = next.f25705o;
                if (f < 1.0f && aVar6 == aVar3) {
                    next.f25695j = 2;
                }
                float f2 = next.f25711r;
                if (f2 < 1.0f && aVar7 == aVar3) {
                    next.f25697k = 2;
                }
                if (next.f25666P > 0.0f) {
                    if (aVar6 == aVar3 && (aVar7 == aVar4 || aVar7 == aVar5)) {
                        next.f25695j = 3;
                    } else if (aVar7 == aVar3 && (aVar6 == aVar4 || aVar6 == aVar5)) {
                        next.f25697k = 3;
                    } else if (aVar6 == aVar3 && aVar7 == aVar3) {
                        if (next.f25695j == 0) {
                            next.f25695j = 3;
                        }
                        if (next.f25697k == 0) {
                            next.f25697k = 3;
                        }
                    }
                }
                if (aVar6 == aVar3 && next.f25695j == 1 && (next.f25649A.f25635d == null || next.f25653C.f25635d == null)) {
                    aVar6 = aVar4;
                }
                ConstraintWidget.EnumC6848a aVar8 = (aVar7 == aVar3 && next.f25697k == 1 && (next.f25651B.f25635d == null || next.f25654D.f25635d == null)) ? aVar4 : aVar7;
                HorizontalWidgetRun jVar = next.f25683d;
                jVar.f26820d = aVar6;
                int i3 = next.f25695j;
                jVar.f26817a = i3;
                VerticalWidgetRun lVar = next.f25685e;
                lVar.f26820d = aVar8;
                int i4 = next.f25697k;
                lVar.f26817a = i4;
                ConstraintWidget.EnumC6848a aVar9 = ConstraintWidget.EnumC6848a.MATCH_PARENT;
                if ((aVar6 == aVar9 || aVar6 == aVar5 || aVar6 == aVar4) && (aVar8 == aVar9 || aVar8 == aVar5 || aVar8 == aVar4)) {
                    int t = next.m1153t();
                    if (aVar6 == aVar9) {
                        i = (eVar.m1153t() - next.f25649A.f25636e) - next.f25653C.f25636e;
                        aVar = aVar5;
                    } else {
                        aVar = aVar6;
                        i = t;
                    }
                    int n = next.m1159n();
                    if (aVar8 == aVar9) {
                        i2 = (eVar.m1159n() - next.f25651B.f25636e) - next.f25654D.f25636e;
                        aVar2 = aVar5;
                    } else {
                        i2 = n;
                        aVar2 = aVar8;
                    }
                    m464f(next, aVar, i, aVar2, i2);
                    next.f25683d.f26821e.mo461c(next.m1153t());
                    next.f25685e.f26821e.mo461c(next.m1159n());
                    next.f25677a = true;
                } else {
                    if (aVar6 == aVar3 && (aVar8 == aVar4 || aVar8 == aVar5)) {
                        if (i3 == 3) {
                            if (aVar8 == aVar4) {
                                m464f(next, aVar4, 0, aVar4, 0);
                            }
                            int n2 = next.m1159n();
                            m464f(next, aVar5, (int) ((n2 * next.f25666P) + 0.5f), aVar5, n2);
                            next.f25683d.f26821e.mo461c(next.m1153t());
                            next.f25685e.f26821e.mo461c(next.m1159n());
                            next.f25677a = true;
                        } else if (i3 == 1) {
                            m464f(next, aVar4, 0, aVar8, 0);
                            next.f25683d.f26821e.f26810m = next.m1153t();
                        } else if (i3 == 2) {
                            ConstraintWidget.EnumC6848a[] aVarArr2 = eVar.f25662L;
                            if (aVarArr2[0] == aVar5 || aVarArr2[0] == aVar9) {
                                m464f(next, aVar5, (int) ((f * eVar.m1153t()) + 0.5f), aVar8, next.m1159n());
                                next.f25683d.f26821e.mo461c(next.m1153t());
                                next.f25685e.f26821e.mo461c(next.m1159n());
                                next.f25677a = true;
                            }
                        } else {
                            ConstraintAnchor[] cVarArr = next.f25659I;
                            if (cVarArr[0].f25635d == null || cVarArr[1].f25635d == null) {
                                m464f(next, aVar4, 0, aVar8, 0);
                                next.f25683d.f26821e.mo461c(next.m1153t());
                                next.f25685e.f26821e.mo461c(next.m1159n());
                                next.f25677a = true;
                            }
                        }
                    }
                    if (aVar8 == aVar3 && (aVar6 == aVar4 || aVar6 == aVar5)) {
                        if (i4 == 3) {
                            if (aVar6 == aVar4) {
                                m464f(next, aVar4, 0, aVar4, 0);
                            }
                            int t2 = next.m1153t();
                            float f3 = next.f25666P;
                            if (next.f25667Q == -1) {
                                f3 = 1.0f / f3;
                            }
                            m464f(next, aVar5, t2, aVar5, (int) ((t2 * f3) + 0.5f));
                            next.f25683d.f26821e.mo461c(next.m1153t());
                            next.f25685e.f26821e.mo461c(next.m1159n());
                            next.f25677a = true;
                        } else if (i4 == 1) {
                            m464f(next, aVar6, 0, aVar4, 0);
                            next.f25685e.f26821e.f26810m = next.m1159n();
                        } else if (i4 == 2) {
                            ConstraintWidget.EnumC6848a[] aVarArr3 = eVar.f25662L;
                            if (aVarArr3[1] == aVar5 || aVarArr3[1] == aVar9) {
                                m464f(next, aVar6, next.m1153t(), aVar5, (int) ((f2 * eVar.m1159n()) + 0.5f));
                                next.f25683d.f26821e.mo461c(next.m1153t());
                                next.f25685e.f26821e.mo461c(next.m1159n());
                                next.f25677a = true;
                            }
                        } else {
                            ConstraintAnchor[] cVarArr2 = next.f25659I;
                            if (cVarArr2[2].f25635d == null || cVarArr2[3].f25635d == null) {
                                m464f(next, aVar4, 0, aVar8, 0);
                                next.f25683d.f26821e.mo461c(next.m1153t());
                                next.f25685e.f26821e.mo461c(next.m1159n());
                                next.f25677a = true;
                            }
                        }
                    }
                    if (aVar6 == aVar3 && aVar8 == aVar3) {
                        if (i3 == 1 || i4 == 1) {
                            m464f(next, aVar4, 0, aVar4, 0);
                            next.f25683d.f26821e.f26810m = next.m1153t();
                            next.f25685e.f26821e.f26810m = next.m1159n();
                        } else if (i4 == 2 && i3 == 2) {
                            ConstraintWidget.EnumC6848a[] aVarArr4 = eVar.f25662L;
                            if (aVarArr4[0] == aVar5 || aVarArr4[0] == aVar5) {
                                if (aVarArr4[1] == aVar5 || aVarArr4[1] == aVar5) {
                                    m464f(next, aVar5, (int) ((f * eVar.m1153t()) + 0.5f), aVar5, (int) ((f2 * eVar.m1159n()) + 0.5f));
                                    next.f25683d.f26821e.mo461c(next.m1153t());
                                    next.f25685e.f26821e.mo461c(next.m1159n());
                                    next.f25677a = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m467c() {
        ArrayList<WidgetRun> arrayList = this.f26785e;
        arrayList.clear();
        this.f26784d.f25683d.mo448f();
        this.f26784d.f25685e.mo448f();
        arrayList.add(this.f26784d.f25683d);
        arrayList.add(this.f26784d.f25685e);
        Iterator<ConstraintWidget> it = this.f26784d.f25809C0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (next instanceof Guideline) {
                arrayList.add(new GuidelineReference(next));
            } else {
                if (next.m1149x()) {
                    if (next.f25679b == null) {
                        next.f25679b = new ChainRun(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f25679b);
                } else {
                    arrayList.add(next.f25683d);
                }
                if (next.m1148y()) {
                    if (next.f25681c == null) {
                        next.f25681c = new ChainRun(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f25681c);
                } else {
                    arrayList.add(next.f25685e);
                }
                if (next instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo448f();
        }
        Iterator<WidgetRun> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f26818b != this.f26784d) {
                next2.mo450d();
            }
        }
        this.f26788h.clear();
        RunGroup.f26812c = 0;
        m465e(this.f26781a.f25683d, 0, this.f26788h);
        m465e(this.f26781a.f25685e, 1, this.f26788h);
        this.f26782b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m466d(tencent.p767y.ConstraintWidgetContainer r17, int r18) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p798z.DependencyGraph.m466d(tencent.y.e, int):int");
    }

    /* renamed from: e */
    public final void m465e(WidgetRun mVar, int i, ArrayList<RunGroup> arrayList) {
        for (AbstractC7116d dVar : mVar.f26824h.f26799k) {
            if (dVar instanceof DependencyNode) {
                m469a((DependencyNode) dVar, i, 0, mVar.f26825i, arrayList, null);
            } else if (dVar instanceof WidgetRun) {
                m469a(((WidgetRun) dVar).f26824h, i, 0, mVar.f26825i, arrayList, null);
            }
        }
        for (AbstractC7116d dVar2 : mVar.f26825i.f26799k) {
            if (dVar2 instanceof DependencyNode) {
                m469a((DependencyNode) dVar2, i, 1, mVar.f26824h, arrayList, null);
            } else if (dVar2 instanceof WidgetRun) {
                m469a(((WidgetRun) dVar2).f26825i, i, 1, mVar.f26824h, arrayList, null);
            }
        }
        if (i == 1) {
            for (AbstractC7116d dVar3 : ((VerticalWidgetRun) mVar).f26815k.f26799k) {
                if (dVar3 instanceof DependencyNode) {
                    m469a((DependencyNode) dVar3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    /* renamed from: f */
    public final void m464f(ConstraintWidget dVar, ConstraintWidget.EnumC6848a aVar, int i, ConstraintWidget.EnumC6848a aVar2, int i2) {
        BasicMeasure.C7114a aVar3 = this.f26787g;
        aVar3.f26769a = aVar;
        aVar3.f26770b = aVar2;
        aVar3.f26771c = i;
        aVar3.f26772d = i2;
        ((ConstraintLayout.C0104b) this.f26786f).m12366a(dVar, aVar3);
        dVar.m1166I(this.f26787g.f26773e);
        dVar.m1171D(this.f26787g.f26774f);
        BasicMeasure.C7114a aVar4 = this.f26787g;
        dVar.f25725y = aVar4.f26776h;
        dVar.m1172C(aVar4.f26775g);
    }

    /* renamed from: g */
    public void m463g() {
        DimensionDependency gVar;
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.FIXED;
        ConstraintWidget.EnumC6848a aVar2 = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        Iterator<ConstraintWidget> it = this.f26781a.f25809C0.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (!next.f25677a) {
                ConstraintWidget.EnumC6848a[] aVarArr = next.f25662L;
                boolean z = false;
                ConstraintWidget.EnumC6848a aVar3 = aVarArr[0];
                ConstraintWidget.EnumC6848a aVar4 = aVarArr[1];
                int i = next.f25695j;
                int i2 = next.f25697k;
                ConstraintWidget.EnumC6848a aVar5 = ConstraintWidget.EnumC6848a.WRAP_CONTENT;
                boolean z2 = aVar3 == aVar5 || (aVar3 == aVar2 && i == 1);
                if (aVar4 == aVar5 || (aVar4 == aVar2 && i2 == 1)) {
                    z = true;
                }
                DimensionDependency gVar2 = next.f25683d.f26821e;
                boolean z3 = gVar2.f26798j;
                DimensionDependency gVar3 = next.f25685e.f26821e;
                boolean z4 = gVar3.f26798j;
                if (z3 && z4) {
                    m464f(next, aVar, gVar2.f26795g, aVar, gVar3.f26795g);
                    next.f25677a = true;
                } else if (z3 && z) {
                    m464f(next, aVar, gVar2.f26795g, aVar5, gVar3.f26795g);
                    if (aVar4 == aVar2) {
                        next.f25685e.f26821e.f26810m = next.m1159n();
                    } else {
                        next.f25685e.f26821e.mo461c(next.m1159n());
                        next.f25677a = true;
                    }
                } else if (z4 && z2) {
                    m464f(next, aVar5, gVar2.f26795g, aVar, gVar3.f26795g);
                    if (aVar3 == aVar2) {
                        next.f25683d.f26821e.f26810m = next.m1153t();
                    } else {
                        next.f25683d.f26821e.mo461c(next.m1153t());
                        next.f25677a = true;
                    }
                }
                if (next.f25677a && (gVar = next.f25685e.f26816l) != null) {
                    gVar.mo461c(next.f25674X);
                }
            }
        }
    }
}
