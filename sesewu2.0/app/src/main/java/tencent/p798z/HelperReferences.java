package tencent.p798z;

import tencent.p767y.Barrier;
import tencent.p767y.ConstraintWidget;
import tencent.p798z.DependencyNode;

/* renamed from: tencent.z.i */
/* loaded from: classes.dex */
public class HelperReferences extends WidgetRun {
    public HelperReferences(ConstraintWidget dVar) {
        super(dVar);
    }

    @Override // tencent.p798z.WidgetRun, tencent.p798z.AbstractC7116d
    /* renamed from: a */
    public void mo453a(AbstractC7116d dVar) {
        Barrier aVar = (Barrier) this.f26818b;
        int i = aVar.f25609E0;
        int i2 = 0;
        int i3 = -1;
        for (DependencyNode fVar : this.f26824h.f26800l) {
            int i4 = fVar.f26795g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            this.f26824h.mo461c(i3 + aVar.f25611G0);
        } else {
            this.f26824h.mo461c(i2 + aVar.f25611G0);
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: d */
    public void mo450d() {
        ConstraintWidget dVar = this.f26818b;
        if (dVar instanceof Barrier) {
            DependencyNode fVar = this.f26824h;
            fVar.f26790b = true;
            Barrier aVar = (Barrier) dVar;
            int i = aVar.f25609E0;
            boolean z = aVar.f25610F0;
            int i2 = 0;
            if (i == 0) {
                fVar.f26793e = DependencyNode.EnumC7117a.LEFT;
                while (i2 < aVar.f25796D0) {
                    ConstraintWidget dVar2 = aVar.f25795C0[i2];
                    if (z || dVar2.f25686e0 != 8) {
                        DependencyNode fVar2 = dVar2.f25683d.f26824h;
                        fVar2.f26799k.add(this.f26824h);
                        this.f26824h.f26800l.add(fVar2);
                    }
                    i2++;
                }
                m459m(this.f26818b.f25683d.f26824h);
                m459m(this.f26818b.f25683d.f26825i);
            } else if (i == 1) {
                fVar.f26793e = DependencyNode.EnumC7117a.RIGHT;
                while (i2 < aVar.f25796D0) {
                    ConstraintWidget dVar3 = aVar.f25795C0[i2];
                    if (z || dVar3.f25686e0 != 8) {
                        DependencyNode fVar3 = dVar3.f25683d.f26825i;
                        fVar3.f26799k.add(this.f26824h);
                        this.f26824h.f26800l.add(fVar3);
                    }
                    i2++;
                }
                m459m(this.f26818b.f25683d.f26824h);
                m459m(this.f26818b.f25683d.f26825i);
            } else if (i == 2) {
                fVar.f26793e = DependencyNode.EnumC7117a.TOP;
                while (i2 < aVar.f25796D0) {
                    ConstraintWidget dVar4 = aVar.f25795C0[i2];
                    if (z || dVar4.f25686e0 != 8) {
                        DependencyNode fVar4 = dVar4.f25685e.f26824h;
                        fVar4.f26799k.add(this.f26824h);
                        this.f26824h.f26800l.add(fVar4);
                    }
                    i2++;
                }
                m459m(this.f26818b.f25685e.f26824h);
                m459m(this.f26818b.f25685e.f26825i);
            } else if (i == 3) {
                fVar.f26793e = DependencyNode.EnumC7117a.BOTTOM;
                while (i2 < aVar.f25796D0) {
                    ConstraintWidget dVar5 = aVar.f25795C0[i2];
                    if (z || dVar5.f25686e0 != 8) {
                        DependencyNode fVar5 = dVar5.f25685e.f26825i;
                        fVar5.f26799k.add(this.f26824h);
                        this.f26824h.f26800l.add(fVar5);
                    }
                    i2++;
                }
                m459m(this.f26818b.f25685e.f26824h);
                m459m(this.f26818b.f25685e.f26825i);
            }
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: e */
    public void mo449e() {
        ConstraintWidget dVar = this.f26818b;
        if (dVar instanceof Barrier) {
            int i = ((Barrier) dVar).f25609E0;
            if (i == 0 || i == 1) {
                dVar.f25668R = this.f26824h.f26795g;
            } else {
                dVar.f25669S = this.f26824h.f26795g;
            }
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: f */
    public void mo448f() {
        this.f26819c = null;
        this.f26824h.m462b();
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: k */
    public boolean mo443k() {
        return false;
    }

    /* renamed from: m */
    public final void m459m(DependencyNode fVar) {
        this.f26824h.f26799k.add(fVar);
        fVar.f26800l.add(this.f26824h);
    }
}
