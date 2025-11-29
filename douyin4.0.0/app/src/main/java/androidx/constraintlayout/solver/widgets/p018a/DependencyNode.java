package androidx.constraintlayout.solver.widgets.p018a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.constraintlayout.solver.widgets.a.f */
/* loaded from: classes.dex */
public class DependencyNode implements Dependency {

    /* renamed from: d */
    WidgetRun f3148d;

    /* renamed from: f */
    int f3150f;

    /* renamed from: g */
    public int f3151g;

    /* renamed from: a */
    public Dependency f3145a = null;

    /* renamed from: b */
    public boolean f3146b = false;

    /* renamed from: c */
    public boolean f3147c = false;

    /* renamed from: e */
    EnumC0398a f3149e = EnumC0398a.UNKNOWN;

    /* renamed from: h */
    int f3152h = 1;

    /* renamed from: i */
    DimensionDependency f3153i = null;

    /* renamed from: j */
    public boolean f3154j = false;

    /* renamed from: k */
    List<Dependency> f3155k = new ArrayList();

    /* renamed from: l */
    List<DependencyNode> f3156l = new ArrayList();

    /* compiled from: DependencyNode.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.a.f$a */
    /* loaded from: classes.dex */
    enum EnumC0398a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun pVar) {
        this.f3148d = pVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3148d.f3205d.m41145F());
        sb.append(":");
        sb.append(this.f3149e);
        sb.append("(");
        sb.append(this.f3154j ? Integer.valueOf(this.f3151g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f3156l.size());
        sb.append(":d=");
        sb.append(this.f3155k.size());
        sb.append(">");
        return sb.toString();
    }

    /* renamed from: a */
    public void mo40979a(int i) {
        if (!this.f3154j) {
            this.f3154j = true;
            this.f3151g = i;
            for (Dependency dVar : this.f3155k) {
                dVar.mo40932a(dVar);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.Dependency
    /* renamed from: a */
    public void mo40932a(Dependency dVar) {
        for (DependencyNode fVar : this.f3156l) {
            if (!fVar.f3154j) {
                return;
            }
        }
        this.f3147c = true;
        Dependency dVar2 = this.f3145a;
        if (dVar2 != null) {
            dVar2.mo40932a(this);
        }
        if (this.f3146b) {
            this.f3148d.mo40932a(this);
            return;
        }
        DependencyNode fVar2 = null;
        int i = 0;
        for (DependencyNode fVar3 : this.f3156l) {
            if (!(fVar3 instanceof DimensionDependency)) {
                i++;
                fVar2 = fVar3;
            }
        }
        if (fVar2 != null && i == 1 && fVar2.f3154j) {
            DimensionDependency gVar = this.f3153i;
            if (gVar != null) {
                if (gVar.f3154j) {
                    this.f3150f = this.f3152h * this.f3153i.f3151g;
                } else {
                    return;
                }
            }
            mo40979a(fVar2.f3151g + this.f3150f);
        }
        Dependency dVar3 = this.f3145a;
        if (dVar3 != null) {
            dVar3.mo40932a(this);
        }
    }

    /* renamed from: b */
    public void m40980b(Dependency dVar) {
        this.f3155k.add(dVar);
        if (this.f3154j) {
            dVar.mo40932a(dVar);
        }
    }

    /* renamed from: a */
    public String m40982a() {
        String str;
        String F = this.f3148d.f3205d.m41145F();
        if (this.f3149e == EnumC0398a.LEFT || this.f3149e == EnumC0398a.RIGHT) {
            str = F + "_HORIZONTAL";
        } else {
            str = F + "_VERTICAL";
        }
        return str + ":" + this.f3149e.name();
    }

    /* renamed from: b */
    public void m40981b() {
        this.f3156l.clear();
        this.f3155k.clear();
        this.f3154j = false;
        this.f3151g = 0;
        this.f3147c = false;
        this.f3146b = false;
    }
}
