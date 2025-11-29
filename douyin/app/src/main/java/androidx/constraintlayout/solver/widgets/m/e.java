package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.a;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.h;
import androidx.constraintlayout.solver.widgets.m.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: DependencyGraph.java */
/* loaded from: classes.dex */
public class e {
    private static final boolean j = true;

    /* renamed from: a  reason: collision with root package name */
    private d f519a;

    /* renamed from: d  reason: collision with root package name */
    private d f522d;

    /* renamed from: b  reason: collision with root package name */
    private boolean f520b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f521c = true;
    private ArrayList<p> e = new ArrayList<>();
    private ArrayList<m> f = new ArrayList<>();
    private b.AbstractC0010b g = null;
    private b.a h = new b.a();
    ArrayList<m> i = new ArrayList<>();

    public e(d dVar) {
        this.f519a = dVar;
        this.f522d = dVar;
    }

    private void e() {
        Iterator<p> it = this.e.iterator();
        String str = "digraph {\n";
        while (it.hasNext()) {
            str = a(it.next(), str);
        }
        String str2 = str + "\n}\n";
        System.out.println("content:<<\n" + str2 + "\n>>");
    }

    public void a(b.AbstractC0010b bVar) {
        this.g = bVar;
    }

    public boolean b(boolean z) {
        if (this.f520b) {
            Iterator<ConstraintWidget> it = this.f519a.o1.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.e();
                next.f486a = false;
                l lVar = next.e;
                lVar.e.j = false;
                lVar.g = false;
                lVar.h();
                n nVar = next.f;
                nVar.e.j = false;
                nVar.g = false;
                nVar.h();
            }
            this.f519a.e();
            d dVar = this.f519a;
            dVar.f486a = false;
            l lVar2 = dVar.e;
            lVar2.e.j = false;
            lVar2.g = false;
            lVar2.h();
            n nVar2 = this.f519a.f;
            nVar2.e.j = false;
            nVar2.g = false;
            nVar2.h();
            a();
        }
        if (a(this.f522d)) {
            return false;
        }
        this.f519a.x(0);
        this.f519a.y(0);
        this.f519a.e.h.a(0);
        this.f519a.f.h.a(0);
        return true;
    }

    public void c() {
        this.f521c = true;
    }

    public void d() {
        g gVar;
        Iterator<ConstraintWidget> it = this.f519a.o1.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (!next.f486a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.U;
                boolean z = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i = next.p;
                int i2 = next.q;
                boolean z2 = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i == 1);
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                g gVar2 = next.e.e;
                boolean z3 = gVar2.j;
                g gVar3 = next.f.e;
                boolean z4 = gVar3.j;
                if (z3 && z4) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
                    a(next, dimensionBehaviour3, gVar2.g, dimensionBehaviour3, gVar3.g);
                    next.f486a = true;
                } else if (z3 && z) {
                    a(next, ConstraintWidget.DimensionBehaviour.FIXED, next.e.e.g, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, next.f.e.g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.f.e.m = next.o();
                    } else {
                        next.f.e.a(next.o());
                        next.f486a = true;
                    }
                } else if (z4 && z2) {
                    a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, next.e.e.g, ConstraintWidget.DimensionBehaviour.FIXED, next.f.e.g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        next.e.e.m = next.P();
                    } else {
                        next.e.e.a(next.P());
                        next.f486a = true;
                    }
                }
                if (next.f486a && (gVar = next.f.l) != null) {
                    gVar.a(next.g());
                }
            }
        }
    }

    private int a(d dVar, int i) {
        int size = this.i.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j2 = Math.max(j2, this.i.get(i2).a(dVar, i));
        }
        return (int) j2;
    }

    public void a(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2) {
        if (this.f520b) {
            a();
            Iterator<ConstraintWidget> it = this.f519a.o1.iterator();
            boolean z = false;
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                boolean[] zArr = next.g;
                zArr[0] = true;
                zArr[1] = true;
                if (next instanceof a) {
                    z = true;
                }
            }
            if (!z) {
                Iterator<m> it2 = this.i.iterator();
                while (it2.hasNext()) {
                    it2.next().a(dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }
    }

    public boolean a(boolean z) {
        boolean z2;
        boolean z3 = z & true;
        boolean z4 = false;
        if (this.f520b || this.f521c) {
            Iterator<ConstraintWidget> it = this.f519a.o1.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.e();
                next.f486a = false;
                next.e.h();
                next.f.h();
            }
            this.f519a.e();
            d dVar = this.f519a;
            dVar.f486a = false;
            dVar.e.h();
            this.f519a.f.h();
            this.f521c = false;
        }
        if (a(this.f522d)) {
            return false;
        }
        this.f519a.x(0);
        this.f519a.y(0);
        ConstraintWidget.DimensionBehaviour b2 = this.f519a.b(0);
        ConstraintWidget.DimensionBehaviour b3 = this.f519a.b(1);
        if (this.f520b) {
            a();
        }
        int Q = this.f519a.Q();
        int R = this.f519a.R();
        this.f519a.e.h.a(Q);
        this.f519a.f.h.a(R);
        d();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (b2 == dimensionBehaviour || b3 == dimensionBehaviour) {
            if (z3) {
                Iterator<p> it2 = this.e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!it2.next().i()) {
                            z3 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z3 && b2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f519a.a(ConstraintWidget.DimensionBehaviour.FIXED);
                d dVar2 = this.f519a;
                dVar2.w(a(dVar2, 0));
                d dVar3 = this.f519a;
                dVar3.e.e.a(dVar3.P());
            }
            if (z3 && b3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f519a.b(ConstraintWidget.DimensionBehaviour.FIXED);
                d dVar4 = this.f519a;
                dVar4.o(a(dVar4, 1));
                d dVar5 = this.f519a;
                dVar5.f.e.a(dVar5.o());
            }
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f519a.U;
        if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int P = this.f519a.P() + Q;
            this.f519a.e.i.a(P);
            this.f519a.e.e.a(P - Q);
            d();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f519a.U;
            if (dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int o = this.f519a.o() + R;
                this.f519a.f.i.a(o);
                this.f519a.f.e.a(o - R);
            }
            d();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<p> it3 = this.e.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f547b != this.f519a || next2.g) {
                next2.b();
            }
        }
        Iterator<p> it4 = this.e.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z4 = true;
                break;
            }
            p next3 = it4.next();
            if (z2 || next3.f547b != this.f519a) {
                if (!next3.h.j) {
                    break;
                }
                if (!next3.i.j) {
                    if (!(next3 instanceof j)) {
                        break;
                    }
                }
                if (!next3.e.j && !(next3 instanceof c) && !(next3 instanceof j)) {
                    break;
                }
            }
        }
        this.f519a.a(b2);
        this.f519a.b(b3);
        return z4;
    }

    public void b() {
        this.f520b = true;
    }

    public boolean a(boolean z, int i) {
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z3 = z & true;
        boolean z4 = false;
        ConstraintWidget.DimensionBehaviour b2 = this.f519a.b(0);
        ConstraintWidget.DimensionBehaviour b3 = this.f519a.b(1);
        int Q = this.f519a.Q();
        int R = this.f519a.R();
        if (z3 && (b2 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || b3 == dimensionBehaviour)) {
            Iterator<p> it = this.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f == i && !next.i()) {
                    z3 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && b2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f519a.a(ConstraintWidget.DimensionBehaviour.FIXED);
                    d dVar = this.f519a;
                    dVar.w(a(dVar, 0));
                    d dVar2 = this.f519a;
                    dVar2.e.e.a(dVar2.P());
                }
            } else if (z3 && b3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f519a.b(ConstraintWidget.DimensionBehaviour.FIXED);
                d dVar3 = this.f519a;
                dVar3.o(a(dVar3, 1));
                d dVar4 = this.f519a;
                dVar4.f.e.a(dVar4.o());
            }
        }
        if (i == 0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f519a.U;
            if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int P = this.f519a.P() + Q;
                this.f519a.e.i.a(P);
                this.f519a.e.e.a(P - Q);
                z2 = true;
            }
            z2 = false;
        } else {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f519a.U;
            if (dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int o = this.f519a.o() + R;
                this.f519a.f.i.a(o);
                this.f519a.f.e.a(o - R);
                z2 = true;
            }
            z2 = false;
        }
        d();
        Iterator<p> it2 = this.e.iterator();
        while (it2.hasNext()) {
            p next2 = it2.next();
            if (next2.f == i && (next2.f547b != this.f519a || next2.g)) {
                next2.b();
            }
        }
        Iterator<p> it3 = this.e.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z4 = true;
                break;
            }
            p next3 = it3.next();
            if (next3.f == i && (z2 || next3.f547b != this.f519a)) {
                if (next3.h.j) {
                    if (next3.i.j) {
                        if (!(next3 instanceof c) && !next3.e.j) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.f519a.a(b2);
        this.f519a.b(b3);
        return z4;
    }

    private void a(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        b.a aVar = this.h;
        aVar.f515a = dimensionBehaviour;
        aVar.f516b = dimensionBehaviour2;
        aVar.f517c = i;
        aVar.f518d = i2;
        this.g.a(constraintWidget, aVar);
        constraintWidget.w(this.h.e);
        constraintWidget.o(this.h.f);
        constraintWidget.a(this.h.h);
        constraintWidget.j(this.h.g);
    }

    private boolean a(d dVar) {
        int i;
        int i2;
        int i3;
        Iterator<ConstraintWidget> it = dVar.o1.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.U;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
            if (next.O() == 8) {
                next.f486a = true;
            } else {
                if (next.u < 1.0f && dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.p = 2;
                }
                if (next.x < 1.0f && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.q = 2;
                }
                if (next.l() > 0.0f) {
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.p = 3;
                    } else if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.q = 3;
                    } else {
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3) {
                            if (next.p == 0) {
                                next.p = 3;
                            }
                            if (next.q == 0) {
                                next.q = 3;
                            }
                        }
                    }
                }
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.p == 1 && (next.J.f == null || next.L.f == null)) {
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.q == 1 && (next.K.f == null || next.M.f == null)) {
                    dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                l lVar = next.e;
                lVar.f549d = dimensionBehaviour;
                lVar.f546a = next.p;
                n nVar = next.f;
                nVar.f549d = dimensionBehaviour2;
                nVar.f546a = next.q;
                if ((dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    int P = next.P();
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i2 = (dVar.P() - next.J.g) - next.L.g;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i2 = P;
                    }
                    int o = next.o();
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i3 = (dVar.o() - next.K.g) - next.M.g;
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i3 = o;
                    }
                    a(next, dimensionBehaviour, i2, dimensionBehaviour2, i3);
                    next.e.e.a(next.P());
                    next.f.e.a(next.o());
                    next.f486a = true;
                } else {
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        int i4 = next.p;
                        if (i4 == 3) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            if (dimensionBehaviour2 == dimensionBehaviour4) {
                                a(next, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                            }
                            int o2 = next.o();
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
                            a(next, dimensionBehaviour5, (int) ((o2 * next.Y) + 0.5f), dimensionBehaviour5, o2);
                            next.e.e.a(next.P());
                            next.f.e.a(next.o());
                            next.f486a = true;
                        } else if (i4 == 1) {
                            a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour2, 0);
                            next.e.e.m = next.P();
                        } else if (i4 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar.U;
                            if (dimensionBehaviourArr2[0] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr2[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                a(next, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.u * dVar.P()) + 0.5f), dimensionBehaviour2, next.o());
                                next.e.e.a(next.P());
                                next.f.e.a(next.o());
                                next.f486a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr = next.R;
                            if (constraintAnchorArr[0].f == null || constraintAnchorArr[1].f == null) {
                                a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour2, 0);
                                next.e.e.a(next.P());
                                next.f.e.a(next.o());
                                next.f486a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        int i5 = next.q;
                        if (i5 == 3) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            if (dimensionBehaviour == dimensionBehaviour6) {
                                a(next, dimensionBehaviour6, 0, dimensionBehaviour6, 0);
                            }
                            int P2 = next.P();
                            float f = next.Y;
                            if (next.m() == -1) {
                                f = 1.0f / f;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
                            a(next, dimensionBehaviour7, P2, dimensionBehaviour7, (int) ((P2 * f) + 0.5f));
                            next.e.e.a(next.P());
                            next.f.e.a(next.o());
                            next.f486a = true;
                        } else if (i5 == 1) {
                            a(next, dimensionBehaviour, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            next.f.e.m = next.o();
                        } else if (i5 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr3 = dVar.U;
                            if (dimensionBehaviourArr3[1] == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviourArr3[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                a(next, dimensionBehaviour, next.P(), ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.x * dVar.o()) + 0.5f));
                                next.e.e.a(next.P());
                                next.f.e.a(next.o());
                                next.f486a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr2 = next.R;
                            if (constraintAnchorArr2[2].f == null || constraintAnchorArr2[3].f == null) {
                                a(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour2, 0);
                                next.e.e.a(next.P());
                                next.f.e.a(next.o());
                                next.f486a = true;
                            }
                        }
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour == dimensionBehaviour8 && dimensionBehaviour2 == dimensionBehaviour8) {
                        int i6 = next.p;
                        if (i6 == 1 || (i = next.q) == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            a(next, dimensionBehaviour9, 0, dimensionBehaviour9, 0);
                            next.e.e.m = next.P();
                            next.f.e.m = next.o();
                        } else if (i == 2 && i6 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr4 = dVar.U;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = dimensionBehaviourArr4[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour10 == dimensionBehaviour11 || dimensionBehaviourArr4[0] == dimensionBehaviour11) {
                                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr5 = dVar.U;
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviourArr5[1];
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if (dimensionBehaviour12 == dimensionBehaviour13 || dimensionBehaviourArr5[1] == dimensionBehaviour13) {
                                    float f2 = next.u;
                                    float f3 = next.x;
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                                    a(next, dimensionBehaviour14, (int) ((f2 * dVar.P()) + 0.5f), dimensionBehaviour14, (int) ((f3 * dVar.o()) + 0.5f));
                                    next.e.e.a(next.P());
                                    next.f.e.a(next.o());
                                    next.f486a = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void a() {
        a(this.e);
        this.i.clear();
        m.k = 0;
        a(this.f519a.e, 0, this.i);
        a(this.f519a.f, 1, this.i);
        this.f520b = false;
    }

    public void a(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f522d.e.c();
        this.f522d.f.c();
        arrayList.add(this.f522d.e);
        arrayList.add(this.f522d.f);
        Iterator<ConstraintWidget> it = this.f522d.o1.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (next instanceof f) {
                arrayList.add(new j(next));
            } else {
                if (next.V()) {
                    if (next.f488c == null) {
                        next.f488c = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f488c);
                } else {
                    arrayList.add(next.e);
                }
                if (next.X()) {
                    if (next.f489d == null) {
                        next.f489d = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f489d);
                } else {
                    arrayList.add(next.f);
                }
                if (next instanceof h) {
                    arrayList.add(new k(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().c();
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f547b != this.f522d) {
                next2.a();
            }
        }
    }

    private void a(f fVar, int i, int i2, f fVar2, ArrayList<m> arrayList, m mVar) {
        p pVar = fVar.f526d;
        if (pVar.f548c == null) {
            d dVar = this.f519a;
            if (!(pVar == dVar.e || pVar == dVar.f)) {
                if (mVar == null) {
                    mVar = new m(pVar, i2);
                    arrayList.add(mVar);
                }
                pVar.f548c = mVar;
                mVar.a(pVar);
                for (d dVar2 : pVar.h.k) {
                    if (dVar2 instanceof f) {
                        a((f) dVar2, i, 0, fVar2, arrayList, mVar);
                    }
                }
                for (d dVar3 : pVar.i.k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i, 1, fVar2, arrayList, mVar);
                    }
                }
                if (i == 1 && (pVar instanceof n)) {
                    for (d dVar4 : ((n) pVar).k.k) {
                        if (dVar4 instanceof f) {
                            a((f) dVar4, i, 2, fVar2, arrayList, mVar);
                        }
                    }
                }
                for (f fVar3 : pVar.h.l) {
                    if (fVar3 == fVar2) {
                        mVar.f534b = true;
                    }
                    a(fVar3, i, 0, fVar2, arrayList, mVar);
                }
                for (f fVar4 : pVar.i.l) {
                    if (fVar4 == fVar2) {
                        mVar.f534b = true;
                    }
                    a(fVar4, i, 1, fVar2, arrayList, mVar);
                }
                if (i == 1 && (pVar instanceof n)) {
                    for (f fVar5 : ((n) pVar).k.l) {
                        a(fVar5, i, 2, fVar2, arrayList, mVar);
                    }
                }
            }
        }
    }

    private void a(p pVar, int i, ArrayList<m> arrayList) {
        for (d dVar : pVar.h.k) {
            if (dVar instanceof f) {
                a((f) dVar, i, 0, pVar.i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).h, i, 0, pVar.i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.i.k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i, 1, pVar.h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).i, i, 1, pVar.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (d dVar3 : ((n) pVar).k.k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    private String a(f fVar, boolean z, String str) {
        Iterator<f> it = fVar.l.iterator();
        while (it.hasNext()) {
            String str2 = ("\n" + fVar.b()) + " -> " + it.next().b();
            if (fVar.f > 0 || z || (fVar.f526d instanceof k)) {
                String str3 = str2 + "[";
                if (fVar.f > 0) {
                    str3 = str3 + "label=\"" + fVar.f + "\"";
                    if (z) {
                        str3 = str3 + ",";
                    }
                }
                if (z) {
                    str3 = str3 + " style=dashed ";
                }
                if (fVar.f526d instanceof k) {
                    str3 = str3 + " style=bold,color=gray ";
                }
                str2 = str3 + "]";
            }
            str = str + (str2 + "\n");
        }
        return str;
    }

    private String a(p pVar) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z = pVar instanceof n;
        String k = pVar.f547b.k();
        ConstraintWidget constraintWidget = pVar.f547b;
        ConstraintWidget.DimensionBehaviour s = !z ? constraintWidget.s() : constraintWidget.M();
        m mVar = pVar.f548c;
        if (!z) {
            str = k + "_HORIZONTAL";
        } else {
            str = k + "_VERTICAL";
        }
        String str5 = ((str + " [shape=none, label=<") + "<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">") + "  <TR>";
        if (!z) {
            String str6 = str5 + "    <TD ";
            if (pVar.h.j) {
                str6 = str6 + " BGCOLOR=\"green\"";
            }
            str2 = str6 + " PORT=\"LEFT\" BORDER=\"1\">L</TD>";
        } else {
            String str7 = str5 + "    <TD ";
            if (pVar.h.j) {
                str7 = str7 + " BGCOLOR=\"green\"";
            }
            str2 = str7 + " PORT=\"TOP\" BORDER=\"1\">T</TD>";
        }
        String str8 = str2 + "    <TD BORDER=\"1\" ";
        if (pVar.e.j && !pVar.f547b.f486a) {
            str8 = str8 + " BGCOLOR=\"green\" ";
        } else if (pVar.e.j && pVar.f547b.f486a) {
            str8 = str8 + " BGCOLOR=\"lightgray\" ";
        } else if (!pVar.e.j && pVar.f547b.f486a) {
            str8 = str8 + " BGCOLOR=\"yellow\" ";
        }
        if (s == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            str8 = str8 + "style=\"dashed\"";
        }
        if (mVar != null) {
            str3 = " [" + (mVar.f + 1) + "/" + m.k + "]";
        } else {
            str3 = "";
        }
        String str9 = str8 + ">" + k + str3 + " </TD>";
        if (!z) {
            String str10 = str9 + "    <TD ";
            if (pVar.i.j) {
                str10 = str10 + " BGCOLOR=\"green\"";
            }
            str4 = str10 + " PORT=\"RIGHT\" BORDER=\"1\">R</TD>";
        } else {
            String str11 = str9 + "    <TD ";
            if (z && ((n) pVar).k.j) {
                str11 = str11 + " BGCOLOR=\"green\"";
            }
            String str12 = (str11 + " PORT=\"BASELINE\" BORDER=\"1\">b</TD>") + "    <TD ";
            if (pVar.i.j) {
                str12 = str12 + " BGCOLOR=\"green\"";
            }
            str4 = str12 + " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>";
        }
        return (str4 + "  </TR></TABLE>") + ">];\n";
    }

    private String a(c cVar, String str) {
        String str2;
        String str3;
        int i = cVar.f;
        String str4 = "cluster_" + cVar.f547b.k();
        if (i == 0) {
            str2 = str4 + "_h";
        } else {
            str2 = str4 + "_v";
        }
        String str5 = "subgraph " + str2 + " {\n";
        Iterator<p> it = cVar.k.iterator();
        String str6 = "";
        while (it.hasNext()) {
            p next = it.next();
            String k = next.f547b.k();
            if (i == 0) {
                str3 = k + "_HORIZONTAL";
            } else {
                str3 = k + "_VERTICAL";
            }
            str5 = str5 + str3 + ";\n";
            str6 = a(next, str6);
        }
        return str + str6 + (str5 + "}\n");
    }

    private boolean a(f fVar, f fVar2) {
        int i = 0;
        for (f fVar3 : fVar.l) {
            if (fVar3 != fVar2) {
                i++;
            }
        }
        int i2 = 0;
        for (f fVar4 : fVar2.l) {
            if (fVar4 != fVar) {
                i2++;
            }
        }
        return i > 0 && i2 > 0;
    }

    private String a(p pVar, String str) {
        boolean z;
        f fVar = pVar.h;
        f fVar2 = pVar.i;
        if (!(pVar instanceof k) && fVar.k.isEmpty() && (fVar2.k.isEmpty() && fVar.l.isEmpty()) && fVar2.l.isEmpty()) {
            return str;
        }
        boolean a2 = a(fVar, fVar2);
        String a3 = a(fVar2, a2, a(fVar, a2, str + a(pVar)));
        boolean z2 = pVar instanceof n;
        if (z2) {
            a3 = a(((n) pVar).k, a2, a3);
        }
        if ((pVar instanceof l) || (((z = pVar instanceof c)) && ((c) pVar).f == 0)) {
            ConstraintWidget.DimensionBehaviour s = pVar.f547b.s();
            if (s == ConstraintWidget.DimensionBehaviour.FIXED || s == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                if (!fVar.l.isEmpty() && fVar2.l.isEmpty()) {
                    a3 = a3 + ("\n" + fVar2.b() + " -> " + fVar.b() + "\n");
                } else if (fVar.l.isEmpty() && !fVar2.l.isEmpty()) {
                    a3 = a3 + ("\n" + fVar.b() + " -> " + fVar2.b() + "\n");
                }
            } else if (s == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && pVar.f547b.l() > 0.0f) {
                String k = pVar.f547b.k();
                String str2 = "\n" + k + "_HORIZONTAL -> " + k + "_VERTICAL;\n";
            }
        } else if (z2 || (z && ((c) pVar).f == 1)) {
            ConstraintWidget.DimensionBehaviour M = pVar.f547b.M();
            if (M == ConstraintWidget.DimensionBehaviour.FIXED || M == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                if (!fVar.l.isEmpty() && fVar2.l.isEmpty()) {
                    a3 = a3 + ("\n" + fVar2.b() + " -> " + fVar.b() + "\n");
                } else if (fVar.l.isEmpty() && !fVar2.l.isEmpty()) {
                    a3 = a3 + ("\n" + fVar.b() + " -> " + fVar2.b() + "\n");
                }
            } else if (M == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && pVar.f547b.l() > 0.0f) {
                String k2 = pVar.f547b.k();
                String str3 = "\n" + k2 + "_VERTICAL -> " + k2 + "_HORIZONTAL;\n";
            }
        }
        return pVar instanceof c ? a((c) pVar, a3) : a3;
    }
}
