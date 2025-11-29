package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ChainHead;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.p018a.BasicMeasure;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.a.h */
/* loaded from: classes.dex */
public class Direct {

    /* renamed from: a */
    private static final boolean f3167a = false;

    /* renamed from: b */
    private static final boolean f3168b = false;

    /* renamed from: c */
    private static BasicMeasure.C0396a f3169c = new BasicMeasure.C0396a();

    /* renamed from: a */
    public static void m40969a(ConstraintWidgetContainer dVar, BasicMeasure.AbstractC0397b bVar) {
        ConstraintWidget.DimensionBehaviour aj = dVar.m41090aj();
        ConstraintWidget.DimensionBehaviour ak = dVar.m41089ak();
        dVar.m41071c_();
        ArrayList<ConstraintWidget> ay = dVar.m40748ay();
        int size = ay.size();
        for (int i = 0; i < size; i++) {
            ay.get(i).m41071c_();
        }
        boolean as = dVar.m40890as();
        if (aj == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.m41121a(0, dVar.m41142I());
        } else {
            dVar.m41069d(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = ay.get(i2);
            if (constraintWidget instanceof Guideline) {
                Guideline fVar = (Guideline) constraintWidget;
                if (fVar.m40791f() == 1) {
                    if (fVar.m40789h() != -1) {
                        fVar.m40808E(fVar.m40789h());
                    } else if (fVar.m40788i() != -1 && dVar.mo40794d()) {
                        fVar.m40808E(dVar.m41142I() - fVar.m40788i());
                    } else if (dVar.mo40794d()) {
                        fVar.m40808E((int) ((fVar.m40790g() * dVar.m41142I()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((constraintWidget instanceof Barrier) && ((Barrier) constraintWidget).m41014h() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget2 = ay.get(i3);
                if (constraintWidget2 instanceof Guideline) {
                    Guideline fVar2 = (Guideline) constraintWidget2;
                    if (fVar2.m40791f() == 1) {
                        m40974a(fVar2, bVar, as);
                    }
                }
            }
        }
        m40974a(dVar, bVar, as);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget3 = ay.get(i4);
                if (constraintWidget3 instanceof Barrier) {
                    Barrier aVar = (Barrier) constraintWidget3;
                    if (aVar.m41014h() == 0) {
                        m40971a(aVar, bVar, 0, as);
                    }
                }
            }
        }
        if (ak == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.m41081b(0, dVar.m41139L());
        } else {
            dVar.m41066e(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget4 = ay.get(i5);
            if (constraintWidget4 instanceof Guideline) {
                Guideline fVar3 = (Guideline) constraintWidget4;
                if (fVar3.m40791f() == 0) {
                    if (fVar3.m40789h() != -1) {
                        fVar3.m40808E(fVar3.m40789h());
                    } else if (fVar3.m40788i() != -1 && dVar.mo40793e()) {
                        fVar3.m40808E(dVar.m41139L() - fVar3.m40788i());
                    } else if (dVar.mo40793e()) {
                        fVar3.m40808E((int) ((fVar3.m40790g() * dVar.m41139L()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((constraintWidget4 instanceof Barrier) && ((Barrier) constraintWidget4).m41014h() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget5 = ay.get(i6);
                if (constraintWidget5 instanceof Guideline) {
                    Guideline fVar4 = (Guideline) constraintWidget5;
                    if (fVar4.m40791f() == 0) {
                        m40977a(fVar4, bVar);
                    }
                }
            }
        }
        m40977a((ConstraintWidget) dVar, bVar);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget6 = ay.get(i7);
                if (constraintWidget6 instanceof Barrier) {
                    Barrier aVar2 = (Barrier) constraintWidget6;
                    if (aVar2.m41014h() == 1) {
                        m40971a(aVar2, bVar, 1, as);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget7 = ay.get(i8);
            if (constraintWidget7.m41034t() && m40978a(constraintWidget7)) {
                ConstraintWidgetContainer.m40898a(constraintWidget7, bVar, f3169c, BasicMeasure.C0396a.f3120a);
                m40974a(constraintWidget7, bVar, as);
                m40977a(constraintWidget7, bVar);
            }
        }
    }

    /* renamed from: a */
    private static void m40971a(Barrier aVar, BasicMeasure.AbstractC0397b bVar, int i, boolean z) {
        if (!aVar.m41013i()) {
            return;
        }
        if (i == 0) {
            m40974a(aVar, bVar, z);
        } else {
            m40977a(aVar, bVar);
        }
    }

    /* renamed from: a */
    private static void m40974a(ConstraintWidget constraintWidget, BasicMeasure.AbstractC0397b bVar, boolean z) {
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.m41034t() && m40978a(constraintWidget)) {
            ConstraintWidgetContainer.m40898a(constraintWidget, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
        }
        ConstraintAnchor a = constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor a2 = constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT);
        int d = a.m41163d();
        int d2 = a2.m41163d();
        if (a.m41179a() != null && a.m41161f()) {
            Iterator<ConstraintAnchor> it = a.m41179a().iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget2 = next.f2967a;
                boolean a3 = m40978a(constraintWidget2);
                if (constraintWidget2.m41034t() && a3) {
                    ConstraintWidgetContainer.m40898a(constraintWidget2, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
                }
                if (constraintWidget2.m41090aj() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a3) {
                    if (!constraintWidget2.m41034t()) {
                        if (next == constraintWidget2.f3021T && constraintWidget2.f3023V.f2969c == null) {
                            int j = constraintWidget2.f3021T.m41157j() + d;
                            constraintWidget2.m41121a(j, constraintWidget2.m41142I() + j);
                            m40974a(constraintWidget2, bVar, z);
                        } else if (next == constraintWidget2.f3023V && constraintWidget2.f3021T.f2969c == null) {
                            int j2 = d - constraintWidget2.f3023V.m41157j();
                            constraintWidget2.m41121a(j2 - constraintWidget2.m41142I(), j2);
                            m40974a(constraintWidget2, bVar, z);
                        } else if (next == constraintWidget2.f3021T && constraintWidget2.f3023V.f2969c != null && constraintWidget2.f3023V.f2969c.m41161f() && !constraintWidget2.m41088al()) {
                            m40972a(bVar, constraintWidget2, z);
                        }
                    }
                } else if (constraintWidget2.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.f3012K >= 0 && constraintWidget2.f3011J >= 0 && (constraintWidget2.m41146E() == 8 || (constraintWidget2.f3008G == 0 && constraintWidget2.m41097ac() == 0.0f))) {
                    if (!constraintWidget2.m41088al() && !constraintWidget2.m41048m()) {
                        if (((next == constraintWidget2.f3021T && constraintWidget2.f3023V.f2969c != null && constraintWidget2.f3023V.f2969c.m41161f()) || (next == constraintWidget2.f3023V && constraintWidget2.f3021T.f2969c != null && constraintWidget2.f3021T.f2969c.m41161f())) && !constraintWidget2.m41088al()) {
                            m40975a(constraintWidget, bVar, constraintWidget2, z);
                        }
                    }
                }
            }
        }
        if (!(constraintWidget instanceof Guideline) && a2.m41179a() != null && a2.m41161f()) {
            Iterator<ConstraintAnchor> it2 = a2.m41179a().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor next2 = it2.next();
                ConstraintWidget constraintWidget3 = next2.f2967a;
                boolean a4 = m40978a(constraintWidget3);
                if (constraintWidget3.m41034t() && a4) {
                    ConstraintWidgetContainer.m40898a(constraintWidget3, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
                }
                boolean z2 = (next2 == constraintWidget3.f3021T && constraintWidget3.f3023V.f2969c != null && constraintWidget3.f3023V.f2969c.m41161f()) || (next2 == constraintWidget3.f3023V && constraintWidget3.f3021T.f2969c != null && constraintWidget3.f3021T.f2969c.m41161f());
                if (constraintWidget3.m41090aj() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a4) {
                    if (!constraintWidget3.m41034t()) {
                        if (next2 == constraintWidget3.f3021T && constraintWidget3.f3023V.f2969c == null) {
                            int j3 = constraintWidget3.f3021T.m41157j() + d2;
                            constraintWidget3.m41121a(j3, constraintWidget3.m41142I() + j3);
                            m40974a(constraintWidget3, bVar, z);
                        } else if (next2 == constraintWidget3.f3023V && constraintWidget3.f3021T.f2969c == null) {
                            int j4 = d2 - constraintWidget3.f3023V.m41157j();
                            constraintWidget3.m41121a(j4 - constraintWidget3.m41142I(), j4);
                            m40974a(constraintWidget3, bVar, z);
                        } else if (z2 && !constraintWidget3.m41088al()) {
                            m40972a(bVar, constraintWidget3, z);
                        }
                    }
                } else if (constraintWidget3.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget3.f3012K >= 0 && constraintWidget3.f3011J >= 0 && (constraintWidget3.m41146E() == 8 || (constraintWidget3.f3008G == 0 && constraintWidget3.m41097ac() == 0.0f))) {
                    if (!constraintWidget3.m41088al() && !constraintWidget3.m41048m() && z2 && !constraintWidget3.m41088al()) {
                        m40975a(constraintWidget, bVar, constraintWidget3, z);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static void m40977a(ConstraintWidget constraintWidget, BasicMeasure.AbstractC0397b bVar) {
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.m41034t() && m40978a(constraintWidget)) {
            ConstraintWidgetContainer.m40898a(constraintWidget, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
        }
        ConstraintAnchor a = constraintWidget.mo40804a(ConstraintAnchor.Type.TOP);
        ConstraintAnchor a2 = constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM);
        int d = a.m41163d();
        int d2 = a2.m41163d();
        if (a.m41179a() != null && a.m41161f()) {
            Iterator<ConstraintAnchor> it = a.m41179a().iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget2 = next.f2967a;
                boolean a3 = m40978a(constraintWidget2);
                if (constraintWidget2.m41034t() && a3) {
                    ConstraintWidgetContainer.m40898a(constraintWidget2, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
                }
                if (constraintWidget2.m41089ak() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a3) {
                    if (!constraintWidget2.m41034t()) {
                        if (next == constraintWidget2.f3022U && constraintWidget2.f3024W.f2969c == null) {
                            int j = constraintWidget2.f3022U.m41157j() + d;
                            constraintWidget2.m41081b(j, constraintWidget2.m41139L() + j);
                            m40977a(constraintWidget2, bVar);
                        } else if (next == constraintWidget2.f3024W && constraintWidget2.f3024W.f2969c == null) {
                            int j2 = d - constraintWidget2.f3024W.m41157j();
                            constraintWidget2.m41081b(j2 - constraintWidget2.m41139L(), j2);
                            m40977a(constraintWidget2, bVar);
                        } else if (next == constraintWidget2.f3022U && constraintWidget2.f3024W.f2969c != null && constraintWidget2.f3024W.f2969c.m41161f()) {
                            m40973a(bVar, constraintWidget2);
                        }
                    }
                } else if (constraintWidget2.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.f3015N >= 0 && constraintWidget2.f3014M >= 0 && (constraintWidget2.m41146E() == 8 || (constraintWidget2.f3009H == 0 && constraintWidget2.m41097ac() == 0.0f))) {
                    if (!constraintWidget2.m41086an() && !constraintWidget2.m41048m()) {
                        if (((next == constraintWidget2.f3022U && constraintWidget2.f3024W.f2969c != null && constraintWidget2.f3024W.f2969c.m41161f()) || (next == constraintWidget2.f3024W && constraintWidget2.f3022U.f2969c != null && constraintWidget2.f3022U.f2969c.m41161f())) && !constraintWidget2.m41086an()) {
                            m40976a(constraintWidget, bVar, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (!(constraintWidget instanceof Guideline)) {
            if (a2.m41179a() != null && a2.m41161f()) {
                Iterator<ConstraintAnchor> it2 = a2.m41179a().iterator();
                while (it2.hasNext()) {
                    ConstraintAnchor next2 = it2.next();
                    ConstraintWidget constraintWidget3 = next2.f2967a;
                    boolean a4 = m40978a(constraintWidget3);
                    if (constraintWidget3.m41034t() && a4) {
                        ConstraintWidgetContainer.m40898a(constraintWidget3, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
                    }
                    boolean z = (next2 == constraintWidget3.f3022U && constraintWidget3.f3024W.f2969c != null && constraintWidget3.f3024W.f2969c.m41161f()) || (next2 == constraintWidget3.f3024W && constraintWidget3.f3022U.f2969c != null && constraintWidget3.f3022U.f2969c.m41161f());
                    if (constraintWidget3.m41089ak() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a4) {
                        if (!constraintWidget3.m41034t()) {
                            if (next2 == constraintWidget3.f3022U && constraintWidget3.f3024W.f2969c == null) {
                                int j3 = constraintWidget3.f3022U.m41157j() + d2;
                                constraintWidget3.m41081b(j3, constraintWidget3.m41139L() + j3);
                                m40977a(constraintWidget3, bVar);
                            } else if (next2 == constraintWidget3.f3024W && constraintWidget3.f3022U.f2969c == null) {
                                int j4 = d2 - constraintWidget3.f3024W.m41157j();
                                constraintWidget3.m41081b(j4 - constraintWidget3.m41139L(), j4);
                                m40977a(constraintWidget3, bVar);
                            } else if (z && !constraintWidget3.m41086an()) {
                                m40973a(bVar, constraintWidget3);
                            }
                        }
                    } else if (constraintWidget3.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget3.f3015N >= 0 && constraintWidget3.f3014M >= 0 && (constraintWidget3.m41146E() == 8 || (constraintWidget3.f3009H == 0 && constraintWidget3.m41097ac() == 0.0f))) {
                        if (!constraintWidget3.m41086an() && !constraintWidget3.m41048m() && z && !constraintWidget3.m41086an()) {
                            m40976a(constraintWidget, bVar, constraintWidget3);
                        }
                    }
                }
            }
            ConstraintAnchor a5 = constraintWidget.mo40804a(ConstraintAnchor.Type.BASELINE);
            if (a5.m41179a() != null && a5.m41161f()) {
                int d3 = a5.m41163d();
                Iterator<ConstraintAnchor> it3 = a5.m41179a().iterator();
                while (it3.hasNext()) {
                    ConstraintAnchor next3 = it3.next();
                    ConstraintWidget constraintWidget4 = next3.f2967a;
                    boolean a6 = m40978a(constraintWidget4);
                    if (constraintWidget4.m41034t() && a6) {
                        ConstraintWidgetContainer.m40898a(constraintWidget4, bVar, new BasicMeasure.C0396a(), BasicMeasure.C0396a.f3120a);
                    }
                    if (constraintWidget4.m41089ak() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a6) {
                        if (!constraintWidget4.m41034t() && next3 == constraintWidget4.f3025X) {
                            constraintWidget4.m41064f(d3);
                            m40977a(constraintWidget4, bVar);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static void m40972a(BasicMeasure.AbstractC0397b bVar, ConstraintWidget constraintWidget, boolean z) {
        float W = constraintWidget.m41128W();
        int d = constraintWidget.f3021T.f2969c.m41163d();
        int d2 = constraintWidget.f3023V.f2969c.m41163d();
        d = constraintWidget.f3021T.m41157j() + d;
        d2 -= constraintWidget.f3023V.m41157j();
        if (d == d2) {
            W = 0.5f;
        }
        int I = constraintWidget.m41142I();
        int i = (d2 - d) - I;
        if (d > d2) {
            i = (d - d2) - I;
        }
        int i2 = ((int) ((W * i) + 0.5f)) + d;
        int i3 = i2 + I;
        if (d > d2) {
            i3 = i2 - I;
        }
        constraintWidget.m41121a(i2, i3);
        m40974a(constraintWidget, bVar, z);
    }

    /* renamed from: a */
    private static void m40973a(BasicMeasure.AbstractC0397b bVar, ConstraintWidget constraintWidget) {
        float X = constraintWidget.m41127X();
        int d = constraintWidget.f3022U.f2969c.m41163d();
        int d2 = constraintWidget.f3024W.f2969c.m41163d();
        d = constraintWidget.f3022U.m41157j() + d;
        d2 -= constraintWidget.f3024W.m41157j();
        if (d == d2) {
            X = 0.5f;
        }
        int L = constraintWidget.m41139L();
        int i = (d2 - d) - L;
        if (d > d2) {
            i = (d - d2) - L;
        }
        int i2 = (int) ((X * i) + 0.5f);
        int i3 = d + i2;
        int i4 = i3 + L;
        if (d > d2) {
            i3 = d - i2;
            i4 = i3 - L;
        }
        constraintWidget.m41081b(i3, i4);
        m40977a(constraintWidget, bVar);
    }

    /* renamed from: a */
    private static void m40975a(ConstraintWidget constraintWidget, BasicMeasure.AbstractC0397b bVar, ConstraintWidget constraintWidget2, boolean z) {
        int i;
        float W = constraintWidget2.m41128W();
        int d = constraintWidget2.f3021T.f2969c.m41163d() + constraintWidget2.f3021T.m41157j();
        int d2 = constraintWidget2.f3023V.f2969c.m41163d() - constraintWidget2.f3023V.m41157j();
        if (d2 >= d) {
            int I = constraintWidget2.m41142I();
            if (constraintWidget2.m41146E() != 8) {
                if (constraintWidget2.f3008G == 2) {
                    if (constraintWidget instanceof ConstraintWidgetContainer) {
                        i = constraintWidget.m41142I();
                    } else {
                        i = constraintWidget.m41150A().m41142I();
                    }
                    I = (int) (constraintWidget2.m41128W() * 0.5f * i);
                } else if (constraintWidget2.f3008G == 0) {
                    I = d2 - d;
                }
                I = Math.max(constraintWidget2.f3011J, I);
                if (constraintWidget2.f3012K > 0) {
                    I = Math.min(constraintWidget2.f3012K, I);
                }
            }
            int i2 = d + ((int) ((W * ((d2 - d) - I)) + 0.5f));
            constraintWidget2.m41121a(i2, I + i2);
            m40974a(constraintWidget2, bVar, z);
        }
    }

    /* renamed from: a */
    private static void m40976a(ConstraintWidget constraintWidget, BasicMeasure.AbstractC0397b bVar, ConstraintWidget constraintWidget2) {
        int i;
        float X = constraintWidget2.m41127X();
        int d = constraintWidget2.f3022U.f2969c.m41163d() + constraintWidget2.f3022U.m41157j();
        int d2 = constraintWidget2.f3024W.f2969c.m41163d() - constraintWidget2.f3024W.m41157j();
        if (d2 >= d) {
            int L = constraintWidget2.m41139L();
            if (constraintWidget2.m41146E() != 8) {
                if (constraintWidget2.f3009H == 2) {
                    if (constraintWidget instanceof ConstraintWidgetContainer) {
                        i = constraintWidget.m41139L();
                    } else {
                        i = constraintWidget.m41150A().m41139L();
                    }
                    L = (int) (X * 0.5f * i);
                } else if (constraintWidget2.f3009H == 0) {
                    L = d2 - d;
                }
                L = Math.max(constraintWidget2.f3014M, L);
                if (constraintWidget2.f3015N > 0) {
                    L = Math.min(constraintWidget2.f3015N, L);
                }
            }
            int i2 = d + ((int) ((X * ((d2 - d) - L)) + 0.5f));
            constraintWidget2.m41081b(i2, L + i2);
            m40977a(constraintWidget2, bVar);
        }
    }

    /* renamed from: a */
    private static boolean m40978a(ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour aj = constraintWidget.m41090aj();
        ConstraintWidget.DimensionBehaviour ak = constraintWidget.m41089ak();
        ConstraintWidgetContainer dVar = constraintWidget.m41150A() != null ? (ConstraintWidgetContainer) constraintWidget.m41150A() : null;
        if (dVar != null) {
            dVar.m41090aj();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            dVar.m41089ak();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        boolean z = aj == ConstraintWidget.DimensionBehaviour.FIXED || aj == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (aj == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3008G == 0 && constraintWidget.f3061ao == 0.0f && constraintWidget.m41061g(0)) || constraintWidget.mo40794d();
        boolean z2 = ak == ConstraintWidget.DimensionBehaviour.FIXED || ak == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (ak == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3009H == 0 && constraintWidget.f3061ao == 0.0f && constraintWidget.m41061g(1)) || constraintWidget.mo40793e();
        if (constraintWidget.f3061ao <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m40970a(ConstraintWidgetContainer dVar, LinearSystem eVar, int i, int i2, ChainHead cVar, boolean z, boolean z2, boolean z3) {
        int d;
        int d2;
        int d3;
        int i3;
        boolean z4;
        LinearSystem eVar2;
        ConstraintWidget constraintWidget;
        int i4;
        float f;
        int i5;
        if (z3) {
            return false;
        }
        if (i == 0) {
            if (!dVar.mo40794d()) {
                return false;
            }
        } else if (!dVar.mo40793e()) {
            return false;
        }
        boolean as = dVar.m40890as();
        ConstraintWidget a = cVar.m40915a();
        ConstraintWidget c = cVar.m40912c();
        ConstraintWidget b = cVar.m40913b();
        ConstraintWidget d4 = cVar.m40911d();
        ConstraintWidget e = cVar.m40910e();
        ConstraintAnchor constraintAnchor = a.f3055ag[i2];
        int i6 = i2 + 1;
        ConstraintAnchor constraintAnchor2 = c.f3055ag[i6];
        if (constraintAnchor.f2969c == null || constraintAnchor2.f2969c == null || !constraintAnchor.f2969c.m41161f() || !constraintAnchor2.f2969c.m41161f() || b == null || d4 == null || (d3 = (d2 = constraintAnchor2.f2969c.m41163d() - d4.f3055ag[i6].m41157j()) - (d = constraintAnchor.f2969c.m41163d() + b.f3055ag[i2].m41157j())) <= 0) {
            return false;
        }
        BasicMeasure.C0396a aVar = new BasicMeasure.C0396a();
        ConstraintWidget constraintWidget2 = a;
        boolean z5 = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            ConstraintWidget constraintWidget3 = null;
            if (!z5) {
                ConstraintAnchor constraintAnchor3 = constraintWidget2.f3055ag[i2];
                if (!m40978a(constraintWidget2) || constraintWidget2.f3057ak[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    return false;
                }
                if (constraintWidget2.m41034t()) {
                    ConstraintWidgetContainer.m40898a(constraintWidget2, dVar.m40871h(), aVar, BasicMeasure.C0396a.f3120a);
                }
                int j = i9 + constraintWidget2.f3055ag[i2].m41157j();
                if (i == 0) {
                    i5 = j + constraintWidget2.m41142I();
                } else {
                    i5 = j + constraintWidget2.m41139L();
                }
                i9 = i5 + constraintWidget2.f3055ag[i6].m41157j();
                i8++;
                if (constraintWidget2.m41146E() != 8) {
                    i7++;
                }
                ConstraintAnchor constraintAnchor4 = constraintWidget2.f3055ag[i6].f2969c;
                if (constraintAnchor4 != null) {
                    ConstraintWidget constraintWidget4 = constraintAnchor4.f2967a;
                    if (constraintWidget4.f3055ag[i2].f2969c != null && constraintWidget4.f3055ag[i2].f2969c.f2967a == constraintWidget2) {
                        constraintWidget3 = constraintWidget4;
                    }
                }
                if (constraintWidget3 != null) {
                    constraintWidget2 = constraintWidget3;
                } else {
                    z5 = true;
                }
                a = a;
            } else if (i7 == 0 || i7 != i8 || d3 < i9) {
                return false;
            } else {
                int i10 = d3 - i9;
                if (z) {
                    i10 /= i7 + 1;
                    i3 = 1;
                } else if (!z2) {
                    i3 = 1;
                } else if (i7 > 2) {
                    i3 = 1;
                    i10 = (i10 / i7) - 1;
                } else {
                    i3 = 1;
                }
                if (i7 == i3) {
                    if (i == 0) {
                        f = e.m41128W();
                    } else {
                        f = e.m41127X();
                    }
                    int i11 = (int) (d + 0.5f + (i10 * f));
                    if (i == 0) {
                        b.m41121a(i11, b.m41142I() + i11);
                    } else {
                        b.m41081b(i11, b.m41139L() + i11);
                    }
                    m40974a(b, dVar.m40871h(), as);
                    return true;
                } else if (z) {
                    int i12 = d + i10;
                    ConstraintWidget constraintWidget5 = a;
                    boolean z6 = false;
                    while (!z6) {
                        ConstraintAnchor constraintAnchor5 = constraintWidget5.f3055ag[i2];
                        if (constraintWidget5.m41146E() == 8) {
                            if (i == 0) {
                                constraintWidget5.m41121a(i12, i12);
                                m40974a(constraintWidget5, dVar.m40871h(), as);
                            } else {
                                constraintWidget5.m41081b(i12, i12);
                                m40977a(constraintWidget5, dVar.m40871h());
                            }
                            eVar2 = eVar;
                            z4 = false;
                        } else {
                            int j2 = i12 + constraintWidget5.f3055ag[i2].m41157j();
                            if (i == 0) {
                                constraintWidget5.m41121a(j2, constraintWidget5.m41142I() + j2);
                                m40974a(constraintWidget5, dVar.m40871h(), as);
                                i4 = j2 + constraintWidget5.m41142I();
                            } else {
                                constraintWidget5.m41081b(j2, constraintWidget5.m41139L() + j2);
                                m40977a(constraintWidget5, dVar.m40871h());
                                i4 = j2 + constraintWidget5.m41139L();
                            }
                            i12 = i4 + constraintWidget5.f3055ag[i6].m41157j() + i10;
                            eVar2 = eVar;
                            z4 = false;
                        }
                        constraintWidget5.mo40805a(eVar2, z4);
                        ConstraintAnchor constraintAnchor6 = constraintWidget5.f3055ag[i6].f2969c;
                        if (constraintAnchor6 != null) {
                            constraintWidget = constraintAnchor6.f2967a;
                            if (constraintWidget.f3055ag[i2].f2969c == null || constraintWidget.f3055ag[i2].f2969c.f2967a != constraintWidget5) {
                                constraintWidget = null;
                            }
                        } else {
                            constraintWidget = null;
                        }
                        if (constraintWidget != null) {
                            constraintWidget5 = constraintWidget;
                        } else {
                            z6 = true;
                        }
                    }
                    return true;
                } else if (!z2) {
                    return true;
                } else {
                    if (i7 != 2) {
                        return false;
                    }
                    if (i == 0) {
                        b.m41121a(d, b.m41142I() + d);
                        d4.m41121a(d2 - d4.m41142I(), d2);
                        m40974a(b, dVar.m40871h(), as);
                        m40974a(d4, dVar.m40871h(), as);
                        return true;
                    }
                    b.m41081b(d, b.m41139L() + d);
                    d4.m41081b(d2 - d4.m41139L(), d2);
                    m40977a(b, dVar.m40871h());
                    m40977a(d4, dVar.m40871h());
                    return true;
                }
            }
        }
    }
}
