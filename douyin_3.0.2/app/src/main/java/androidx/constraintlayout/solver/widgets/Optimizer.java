package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: androidx.constraintlayout.solver.widgets.j */
/* loaded from: classes.dex */
public class Optimizer {

    /* renamed from: a */
    public static final int f2249a = 0;

    /* renamed from: b */
    public static final int f2250b = 1;

    /* renamed from: c */
    public static final int f2251c = 2;

    /* renamed from: d */
    public static final int f2252d = 4;

    /* renamed from: e */
    public static final int f2253e = 8;

    /* renamed from: f */
    public static final int f2254f = 16;

    /* renamed from: g */
    public static final int f2255g = 32;

    /* renamed from: h */
    public static final int f2256h = 7;

    /* renamed from: i */
    static boolean[] f2257i = new boolean[3];

    /* renamed from: j */
    static final int f2258j = 0;

    /* renamed from: k */
    static final int f2259k = 1;

    /* renamed from: l */
    static final int f2260l = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m36768a(ConstraintWidgetContainer fVar, LinearSystem eVar, ConstraintWidget constraintWidget) {
        if (fVar.f2110ad[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f2110ad[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.f2074M.f2023g;
            int M = fVar.m36997M() - constraintWidget.f2076O.f2023g;
            constraintWidget.f2074M.f2025i = eVar.m37091a(constraintWidget.f2074M);
            constraintWidget.f2076O.f2025i = eVar.m37091a(constraintWidget.f2076O);
            eVar.m37086b(constraintWidget.f2074M.f2025i, i);
            eVar.m37086b(constraintWidget.f2076O.f2025i, M);
            constraintWidget.f2136u = 2;
            constraintWidget.m36916g(i, M);
        }
        if (fVar.f2110ad[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f2110ad[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.f2075N.f2023g;
            int Q = fVar.m36993Q() - constraintWidget.f2077P.f2023g;
            constraintWidget.f2075N.f2025i = eVar.m37091a(constraintWidget.f2075N);
            constraintWidget.f2077P.f2025i = eVar.m37091a(constraintWidget.f2077P);
            eVar.m37086b(constraintWidget.f2075N.f2025i, i2);
            eVar.m37086b(constraintWidget.f2077P.f2025i, Q);
            if (constraintWidget.f2122ap > 0 || constraintWidget.m37005E() == 8) {
                constraintWidget.f2078Q.f2025i = eVar.m37091a(constraintWidget.f2078Q);
                eVar.m37086b(constraintWidget.f2078Q.f2025i, constraintWidget.f2122ap + i2);
            }
            constraintWidget.f2137v = 2;
            constraintWidget.m36914h(i2, Q);
        }
    }

    /* renamed from: a */
    private static boolean m36771a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget.f2110ad[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return false;
        }
        char c = 1;
        if (constraintWidget.f2114ah != 0.0f) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f2110ad;
            if (i != 0) {
                c = 0;
            }
            return dimensionBehaviourArr[c] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT ? false : false;
        }
        if (i == 0) {
            if (constraintWidget.f2140y != 0 || constraintWidget.f2063B != 0 || constraintWidget.f2064C != 0) {
                return false;
            }
        } else if (constraintWidget.f2141z != 0 || constraintWidget.f2066E != 0 || constraintWidget.f2067F != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m36772a(int i, ConstraintWidget constraintWidget) {
        constraintWidget.m36897t();
        ResolutionAnchor a = constraintWidget.f2074M.m37045a();
        ResolutionAnchor a2 = constraintWidget.f2075N.m37045a();
        ResolutionAnchor a3 = constraintWidget.f2076O.m37045a();
        ResolutionAnchor a4 = constraintWidget.f2077P.m37045a();
        boolean z = (i & 8) == 8;
        boolean z2 = constraintWidget.f2110ad[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && m36771a(constraintWidget, 0);
        if (!(a.f2277g == 4 || a3.f2277g == 4)) {
            if (constraintWidget.f2110ad[0] == ConstraintWidget.DimensionBehaviour.FIXED || (z2 && constraintWidget.m37005E() == 8)) {
                if (constraintWidget.f2074M.f2022f == null && constraintWidget.f2076O.f2022f == null) {
                    a.m36755b(1);
                    a3.m36755b(1);
                    if (z) {
                        a3.m36756a(a, 1, constraintWidget.m36893v());
                    } else {
                        a3.m36757a(a, constraintWidget.m36997M());
                    }
                } else if (constraintWidget.f2074M.f2022f != null && constraintWidget.f2076O.f2022f == null) {
                    a.m36755b(1);
                    a3.m36755b(1);
                    if (z) {
                        a3.m36756a(a, 1, constraintWidget.m36893v());
                    } else {
                        a3.m36757a(a, constraintWidget.m36997M());
                    }
                } else if (constraintWidget.f2074M.f2022f == null && constraintWidget.f2076O.f2022f != null) {
                    a.m36755b(1);
                    a3.m36755b(1);
                    a.m36757a(a3, -constraintWidget.m36997M());
                    if (z) {
                        a.m36756a(a3, -1, constraintWidget.m36893v());
                    } else {
                        a.m36757a(a3, -constraintWidget.m36997M());
                    }
                } else if (!(constraintWidget.f2074M.f2022f == null || constraintWidget.f2076O.f2022f == null)) {
                    a.m36755b(2);
                    a3.m36755b(2);
                    if (z) {
                        constraintWidget.m36893v().m36746a(a);
                        constraintWidget.m36893v().m36746a(a3);
                        a.m36753b(a3, -1, constraintWidget.m36893v());
                        a3.m36753b(a, 1, constraintWidget.m36893v());
                    } else {
                        a.m36754b(a3, -constraintWidget.m36997M());
                        a3.m36754b(a, constraintWidget.m36997M());
                    }
                }
            } else if (z2) {
                int M = constraintWidget.m36997M();
                a.m36755b(1);
                a3.m36755b(1);
                if (constraintWidget.f2074M.f2022f == null && constraintWidget.f2076O.f2022f == null) {
                    if (z) {
                        a3.m36756a(a, 1, constraintWidget.m36893v());
                    } else {
                        a3.m36757a(a, M);
                    }
                } else if (constraintWidget.f2074M.f2022f == null || constraintWidget.f2076O.f2022f != null) {
                    if (constraintWidget.f2074M.f2022f != null || constraintWidget.f2076O.f2022f == null) {
                        if (!(constraintWidget.f2074M.f2022f == null || constraintWidget.f2076O.f2022f == null)) {
                            if (z) {
                                constraintWidget.m36893v().m36746a(a);
                                constraintWidget.m36893v().m36746a(a3);
                            }
                            if (constraintWidget.f2114ah == 0.0f) {
                                a.m36755b(3);
                                a3.m36755b(3);
                                a.m36754b(a3, 0.0f);
                                a3.m36754b(a, 0.0f);
                            } else {
                                a.m36755b(2);
                                a3.m36755b(2);
                                a.m36754b(a3, -M);
                                a3.m36754b(a, M);
                                constraintWidget.m36899r(M);
                            }
                        }
                    } else if (z) {
                        a.m36756a(a3, -1, constraintWidget.m36893v());
                    } else {
                        a.m36757a(a3, -M);
                    }
                } else if (z) {
                    a3.m36756a(a, 1, constraintWidget.m36893v());
                } else {
                    a3.m36757a(a, M);
                }
            }
        }
        boolean z3 = constraintWidget.f2110ad[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && m36771a(constraintWidget, 1);
        if (a2.f2277g != 4 && a4.f2277g != 4) {
            if (constraintWidget.f2110ad[1] == ConstraintWidget.DimensionBehaviour.FIXED || (z3 && constraintWidget.m37005E() == 8)) {
                if (constraintWidget.f2075N.f2022f == null && constraintWidget.f2077P.f2022f == null) {
                    a2.m36755b(1);
                    a4.m36755b(1);
                    if (z) {
                        a4.m36756a(a2, 1, constraintWidget.m36891w());
                    } else {
                        a4.m36757a(a2, constraintWidget.m36993Q());
                    }
                    if (constraintWidget.f2078Q.f2022f != null) {
                        constraintWidget.f2078Q.m37045a().m36755b(1);
                        a2.m36760a(1, constraintWidget.f2078Q.m37045a(), -constraintWidget.f2122ap);
                    }
                } else if (constraintWidget.f2075N.f2022f != null && constraintWidget.f2077P.f2022f == null) {
                    a2.m36755b(1);
                    a4.m36755b(1);
                    if (z) {
                        a4.m36756a(a2, 1, constraintWidget.m36891w());
                    } else {
                        a4.m36757a(a2, constraintWidget.m36993Q());
                    }
                    if (constraintWidget.f2122ap > 0) {
                        constraintWidget.f2078Q.m37045a().m36760a(1, a2, constraintWidget.f2122ap);
                    }
                } else if (constraintWidget.f2075N.f2022f == null && constraintWidget.f2077P.f2022f != null) {
                    a2.m36755b(1);
                    a4.m36755b(1);
                    if (z) {
                        a2.m36756a(a4, -1, constraintWidget.m36891w());
                    } else {
                        a2.m36757a(a4, -constraintWidget.m36993Q());
                    }
                    if (constraintWidget.f2122ap > 0) {
                        constraintWidget.f2078Q.m37045a().m36760a(1, a2, constraintWidget.f2122ap);
                    }
                } else if (constraintWidget.f2075N.f2022f != null && constraintWidget.f2077P.f2022f != null) {
                    a2.m36755b(2);
                    a4.m36755b(2);
                    if (z) {
                        a2.m36753b(a4, -1, constraintWidget.m36891w());
                        a4.m36753b(a2, 1, constraintWidget.m36891w());
                        constraintWidget.m36891w().m36746a(a2);
                        constraintWidget.m36893v().m36746a(a4);
                    } else {
                        a2.m36754b(a4, -constraintWidget.m36993Q());
                        a4.m36754b(a2, constraintWidget.m36993Q());
                    }
                    if (constraintWidget.f2122ap > 0) {
                        constraintWidget.f2078Q.m37045a().m36760a(1, a2, constraintWidget.f2122ap);
                    }
                }
            } else if (z3) {
                int Q = constraintWidget.m36993Q();
                a2.m36755b(1);
                a4.m36755b(1);
                if (constraintWidget.f2075N.f2022f == null && constraintWidget.f2077P.f2022f == null) {
                    if (z) {
                        a4.m36756a(a2, 1, constraintWidget.m36891w());
                    } else {
                        a4.m36757a(a2, Q);
                    }
                } else if (constraintWidget.f2075N.f2022f == null || constraintWidget.f2077P.f2022f != null) {
                    if (constraintWidget.f2075N.f2022f != null || constraintWidget.f2077P.f2022f == null) {
                        if (constraintWidget.f2075N.f2022f != null && constraintWidget.f2077P.f2022f != null) {
                            if (z) {
                                constraintWidget.m36891w().m36746a(a2);
                                constraintWidget.m36893v().m36746a(a4);
                            }
                            if (constraintWidget.f2114ah == 0.0f) {
                                a2.m36755b(3);
                                a4.m36755b(3);
                                a2.m36754b(a4, 0.0f);
                                a4.m36754b(a2, 0.0f);
                                return;
                            }
                            a2.m36755b(2);
                            a4.m36755b(2);
                            a2.m36754b(a4, -Q);
                            a4.m36754b(a2, Q);
                            constraintWidget.m36898s(Q);
                            if (constraintWidget.f2122ap > 0) {
                                constraintWidget.f2078Q.m37045a().m36760a(1, a2, constraintWidget.f2122ap);
                            }
                        }
                    } else if (z) {
                        a2.m36756a(a4, -1, constraintWidget.m36891w());
                    } else {
                        a2.m36757a(a4, -Q);
                    }
                } else if (z) {
                    a4.m36756a(a2, 1, constraintWidget.m36891w());
                } else {
                    a4.m36757a(a2, Q);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m36769a(ConstraintWidgetContainer fVar, LinearSystem eVar, int i, int i2, ChainHead dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ConstraintWidget constraintWidget;
        boolean z4;
        ConstraintWidget constraintWidget2 = dVar.f2154a;
        ConstraintWidget constraintWidget3 = dVar.f2156c;
        ConstraintWidget constraintWidget4 = dVar.f2155b;
        ConstraintWidget constraintWidget5 = dVar.f2157d;
        ConstraintWidget constraintWidget6 = dVar.f2158e;
        float f4 = dVar.f2164k;
        ConstraintWidget constraintWidget7 = dVar.f2159f;
        ConstraintWidget constraintWidget8 = dVar.f2160g;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = fVar.f2110ad[i];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            z2 = constraintWidget6.f2091aI == 0;
            z = constraintWidget6.f2091aI == 1;
            z3 = constraintWidget6.f2091aI == 2;
        } else {
            z2 = constraintWidget6.f2092aJ == 0;
            z = constraintWidget6.f2092aJ == 1;
            z3 = constraintWidget6.f2092aJ == 2;
        }
        ConstraintWidget constraintWidget9 = constraintWidget2;
        int i3 = 0;
        boolean z5 = false;
        int i4 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (!z5) {
            if (constraintWidget9.m37005E() != 8) {
                i4++;
                if (i == 0) {
                    f5 += constraintWidget9.m36997M();
                } else {
                    f5 += constraintWidget9.m36993Q();
                }
                if (constraintWidget9 != constraintWidget4) {
                    f5 += constraintWidget9.f2082Z[i2].m37025e();
                }
                if (constraintWidget9 != constraintWidget5) {
                    f5 += constraintWidget9.f2082Z[i2 + 1].m37025e();
                }
                f6 = f6 + constraintWidget9.f2082Z[i2].m37025e() + constraintWidget9.f2082Z[i2 + 1].m37025e();
            }
            ConstraintAnchor constraintAnchor = constraintWidget9.f2082Z[i2];
            if (constraintWidget9.m37005E() != 8 && constraintWidget9.f2110ad[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                i3++;
                if (i != 0) {
                    z4 = false;
                    if (!(constraintWidget9.f2141z == 0 && constraintWidget9.f2066E == 0 && constraintWidget9.f2067F == 0)) {
                        return false;
                    }
                } else if (constraintWidget9.f2140y != 0) {
                    return false;
                } else {
                    z4 = false;
                    if (!(constraintWidget9.f2063B == 0 && constraintWidget9.f2064C == 0)) {
                        return false;
                    }
                }
                if (constraintWidget9.f2114ah != 0.0f) {
                    return z4;
                }
            }
            ConstraintAnchor constraintAnchor2 = constraintWidget9.f2082Z[i2 + 1].f2022f;
            if (constraintAnchor2 != null) {
                ConstraintWidget constraintWidget10 = constraintAnchor2.f2020d;
                constraintWidget = (constraintWidget10.f2082Z[i2].f2022f == null || constraintWidget10.f2082Z[i2].f2022f.f2020d != constraintWidget9) ? null : constraintWidget10;
            } else {
                constraintWidget = null;
            }
            if (constraintWidget != null) {
                constraintWidget9 = constraintWidget;
            } else {
                z5 = true;
            }
        }
        ResolutionAnchor a = constraintWidget2.f2082Z[i2].m37045a();
        int i5 = i2 + 1;
        ResolutionAnchor a2 = constraintWidget3.f2082Z[i5].m37045a();
        if (a.f2273c == null || a2.f2273c == null || a.f2273c.f2289r != 1 || a2.f2273c.f2289r != 1) {
            return false;
        }
        if (i3 > 0 && i3 != i4) {
            return false;
        }
        if (z3 || z2 || z) {
            f = constraintWidget4 != null ? constraintWidget4.f2082Z[i2].m37025e() : 0.0f;
            if (constraintWidget5 != null) {
                f += constraintWidget5.f2082Z[i5].m37025e();
            }
        } else {
            f = 0.0f;
        }
        float f7 = a.f2273c.f2276f;
        float f8 = a2.f2273c.f2276f;
        float f9 = f7 < f8 ? (f8 - f7) - f5 : (f7 - f8) - f5;
        if (i3 <= 0 || i3 != i4) {
            if (f9 < 0.0f) {
                z3 = true;
                z2 = false;
                z = false;
            }
            if (z3) {
                ConstraintWidget constraintWidget11 = constraintWidget2;
                float k = f7 + ((f9 - f) * constraintWidget11.m36910k(i));
                while (constraintWidget11 != null) {
                    if (LinearSystem.f1963h != null) {
                        LinearSystem.f1963h.f1983B--;
                        LinearSystem.f1963h.f2004s++;
                        LinearSystem.f1963h.f2010y++;
                    }
                    ConstraintWidget constraintWidget12 = constraintWidget11.f2097aO[i];
                    if (constraintWidget12 != null || constraintWidget11 == constraintWidget3) {
                        if (i == 0) {
                            f3 = constraintWidget11.m36997M();
                        } else {
                            f3 = constraintWidget11.m36993Q();
                        }
                        float e = k + constraintWidget11.f2082Z[i2].m37025e();
                        constraintWidget11.f2082Z[i2].m37045a().m36758a(a.f2275e, e);
                        float f10 = e + f3;
                        constraintWidget11.f2082Z[i5].m37045a().m36758a(a.f2275e, f10);
                        constraintWidget11.f2082Z[i2].m37045a().m36759a(eVar);
                        constraintWidget11.f2082Z[i5].m37045a().m36759a(eVar);
                        k = f10 + constraintWidget11.f2082Z[i5].m37025e();
                    }
                    constraintWidget11 = constraintWidget12;
                }
                return true;
            }
            ConstraintWidget constraintWidget13 = constraintWidget2;
            if (!z2 && !z) {
                return true;
            }
            if (z2) {
                f9 -= f;
            } else if (z) {
                f9 -= f;
            }
            float f11 = f9 / (i4 + 1);
            if (z) {
                f11 = i4 > 1 ? f9 / (i4 - 1) : f9 / 2.0f;
            }
            float f12 = constraintWidget13.m37005E() != 8 ? f7 + f11 : f7;
            if (z && i4 > 1) {
                f12 = constraintWidget4.f2082Z[i2].m37025e() + f7;
            }
            if (z2 && constraintWidget4 != null) {
                f12 += constraintWidget4.f2082Z[i2].m37025e();
            }
            while (constraintWidget13 != null) {
                if (LinearSystem.f1963h != null) {
                    LinearSystem.f1963h.f1983B--;
                    LinearSystem.f1963h.f2004s++;
                    LinearSystem.f1963h.f2010y++;
                }
                ConstraintWidget constraintWidget14 = constraintWidget13.f2097aO[i];
                if (constraintWidget14 != null || constraintWidget13 == constraintWidget3) {
                    if (i == 0) {
                        f2 = constraintWidget13.m36997M();
                    } else {
                        f2 = constraintWidget13.m36993Q();
                    }
                    if (constraintWidget13 != constraintWidget4) {
                        f12 += constraintWidget13.f2082Z[i2].m37025e();
                    }
                    constraintWidget13.f2082Z[i2].m37045a().m36758a(a.f2275e, f12);
                    constraintWidget13.f2082Z[i5].m37045a().m36758a(a.f2275e, f12 + f2);
                    constraintWidget13.f2082Z[i2].m37045a().m36759a(eVar);
                    constraintWidget13.f2082Z[i5].m37045a().m36759a(eVar);
                    f12 += f2 + constraintWidget13.f2082Z[i5].m37025e();
                    if (!(constraintWidget14 == null || constraintWidget14.m37005E() == 8)) {
                        f12 += f11;
                    }
                }
                constraintWidget13 = constraintWidget14;
            }
            return true;
        } else if (constraintWidget9.m37011B() != null && constraintWidget9.m37011B().f2110ad[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            return false;
        } else {
            float f13 = (f9 + f5) - f6;
            ConstraintWidget constraintWidget15 = constraintWidget2;
            while (constraintWidget15 != null) {
                if (LinearSystem.f1963h != null) {
                    LinearSystem.f1963h.f1983B--;
                    LinearSystem.f1963h.f2004s++;
                    LinearSystem.f1963h.f2010y++;
                }
                ConstraintWidget constraintWidget16 = constraintWidget15.f2097aO[i];
                if (constraintWidget16 != null || constraintWidget15 == constraintWidget3) {
                    float f14 = f13 / i3;
                    if (f4 > 0.0f) {
                        f14 = constraintWidget15.f2095aM[i] == -1.0f ? 0.0f : (constraintWidget15.f2095aM[i] * f13) / f4;
                    }
                    if (constraintWidget15.m37005E() == 8) {
                        f14 = 0.0f;
                    }
                    float e2 = f7 + constraintWidget15.f2082Z[i2].m37025e();
                    constraintWidget15.f2082Z[i2].m37045a().m36758a(a.f2275e, e2);
                    float f15 = e2 + f14;
                    constraintWidget15.f2082Z[i5].m37045a().m36758a(a.f2275e, f15);
                    constraintWidget15.f2082Z[i2].m37045a().m36759a(eVar);
                    constraintWidget15.f2082Z[i5].m37045a().m36759a(eVar);
                    f7 = f15 + constraintWidget15.f2082Z[i5].m37025e();
                }
                constraintWidget15 = constraintWidget16;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m36770a(ConstraintWidget constraintWidget, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        constraintWidget.f2082Z[i3].m37045a().f2275e = constraintWidget.m37011B().f2074M.m37045a();
        constraintWidget.f2082Z[i3].m37045a().f2276f = i2;
        constraintWidget.f2082Z[i3].m37045a().f2289r = 1;
        constraintWidget.f2082Z[i4].m37045a().f2275e = constraintWidget.f2082Z[i3].m37045a();
        constraintWidget.f2082Z[i4].m37045a().f2276f = constraintWidget.m36911j(i);
        constraintWidget.f2082Z[i4].m37045a().f2289r = 1;
    }
}
