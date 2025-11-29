package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Guideline;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GuidelineReference.java */
/* renamed from: androidx.constraintlayout.solver.widgets.a.j */
/* loaded from: classes.dex */
public class C0399j extends WidgetRun {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: a */
    public boolean mo40937a() {
        return false;
    }

    public C0399j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f3092l.mo40925c();
        constraintWidget.f3093m.mo40925c();
        this.f3209h = ((Guideline) constraintWidget).m40791f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: c */
    public void mo40925c() {
        this.f3211j.m40981b();
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: d */
    void mo40923d() {
        this.f3211j.f3154j = false;
        this.f3212k.f3154j = false;
    }

    /* renamed from: a */
    private void m40964a(DependencyNode fVar) {
        this.f3211j.f3155k.add(fVar);
        fVar.f3156l.add(this.f3211j);
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun, androidx.constraintlayout.solver.widgets.p018a.Dependency
    /* renamed from: a */
    public void mo40932a(Dependency dVar) {
        if (this.f3211j.f3147c && !this.f3211j.f3154j) {
            this.f3211j.mo40979a((int) ((this.f3211j.f3156l.get(0).f3151g * ((Guideline) this.f3205d).m40790g()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: f */
    public void mo40921f() {
        Guideline fVar = (Guideline) this.f3205d;
        int h = fVar.m40789h();
        int i = fVar.m40788i();
        fVar.m40790g();
        if (fVar.m40791f() == 1) {
            if (h != -1) {
                this.f3211j.f3156l.add(this.f3205d.f3058al.f3092l.f3211j);
                this.f3205d.f3058al.f3092l.f3211j.f3155k.add(this.f3211j);
                this.f3211j.f3150f = h;
            } else if (i != -1) {
                this.f3211j.f3156l.add(this.f3205d.f3058al.f3092l.f3212k);
                this.f3205d.f3058al.f3092l.f3212k.f3155k.add(this.f3211j);
                this.f3211j.f3150f = -i;
            } else {
                this.f3211j.f3146b = true;
                this.f3211j.f3156l.add(this.f3205d.f3058al.f3092l.f3212k);
                this.f3205d.f3058al.f3092l.f3212k.f3155k.add(this.f3211j);
            }
            m40964a(this.f3205d.f3092l.f3211j);
            m40964a(this.f3205d.f3092l.f3212k);
            return;
        }
        if (h != -1) {
            this.f3211j.f3156l.add(this.f3205d.f3058al.f3093m.f3211j);
            this.f3205d.f3058al.f3093m.f3211j.f3155k.add(this.f3211j);
            this.f3211j.f3150f = h;
        } else if (i != -1) {
            this.f3211j.f3156l.add(this.f3205d.f3058al.f3093m.f3212k);
            this.f3205d.f3058al.f3093m.f3212k.f3155k.add(this.f3211j);
            this.f3211j.f3150f = -i;
        } else {
            this.f3211j.f3146b = true;
            this.f3211j.f3156l.add(this.f3205d.f3058al.f3093m.f3212k);
            this.f3205d.f3058al.f3093m.f3212k.f3155k.add(this.f3211j);
        }
        m40964a(this.f3205d.f3093m.f3211j);
        m40964a(this.f3205d.f3093m.f3212k);
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.WidgetRun
    /* renamed from: e */
    public void mo40922e() {
        if (((Guideline) this.f3205d).m40791f() == 1) {
            this.f3205d.m41045n(this.f3211j.f3151g);
        } else {
            this.f3205d.m41043o(this.f3211j.f3151g);
        }
    }
}
