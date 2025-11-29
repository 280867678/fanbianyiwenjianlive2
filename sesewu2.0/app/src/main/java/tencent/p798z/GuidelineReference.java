package tencent.p798z;

import tencent.p767y.ConstraintWidget;
import tencent.p767y.Guideline;

/* renamed from: tencent.z.h */
/* loaded from: classes.dex */
public class GuidelineReference extends WidgetRun {
    public GuidelineReference(ConstraintWidget dVar) {
        super(dVar);
        dVar.f25683d.mo448f();
        dVar.f25685e.mo448f();
        this.f26822f = ((Guideline) dVar).f25794G0;
    }

    @Override // tencent.p798z.WidgetRun, tencent.p798z.AbstractC7116d
    /* renamed from: a */
    public void mo453a(AbstractC7116d dVar) {
        DependencyNode fVar = this.f26824h;
        if (fVar.f26791c && !fVar.f26798j) {
            this.f26824h.mo461c((int) ((fVar.f26800l.get(0).f26795g * ((Guideline) this.f26818b).f25790C0) + 0.5f));
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: d */
    public void mo450d() {
        ConstraintWidget dVar = this.f26818b;
        Guideline gVar = (Guideline) dVar;
        int i = gVar.f25791D0;
        int i2 = gVar.f25792E0;
        if (gVar.f25794G0 == 1) {
            if (i != -1) {
                this.f26824h.f26800l.add(dVar.f25663M.f25683d.f26824h);
                this.f26818b.f25663M.f25683d.f26824h.f26799k.add(this.f26824h);
                this.f26824h.f26794f = i;
            } else if (i2 != -1) {
                this.f26824h.f26800l.add(dVar.f25663M.f25683d.f26825i);
                this.f26818b.f25663M.f25683d.f26825i.f26799k.add(this.f26824h);
                this.f26824h.f26794f = -i2;
            } else {
                DependencyNode fVar = this.f26824h;
                fVar.f26790b = true;
                fVar.f26800l.add(dVar.f25663M.f25683d.f26825i);
                this.f26818b.f25663M.f25683d.f26825i.f26799k.add(this.f26824h);
            }
            m460m(this.f26818b.f25683d.f26824h);
            m460m(this.f26818b.f25683d.f26825i);
            return;
        }
        if (i != -1) {
            this.f26824h.f26800l.add(dVar.f25663M.f25685e.f26824h);
            this.f26818b.f25663M.f25685e.f26824h.f26799k.add(this.f26824h);
            this.f26824h.f26794f = i;
        } else if (i2 != -1) {
            this.f26824h.f26800l.add(dVar.f25663M.f25685e.f26825i);
            this.f26818b.f25663M.f25685e.f26825i.f26799k.add(this.f26824h);
            this.f26824h.f26794f = -i2;
        } else {
            DependencyNode fVar2 = this.f26824h;
            fVar2.f26790b = true;
            fVar2.f26800l.add(dVar.f25663M.f25685e.f26825i);
            this.f26818b.f25663M.f25685e.f26825i.f26799k.add(this.f26824h);
        }
        m460m(this.f26818b.f25685e.f26824h);
        m460m(this.f26818b.f25685e.f26825i);
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: e */
    public void mo449e() {
        ConstraintWidget dVar = this.f26818b;
        if (((Guideline) dVar).f25794G0 == 1) {
            dVar.f25668R = this.f26824h.f26795g;
        } else {
            dVar.f25669S = this.f26824h.f26795g;
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: f */
    public void mo448f() {
        this.f26824h.m462b();
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: k */
    public boolean mo443k() {
        return false;
    }

    /* renamed from: m */
    public final void m460m(DependencyNode fVar) {
        this.f26824h.f26799k.add(fVar);
        fVar.f26800l.add(this.f26824h);
    }
}
