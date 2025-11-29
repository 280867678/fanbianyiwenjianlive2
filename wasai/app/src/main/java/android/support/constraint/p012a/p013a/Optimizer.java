package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.p013a.ConstraintWidget;

/* renamed from: android.support.constraint.a.a.k */
/* loaded from: classes.dex */
public class Optimizer {

    /* renamed from: a */
    static boolean[] f432a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25945a(ConstraintWidgetContainer gVar, LinearSystem eVar, ConstraintWidget fVar) {
        if (gVar.f310C[0] != ConstraintWidget.EnumC0050a.WRAP_CONTENT && fVar.f310C[0] == ConstraintWidget.EnumC0050a.MATCH_PARENT) {
            int i = fVar.f372s.f282d;
            int p = gVar.m26005p() - fVar.f374u.f282d;
            fVar.f372s.f284f = eVar.m25876a(fVar.f372s);
            fVar.f374u.f284f = eVar.m25876a(fVar.f374u);
            eVar.m25881a(fVar.f372s.f284f, i);
            eVar.m25881a(fVar.f374u.f284f, p);
            fVar.f333a = 2;
            fVar.m26033c(i, p);
        }
        if (gVar.f310C[1] != ConstraintWidget.EnumC0050a.WRAP_CONTENT && fVar.f310C[1] == ConstraintWidget.EnumC0050a.MATCH_PARENT) {
            int i2 = fVar.f373t.f282d;
            int r = gVar.m26001r() - fVar.f375v.f282d;
            fVar.f373t.f284f = eVar.m25876a(fVar.f373t);
            fVar.f375v.f284f = eVar.m25876a(fVar.f375v);
            eVar.m25881a(fVar.f373t.f284f, i2);
            eVar.m25881a(fVar.f375v.f284f, r);
            if (fVar.f322O > 0 || fVar.m26013l() == 8) {
                fVar.f376w.f284f = eVar.m25876a(fVar.f376w);
                eVar.m25881a(fVar.f376w.f284f, fVar.f322O + i2);
            }
            fVar.f355b = 2;
            fVar.m26028d(i2, r);
        }
    }

    /* renamed from: a */
    private static boolean m25948a(ConstraintWidget fVar, int i) {
        if (fVar.f310C[i] != ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
            return false;
        }
        char c = 1;
        if (fVar.f314G != 0.0f) {
            ConstraintWidget.EnumC0050a[] aVarArr = fVar.f310C;
            if (i != 0) {
                c = 0;
            }
            return aVarArr[c] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT ? false : false;
        }
        if (i == 0) {
            if (fVar.f358e != 0 || fVar.f361h != 0 || fVar.f362i != 0) {
                return false;
            }
        } else if (fVar.f359f != 0 || fVar.f364k != 0 || fVar.f365l != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25949a(int i, ConstraintWidget fVar) {
        fVar.m26023g();
        ResolutionAnchor a = fVar.f372s.m26079a();
        ResolutionAnchor a2 = fVar.f373t.m26079a();
        ResolutionAnchor a3 = fVar.f374u.m26079a();
        ResolutionAnchor a4 = fVar.f375v.m26079a();
        boolean z = (i & 8) == 8;
        boolean z2 = fVar.f310C[0] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && m25948a(fVar, 0);
        if (!(a.f439g == 4 || a3.f439g == 4)) {
            if (fVar.f310C[0] == ConstraintWidget.EnumC0050a.FIXED || (z2 && fVar.m26013l() == 8)) {
                if (fVar.f372s.f281c == null && fVar.f374u.f281c == null) {
                    a.m25938b(1);
                    a3.m25938b(1);
                    if (z) {
                        a3.m25940a(a, 1, fVar.m26019i());
                    } else {
                        a3.m25941a(a, fVar.m26005p());
                    }
                } else if (fVar.f372s.f281c != null && fVar.f374u.f281c == null) {
                    a.m25938b(1);
                    a3.m25938b(1);
                    if (z) {
                        a3.m25940a(a, 1, fVar.m26019i());
                    } else {
                        a3.m25941a(a, fVar.m26005p());
                    }
                } else if (fVar.f372s.f281c == null && fVar.f374u.f281c != null) {
                    a.m25938b(1);
                    a3.m25938b(1);
                    a.m25941a(a3, -fVar.m26005p());
                    if (z) {
                        a.m25940a(a3, -1, fVar.m26019i());
                    } else {
                        a.m25941a(a3, -fVar.m26005p());
                    }
                } else if (!(fVar.f372s.f281c == null || fVar.f374u.f281c == null)) {
                    a.m25938b(2);
                    a3.m25938b(2);
                    if (z) {
                        fVar.m26019i().m25930a(a);
                        fVar.m26019i().m25930a(a3);
                        a.m25936b(a3, -1, fVar.m26019i());
                        a3.m25936b(a, 1, fVar.m26019i());
                    } else {
                        a.m25937b(a3, -fVar.m26005p());
                        a3.m25937b(a, fVar.m26005p());
                    }
                }
            } else if (z2) {
                int p = fVar.m26005p();
                a.m25938b(1);
                a3.m25938b(1);
                if (fVar.f372s.f281c == null && fVar.f374u.f281c == null) {
                    if (z) {
                        a3.m25940a(a, 1, fVar.m26019i());
                    } else {
                        a3.m25941a(a, p);
                    }
                } else if (fVar.f372s.f281c == null || fVar.f374u.f281c != null) {
                    if (fVar.f372s.f281c != null || fVar.f374u.f281c == null) {
                        if (!(fVar.f372s.f281c == null || fVar.f374u.f281c == null)) {
                            if (z) {
                                fVar.m26019i().m25930a(a);
                                fVar.m26019i().m25930a(a3);
                            }
                            if (fVar.f314G == 0.0f) {
                                a.m25938b(3);
                                a3.m25938b(3);
                                a.m25937b(a3, 0.0f);
                                a3.m25937b(a, 0.0f);
                            } else {
                                a.m25938b(2);
                                a3.m25938b(2);
                                a.m25937b(a3, -p);
                                a3.m25937b(a, p);
                                fVar.m26016j(p);
                            }
                        }
                    } else if (z) {
                        a.m25940a(a3, -1, fVar.m26019i());
                    } else {
                        a.m25941a(a3, -p);
                    }
                } else if (z) {
                    a3.m25940a(a, 1, fVar.m26019i());
                } else {
                    a3.m25941a(a, p);
                }
            }
        }
        boolean z3 = fVar.f310C[1] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && m25948a(fVar, 1);
        if (a2.f439g != 4 && a4.f439g != 4) {
            if (fVar.f310C[1] == ConstraintWidget.EnumC0050a.FIXED || (z3 && fVar.m26013l() == 8)) {
                if (fVar.f373t.f281c == null && fVar.f375v.f281c == null) {
                    a2.m25938b(1);
                    a4.m25938b(1);
                    if (z) {
                        a4.m25940a(a2, 1, fVar.m26017j());
                    } else {
                        a4.m25941a(a2, fVar.m26001r());
                    }
                    if (fVar.f376w.f281c != null) {
                        fVar.f376w.m26079a().m25938b(1);
                        a2.m25943a(1, fVar.f376w.m26079a(), -fVar.f322O);
                    }
                } else if (fVar.f373t.f281c != null && fVar.f375v.f281c == null) {
                    a2.m25938b(1);
                    a4.m25938b(1);
                    if (z) {
                        a4.m25940a(a2, 1, fVar.m26017j());
                    } else {
                        a4.m25941a(a2, fVar.m26001r());
                    }
                    if (fVar.f322O > 0) {
                        fVar.f376w.m26079a().m25943a(1, a2, fVar.f322O);
                    }
                } else if (fVar.f373t.f281c == null && fVar.f375v.f281c != null) {
                    a2.m25938b(1);
                    a4.m25938b(1);
                    if (z) {
                        a2.m25940a(a4, -1, fVar.m26017j());
                    } else {
                        a2.m25941a(a4, -fVar.m26001r());
                    }
                    if (fVar.f322O > 0) {
                        fVar.f376w.m26079a().m25943a(1, a2, fVar.f322O);
                    }
                } else if (fVar.f373t.f281c != null && fVar.f375v.f281c != null) {
                    a2.m25938b(2);
                    a4.m25938b(2);
                    if (z) {
                        a2.m25936b(a4, -1, fVar.m26017j());
                        a4.m25936b(a2, 1, fVar.m26017j());
                        fVar.m26017j().m25930a(a2);
                        fVar.m26019i().m25930a(a4);
                    } else {
                        a2.m25937b(a4, -fVar.m26001r());
                        a4.m25937b(a2, fVar.m26001r());
                    }
                    if (fVar.f322O > 0) {
                        fVar.f376w.m26079a().m25943a(1, a2, fVar.f322O);
                    }
                }
            } else if (z3) {
                int r = fVar.m26001r();
                a2.m25938b(1);
                a4.m25938b(1);
                if (fVar.f373t.f281c == null && fVar.f375v.f281c == null) {
                    if (z) {
                        a4.m25940a(a2, 1, fVar.m26017j());
                    } else {
                        a4.m25941a(a2, r);
                    }
                } else if (fVar.f373t.f281c == null || fVar.f375v.f281c != null) {
                    if (fVar.f373t.f281c != null || fVar.f375v.f281c == null) {
                        if (fVar.f373t.f281c != null && fVar.f375v.f281c != null) {
                            if (z) {
                                fVar.m26017j().m25930a(a2);
                                fVar.m26019i().m25930a(a4);
                            }
                            if (fVar.f314G == 0.0f) {
                                a2.m25938b(3);
                                a4.m25938b(3);
                                a2.m25937b(a4, 0.0f);
                                a4.m25937b(a2, 0.0f);
                                return;
                            }
                            a2.m25938b(2);
                            a4.m25938b(2);
                            a2.m25937b(a4, -r);
                            a4.m25937b(a2, r);
                            fVar.m26014k(r);
                            if (fVar.f322O > 0) {
                                fVar.f376w.m26079a().m25943a(1, a2, fVar.f322O);
                            }
                        }
                    } else if (z) {
                        a2.m25940a(a4, -1, fVar.m26017j());
                    } else {
                        a2.m25941a(a4, -r);
                    }
                } else if (z) {
                    a4.m25940a(a2, 1, fVar.m26017j());
                } else {
                    a4.m25941a(a2, r);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m25946a(ConstraintWidgetContainer gVar, LinearSystem eVar, int i, int i2, ChainHead dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ConstraintWidget fVar;
        boolean z4;
        ConstraintWidget fVar2 = dVar.f262a;
        ConstraintWidget fVar3 = dVar.f264c;
        ConstraintWidget fVar4 = dVar.f263b;
        ConstraintWidget fVar5 = dVar.f265d;
        ConstraintWidget fVar6 = dVar.f266e;
        float f4 = dVar.f272k;
        ConstraintWidget fVar7 = dVar.f267f;
        ConstraintWidget fVar8 = dVar.f268g;
        ConstraintWidget.EnumC0050a aVar = gVar.f310C[i];
        ConstraintWidget.EnumC0050a aVar2 = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
        if (i == 0) {
            z2 = fVar6.f332Z == 0;
            z = fVar6.f332Z == 1;
            z3 = fVar6.f332Z == 2;
        } else {
            z2 = fVar6.f334aa == 0;
            z = fVar6.f334aa == 1;
            z3 = fVar6.f334aa == 2;
        }
        ConstraintWidget fVar9 = fVar2;
        int i3 = 0;
        boolean z5 = false;
        int i4 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (!z5) {
            if (fVar9.m26013l() != 8) {
                i4++;
                if (i == 0) {
                    f5 += fVar9.m26005p();
                } else {
                    f5 += fVar9.m26001r();
                }
                if (fVar9 != fVar4) {
                    f5 += fVar9.f308A[i2].m26071e();
                }
                if (fVar9 != fVar5) {
                    f5 += fVar9.f308A[i2 + 1].m26071e();
                }
                f6 = f6 + fVar9.f308A[i2].m26071e() + fVar9.f308A[i2 + 1].m26071e();
            }
            ConstraintAnchor eVar2 = fVar9.f308A[i2];
            if (fVar9.m26013l() != 8 && fVar9.f310C[i] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
                i3++;
                if (i != 0) {
                    z4 = false;
                    if (!(fVar9.f359f == 0 && fVar9.f364k == 0 && fVar9.f365l == 0)) {
                        return false;
                    }
                } else if (fVar9.f358e != 0) {
                    return false;
                } else {
                    z4 = false;
                    if (!(fVar9.f361h == 0 && fVar9.f362i == 0)) {
                        return false;
                    }
                }
                if (fVar9.f314G != 0.0f) {
                    return z4;
                }
            }
            ConstraintAnchor eVar3 = fVar9.f308A[i2 + 1].f281c;
            if (eVar3 != null) {
                ConstraintWidget fVar10 = eVar3.f279a;
                fVar = (fVar10.f308A[i2].f281c == null || fVar10.f308A[i2].f281c.f279a != fVar9) ? null : fVar10;
            } else {
                fVar = null;
            }
            if (fVar != null) {
                fVar9 = fVar;
            } else {
                z5 = true;
            }
        }
        ResolutionAnchor a = fVar2.f308A[i2].m26079a();
        int i5 = i2 + 1;
        ResolutionAnchor a2 = fVar3.f308A[i5].m26079a();
        if (a.f435c == null || a2.f435c == null || a.f435c.f448i != 1 || a2.f435c.f448i != 1) {
            return false;
        }
        if (i3 > 0 && i3 != i4) {
            return false;
        }
        if (z3 || z2 || z) {
            f = fVar4 != null ? fVar4.f308A[i2].m26071e() : 0.0f;
            if (fVar5 != null) {
                f += fVar5.f308A[i5].m26071e();
            }
        } else {
            f = 0.0f;
        }
        float f7 = a.f435c.f438f;
        float f8 = a2.f435c.f438f;
        float f9 = f7 < f8 ? (f8 - f7) - f5 : (f7 - f8) - f5;
        if (i3 <= 0 || i3 != i4) {
            if (f9 < 0.0f) {
                z3 = true;
                z2 = false;
                z = false;
            }
            if (z3) {
                ConstraintWidget fVar11 = fVar2;
                float g = f7 + ((f9 - f) * fVar11.m26022g(i));
                while (fVar11 != null) {
                    if (LinearSystem.f468g != null) {
                        LinearSystem.f468g.f487B--;
                        LinearSystem.f468g.f508s++;
                        LinearSystem.f468g.f514y++;
                    }
                    ConstraintWidget fVar12 = fVar11.f339af[i];
                    if (fVar12 != null || fVar11 == fVar3) {
                        if (i == 0) {
                            f3 = fVar11.m26005p();
                        } else {
                            f3 = fVar11.m26001r();
                        }
                        float e = g + fVar11.f308A[i2].m26071e();
                        fVar11.f308A[i2].m26079a().m25942a(a.f437e, e);
                        float f10 = e + f3;
                        fVar11.f308A[i5].m26079a().m25942a(a.f437e, f10);
                        fVar11.f308A[i2].m26079a().m25939a(eVar);
                        fVar11.f308A[i5].m26079a().m25939a(eVar);
                        g = f10 + fVar11.f308A[i5].m26071e();
                    }
                    fVar11 = fVar12;
                }
                return true;
            }
            ConstraintWidget fVar13 = fVar2;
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
            float f12 = fVar13.m26013l() != 8 ? f7 + f11 : f7;
            if (z && i4 > 1) {
                f12 = fVar4.f308A[i2].m26071e() + f7;
            }
            if (z2 && fVar4 != null) {
                f12 += fVar4.f308A[i2].m26071e();
            }
            while (fVar13 != null) {
                if (LinearSystem.f468g != null) {
                    LinearSystem.f468g.f487B--;
                    LinearSystem.f468g.f508s++;
                    LinearSystem.f468g.f514y++;
                }
                ConstraintWidget fVar14 = fVar13.f339af[i];
                if (fVar14 != null || fVar13 == fVar3) {
                    if (i == 0) {
                        f2 = fVar13.m26005p();
                    } else {
                        f2 = fVar13.m26001r();
                    }
                    if (fVar13 != fVar4) {
                        f12 += fVar13.f308A[i2].m26071e();
                    }
                    fVar13.f308A[i2].m26079a().m25942a(a.f437e, f12);
                    fVar13.f308A[i5].m26079a().m25942a(a.f437e, f12 + f2);
                    fVar13.f308A[i2].m26079a().m25939a(eVar);
                    fVar13.f308A[i5].m26079a().m25939a(eVar);
                    f12 += f2 + fVar13.f308A[i5].m26071e();
                    if (!(fVar14 == null || fVar14.m26013l() == 8)) {
                        f12 += f11;
                    }
                }
                fVar13 = fVar14;
            }
            return true;
        } else if (fVar9.m26015k() != null && fVar9.m26015k().f310C[i] == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
            return false;
        } else {
            float f13 = (f9 + f5) - f6;
            ConstraintWidget fVar15 = fVar2;
            while (fVar15 != null) {
                if (LinearSystem.f468g != null) {
                    LinearSystem.f468g.f487B--;
                    LinearSystem.f468g.f508s++;
                    LinearSystem.f468g.f514y++;
                }
                ConstraintWidget fVar16 = fVar15.f339af[i];
                if (fVar16 != null || fVar15 == fVar3) {
                    float f14 = f13 / i3;
                    if (f4 > 0.0f) {
                        f14 = fVar15.f337ad[i] == -1.0f ? 0.0f : (fVar15.f337ad[i] * f13) / f4;
                    }
                    if (fVar15.m26013l() == 8) {
                        f14 = 0.0f;
                    }
                    float e2 = f7 + fVar15.f308A[i2].m26071e();
                    fVar15.f308A[i2].m26079a().m25942a(a.f437e, e2);
                    float f15 = e2 + f14;
                    fVar15.f308A[i5].m26079a().m25942a(a.f437e, f15);
                    fVar15.f308A[i2].m26079a().m25939a(eVar);
                    fVar15.f308A[i5].m26079a().m25939a(eVar);
                    f7 = f15 + fVar15.f308A[i5].m26071e();
                }
                fVar15 = fVar16;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25947a(ConstraintWidget fVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        fVar.f308A[i3].m26079a().f437e = fVar.m26015k().f372s.m26079a();
        fVar.f308A[i3].m26079a().f438f = i2;
        fVar.f308A[i3].m26079a().f448i = 1;
        fVar.f308A[i4].m26079a().f437e = fVar.f308A[i3].m26079a();
        fVar.f308A[i4].m26079a().f438f = fVar.m26024f(i);
        fVar.f308A[i4].m26079a().f448i = 1;
    }
}
