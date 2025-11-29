package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.a;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.m.b;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: Direct.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f527a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f528b = false;

    /* renamed from: c  reason: collision with root package name */
    private static b.a f529c = new b.a();

    public static void a(d dVar, b.AbstractC0010b bVar) {
        ConstraintWidget.DimensionBehaviour s = dVar.s();
        ConstraintWidget.DimensionBehaviour M = dVar.M();
        dVar.k0();
        ArrayList<ConstraintWidget> l0 = dVar.l0();
        int size = l0.size();
        for (int i = 0; i < size; i++) {
            l0.get(i).k0();
        }
        boolean z0 = dVar.z0();
        if (s == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.b(0, dVar.P());
        } else {
            dVar.m(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = l0.get(i2);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.n0() == 1) {
                    if (fVar.o0() != -1) {
                        fVar.z(fVar.o0());
                    } else if (fVar.q0() != -1 && dVar.a0()) {
                        fVar.z(dVar.P() - fVar.q0());
                    } else if (dVar.a0()) {
                        fVar.z((int) ((fVar.r0() * dVar.P()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((constraintWidget instanceof a) && ((a) constraintWidget).p0() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget2 = l0.get(i3);
                if (constraintWidget2 instanceof f) {
                    f fVar2 = (f) constraintWidget2;
                    if (fVar2.n0() == 1) {
                        a(fVar2, bVar, z0);
                    }
                }
            }
        }
        a(dVar, bVar, z0);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget3 = l0.get(i4);
                if (constraintWidget3 instanceof a) {
                    a aVar = (a) constraintWidget3;
                    if (aVar.p0() == 0) {
                        a(aVar, bVar, 0, z0);
                    }
                }
            }
        }
        if (M == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.c(0, dVar.o());
        } else {
            dVar.n(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget4 = l0.get(i5);
            if (constraintWidget4 instanceof f) {
                f fVar3 = (f) constraintWidget4;
                if (fVar3.n0() == 0) {
                    if (fVar3.o0() != -1) {
                        fVar3.z(fVar3.o0());
                    } else if (fVar3.q0() != -1 && dVar.b0()) {
                        fVar3.z(dVar.o() - fVar3.q0());
                    } else if (dVar.b0()) {
                        fVar3.z((int) ((fVar3.r0() * dVar.o()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((constraintWidget4 instanceof a) && ((a) constraintWidget4).p0() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget5 = l0.get(i6);
                if (constraintWidget5 instanceof f) {
                    f fVar4 = (f) constraintWidget5;
                    if (fVar4.n0() == 0) {
                        a(fVar4, bVar);
                    }
                }
            }
        }
        a((ConstraintWidget) dVar, bVar);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget6 = l0.get(i7);
                if (constraintWidget6 instanceof a) {
                    a aVar2 = (a) constraintWidget6;
                    if (aVar2.p0() == 1) {
                        a(aVar2, bVar, 1, z0);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget7 = l0.get(i8);
            if (constraintWidget7.Z() && a(constraintWidget7)) {
                d.a(constraintWidget7, bVar, f529c, b.a.k);
                a(constraintWidget7, bVar, z0);
                a(constraintWidget7, bVar);
            }
        }
    }

    private static void a(a aVar, b.AbstractC0010b bVar, int i, boolean z) {
        if (!aVar.l0()) {
            return;
        }
        if (i == 0) {
            a(aVar, bVar, z);
        } else {
            a(aVar, bVar);
        }
    }

    private static void a(ConstraintWidget constraintWidget, b.AbstractC0010b bVar, boolean z) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (!(constraintWidget instanceof d) && constraintWidget.Z() && a(constraintWidget)) {
            d.a(constraintWidget, bVar, new b.a(), b.a.k);
        }
        ConstraintAnchor a2 = constraintWidget.a(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor a3 = constraintWidget.a(ConstraintAnchor.Type.RIGHT);
        int b2 = a2.b();
        int b3 = a3.b();
        if (a2.a() != null && a2.k()) {
            Iterator<ConstraintAnchor> it = a2.a().iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget2 = next.f484d;
                boolean a4 = a(constraintWidget2);
                if (constraintWidget2.Z() && a4) {
                    d.a(constraintWidget2, bVar, new b.a(), b.a.k);
                }
                if (constraintWidget2.s() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a4) {
                    if (!constraintWidget2.Z()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.J;
                        if (next == constraintAnchor6 && constraintWidget2.L.f == null) {
                            int c2 = constraintAnchor6.c() + b2;
                            constraintWidget2.b(c2, constraintWidget2.P() + c2);
                            a(constraintWidget2, bVar, z);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.L;
                            if (next == constraintAnchor7 && constraintWidget2.J.f == null) {
                                int c3 = b2 - constraintAnchor7.c();
                                constraintWidget2.b(c3 - constraintWidget2.P(), c3);
                                a(constraintWidget2, bVar, z);
                            } else if (next == constraintWidget2.J && (constraintAnchor3 = constraintWidget2.L.f) != null && constraintAnchor3.k() && !constraintWidget2.V()) {
                                a(bVar, constraintWidget2, z);
                            }
                        }
                    }
                } else if (constraintWidget2.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.t >= 0 && constraintWidget2.s >= 0 && (constraintWidget2.O() == 8 || (constraintWidget2.p == 0 && constraintWidget2.l() == 0.0f))) {
                    if (!constraintWidget2.V() && !constraintWidget2.Y()) {
                        if (((next == constraintWidget2.J && (constraintAnchor5 = constraintWidget2.L.f) != null && constraintAnchor5.k()) || (next == constraintWidget2.L && (constraintAnchor4 = constraintWidget2.J.f) != null && constraintAnchor4.k())) && !constraintWidget2.V()) {
                            a(constraintWidget, bVar, constraintWidget2, z);
                        }
                    }
                }
            }
        }
        if (!(constraintWidget instanceof f) && a3.a() != null && a3.k()) {
            Iterator<ConstraintAnchor> it2 = a3.a().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor next2 = it2.next();
                ConstraintWidget constraintWidget3 = next2.f484d;
                boolean a5 = a(constraintWidget3);
                if (constraintWidget3.Z() && a5) {
                    d.a(constraintWidget3, bVar, new b.a(), b.a.k);
                }
                boolean z2 = (next2 == constraintWidget3.J && (constraintAnchor2 = constraintWidget3.L.f) != null && constraintAnchor2.k()) || (next2 == constraintWidget3.L && (constraintAnchor = constraintWidget3.J.f) != null && constraintAnchor.k());
                if (constraintWidget3.s() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a5) {
                    if (!constraintWidget3.Z()) {
                        ConstraintAnchor constraintAnchor8 = constraintWidget3.J;
                        if (next2 == constraintAnchor8 && constraintWidget3.L.f == null) {
                            int c4 = constraintAnchor8.c() + b3;
                            constraintWidget3.b(c4, constraintWidget3.P() + c4);
                            a(constraintWidget3, bVar, z);
                        } else {
                            ConstraintAnchor constraintAnchor9 = constraintWidget3.L;
                            if (next2 == constraintAnchor9 && constraintWidget3.J.f == null) {
                                int c5 = b3 - constraintAnchor9.c();
                                constraintWidget3.b(c5 - constraintWidget3.P(), c5);
                                a(constraintWidget3, bVar, z);
                            } else if (z2 && !constraintWidget3.V()) {
                                a(bVar, constraintWidget3, z);
                            }
                        }
                    }
                } else if (constraintWidget3.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget3.t >= 0 && constraintWidget3.s >= 0 && (constraintWidget3.O() == 8 || (constraintWidget3.p == 0 && constraintWidget3.l() == 0.0f))) {
                    if (!constraintWidget3.V() && !constraintWidget3.Y() && z2 && !constraintWidget3.V()) {
                        a(constraintWidget, bVar, constraintWidget3, z);
                    }
                }
            }
        }
    }

    private static void a(ConstraintWidget constraintWidget, b.AbstractC0010b bVar) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (!(constraintWidget instanceof d) && constraintWidget.Z() && a(constraintWidget)) {
            d.a(constraintWidget, bVar, new b.a(), b.a.k);
        }
        ConstraintAnchor a2 = constraintWidget.a(ConstraintAnchor.Type.TOP);
        ConstraintAnchor a3 = constraintWidget.a(ConstraintAnchor.Type.BOTTOM);
        int b2 = a2.b();
        int b3 = a3.b();
        if (a2.a() != null && a2.k()) {
            Iterator<ConstraintAnchor> it = a2.a().iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget2 = next.f484d;
                boolean a4 = a(constraintWidget2);
                if (constraintWidget2.Z() && a4) {
                    d.a(constraintWidget2, bVar, new b.a(), b.a.k);
                }
                if (constraintWidget2.M() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a4) {
                    if (!constraintWidget2.Z()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.K;
                        if (next == constraintAnchor6 && constraintWidget2.M.f == null) {
                            int c2 = constraintAnchor6.c() + b2;
                            constraintWidget2.c(c2, constraintWidget2.o() + c2);
                            a(constraintWidget2, bVar);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.M;
                            if (next == constraintAnchor7 && constraintAnchor7.f == null) {
                                int c3 = b2 - constraintAnchor7.c();
                                constraintWidget2.c(c3 - constraintWidget2.o(), c3);
                                a(constraintWidget2, bVar);
                            } else if (next == constraintWidget2.K && (constraintAnchor3 = constraintWidget2.M.f) != null && constraintAnchor3.k()) {
                                a(bVar, constraintWidget2);
                            }
                        }
                    }
                } else if (constraintWidget2.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.w >= 0 && constraintWidget2.v >= 0 && (constraintWidget2.O() == 8 || (constraintWidget2.q == 0 && constraintWidget2.l() == 0.0f))) {
                    if (!constraintWidget2.X() && !constraintWidget2.Y()) {
                        if (((next == constraintWidget2.K && (constraintAnchor5 = constraintWidget2.M.f) != null && constraintAnchor5.k()) || (next == constraintWidget2.M && (constraintAnchor4 = constraintWidget2.K.f) != null && constraintAnchor4.k())) && !constraintWidget2.X()) {
                            a(constraintWidget, bVar, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (!(constraintWidget instanceof f)) {
            if (a3.a() != null && a3.k()) {
                Iterator<ConstraintAnchor> it2 = a3.a().iterator();
                while (it2.hasNext()) {
                    ConstraintAnchor next2 = it2.next();
                    ConstraintWidget constraintWidget3 = next2.f484d;
                    boolean a5 = a(constraintWidget3);
                    if (constraintWidget3.Z() && a5) {
                        d.a(constraintWidget3, bVar, new b.a(), b.a.k);
                    }
                    boolean z = (next2 == constraintWidget3.K && (constraintAnchor2 = constraintWidget3.M.f) != null && constraintAnchor2.k()) || (next2 == constraintWidget3.M && (constraintAnchor = constraintWidget3.K.f) != null && constraintAnchor.k());
                    if (constraintWidget3.M() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a5) {
                        if (!constraintWidget3.Z()) {
                            ConstraintAnchor constraintAnchor8 = constraintWidget3.K;
                            if (next2 == constraintAnchor8 && constraintWidget3.M.f == null) {
                                int c4 = constraintAnchor8.c() + b3;
                                constraintWidget3.c(c4, constraintWidget3.o() + c4);
                                a(constraintWidget3, bVar);
                            } else {
                                ConstraintAnchor constraintAnchor9 = constraintWidget3.M;
                                if (next2 == constraintAnchor9 && constraintWidget3.K.f == null) {
                                    int c5 = b3 - constraintAnchor9.c();
                                    constraintWidget3.c(c5 - constraintWidget3.o(), c5);
                                    a(constraintWidget3, bVar);
                                } else if (z && !constraintWidget3.X()) {
                                    a(bVar, constraintWidget3);
                                }
                            }
                        }
                    } else if (constraintWidget3.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget3.w >= 0 && constraintWidget3.v >= 0 && (constraintWidget3.O() == 8 || (constraintWidget3.q == 0 && constraintWidget3.l() == 0.0f))) {
                        if (!constraintWidget3.X() && !constraintWidget3.Y() && z && !constraintWidget3.X()) {
                            a(constraintWidget, bVar, constraintWidget3);
                        }
                    }
                }
            }
            ConstraintAnchor a6 = constraintWidget.a(ConstraintAnchor.Type.BASELINE);
            if (a6.a() != null && a6.k()) {
                int b4 = a6.b();
                Iterator<ConstraintAnchor> it3 = a6.a().iterator();
                while (it3.hasNext()) {
                    ConstraintAnchor next3 = it3.next();
                    ConstraintWidget constraintWidget4 = next3.f484d;
                    boolean a7 = a(constraintWidget4);
                    if (constraintWidget4.Z() && a7) {
                        d.a(constraintWidget4, bVar, new b.a(), b.a.k);
                    }
                    if (constraintWidget4.M() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a7) {
                        if (!constraintWidget4.Z() && next3 == constraintWidget4.N) {
                            constraintWidget4.l(b4);
                            a(constraintWidget4, bVar);
                        }
                    }
                }
            }
        }
    }

    private static void a(b.AbstractC0010b bVar, ConstraintWidget constraintWidget, boolean z) {
        float p = constraintWidget.p();
        int b2 = constraintWidget.J.f.b();
        int b3 = constraintWidget.L.f.b();
        b2 = constraintWidget.J.c() + b2;
        b3 -= constraintWidget.L.c();
        if (b2 == b3) {
            p = 0.5f;
        }
        int P = constraintWidget.P();
        int i = (b3 - b2) - P;
        if (b2 > b3) {
            i = (b2 - b3) - P;
        }
        int i2 = ((int) ((p * i) + 0.5f)) + b2;
        int i3 = i2 + P;
        if (b2 > b3) {
            i3 = i2 - P;
        }
        constraintWidget.b(i2, i3);
        a(constraintWidget, bVar, z);
    }

    private static void a(b.AbstractC0010b bVar, ConstraintWidget constraintWidget) {
        float J = constraintWidget.J();
        int b2 = constraintWidget.K.f.b();
        int b3 = constraintWidget.M.f.b();
        b2 = constraintWidget.K.c() + b2;
        b3 -= constraintWidget.M.c();
        if (b2 == b3) {
            J = 0.5f;
        }
        int o = constraintWidget.o();
        int i = (b3 - b2) - o;
        if (b2 > b3) {
            i = (b2 - b3) - o;
        }
        int i2 = (int) ((J * i) + 0.5f);
        int i3 = b2 + i2;
        int i4 = i3 + o;
        if (b2 > b3) {
            i3 = b2 - i2;
            i4 = i3 - o;
        }
        constraintWidget.c(i3, i4);
        a(constraintWidget, bVar);
    }

    private static void a(ConstraintWidget constraintWidget, b.AbstractC0010b bVar, ConstraintWidget constraintWidget2, boolean z) {
        int i;
        float p = constraintWidget2.p();
        int b2 = constraintWidget2.J.f.b() + constraintWidget2.J.c();
        int b3 = constraintWidget2.L.f.b() - constraintWidget2.L.c();
        if (b3 >= b2) {
            int P = constraintWidget2.P();
            if (constraintWidget2.O() != 8) {
                int i2 = constraintWidget2.p;
                if (i2 == 2) {
                    if (constraintWidget instanceof d) {
                        i = constraintWidget.P();
                    } else {
                        i = constraintWidget.D().P();
                    }
                    P = (int) (constraintWidget2.p() * 0.5f * i);
                } else if (i2 == 0) {
                    P = b3 - b2;
                }
                P = Math.max(constraintWidget2.s, P);
                int i3 = constraintWidget2.t;
                if (i3 > 0) {
                    P = Math.min(i3, P);
                }
            }
            int i4 = b2 + ((int) ((p * ((b3 - b2) - P)) + 0.5f));
            constraintWidget2.b(i4, P + i4);
            a(constraintWidget2, bVar, z);
        }
    }

    private static void a(ConstraintWidget constraintWidget, b.AbstractC0010b bVar, ConstraintWidget constraintWidget2) {
        int i;
        float J = constraintWidget2.J();
        int b2 = constraintWidget2.K.f.b() + constraintWidget2.K.c();
        int b3 = constraintWidget2.M.f.b() - constraintWidget2.M.c();
        if (b3 >= b2) {
            int o = constraintWidget2.o();
            if (constraintWidget2.O() != 8) {
                int i2 = constraintWidget2.q;
                if (i2 == 2) {
                    if (constraintWidget instanceof d) {
                        i = constraintWidget.o();
                    } else {
                        i = constraintWidget.D().o();
                    }
                    o = (int) (J * 0.5f * i);
                } else if (i2 == 0) {
                    o = b3 - b2;
                }
                o = Math.max(constraintWidget2.v, o);
                int i3 = constraintWidget2.w;
                if (i3 > 0) {
                    o = Math.min(i3, o);
                }
            }
            int i4 = b2 + ((int) ((J * ((b3 - b2) - o)) + 0.5f));
            constraintWidget2.c(i4, o + i4);
            a(constraintWidget2, bVar);
        }
    }

    private static boolean a(ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour s = constraintWidget.s();
        ConstraintWidget.DimensionBehaviour M = constraintWidget.M();
        d dVar = constraintWidget.D() != null ? (d) constraintWidget.D() : null;
        if (dVar != null) {
            dVar.s();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            dVar.M();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        boolean z = s == ConstraintWidget.DimensionBehaviour.FIXED || s == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (s == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.p == 0 && constraintWidget.Y == 0.0f && constraintWidget.h(0)) || constraintWidget.a0();
        boolean z2 = M == ConstraintWidget.DimensionBehaviour.FIXED || M == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (M == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.q == 0 && constraintWidget.Y == 0.0f && constraintWidget.h(1)) || constraintWidget.b0();
        if (constraintWidget.Y <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x01d7, code lost:
        if (r6[r21].f.f484d == r2) goto L_0x01db;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(androidx.constraintlayout.solver.widgets.d r18, androidx.constraintlayout.solver.e r19, int r20, int r21, androidx.constraintlayout.solver.widgets.c r22, boolean r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.m.h.a(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.e, int, int, androidx.constraintlayout.solver.widgets.c, boolean, boolean, boolean):boolean");
    }
}
