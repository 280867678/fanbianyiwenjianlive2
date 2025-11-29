package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.widgets.ConstraintWidget;

/* renamed from: android.support.constraint.solver.widgets.h */
/* loaded from: classes3.dex */
public class C0293h {

    /* renamed from: a */
    public static final int f911a = 0;

    /* renamed from: b */
    public static final int f912b = 1;

    /* renamed from: c */
    public static final int f913c = 2;

    /* renamed from: d */
    public static final int f914d = 4;

    /* renamed from: e */
    public static final int f915e = 8;

    /* renamed from: f */
    public static final int f916f = 16;

    /* renamed from: g */
    public static final int f917g = 3;

    /* renamed from: h */
    static boolean[] f918h = new boolean[3];

    /* renamed from: i */
    static final int f919i = 0;

    /* renamed from: j */
    static final int f920j = 1;

    /* renamed from: k */
    static final int f921k = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m71724a(C0289e eVar, C0275e eVar2, ConstraintWidget constraintWidget) {
        if (eVar.f791ac[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f791ac[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.f759L.f709g;
            int M = eVar.m71927M() - constraintWidget.f761N.f709g;
            constraintWidget.f759L.f711i = eVar2.m72017a(constraintWidget.f759L);
            constraintWidget.f761N.f711i = eVar2.m72017a(constraintWidget.f761N);
            eVar2.m72012b(constraintWidget.f759L.f711i, i);
            eVar2.m72012b(constraintWidget.f761N.f711i, M);
            constraintWidget.f816u = 2;
            constraintWidget.m71850f(i, M);
        }
        if (eVar.f791ac[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f791ac[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.f760M.f709g;
            int Q = eVar.m71923Q() - constraintWidget.f762O.f709g;
            constraintWidget.f760M.f711i = eVar2.m72017a(constraintWidget.f760M);
            constraintWidget.f762O.f711i = eVar2.m72017a(constraintWidget.f762O);
            eVar2.m72012b(constraintWidget.f760M.f711i, i2);
            eVar2.m72012b(constraintWidget.f762O.f711i, Q);
            if (constraintWidget.f801am > 0 || constraintWidget.m71935E() == 8) {
                constraintWidget.f763P.f711i = eVar2.m72017a(constraintWidget.f763P);
                eVar2.m72012b(constraintWidget.f763P.f711i, constraintWidget.f801am + i2);
            }
            constraintWidget.f817v = 2;
            constraintWidget.m71848g(i2, Q);
        }
    }

    /* renamed from: a */
    private static boolean m71726a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget.f791ac[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return false;
        }
        char c = 1;
        if (constraintWidget.f795ag != 0.0f) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f791ac;
            if (i != 0) {
                c = 0;
            }
            if (dimensionBehaviourArr[c] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            }
            return false;
        }
        if (i == 0) {
            if (constraintWidget.f820y != 0 || constraintWidget.f749B != 0 || constraintWidget.f750C != 0) {
                return false;
            }
        } else if (constraintWidget.f821z != 0 || constraintWidget.f752E != 0 || constraintWidget.f753F != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m71727a(int i, ConstraintWidget constraintWidget) {
        constraintWidget.m71831t();
        C0295j a = constraintWidget.f759L.m71971a();
        C0295j a2 = constraintWidget.f760M.m71971a();
        C0295j a3 = constraintWidget.f761N.m71971a();
        C0295j a4 = constraintWidget.f762O.m71971a();
        boolean z = (i & 8) == 8;
        boolean z2 = constraintWidget.f791ac[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && m71726a(constraintWidget, 0);
        if (!(a.f938g == 4 || a3.f938g == 4)) {
            if (constraintWidget.f791ac[0] == ConstraintWidget.DimensionBehaviour.FIXED || (z2 && constraintWidget.m71935E() == 8)) {
                if (constraintWidget.f759L.f708f == null && constraintWidget.f761N.f708f == null) {
                    a.m71711b(1);
                    a3.m71711b(1);
                    if (z) {
                        a3.m71712a(a, 1, constraintWidget.m71827v());
                    } else {
                        a3.m71713a(a, constraintWidget.m71927M());
                    }
                } else if (constraintWidget.f759L.f708f != null && constraintWidget.f761N.f708f == null) {
                    a.m71711b(1);
                    a3.m71711b(1);
                    if (z) {
                        a3.m71712a(a, 1, constraintWidget.m71827v());
                    } else {
                        a3.m71713a(a, constraintWidget.m71927M());
                    }
                } else if (constraintWidget.f759L.f708f == null && constraintWidget.f761N.f708f != null) {
                    a.m71711b(1);
                    a3.m71711b(1);
                    a.m71713a(a3, -constraintWidget.m71927M());
                    if (z) {
                        a.m71712a(a3, -1, constraintWidget.m71827v());
                    } else {
                        a.m71713a(a3, -constraintWidget.m71927M());
                    }
                } else if (!(constraintWidget.f759L.f708f == null || constraintWidget.f761N.f708f == null)) {
                    a.m71711b(2);
                    a3.m71711b(2);
                    if (z) {
                        constraintWidget.m71827v().m71702a(a);
                        constraintWidget.m71827v().m71702a(a3);
                        a.m71709b(a3, -1, constraintWidget.m71827v());
                        a3.m71709b(a, 1, constraintWidget.m71827v());
                    } else {
                        a.m71710b(a3, -constraintWidget.m71927M());
                        a3.m71710b(a, constraintWidget.m71927M());
                    }
                }
            } else if (z2) {
                int M = constraintWidget.m71927M();
                a.m71711b(1);
                a3.m71711b(1);
                if (constraintWidget.f759L.f708f == null && constraintWidget.f761N.f708f == null) {
                    if (z) {
                        a3.m71712a(a, 1, constraintWidget.m71827v());
                    } else {
                        a3.m71713a(a, M);
                    }
                } else if (constraintWidget.f759L.f708f == null || constraintWidget.f761N.f708f != null) {
                    if (constraintWidget.f759L.f708f != null || constraintWidget.f761N.f708f == null) {
                        if (!(constraintWidget.f759L.f708f == null || constraintWidget.f761N.f708f == null)) {
                            if (z) {
                                constraintWidget.m71827v().m71702a(a);
                                constraintWidget.m71827v().m71702a(a3);
                            }
                            if (constraintWidget.f795ag == 0.0f) {
                                a.m71711b(3);
                                a3.m71711b(3);
                                a.m71710b(a3, 0.0f);
                                a3.m71710b(a, 0.0f);
                            } else {
                                a.m71711b(2);
                                a3.m71711b(2);
                                a.m71710b(a3, -M);
                                a3.m71710b(a, M);
                                constraintWidget.m71837p(M);
                            }
                        }
                    } else if (z) {
                        a.m71712a(a3, -1, constraintWidget.m71827v());
                    } else {
                        a.m71713a(a3, -M);
                    }
                } else if (z) {
                    a3.m71712a(a, 1, constraintWidget.m71827v());
                } else {
                    a3.m71713a(a, M);
                }
            }
        }
        boolean z3 = constraintWidget.f791ac[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && m71726a(constraintWidget, 1);
        if (a2.f938g != 4 && a4.f938g != 4) {
            if (constraintWidget.f791ac[1] == ConstraintWidget.DimensionBehaviour.FIXED || (z3 && constraintWidget.m71935E() == 8)) {
                if (constraintWidget.f760M.f708f == null && constraintWidget.f762O.f708f == null) {
                    a2.m71711b(1);
                    a4.m71711b(1);
                    if (z) {
                        a4.m71712a(a2, 1, constraintWidget.m71825w());
                    } else {
                        a4.m71713a(a2, constraintWidget.m71923Q());
                    }
                    if (constraintWidget.f763P.f708f != null) {
                        constraintWidget.f763P.m71971a().m71711b(1);
                        a2.m71716a(1, constraintWidget.f763P.m71971a(), -constraintWidget.f801am);
                    }
                } else if (constraintWidget.f760M.f708f != null && constraintWidget.f762O.f708f == null) {
                    a2.m71711b(1);
                    a4.m71711b(1);
                    if (z) {
                        a4.m71712a(a2, 1, constraintWidget.m71825w());
                    } else {
                        a4.m71713a(a2, constraintWidget.m71923Q());
                    }
                    if (constraintWidget.f801am > 0) {
                        constraintWidget.f763P.m71971a().m71716a(1, a2, constraintWidget.f801am);
                    }
                } else if (constraintWidget.f760M.f708f == null && constraintWidget.f762O.f708f != null) {
                    a2.m71711b(1);
                    a4.m71711b(1);
                    if (z) {
                        a2.m71712a(a4, -1, constraintWidget.m71825w());
                    } else {
                        a2.m71713a(a4, -constraintWidget.m71923Q());
                    }
                    if (constraintWidget.f801am > 0) {
                        constraintWidget.f763P.m71971a().m71716a(1, a2, constraintWidget.f801am);
                    }
                } else if (constraintWidget.f760M.f708f != null && constraintWidget.f762O.f708f != null) {
                    a2.m71711b(2);
                    a4.m71711b(2);
                    if (z) {
                        a2.m71709b(a4, -1, constraintWidget.m71825w());
                        a4.m71709b(a2, 1, constraintWidget.m71825w());
                        constraintWidget.m71825w().m71702a(a2);
                        constraintWidget.m71827v().m71702a(a4);
                    } else {
                        a2.m71710b(a4, -constraintWidget.m71923Q());
                        a4.m71710b(a2, constraintWidget.m71923Q());
                    }
                    if (constraintWidget.f801am > 0) {
                        constraintWidget.f763P.m71971a().m71716a(1, a2, constraintWidget.f801am);
                    }
                }
            } else if (z3) {
                int Q = constraintWidget.m71923Q();
                a2.m71711b(1);
                a4.m71711b(1);
                if (constraintWidget.f760M.f708f == null && constraintWidget.f762O.f708f == null) {
                    if (z) {
                        a4.m71712a(a2, 1, constraintWidget.m71825w());
                    } else {
                        a4.m71713a(a2, Q);
                    }
                } else if (constraintWidget.f760M.f708f == null || constraintWidget.f762O.f708f != null) {
                    if (constraintWidget.f760M.f708f != null || constraintWidget.f762O.f708f == null) {
                        if (constraintWidget.f760M.f708f != null && constraintWidget.f762O.f708f != null) {
                            if (z) {
                                constraintWidget.m71825w().m71702a(a2);
                                constraintWidget.m71827v().m71702a(a4);
                            }
                            if (constraintWidget.f795ag == 0.0f) {
                                a2.m71711b(3);
                                a4.m71711b(3);
                                a2.m71710b(a4, 0.0f);
                                a4.m71710b(a2, 0.0f);
                                return;
                            }
                            a2.m71711b(2);
                            a4.m71711b(2);
                            a2.m71710b(a4, -Q);
                            a4.m71710b(a2, Q);
                            constraintWidget.m71835q(Q);
                            if (constraintWidget.f801am > 0) {
                                constraintWidget.f763P.m71971a().m71716a(1, a2, constraintWidget.f801am);
                            }
                        }
                    } else if (z) {
                        a2.m71712a(a4, -1, constraintWidget.m71825w());
                    } else {
                        a2.m71713a(a4, -Q);
                    }
                } else if (z) {
                    a4.m71712a(a2, 1, constraintWidget.m71825w());
                } else {
                    a4.m71713a(a2, Q);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r6.f771aC == 2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
        if (r6.f772aD == 2) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00eb  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m71725a(android.support.constraint.solver.widgets.C0289e r20, android.support.constraint.solver.C0275e r21, int r22, int r23, android.support.constraint.solver.widgets.C0285c r24) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.widgets.C0293h.m71725a(android.support.constraint.solver.widgets.e, android.support.constraint.solver.e, int, int, android.support.constraint.solver.widgets.c):boolean");
    }
}
