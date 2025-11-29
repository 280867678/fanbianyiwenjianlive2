package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.g;
import androidx.constraintlayout.solver.widgets.i;
import androidx.constraintlayout.solver.widgets.k;
import java.util.ArrayList;

/* compiled from: BasicMeasure.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f511d = false;
    private static final int e = 30;
    public static final int f = 0;
    public static final int g = 1073741824;
    public static final int h = Integer.MIN_VALUE;
    public static final int i = -1;
    public static final int j = -2;
    public static final int k = -3;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<ConstraintWidget> f512a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private a f513b = new a();

    /* renamed from: c  reason: collision with root package name */
    private d f514c;

    /* compiled from: BasicMeasure.java */
    /* loaded from: classes.dex */
    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;

        /* renamed from: a  reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f515a;

        /* renamed from: b  reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f516b;

        /* renamed from: c  reason: collision with root package name */
        public int f517c;

        /* renamed from: d  reason: collision with root package name */
        public int f518d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* compiled from: BasicMeasure.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.m.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0010b {
        void a();

        void a(ConstraintWidget constraintWidget, a aVar);
    }

    public b(d dVar) {
        this.f514c = dVar;
    }

    private void b(d dVar) {
        l lVar;
        n nVar;
        int size = dVar.o1.size();
        boolean z = dVar.z(64);
        AbstractC0010b r0 = dVar.r0();
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = dVar.o1.get(i2);
            if (!(constraintWidget instanceof f) && !(constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) && !constraintWidget.Y() && (!z || (lVar = constraintWidget.e) == null || (nVar = constraintWidget.f) == null || !lVar.e.j || !nVar.e.j)) {
                ConstraintWidget.DimensionBehaviour b2 = constraintWidget.b(0);
                ConstraintWidget.DimensionBehaviour b3 = constraintWidget.b(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z2 = b2 == dimensionBehaviour && constraintWidget.p != 1 && b3 == dimensionBehaviour && constraintWidget.q != 1;
                if (!z2 && dVar.z(1) && !(constraintWidget instanceof k)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (b2 == dimensionBehaviour2 && constraintWidget.p == 0 && b3 != dimensionBehaviour2 && !constraintWidget.V()) {
                        z2 = true;
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (b3 == dimensionBehaviour3 && constraintWidget.q == 0 && b2 != dimensionBehaviour3 && !constraintWidget.V()) {
                        z2 = true;
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if ((b2 == dimensionBehaviour4 || b3 == dimensionBehaviour4) && constraintWidget.Y > 0.0f) {
                        z2 = true;
                    }
                }
                if (!z2) {
                    a(r0, constraintWidget, a.k);
                    androidx.constraintlayout.solver.f fVar = dVar.t1;
                    if (fVar != null) {
                        fVar.f447c++;
                    }
                }
            }
        }
        r0.a();
    }

    public void a(d dVar) {
        this.f512a.clear();
        int size = dVar.o1.size();
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = dVar.o1.get(i2);
            if (constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f512a.add(constraintWidget);
            }
        }
        dVar.w0();
    }

    private void a(d dVar, String str, int i2, int i3) {
        int A = dVar.A();
        int z = dVar.z();
        dVar.t(0);
        dVar.s(0);
        dVar.w(i2);
        dVar.o(i3);
        dVar.t(A);
        dVar.s(z);
        this.f514c.n0();
    }

    public long a(d dVar, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        boolean z;
        int i12;
        int i13;
        int i14;
        boolean z2;
        boolean z3;
        androidx.constraintlayout.solver.f fVar;
        AbstractC0010b r0 = dVar.r0();
        int size = dVar.o1.size();
        int P = dVar.P();
        int o = dVar.o();
        boolean a2 = i.a(i2, 128);
        boolean z4 = a2 || i.a(i2, 64);
        if (z4) {
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget = dVar.o1.get(i15);
                boolean z5 = (constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && (constraintWidget.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.l() > 0.0f;
                if ((constraintWidget.V() && z5) || ((constraintWidget.X() && z5) || (constraintWidget instanceof k) || constraintWidget.V() || constraintWidget.X())) {
                    z4 = false;
                    break;
                }
            }
        }
        if (z4 && (fVar = e.C) != null) {
            fVar.e++;
        }
        boolean z6 = z4 & ((i5 == 1073741824 && i7 == 1073741824) || a2);
        if (z6) {
            int min = Math.min(dVar.y(), i6);
            int min2 = Math.min(dVar.x(), i8);
            if (i5 == 1073741824 && dVar.P() != min) {
                dVar.w(min);
                dVar.w0();
            }
            if (i7 == 1073741824 && dVar.o() != min2) {
                dVar.o(min2);
                dVar.w0();
            }
            if (i5 == 1073741824 && i7 == 1073741824) {
                z = dVar.g(a2);
                i11 = 2;
            } else {
                boolean h2 = dVar.h(a2);
                if (i5 == 1073741824) {
                    h2 &= dVar.a(a2, 0);
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                if (i7 == 1073741824) {
                    z = dVar.a(a2, 1) & h2;
                    i11++;
                } else {
                    z = h2;
                }
            }
            if (z) {
                dVar.a(i5 == 1073741824, i7 == 1073741824);
            }
        } else {
            z = false;
            i11 = 0;
        }
        if (z && i11 == 2) {
            return 0L;
        }
        int s0 = dVar.s0();
        if (size > 0) {
            b(dVar);
        }
        a(dVar);
        int size2 = this.f512a.size();
        if (size > 0) {
            a(dVar, "First pass", P, o);
        }
        if (size2 > 0) {
            boolean z7 = dVar.s() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z8 = dVar.M() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            int max = Math.max(dVar.P(), this.f514c.A());
            int max2 = Math.max(dVar.o(), this.f514c.z());
            boolean z9 = false;
            for (int i16 = 0; i16 < size2; i16++) {
                ConstraintWidget constraintWidget2 = this.f512a.get(i16);
                if (!(constraintWidget2 instanceof k)) {
                    s0 = s0;
                    P = P;
                    o = o;
                } else {
                    int P2 = constraintWidget2.P();
                    s0 = s0;
                    int o2 = constraintWidget2.o();
                    P = P;
                    boolean z10 = a(r0, constraintWidget2, a.l) | z9;
                    androidx.constraintlayout.solver.f fVar2 = dVar.t1;
                    o = o;
                    if (fVar2 != null) {
                        fVar2.f448d++;
                    }
                    int P3 = constraintWidget2.P();
                    int o3 = constraintWidget2.o();
                    if (P3 != P2) {
                        constraintWidget2.w(P3);
                        if (z7 && constraintWidget2.E() > max) {
                            max = Math.max(max, constraintWidget2.E() + constraintWidget2.a(ConstraintAnchor.Type.RIGHT).c());
                        }
                        z10 = true;
                    }
                    if (o3 != o2) {
                        constraintWidget2.o(o3);
                        if (z8 && constraintWidget2.h() > max2) {
                            max2 = Math.max(max2, constraintWidget2.h() + constraintWidget2.a(ConstraintAnchor.Type.BOTTOM).c());
                        }
                        z10 = true;
                    }
                    z9 = ((k) constraintWidget2).t0() | z10;
                }
            }
            int i17 = 0;
            int i18 = 2;
            while (true) {
                if (i17 >= i18) {
                    i13 = P;
                    i14 = o;
                    z2 = z9;
                    break;
                }
                z2 = z9;
                for (int i19 = 0; i19 < size2; i19++) {
                    ConstraintWidget constraintWidget3 = this.f512a.get(i19);
                    if ((!(constraintWidget3 instanceof g) || (constraintWidget3 instanceof k)) && !(constraintWidget3 instanceof f) && constraintWidget3.O() != 8 && ((!z6 || !constraintWidget3.e.e.j || !constraintWidget3.f.e.j) && !(constraintWidget3 instanceof k))) {
                        int P4 = constraintWidget3.P();
                        int o4 = constraintWidget3.o();
                        int g2 = constraintWidget3.g();
                        int i20 = a.l;
                        z6 = z6;
                        if (i17 == 1) {
                            i20 = a.m;
                        }
                        z2 |= a(r0, constraintWidget3, i20);
                        androidx.constraintlayout.solver.f fVar3 = dVar.t1;
                        size2 = size2;
                        r0 = r0;
                        if (fVar3 != null) {
                            fVar3.f448d++;
                        }
                        int P5 = constraintWidget3.P();
                        int o5 = constraintWidget3.o();
                        if (P5 != P4) {
                            constraintWidget3.w(P5);
                            if (z7 && constraintWidget3.E() > max) {
                                max = Math.max(max, constraintWidget3.E() + constraintWidget3.a(ConstraintAnchor.Type.RIGHT).c());
                            }
                            z2 = true;
                        }
                        if (o5 != o4) {
                            constraintWidget3.o(o5);
                            if (z8 && constraintWidget3.h() > max2) {
                                max2 = Math.max(max2, constraintWidget3.h() + constraintWidget3.a(ConstraintAnchor.Type.BOTTOM).c());
                            }
                            z2 = true;
                        }
                        if (constraintWidget3.S() && g2 != constraintWidget3.g()) {
                            z2 = true;
                        }
                    } else {
                        z6 = z6;
                        size2 = size2;
                        r0 = r0;
                    }
                }
                if (!z2) {
                    i13 = P;
                    i14 = o;
                    break;
                }
                a(dVar, "intermediate pass", P, o);
                i17++;
                r0 = r0;
                z6 = z6;
                i18 = 2;
                z9 = false;
                size2 = size2;
            }
            if (z2) {
                a(dVar, "2nd pass", i13, i14);
                if (dVar.P() < max) {
                    dVar.w(max);
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (dVar.o() < max2) {
                    dVar.o(max2);
                    z3 = true;
                }
                if (z3) {
                    a(dVar, "3rd pass", i13, i14);
                }
            }
            i12 = s0;
        } else {
            i12 = s0;
        }
        dVar.A(i12);
        return 0L;
    }

    private boolean a(AbstractC0010b bVar, ConstraintWidget constraintWidget, int i2) {
        this.f513b.f515a = constraintWidget.s();
        this.f513b.f516b = constraintWidget.M();
        this.f513b.f517c = constraintWidget.P();
        this.f513b.f518d = constraintWidget.o();
        a aVar = this.f513b;
        aVar.i = false;
        aVar.j = i2;
        boolean z = aVar.f515a == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = this.f513b.f516b == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = z && constraintWidget.Y > 0.0f;
        boolean z4 = z2 && constraintWidget.Y > 0.0f;
        if (z3 && constraintWidget.r[0] == 4) {
            this.f513b.f515a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z4 && constraintWidget.r[1] == 4) {
            this.f513b.f516b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        bVar.a(constraintWidget, this.f513b);
        constraintWidget.w(this.f513b.e);
        constraintWidget.o(this.f513b.f);
        constraintWidget.a(this.f513b.h);
        constraintWidget.j(this.f513b.g);
        a aVar2 = this.f513b;
        aVar2.j = a.k;
        return aVar2.i;
    }
}
