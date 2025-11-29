package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.p018a.DependencyNode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.solver.widgets.a.k */
/* loaded from: classes.dex */
public class HelperReferences extends WidgetRun {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: a */
    public boolean mo40937a() {
        return false;
    }

    public HelperReferences(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: c */
    public void mo40925c() {
        this.f3206e = null;
        this.f3211j.m40981b();
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: d */
    void mo40923d() {
        this.f3211j.f3154j = false;
    }

    /* renamed from: a */
    private void m40963a(DependencyNode fVar) {
        this.f3211j.f3155k.add(fVar);
        fVar.f3156l.add(this.f3211j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: f */
    public void mo40921f() {
        if (this.f3205d instanceof Barrier) {
            this.f3211j.f3146b = true;
            Barrier aVar = (Barrier) this.f3205d;
            int b = aVar.m41019b();
            boolean c = aVar.m41017c();
            int i = 0;
            switch (b) {
                case 0:
                    this.f3211j.f3149e = DependencyNode.EnumC0398a.LEFT;
                    while (i < aVar.f3346be) {
                        ConstraintWidget constraintWidget = aVar.f3345bd[i];
                        if (c || constraintWidget.m41146E() != 8) {
                            DependencyNode fVar = constraintWidget.f3092l.f3211j;
                            fVar.f3155k.add(this.f3211j);
                            this.f3211j.f3156l.add(fVar);
                        }
                        i++;
                    }
                    m40963a(this.f3205d.f3092l.f3211j);
                    m40963a(this.f3205d.f3092l.f3212k);
                    return;
                case 1:
                    this.f3211j.f3149e = DependencyNode.EnumC0398a.RIGHT;
                    while (i < aVar.f3346be) {
                        ConstraintWidget constraintWidget2 = aVar.f3345bd[i];
                        if (c || constraintWidget2.m41146E() != 8) {
                            DependencyNode fVar2 = constraintWidget2.f3092l.f3212k;
                            fVar2.f3155k.add(this.f3211j);
                            this.f3211j.f3156l.add(fVar2);
                        }
                        i++;
                    }
                    m40963a(this.f3205d.f3092l.f3211j);
                    m40963a(this.f3205d.f3092l.f3212k);
                    return;
                case 2:
                    this.f3211j.f3149e = DependencyNode.EnumC0398a.TOP;
                    while (i < aVar.f3346be) {
                        ConstraintWidget constraintWidget3 = aVar.f3345bd[i];
                        if (c || constraintWidget3.m41146E() != 8) {
                            DependencyNode fVar3 = constraintWidget3.f3093m.f3211j;
                            fVar3.f3155k.add(this.f3211j);
                            this.f3211j.f3156l.add(fVar3);
                        }
                        i++;
                    }
                    m40963a(this.f3205d.f3093m.f3211j);
                    m40963a(this.f3205d.f3093m.f3212k);
                    return;
                case 3:
                    this.f3211j.f3149e = DependencyNode.EnumC0398a.BOTTOM;
                    while (i < aVar.f3346be) {
                        ConstraintWidget constraintWidget4 = aVar.f3345bd[i];
                        if (c || constraintWidget4.m41146E() != 8) {
                            DependencyNode fVar4 = constraintWidget4.f3093m.f3212k;
                            fVar4.f3155k.add(this.f3211j);
                            this.f3211j.f3156l.add(fVar4);
                        }
                        i++;
                    }
                    m40963a(this.f3205d.f3093m.f3211j);
                    m40963a(this.f3205d.f3093m.f3212k);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun, androidx.constraintlayout.solver.widgets.p018a.Dependency
    /* renamed from: a */
    public void mo40932a(Dependency dVar) {
        Barrier aVar = (Barrier) this.f3205d;
        int b = aVar.m41019b();
        int i = -1;
        int i2 = 0;
        for (DependencyNode fVar : this.f3211j.f3156l) {
            int i3 = fVar.f3151g;
            if (i == -1 || i3 < i) {
                i = i3;
            }
            if (i2 < i3) {
                i2 = i3;
            }
        }
        if (b == 0 || b == 2) {
            this.f3211j.mo40979a(i + aVar.m41015g());
        } else {
            this.f3211j.mo40979a(i2 + aVar.m41015g());
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: e */
    public void mo40922e() {
        if (this.f3205d instanceof Barrier) {
            int b = ((Barrier) this.f3205d).m41019b();
            if (b == 0 || b == 1) {
                this.f3205d.m41045n(this.f3211j.f3151g);
            } else {
                this.f3205d.m41043o(this.f3211j.f3151g);
            }
        }
    }
}
