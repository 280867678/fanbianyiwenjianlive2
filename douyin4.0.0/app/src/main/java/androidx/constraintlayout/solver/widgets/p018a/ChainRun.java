package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.a.c */
/* loaded from: classes.dex */
public class ChainRun extends WidgetRun {

    /* renamed from: a */
    ArrayList<WidgetRun> f3133a = new ArrayList<>();

    /* renamed from: b */
    private int f3134b;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.f3209h = i;
        m41006j();
    }

    public String toString() {
        Iterator<WidgetRun> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f3209h == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.f3133a.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: a */
    boolean mo40937a() {
        int size = this.f3133a.size();
        for (int i = 0; i < size; i++) {
            if (!this.f3133a.get(i).mo40937a()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: b */
    public long mo40928b() {
        int size = this.f3133a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun pVar = this.f3133a.get(i);
            j = j + pVar.f3211j.f3150f + pVar.mo40928b() + pVar.f3212k.f3150f;
        }
        return j;
    }

    /* renamed from: j */
    private void m41006j() {
        ConstraintWidget constraintWidget = this.f3205d;
        ConstraintWidget z = constraintWidget.m41022z(this.f3209h);
        ConstraintWidget constraintWidget2 = constraintWidget;
        while (z != null) {
            z = z.m41022z(this.f3209h);
            constraintWidget2 = z;
        }
        this.f3205d = constraintWidget2;
        this.f3133a.add(constraintWidget2.m41075c(this.f3209h));
        ConstraintWidget A = constraintWidget2.m41149A(this.f3209h);
        while (A != null) {
            this.f3133a.add(A.m41075c(this.f3209h));
            A = A.m41149A(this.f3209h);
        }
        Iterator<WidgetRun> it = this.f3133a.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            if (this.f3209h == 0) {
                next.f3205d.f3090j = this;
            } else if (this.f3209h == 1) {
                next.f3205d.f3091k = this;
            }
        }
        if ((this.f3209h == 0 && ((ConstraintWidgetContainer) this.f3205d.m41150A()).m40890as()) && this.f3133a.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.f3133a;
            this.f3205d = arrayList.get(arrayList.size() - 1).f3205d;
        }
        this.f3134b = this.f3209h == 0 ? this.f3205d.m41094af() : this.f3205d.m41093ag();
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: c */
    void mo40925c() {
        this.f3206e = null;
        Iterator<WidgetRun> it = this.f3133a.iterator();
        while (it.hasNext()) {
            it.next().mo40925c();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: d */
    void mo40923d() {
        this.f3211j.f3154j = false;
        this.f3212k.f3154j = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:271:0x0419, code lost:
        r2 = r2 - r9;
     */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun, androidx.constraintlayout.solver.widgets.p018a.Dependency
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo40932a(androidx.constraintlayout.solver.widgets.p018a.Dependency r23) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.p018a.ChainRun.mo40932a(androidx.constraintlayout.solver.widgets.a.d):void");
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: e */
    public void mo40922e() {
        for (int i = 0; i < this.f3133a.size(); i++) {
            this.f3133a.get(i).mo40922e();
        }
    }

    /* renamed from: k */
    private ConstraintWidget m41005k() {
        for (int i = 0; i < this.f3133a.size(); i++) {
            WidgetRun pVar = this.f3133a.get(i);
            if (pVar.f3205d.m41146E() != 8) {
                return pVar.f3205d;
            }
        }
        return null;
    }

    /* renamed from: l */
    private ConstraintWidget m41004l() {
        for (int size = this.f3133a.size() - 1; size >= 0; size--) {
            WidgetRun pVar = this.f3133a.get(size);
            if (pVar.f3205d.m41146E() != 8) {
                return pVar.f3205d;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: f */
    void mo40921f() {
        Iterator<WidgetRun> it = this.f3133a.iterator();
        while (it.hasNext()) {
            it.next().mo40921f();
        }
        int size = this.f3133a.size();
        if (size >= 1) {
            ConstraintWidget constraintWidget = this.f3133a.get(0).f3205d;
            ConstraintWidget constraintWidget2 = this.f3133a.get(size - 1).f3205d;
            if (this.f3209h == 0) {
                ConstraintAnchor constraintAnchor = constraintWidget.f3021T;
                ConstraintAnchor constraintAnchor2 = constraintWidget2.f3023V;
                DependencyNode a = m40933a(constraintAnchor, 0);
                int j = constraintAnchor.m41157j();
                ConstraintWidget k = m41005k();
                if (k != null) {
                    j = k.f3021T.m41157j();
                }
                if (a != null) {
                    m40930a(this.f3211j, a, j);
                }
                DependencyNode a2 = m40933a(constraintAnchor2, 0);
                int j2 = constraintAnchor2.m41157j();
                ConstraintWidget l = m41004l();
                if (l != null) {
                    j2 = l.f3023V.m41157j();
                }
                if (a2 != null) {
                    m40930a(this.f3212k, a2, -j2);
                }
            } else {
                ConstraintAnchor constraintAnchor3 = constraintWidget.f3022U;
                ConstraintAnchor constraintAnchor4 = constraintWidget2.f3024W;
                DependencyNode a3 = m40933a(constraintAnchor3, 1);
                int j3 = constraintAnchor3.m41157j();
                ConstraintWidget k2 = m41005k();
                if (k2 != null) {
                    j3 = k2.f3022U.m41157j();
                }
                if (a3 != null) {
                    m40930a(this.f3211j, a3, j3);
                }
                DependencyNode a4 = m40933a(constraintAnchor4, 1);
                int j4 = constraintAnchor4.m41157j();
                ConstraintWidget l2 = m41004l();
                if (l2 != null) {
                    j4 = l2.f3024W.m41157j();
                }
                if (a4 != null) {
                    m40930a(this.f3212k, a4, -j4);
                }
            }
            this.f3211j.f3145a = this;
            this.f3212k.f3145a = this;
        }
    }
}
