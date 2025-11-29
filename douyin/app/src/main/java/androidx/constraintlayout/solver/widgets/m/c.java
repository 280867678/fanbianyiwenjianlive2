package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.d;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ChainRun.java */
/* loaded from: classes.dex */
public class c extends p {
    ArrayList<p> k = new ArrayList<>();
    private int l;

    public c(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.f = i;
        j();
    }

    private void j() {
        ConstraintWidget constraintWidget = this.f547b;
        constraintWidget = constraintWidget.e(this.f);
        while (constraintWidget != null) {
            constraintWidget = constraintWidget.e(this.f);
        }
        this.f547b = constraintWidget;
        this.k.add(constraintWidget.g(this.f));
        ConstraintWidget d2 = constraintWidget.d(this.f);
        while (d2 != null) {
            this.k.add(d2.g(this.f));
            d2 = d2.d(this.f);
        }
        Iterator<p> it = this.k.iterator();
        while (it.hasNext()) {
            p next = it.next();
            int i = this.f;
            if (i == 0) {
                next.f547b.f488c = this;
            } else if (i == 1) {
                next.f547b.f489d = this;
            }
        }
        if ((this.f == 0 && ((d) this.f547b.D()).z0()) && this.k.size() > 1) {
            ArrayList<p> arrayList = this.k;
            this.f547b = arrayList.get(arrayList.size() - 1).f547b;
        }
        this.l = this.f == 0 ? this.f547b.r() : this.f547b.L();
    }

    private ConstraintWidget k() {
        for (int i = 0; i < this.k.size(); i++) {
            p pVar = this.k.get(i);
            if (pVar.f547b.O() != 8) {
                return pVar.f547b;
            }
        }
        return null;
    }

    private ConstraintWidget l() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            p pVar = this.k.get(size);
            if (pVar.f547b.O() != 8) {
                return pVar.f547b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x019e, code lost:
        if (r7 != r11) goto L_0x01c8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c6, code lost:
        if (r7 != r11) goto L_0x01c8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c8, code lost:
        r16 = r16 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cb, code lost:
        r12.e.a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0402, code lost:
        r2 = r2 - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
        if (r2.e.j != false) goto L_0x00d1;
     */
    @Override // androidx.constraintlayout.solver.widgets.m.p, androidx.constraintlayout.solver.widgets.m.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.constraintlayout.solver.widgets.m.d r23) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.m.c.a(androidx.constraintlayout.solver.widgets.m.d):void");
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void b() {
        for (int i = 0; i < this.k.size(); i++) {
            this.k.get(i).b();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void c() {
        this.f548c = null;
        Iterator<p> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    public long d() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            p pVar = this.k.get(i);
            j = j + pVar.h.f + pVar.d() + pVar.i.f;
        }
        return j;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void h() {
        this.h.j = false;
        this.i.j = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    boolean i() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!this.k.get(i).i()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        Iterator<p> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.k.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void a() {
        Iterator<p> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        int size = this.k.size();
        if (size >= 1) {
            ConstraintWidget constraintWidget = this.k.get(0).f547b;
            ConstraintWidget constraintWidget2 = this.k.get(size - 1).f547b;
            if (this.f == 0) {
                ConstraintAnchor constraintAnchor = constraintWidget.J;
                ConstraintAnchor constraintAnchor2 = constraintWidget2.L;
                f a2 = a(constraintAnchor, 0);
                int c2 = constraintAnchor.c();
                ConstraintWidget k = k();
                if (k != null) {
                    c2 = k.J.c();
                }
                if (a2 != null) {
                    a(this.h, a2, c2);
                }
                f a3 = a(constraintAnchor2, 0);
                int c3 = constraintAnchor2.c();
                ConstraintWidget l = l();
                if (l != null) {
                    c3 = l.L.c();
                }
                if (a3 != null) {
                    a(this.i, a3, -c3);
                }
            } else {
                ConstraintAnchor constraintAnchor3 = constraintWidget.K;
                ConstraintAnchor constraintAnchor4 = constraintWidget2.M;
                f a4 = a(constraintAnchor3, 1);
                int c4 = constraintAnchor3.c();
                ConstraintWidget k2 = k();
                if (k2 != null) {
                    c4 = k2.K.c();
                }
                if (a4 != null) {
                    a(this.h, a4, c4);
                }
                f a5 = a(constraintAnchor4, 1);
                int c5 = constraintAnchor4.c();
                ConstraintWidget l2 = l();
                if (l2 != null) {
                    c5 = l2.M.c();
                }
                if (a5 != null) {
                    a(this.i, a5, -c5);
                }
            }
            this.h.f523a = this;
            this.i.f523a = this;
        }
    }
}
