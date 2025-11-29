package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.constraintlayout.solver.widgets.a */
/* loaded from: classes.dex */
public class Analyzer {
    private Analyzer() {
    }

    /* renamed from: a */
    public static void m36876a(ConstraintWidgetContainer fVar) {
        if ((fVar.m36828aB() & 32) != 32) {
            m36872b(fVar);
            return;
        }
        fVar.f2213bg = true;
        fVar.f2208bb = false;
        fVar.f2209bc = false;
        fVar.f2210bd = false;
        ArrayList<ConstraintWidget> arrayList = fVar.f2300bi;
        List<ConstraintWidgetGroup> list = fVar.f2207ba;
        boolean z = fVar.m36941av() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z2 = fVar.m36940aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z3 = z || z2;
        list.clear();
        for (ConstraintWidget constraintWidget : arrayList) {
            constraintWidget.f2073L = null;
            constraintWidget.f2090aH = false;
            constraintWidget.mo36868c();
        }
        for (ConstraintWidget constraintWidget2 : arrayList) {
            if (constraintWidget2.f2073L == null && !m36877a(constraintWidget2, list, z3)) {
                m36872b(fVar);
                fVar.f2213bg = false;
                return;
            }
        }
        int i = 0;
        int i2 = 0;
        for (ConstraintWidgetGroup gVar : list) {
            i = Math.max(i, m36874a(gVar, 0));
            i2 = Math.max(i2, m36874a(gVar, 1));
        }
        if (z) {
            fVar.m36966a(ConstraintWidget.DimensionBehaviour.FIXED);
            fVar.m36899r(i);
            fVar.f2208bb = true;
            fVar.f2209bc = true;
            fVar.f2211be = i;
        }
        if (z2) {
            fVar.m36933b(ConstraintWidget.DimensionBehaviour.FIXED);
            fVar.m36898s(i2);
            fVar.f2208bb = true;
            fVar.f2210bd = true;
            fVar.f2212bf = i2;
        }
        m36873a(list, 0, fVar.m36997M());
        m36873a(list, 1, fVar.m36993Q());
    }

    /* renamed from: a */
    private static boolean m36877a(ConstraintWidget constraintWidget, List<ConstraintWidgetGroup> list, boolean z) {
        ConstraintWidgetGroup gVar = new ConstraintWidgetGroup(new ArrayList(), true);
        list.add(gVar);
        return m36878a(constraintWidget, gVar, list, z);
    }

    /* renamed from: a */
    private static boolean m36878a(ConstraintWidget constraintWidget, ConstraintWidgetGroup gVar, List<ConstraintWidgetGroup> list, boolean z) {
        if (constraintWidget == null) {
            return true;
        }
        constraintWidget.f2089aG = false;
        ConstraintWidgetContainer fVar = (ConstraintWidgetContainer) constraintWidget.m37011B();
        if (constraintWidget.f2073L == null) {
            constraintWidget.f2088aF = true;
            gVar.f2220a.add(constraintWidget);
            constraintWidget.f2073L = gVar;
            if (constraintWidget.f2074M.f2022f == null && constraintWidget.f2076O.f2022f == null && constraintWidget.f2075N.f2022f == null && constraintWidget.f2077P.f2022f == null && constraintWidget.f2078Q.f2022f == null && constraintWidget.f2081T.f2022f == null) {
                m36875a(fVar, constraintWidget, gVar);
                if (z) {
                    return false;
                }
            }
            if (!(constraintWidget.f2075N.f2022f == null || constraintWidget.f2077P.f2022f == null)) {
                fVar.m36940aw();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z) {
                    m36875a(fVar, constraintWidget, gVar);
                    return false;
                } else if (!(constraintWidget.f2075N.f2022f.f2020d == constraintWidget.m37011B() && constraintWidget.f2077P.f2022f.f2020d == constraintWidget.m37011B())) {
                    m36875a(fVar, constraintWidget, gVar);
                }
            }
            if (!(constraintWidget.f2074M.f2022f == null || constraintWidget.f2076O.f2022f == null)) {
                fVar.m36941av();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z) {
                    m36875a(fVar, constraintWidget, gVar);
                    return false;
                } else if (!(constraintWidget.f2074M.f2022f.f2020d == constraintWidget.m37011B() && constraintWidget.f2076O.f2022f.f2020d == constraintWidget.m37011B())) {
                    m36875a(fVar, constraintWidget, gVar);
                }
            }
            if (((constraintWidget.m36941av() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) ^ (constraintWidget.m36940aw() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT)) && constraintWidget.f2114ah != 0.0f) {
                m36882a(constraintWidget);
            } else if (constraintWidget.m36941av() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.m36940aw() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m36875a(fVar, constraintWidget, gVar);
                if (z) {
                    return false;
                }
            }
            if (((constraintWidget.f2074M.f2022f == null && constraintWidget.f2076O.f2022f == null) || ((constraintWidget.f2074M.f2022f != null && constraintWidget.f2074M.f2022f.f2020d == constraintWidget.f2111ae && constraintWidget.f2076O.f2022f == null) || ((constraintWidget.f2076O.f2022f != null && constraintWidget.f2076O.f2022f.f2020d == constraintWidget.f2111ae && constraintWidget.f2074M.f2022f == null) || (constraintWidget.f2074M.f2022f != null && constraintWidget.f2074M.f2022f.f2020d == constraintWidget.f2111ae && constraintWidget.f2076O.f2022f != null && constraintWidget.f2076O.f2022f.f2020d == constraintWidget.f2111ae)))) && constraintWidget.f2081T.f2022f == null && !(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Helper)) {
                gVar.f2225f.add(constraintWidget);
            }
            if (((constraintWidget.f2075N.f2022f == null && constraintWidget.f2077P.f2022f == null) || ((constraintWidget.f2075N.f2022f != null && constraintWidget.f2075N.f2022f.f2020d == constraintWidget.f2111ae && constraintWidget.f2077P.f2022f == null) || ((constraintWidget.f2077P.f2022f != null && constraintWidget.f2077P.f2022f.f2020d == constraintWidget.f2111ae && constraintWidget.f2075N.f2022f == null) || (constraintWidget.f2075N.f2022f != null && constraintWidget.f2075N.f2022f.f2020d == constraintWidget.f2111ae && constraintWidget.f2077P.f2022f != null && constraintWidget.f2077P.f2022f.f2020d == constraintWidget.f2111ae)))) && constraintWidget.f2081T.f2022f == null && constraintWidget.f2078Q.f2022f == null && !(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Helper)) {
                gVar.f2226g.add(constraintWidget);
            }
            if (constraintWidget instanceof Helper) {
                m36875a(fVar, constraintWidget, gVar);
                if (z) {
                    return false;
                }
                Helper iVar = (Helper) constraintWidget;
                for (int i = 0; i < iVar.f2248aS; i++) {
                    if (!m36878a(iVar.f2247aR[i], gVar, list, z)) {
                        return false;
                    }
                }
            }
            int length = constraintWidget.f2082Z.length;
            for (int i2 = 0; i2 < length; i2++) {
                ConstraintAnchor constraintAnchor = constraintWidget.f2082Z[i2];
                if (!(constraintAnchor.f2022f == null || constraintAnchor.f2022f.f2020d == constraintWidget.m37011B())) {
                    if (constraintAnchor.f2021e == ConstraintAnchor.Type.CENTER) {
                        m36875a(fVar, constraintWidget, gVar);
                        if (z) {
                            return false;
                        }
                    } else {
                        m36883a(constraintAnchor);
                    }
                    if (!m36878a(constraintAnchor.f2022f.f2020d, gVar, list, z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (constraintWidget.f2073L != gVar) {
            gVar.f2220a.addAll(constraintWidget.f2073L.f2220a);
            gVar.f2225f.addAll(constraintWidget.f2073L.f2225f);
            gVar.f2226g.addAll(constraintWidget.f2073L.f2226g);
            if (!constraintWidget.f2073L.f2223d) {
                gVar.f2223d = false;
            }
            list.remove(constraintWidget.f2073L);
            for (ConstraintWidget constraintWidget2 : constraintWidget.f2073L.f2220a) {
                constraintWidget2.f2073L = gVar;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static void m36875a(ConstraintWidgetContainer fVar, ConstraintWidget constraintWidget, ConstraintWidgetGroup gVar) {
        gVar.f2223d = false;
        fVar.f2213bg = false;
        constraintWidget.f2088aF = false;
    }

    /* renamed from: a */
    private static int m36874a(ConstraintWidgetGroup gVar, int i) {
        int i2 = i * 2;
        List<ConstraintWidget> a = gVar.m36806a(i);
        int size = a.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = a.get(i4);
            int i5 = i2 + 1;
            i3 = Math.max(i3, m36879a(constraintWidget, i, constraintWidget.f2082Z[i5].f2022f == null || !(constraintWidget.f2082Z[i2].f2022f == null || constraintWidget.f2082Z[i5].f2022f == null), 0));
        }
        gVar.f2224e[i] = i3;
        return i3;
    }

    /* renamed from: a */
    private static int m36879a(ConstraintWidget constraintWidget, int i, boolean z, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ConstraintWidget B;
        int i13 = 0;
        if (!constraintWidget.f2088aF) {
            return 0;
        }
        boolean z2 = constraintWidget.f2078Q.f2022f != null && i == 1;
        if (z) {
            i6 = constraintWidget.m36951aj();
            i5 = constraintWidget.m36993Q() - constraintWidget.m36951aj();
            i4 = i * 2;
            i3 = i4 + 1;
        } else {
            i6 = constraintWidget.m36993Q() - constraintWidget.m36951aj();
            i5 = constraintWidget.m36951aj();
            i3 = i * 2;
            i4 = i3 + 1;
        }
        if (constraintWidget.f2082Z[i3].f2022f == null || constraintWidget.f2082Z[i4].f2022f != null) {
            i7 = i3;
            i8 = 1;
        } else {
            i7 = i4;
            i4 = i3;
            i8 = -1;
        }
        int i14 = z2 ? i2 - i6 : i2;
        int e = (constraintWidget.f2082Z[i4].m37025e() * i8) + m36881a(constraintWidget, i);
        int i15 = i14 + e;
        int M = (i == 0 ? constraintWidget.m36997M() : constraintWidget.m36993Q()) * i8;
        Iterator<ResolutionNode> it = constraintWidget.f2082Z[i4].m37045a().f2288n.iterator();
        while (it.hasNext()) {
            i13 = Math.max(i13, m36879a(((ResolutionAnchor) it.next()).f2271a.f2020d, i, z, i15));
        }
        int i16 = 0;
        for (Iterator<ResolutionNode> it2 = constraintWidget.f2082Z[i7].m37045a().f2288n.iterator(); it2.hasNext(); it2 = it2) {
            i16 = Math.max(i16, m36879a(((ResolutionAnchor) it2.next()).f2271a.f2020d, i, z, M + i15));
        }
        if (z2) {
            i13 -= i6;
            i9 = i16 + i5;
            i10 = 1;
        } else {
            i9 = i16 + ((i == 0 ? constraintWidget.m36997M() : constraintWidget.m36993Q()) * i8);
            i10 = 1;
        }
        if (i == i10) {
            Iterator<ResolutionNode> it3 = constraintWidget.f2078Q.m37045a().f2288n.iterator();
            int i17 = 0;
            while (it3.hasNext()) {
                ResolutionAnchor lVar = (ResolutionAnchor) it3.next();
                if (i8 == i10) {
                    i17 = Math.max(i17, m36879a(lVar.f2271a.f2020d, i, z, i6 + i15));
                    i7 = i7;
                } else {
                    i7 = i7;
                    i17 = Math.max(i17, m36879a(lVar.f2271a.f2020d, i, z, (i5 * i8) + i15));
                }
                it3 = it3;
                i10 = 1;
            }
            i11 = i7;
            i12 = (constraintWidget.f2078Q.m37045a().f2288n.size() <= 0 || z2) ? i17 : i8 == 1 ? i17 + i6 : i17 - i5;
        } else {
            i11 = i7;
            i12 = 0;
        }
        int max = e + Math.max(i13, Math.max(i9, i12));
        int i18 = i15 + M;
        if (i8 == -1) {
            i15 = i18;
            i18 = i15;
        }
        if (z) {
            Optimizer.m36770a(constraintWidget, i, i15);
            constraintWidget.m36980a(i15, i18, i);
        } else {
            constraintWidget.f2073L.m36804a(constraintWidget, i);
            constraintWidget.m36912i(i15, i);
        }
        if (constraintWidget.m37006D(i) == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f2114ah != 0.0f) {
            constraintWidget.f2073L.m36804a(constraintWidget, i);
        }
        if (constraintWidget.f2082Z[i4].f2022f != null && constraintWidget.f2082Z[i11].f2022f != null && constraintWidget.f2082Z[i4].f2022f.f2020d == (B = constraintWidget.m37011B()) && constraintWidget.f2082Z[i11].f2022f.f2020d == B) {
            constraintWidget.f2073L.m36804a(constraintWidget, i);
        }
        return max;
    }

    /* renamed from: a */
    private static void m36883a(ConstraintAnchor constraintAnchor) {
        ResolutionAnchor a = constraintAnchor.m37045a();
        if (constraintAnchor.f2022f != null && constraintAnchor.f2022f.f2022f != constraintAnchor) {
            constraintAnchor.f2022f.m37045a().m36746a(a);
        }
    }

    /* renamed from: b */
    private static void m36872b(ConstraintWidgetContainer fVar) {
        fVar.f2207ba.clear();
        fVar.f2207ba.add(0, new ConstraintWidgetGroup(fVar.f2300bi));
    }

    /* renamed from: a */
    public static void m36873a(List<ConstraintWidgetGroup> list, int i, int i2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            for (ConstraintWidget constraintWidget : list.get(i3).m36801b(i)) {
                if (constraintWidget.f2088aF) {
                    m36880a(constraintWidget, i, i2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m36880a(ConstraintWidget constraintWidget, int i, int i2) {
        int i3 = i * 2;
        ConstraintAnchor constraintAnchor = constraintWidget.f2082Z[i3];
        ConstraintAnchor constraintAnchor2 = constraintWidget.f2082Z[i3 + 1];
        if ((constraintAnchor.f2022f == null || constraintAnchor2.f2022f == null) ? false : true) {
            Optimizer.m36770a(constraintWidget, i, m36881a(constraintWidget, i) + constraintAnchor.m37025e());
        } else if (constraintWidget.f2114ah == 0.0f || constraintWidget.m37006D(i) != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int x = i2 - constraintWidget.m36888x(i);
            int j = x - constraintWidget.m36911j(i);
            constraintWidget.m36980a(j, x, i);
            Optimizer.m36770a(constraintWidget, i, j);
        } else {
            int a = m36882a(constraintWidget);
            int i4 = (int) constraintWidget.f2082Z[i3].m37045a().f2276f;
            constraintAnchor2.m37045a().f2275e = constraintAnchor.m37045a();
            constraintAnchor2.m37045a().f2276f = a;
            constraintAnchor2.m37045a().f2289r = 1;
            constraintWidget.m36980a(i4, i4 + a, i);
        }
    }

    /* renamed from: a */
    private static int m36881a(ConstraintWidget constraintWidget, int i) {
        int i2 = i * 2;
        ConstraintAnchor constraintAnchor = constraintWidget.f2082Z[i2];
        ConstraintAnchor constraintAnchor2 = constraintWidget.f2082Z[i2 + 1];
        if (constraintAnchor.f2022f == null || constraintAnchor.f2022f.f2020d != constraintWidget.f2111ae || constraintAnchor2.f2022f == null || constraintAnchor2.f2022f.f2020d != constraintWidget.f2111ae) {
            return 0;
        }
        return (int) ((((constraintWidget.f2111ae.m36911j(i) - constraintAnchor.m37025e()) - constraintAnchor2.m37025e()) - constraintWidget.m36911j(i)) * (i == 0 ? constraintWidget.f2125at : constraintWidget.f2126au));
    }

    /* renamed from: a */
    private static int m36882a(ConstraintWidget constraintWidget) {
        int i;
        int i2;
        if (constraintWidget.m36941av() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (constraintWidget.f2115ai == 0) {
                i2 = (int) (constraintWidget.m36993Q() * constraintWidget.f2114ah);
            } else {
                i2 = (int) (constraintWidget.m36993Q() / constraintWidget.f2114ah);
            }
            constraintWidget.m36899r(i2);
            return i2;
        } else if (constraintWidget.m36940aw() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return -1;
        } else {
            if (constraintWidget.f2115ai == 1) {
                i = (int) (constraintWidget.m36997M() * constraintWidget.f2114ah);
            } else {
                i = (int) (constraintWidget.m36997M() / constraintWidget.f2114ah);
            }
            constraintWidget.m36898s(i);
            return i;
        }
    }
}
