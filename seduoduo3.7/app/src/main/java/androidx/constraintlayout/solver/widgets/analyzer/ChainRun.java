package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ChainRun extends WidgetRun {

    /* renamed from: k */
    public ArrayList<WidgetRun> f2523k = new ArrayList<>();

    /* renamed from: l */
    public int f2524l;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.f2574f = i;
        m40613g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x019e, code lost:
        if (r7 != r11) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c6, code lost:
        if (r7 != r11) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c8, code lost:
        r16 = r16 + 1;
        r11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cb, code lost:
        r12.f2573e.mo40594a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0402, code lost:
        r2 = r2 - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
        if (r2.f2573e.f2543j != false) goto L57;
     */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo40580a(androidx.constraintlayout.solver.widgets.analyzer.Dependency r23) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.ChainRun.mo40580a(androidx.constraintlayout.solver.widgets.analyzer.Dependency):void");
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: b */
    public void mo40576b() {
        for (int i = 0; i < this.f2523k.size(); i++) {
            this.f2523k.get(i).mo40576b();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: c */
    public void mo40573c() {
        this.f2571c = null;
        Iterator<WidgetRun> it = this.f2523k.iterator();
        while (it.hasNext()) {
            it.next().mo40573c();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: d */
    public long mo40571d() {
        int size = this.f2523k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun widgetRun = this.f2523k.get(i);
            j = j + widgetRun.f2576h.f2539f + widgetRun.mo40571d() + widgetRun.f2577i.f2539f;
        }
        return j;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public boolean mo40569f() {
        int size = this.f2523k.size();
        for (int i = 0; i < size; i++) {
            if (!this.f2523k.get(i).mo40569f()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final void m40613g() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f2570b;
        ConstraintWidget e = constraintWidget2.m40779e(this.f2574f);
        while (true) {
            constraintWidget2 = e;
            constraintWidget = constraintWidget2;
            if (constraintWidget2 == null) {
                break;
            }
            e = constraintWidget2.m40779e(this.f2574f);
        }
        this.f2570b = constraintWidget;
        this.f2523k.add(constraintWidget.m40777f(this.f2574f));
        ConstraintWidget d = constraintWidget.m40781d(this.f2574f);
        while (d != null) {
            this.f2523k.add(d.m40777f(this.f2574f));
            d = d.m40781d(this.f2574f);
        }
        Iterator<WidgetRun> it = this.f2523k.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            int i = this.f2574f;
            if (i == 0) {
                next.f2570b.f2366d = this;
            } else if (i == 1) {
                next.f2570b.f2368e = this;
            }
        }
        if ((this.f2574f == 0 && ((ConstraintWidgetContainer) this.f2570b.m40750t()).m40737S()) && this.f2523k.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.f2523k;
            this.f2570b = arrayList.get(arrayList.size() - 1).f2570b;
        }
        this.f2524l = this.f2574f == 0 ? this.f2570b.m40764m() : this.f2570b.m40747w();
    }

    /* renamed from: h */
    public final ConstraintWidget m40612h() {
        for (int i = 0; i < this.f2523k.size(); i++) {
            WidgetRun widgetRun = this.f2523k.get(i);
            if (widgetRun.f2570b.m40744z() != 8) {
                return widgetRun.f2570b;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final ConstraintWidget m40611i() {
        for (int size = this.f2523k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.f2523k.get(size);
            if (widgetRun.f2570b.m40744z() != 8) {
                return widgetRun.f2570b;
            }
        }
        return null;
    }

    public String toString() {
        Iterator<WidgetRun> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f2574f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.f2523k.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: a */
    public void mo40584a() {
        Iterator<WidgetRun> it = this.f2523k.iterator();
        while (it.hasNext()) {
            it.next().mo40584a();
        }
        int size = this.f2523k.size();
        if (size >= 1) {
            ConstraintWidget constraintWidget = this.f2523k.get(0).f2570b;
            ConstraintWidget constraintWidget2 = this.f2523k.get(size - 1).f2570b;
            if (this.f2574f == 0) {
                ConstraintAnchor constraintAnchor = constraintWidget.f2337E;
                ConstraintAnchor constraintAnchor2 = constraintWidget2.f2341G;
                DependencyNode a = m40581a(constraintAnchor, 0);
                int a2 = constraintAnchor.m40835a();
                ConstraintWidget h = m40612h();
                if (h != null) {
                    a2 = h.f2337E.m40835a();
                }
                if (a != null) {
                    m40578a(this.f2576h, a, a2);
                }
                DependencyNode a3 = m40581a(constraintAnchor2, 0);
                int a4 = constraintAnchor2.m40835a();
                ConstraintWidget i = m40611i();
                if (i != null) {
                    a4 = i.f2341G.m40835a();
                }
                if (a3 != null) {
                    m40578a(this.f2577i, a3, -a4);
                }
            } else {
                ConstraintAnchor constraintAnchor3 = constraintWidget.f2339F;
                ConstraintAnchor constraintAnchor4 = constraintWidget2.f2342H;
                DependencyNode a5 = m40581a(constraintAnchor3, 1);
                int a6 = constraintAnchor3.m40835a();
                ConstraintWidget h2 = m40612h();
                if (h2 != null) {
                    a6 = h2.f2339F.m40835a();
                }
                if (a5 != null) {
                    m40578a(this.f2576h, a5, a6);
                }
                DependencyNode a7 = m40581a(constraintAnchor4, 1);
                int a8 = constraintAnchor4.m40835a();
                ConstraintWidget i2 = m40611i();
                if (i2 != null) {
                    a8 = i2.f2342H.m40835a();
                }
                if (a7 != null) {
                    m40578a(this.f2577i, a7, -a8);
                }
            }
            this.f2576h.f2534a = this;
            this.f2577i.f2534a = this;
        }
    }
}
