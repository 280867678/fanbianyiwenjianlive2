package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.Cache;
import java.util.ArrayList;

/* renamed from: android.support.constraint.a.a.q */
/* loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {

    /* renamed from: az */
    protected ArrayList<ConstraintWidget> f459az = new ArrayList<>();

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: f */
    public void mo25913f() {
        this.f459az.clear();
        super.mo25913f();
    }

    /* renamed from: b */
    public void m25915b(ConstraintWidget fVar) {
        this.f459az.add(fVar);
        if (fVar.m26015k() != null) {
            ((WidgetContainer) fVar.m26015k()).m25914c(fVar);
        }
        fVar.m26049a((ConstraintWidget) this);
    }

    /* renamed from: c */
    public void m25914c(ConstraintWidget fVar) {
        this.f459az.remove(fVar);
        fVar.m26049a((ConstraintWidget) null);
    }

    /* renamed from: T */
    public ConstraintWidgetContainer m25919T() {
        ConstraintWidget k = m26015k();
        ConstraintWidgetContainer gVar = this instanceof ConstraintWidgetContainer ? (ConstraintWidgetContainer) this : null;
        while (k != null) {
            ConstraintWidget k2 = k.m26015k();
            if (k instanceof ConstraintWidgetContainer) {
                gVar = (ConstraintWidgetContainer) k;
                k = k2;
            } else {
                k = k2;
            }
        }
        return gVar;
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: b */
    public void mo25916b(int i, int i2) {
        super.mo25916b(i, i2);
        int size = this.f459az.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f459az.get(i3).mo25916b(m25994v(), m25993w());
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: D */
    public void mo25921D() {
        super.mo25921D();
        ArrayList<ConstraintWidget> arrayList = this.f459az;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget fVar = this.f459az.get(i);
                fVar.mo25916b(m25997t(), m25995u());
                if (!(fVar instanceof ConstraintWidgetContainer)) {
                    fVar.mo25921D();
                }
            }
        }
    }

    /* renamed from: N */
    public void mo25920N() {
        mo25921D();
        ArrayList<ConstraintWidget> arrayList = this.f459az;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget fVar = this.f459az.get(i);
                if (fVar instanceof WidgetContainer) {
                    ((WidgetContainer) fVar).mo25920N();
                }
            }
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: a */
    public void mo25917a(Cache cVar) {
        super.mo25917a(cVar);
        int size = this.f459az.size();
        for (int i = 0; i < size; i++) {
            this.f459az.get(i).mo25917a(cVar);
        }
    }

    /* renamed from: U */
    public void m25918U() {
        this.f459az.clear();
    }
}
