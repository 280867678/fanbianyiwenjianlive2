package a.d.a.i;

import a.d.a.i.d;

/* compiled from: Optimizer.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a */
    public static boolean[] f816a = new boolean[3];

    public static void a(e eVar, a.d.a.e eVar2, d dVar) {
        if (eVar.C[0] != d.a.WRAP_CONTENT && dVar.C[0] == d.a.MATCH_PARENT) {
            int i = dVar.s.e;
            int h = eVar.h() - dVar.u.e;
            c cVar = dVar.s;
            cVar.i = eVar2.a(cVar);
            c cVar2 = dVar.u;
            cVar2.i = eVar2.a(cVar2);
            eVar2.a(dVar.s.i, i);
            eVar2.a(dVar.u.i, h);
            dVar.f811a = 2;
            dVar.a(i, h);
        }
        if (eVar.C[1] == d.a.WRAP_CONTENT || dVar.C[1] != d.a.MATCH_PARENT) {
            return;
        }
        int i2 = dVar.t.e;
        int c = eVar.c() - dVar.v.e;
        c cVar3 = dVar.t;
        cVar3.i = eVar2.a(cVar3);
        c cVar4 = dVar.v;
        cVar4.i = eVar2.a(cVar4);
        eVar2.a(dVar.t.i, i2);
        eVar2.a(dVar.v.i, c);
        if (dVar.Q > 0 || dVar.Y == 8) {
            c cVar5 = dVar.w;
            cVar5.i = eVar2.a(cVar5);
            eVar2.a(dVar.w.i, dVar.Q + i2);
        }
        dVar.f812b = 2;
        dVar.c(i2, c);
    }

    public static boolean a(d dVar, int i) {
        d.a[] aVarArr = dVar.C;
        if (aVarArr[i] != d.a.MATCH_CONSTRAINT) {
            return false;
        }
        char c = 1;
        if (dVar.G != 0.0f) {
            if (i != 0) {
                c = 0;
            }
            if (aVarArr[c] == d.a.MATCH_CONSTRAINT) {
            }
            return false;
        }
        if (i == 0) {
            if (dVar.e != 0 || dVar.h != 0 || dVar.i != 0) {
                return false;
            }
        } else if (dVar.f != 0 || dVar.k != 0 || dVar.l != 0) {
            return false;
        }
        return true;
    }

    public static void a(int i, d dVar) {
        dVar.o();
        j jVar = dVar.s.f806a;
        j jVar2 = dVar.t.f806a;
        j jVar3 = dVar.u.f806a;
        j jVar4 = dVar.v.f806a;
        boolean z = (i & 8) == 8;
        boolean z2 = dVar.C[0] == d.a.MATCH_CONSTRAINT && a(dVar, 0);
        if (jVar.h != 4 && jVar3.h != 4) {
            if (dVar.C[0] == d.a.FIXED || (z2 && dVar.Y == 8)) {
                if (dVar.s.d == null && dVar.u.d == null) {
                    jVar.h = 1;
                    jVar3.h = 1;
                    if (z) {
                        jVar3.a(jVar, 1, dVar.f());
                    } else {
                        int h = dVar.h();
                        jVar3.d = jVar;
                        jVar3.e = h;
                        jVar3.d.f817a.add(jVar3);
                    }
                } else if (dVar.s.d != null && dVar.u.d == null) {
                    jVar.h = 1;
                    jVar3.h = 1;
                    if (z) {
                        jVar3.a(jVar, 1, dVar.f());
                    } else {
                        int h2 = dVar.h();
                        jVar3.d = jVar;
                        jVar3.e = h2;
                        jVar3.d.f817a.add(jVar3);
                    }
                } else if (dVar.s.d == null && dVar.u.d != null) {
                    jVar.h = 1;
                    jVar3.h = 1;
                    jVar.d = jVar3;
                    jVar.e = -dVar.h();
                    jVar.d.f817a.add(jVar);
                    if (z) {
                        jVar.a(jVar3, -1, dVar.f());
                    } else {
                        jVar.d = jVar3;
                        jVar.e = -dVar.h();
                        jVar.d.f817a.add(jVar);
                    }
                } else if (dVar.s.d != null && dVar.u.d != null) {
                    jVar.h = 2;
                    jVar3.h = 2;
                    if (z) {
                        dVar.f().f817a.add(jVar);
                        dVar.f().f817a.add(jVar3);
                        k f = dVar.f();
                        jVar.i = jVar3;
                        jVar.l = f;
                        jVar.m = -1;
                        k f2 = dVar.f();
                        jVar3.i = jVar;
                        jVar3.l = f2;
                        jVar3.m = 1;
                    } else {
                        dVar.h();
                        jVar.i = jVar3;
                        dVar.h();
                        jVar3.i = jVar;
                    }
                }
            } else if (z2) {
                int h3 = dVar.h();
                jVar.h = 1;
                jVar3.h = 1;
                if (dVar.s.d == null && dVar.u.d == null) {
                    if (z) {
                        jVar3.a(jVar, 1, dVar.f());
                    } else {
                        jVar3.d = jVar;
                        jVar3.e = h3;
                        jVar3.d.f817a.add(jVar3);
                    }
                } else if (dVar.s.d == null || dVar.u.d != null) {
                    if (dVar.s.d != null || dVar.u.d == null) {
                        if (dVar.s.d != null && dVar.u.d != null) {
                            if (z) {
                                dVar.f().f817a.add(jVar);
                                dVar.f().f817a.add(jVar3);
                            }
                            if (dVar.G == 0.0f) {
                                jVar.h = 3;
                                jVar3.h = 3;
                                jVar.i = jVar3;
                                jVar3.i = jVar;
                            } else {
                                jVar.h = 2;
                                jVar3.h = 2;
                                jVar.i = jVar3;
                                jVar3.i = jVar;
                                dVar.f(h3);
                            }
                        }
                    } else if (z) {
                        jVar.a(jVar3, -1, dVar.f());
                    } else {
                        jVar.d = jVar3;
                        jVar.e = -h3;
                        jVar.d.f817a.add(jVar);
                    }
                } else if (z) {
                    jVar3.a(jVar, 1, dVar.f());
                } else {
                    jVar3.d = jVar;
                    jVar3.e = h3;
                    jVar3.d.f817a.add(jVar3);
                }
            }
        }
        boolean z3 = dVar.C[1] == d.a.MATCH_CONSTRAINT && a(dVar, 1);
        if (jVar2.h == 4 || jVar4.h == 4) {
            return;
        }
        if (dVar.C[1] != d.a.FIXED && (!z3 || dVar.Y != 8)) {
            if (!z3) {
                return;
            }
            int c = dVar.c();
            jVar2.h = 1;
            jVar4.h = 1;
            if (dVar.t.d == null && dVar.v.d == null) {
                if (z) {
                    jVar4.a(jVar2, 1, dVar.e());
                    return;
                }
                jVar4.d = jVar2;
                jVar4.e = c;
                jVar4.d.f817a.add(jVar4);
            } else if (dVar.t.d != null && dVar.v.d == null) {
                if (z) {
                    jVar4.a(jVar2, 1, dVar.e());
                    return;
                }
                jVar4.d = jVar2;
                jVar4.e = c;
                jVar4.d.f817a.add(jVar4);
            } else if (dVar.t.d == null && dVar.v.d != null) {
                if (z) {
                    jVar2.a(jVar4, -1, dVar.e());
                    return;
                }
                jVar2.d = jVar4;
                jVar2.e = -c;
                jVar2.d.f817a.add(jVar2);
            } else if (dVar.t.d == null || dVar.v.d == null) {
            } else {
                if (z) {
                    dVar.e().f817a.add(jVar2);
                    dVar.f().f817a.add(jVar4);
                }
                if (dVar.G == 0.0f) {
                    jVar2.h = 3;
                    jVar4.h = 3;
                    jVar2.i = jVar4;
                    jVar4.i = jVar2;
                    return;
                }
                jVar2.h = 2;
                jVar4.h = 2;
                jVar2.i = jVar4;
                jVar4.i = jVar2;
                dVar.e(c);
                int i2 = dVar.Q;
                if (i2 <= 0) {
                    return;
                }
                dVar.w.f806a.a(1, jVar2, i2);
            }
        } else if (dVar.t.d == null && dVar.v.d == null) {
            jVar2.h = 1;
            jVar4.h = 1;
            if (z) {
                jVar4.a(jVar2, 1, dVar.e());
            } else {
                int c2 = dVar.c();
                jVar4.d = jVar2;
                jVar4.e = c2;
                jVar4.d.f817a.add(jVar4);
            }
            c cVar = dVar.w;
            if (cVar.d == null) {
                return;
            }
            j jVar5 = cVar.f806a;
            jVar5.h = 1;
            jVar2.a(1, jVar5, -dVar.Q);
        } else if (dVar.t.d != null && dVar.v.d == null) {
            jVar2.h = 1;
            jVar4.h = 1;
            if (z) {
                jVar4.a(jVar2, 1, dVar.e());
            } else {
                int c3 = dVar.c();
                jVar4.d = jVar2;
                jVar4.e = c3;
                jVar4.d.f817a.add(jVar4);
            }
            int i3 = dVar.Q;
            if (i3 <= 0) {
                return;
            }
            dVar.w.f806a.a(1, jVar2, i3);
        } else if (dVar.t.d == null && dVar.v.d != null) {
            jVar2.h = 1;
            jVar4.h = 1;
            if (z) {
                jVar2.a(jVar4, -1, dVar.e());
            } else {
                jVar2.d = jVar4;
                jVar2.e = -dVar.c();
                jVar2.d.f817a.add(jVar2);
            }
            int i4 = dVar.Q;
            if (i4 <= 0) {
                return;
            }
            dVar.w.f806a.a(1, jVar2, i4);
        } else if (dVar.t.d == null || dVar.v.d == null) {
        } else {
            jVar2.h = 2;
            jVar4.h = 2;
            if (z) {
                k e = dVar.e();
                jVar2.i = jVar4;
                jVar2.l = e;
                jVar2.m = -1;
                k e2 = dVar.e();
                jVar4.i = jVar2;
                jVar4.l = e2;
                jVar4.m = 1;
                dVar.e().f817a.add(jVar2);
                dVar.f().f817a.add(jVar4);
            } else {
                dVar.c();
                jVar2.i = jVar4;
                dVar.c();
                jVar4.i = jVar2;
            }
            int i5 = dVar.Q;
            if (i5 <= 0) {
                return;
            }
            dVar.w.f806a.a(1, jVar2, i5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
        if (r7.e0 == 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0036, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0048, code lost:
        if (r7.f0 == 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(e eVar, a.d.a.e eVar2, int i, int i2, b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        j jVar;
        float b2;
        int c;
        float b3;
        d dVar;
        int c2;
        boolean z4;
        int c3;
        d dVar2 = bVar.f804a;
        d dVar3 = bVar.c;
        d dVar4 = bVar.f805b;
        d dVar5 = bVar.d;
        d dVar6 = bVar.e;
        float f = bVar.k;
        d dVar7 = bVar.f;
        d dVar8 = bVar.g;
        d.a aVar = eVar.C[i];
        d.a aVar2 = d.a.WRAP_CONTENT;
        if (i == 0) {
            z = dVar6.e0 == 0;
            z2 = dVar6.e0 == 1;
        } else {
            z = dVar6.f0 == 0;
            z2 = dVar6.f0 == 1;
        }
        d dVar9 = dVar2;
        int i3 = 0;
        boolean z5 = false;
        int i4 = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (true) {
            d dVar10 = null;
            if (!z5) {
                if (dVar9.Y != 8) {
                    i4++;
                    if (i == 0) {
                        c3 = dVar9.h();
                    } else {
                        c3 = dVar9.c();
                    }
                    f2 += c3;
                    if (dVar9 != dVar4) {
                        f2 += dVar9.A[i2].b();
                    }
                    if (dVar9 != dVar5) {
                        f2 += dVar9.A[i2 + 1].b();
                    }
                    f3 = f3 + dVar9.A[i2].b() + dVar9.A[i2 + 1].b();
                }
                c cVar = dVar9.A[i2];
                if (dVar9.Y != 8 && dVar9.C[i] == d.a.MATCH_CONSTRAINT) {
                    i3++;
                    if (i == 0) {
                        if (dVar9.e == 0) {
                            z4 = false;
                            if (dVar9.h != 0 || dVar9.i != 0) {
                                break;
                            }
                        } else {
                            return false;
                        }
                    } else {
                        z4 = false;
                        if (dVar9.f == 0) {
                            if (dVar9.k == 0) {
                                if (dVar9.l != 0) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            return false;
                        }
                    }
                    if (dVar9.G != 0.0f) {
                        break;
                    }
                }
                c cVar2 = dVar9.A[i2 + 1].d;
                if (cVar2 != null) {
                    d dVar11 = cVar2.f807b;
                    c[] cVarArr = dVar11.A;
                    if (cVarArr[i2].d != null && cVarArr[i2].d.f807b == dVar9) {
                        dVar10 = dVar11;
                    }
                }
                if (dVar10 != null) {
                    dVar9 = dVar10;
                } else {
                    z5 = true;
                }
            } else {
                j jVar2 = dVar2.A[i2].f806a;
                int i5 = i2 + 1;
                j jVar3 = dVar3.A[i5].f806a;
                j jVar4 = jVar2.d;
                if (jVar4 == null || (jVar = jVar3.d) == null || jVar4.f818b != 1 || jVar.f818b != 1) {
                    return false;
                }
                if (i3 > 0 && i3 != i4) {
                    return false;
                }
                if (z3 || z || z2) {
                    b2 = dVar4 != null ? dVar4.A[i2].b() : 0.0f;
                    if (dVar5 != null) {
                        b2 += dVar5.A[i5].b();
                    }
                } else {
                    b2 = 0.0f;
                }
                float f4 = jVar2.d.g;
                float f5 = jVar3.d.g;
                float f6 = (f4 < f5 ? f5 - f4 : f4 - f5) - f2;
                float f7 = -1.0f;
                if (i3 > 0 && i3 == i4) {
                    d dVar12 = dVar9.D;
                    if (dVar12 != null && dVar12.C[i] == d.a.WRAP_CONTENT) {
                        return false;
                    }
                    float f8 = (f6 + f2) - f3;
                    float f9 = f4;
                    d dVar13 = dVar2;
                    while (dVar13 != null) {
                        if (a.d.a.e.q == null) {
                            d dVar14 = dVar13.i0[i];
                            if (dVar14 != null || dVar13 == dVar3) {
                                float f10 = f8 / i3;
                                if (f > 0.0f) {
                                    float[] fArr = dVar13.g0;
                                    f10 = fArr[i] == -1.0f ? 0.0f : (fArr[i] * f8) / f;
                                }
                                if (dVar13.Y == 8) {
                                    f10 = 0.0f;
                                }
                                float b4 = f9 + dVar13.A[i2].b();
                                dVar13.A[i2].f806a.a(jVar2.f, b4);
                                float f11 = b4 + f10;
                                dVar13.A[i5].f806a.a(jVar2.f, f11);
                                dVar13.A[i2].f806a.a(eVar2);
                                dVar13.A[i5].f806a.a(eVar2);
                                f9 = f11 + dVar13.A[i5].b();
                            }
                            dVar13 = dVar14;
                        } else {
                            throw null;
                        }
                    }
                    return true;
                }
                if (f6 < 0.0f) {
                    z3 = true;
                    z = false;
                    z2 = false;
                }
                if (z3) {
                    float f12 = f6 - b2;
                    if (i == 0) {
                        dVar = dVar2;
                        f7 = dVar.V;
                    } else {
                        dVar = dVar2;
                        if (i == 1) {
                            f7 = dVar.W;
                        }
                    }
                    float f13 = (f12 * f7) + f4;
                    while (dVar != null) {
                        if (a.d.a.e.q == null) {
                            d dVar15 = dVar.i0[i];
                            if (dVar15 != null || dVar == dVar3) {
                                if (i == 0) {
                                    c2 = dVar.h();
                                } else {
                                    c2 = dVar.c();
                                }
                                float b5 = f13 + dVar.A[i2].b();
                                dVar.A[i2].f806a.a(jVar2.f, b5);
                                float f14 = b5 + c2;
                                dVar.A[i5].f806a.a(jVar2.f, f14);
                                dVar.A[i2].f806a.a(eVar2);
                                dVar.A[i5].f806a.a(eVar2);
                                f13 = f14 + dVar.A[i5].b();
                            }
                            dVar = dVar15;
                        } else {
                            throw null;
                        }
                    }
                    return true;
                }
                d dVar16 = dVar2;
                if (!z && !z2) {
                    return true;
                }
                if (z || z2) {
                    f6 -= b2;
                }
                float f15 = f6 / (i4 + 1);
                if (z2) {
                    f15 = f6 / (i4 > 1 ? i4 - 1 : 2.0f);
                }
                float f16 = dVar16.Y != 8 ? f4 + f15 : f4;
                if (z2 && i4 > 1) {
                    f16 = dVar4.A[i2].b() + f4;
                }
                if (z && dVar4 != null) {
                    f16 += dVar4.A[i2].b();
                }
                while (dVar16 != null) {
                    if (a.d.a.e.q == null) {
                        d dVar17 = dVar16.i0[i];
                        if (dVar17 != null || dVar16 == dVar3) {
                            if (i == 0) {
                                c = dVar16.h();
                            } else {
                                c = dVar16.c();
                            }
                            float f17 = c;
                            if (dVar16 != dVar4) {
                                f16 += dVar16.A[i2].b();
                            }
                            dVar16.A[i2].f806a.a(jVar2.f, f16);
                            dVar16.A[i5].f806a.a(jVar2.f, f16 + f17);
                            dVar16.A[i2].f806a.a(eVar2);
                            dVar16.A[i5].f806a.a(eVar2);
                            b3 = f17 + dVar16.A[i5].b() + f16;
                            if (dVar17 != null) {
                                if (dVar17.Y != 8) {
                                    b3 += f15;
                                }
                                dVar16 = dVar17;
                                f16 = b3;
                            }
                        } else {
                            b3 = f16;
                        }
                        dVar16 = dVar17;
                        f16 = b3;
                    } else {
                        throw null;
                    }
                }
                return true;
            }
        }
        return z4;
    }

    public static void a(d dVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        c[] cVarArr = dVar.A;
        cVarArr[i3].f806a.f = dVar.D.s.f806a;
        cVarArr[i3].f806a.g = i2;
        cVarArr[i3].f806a.f818b = 1;
        cVarArr[i4].f806a.f = cVarArr[i3].f806a;
        cVarArr[i4].f806a.g = dVar.c(i);
        dVar.A[i4].f806a.f818b = 1;
    }
}
