package tencent.p798z;

import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.z.f */
/* loaded from: classes.dex */
public class DependencyNode implements AbstractC7116d {

    /* renamed from: d */
    public WidgetRun f26792d;

    /* renamed from: f */
    public int f26794f;

    /* renamed from: g */
    public int f26795g;

    /* renamed from: a */
    public AbstractC7116d f26789a = null;

    /* renamed from: b */
    public boolean f26790b = false;

    /* renamed from: c */
    public boolean f26791c = false;

    /* renamed from: e */
    public EnumC7117a f26793e = EnumC7117a.UNKNOWN;

    /* renamed from: h */
    public int f26796h = 1;

    /* renamed from: i */
    public DimensionDependency f26797i = null;

    /* renamed from: j */
    public boolean f26798j = false;

    /* renamed from: k */
    public List<AbstractC7116d> f26799k = new ArrayList();

    /* renamed from: l */
    public List<DependencyNode> f26800l = new ArrayList();

    /* compiled from: DependencyNode.java */
    /* renamed from: tencent.z.f$a */
    /* loaded from: classes.dex */
    public enum EnumC7117a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun mVar) {
        this.f26792d = mVar;
    }

    @Override // tencent.p798z.AbstractC7116d
    /* renamed from: a */
    public void mo453a(AbstractC7116d dVar) {
        for (DependencyNode fVar : this.f26800l) {
            if (!fVar.f26798j) {
                return;
            }
        }
        this.f26791c = true;
        AbstractC7116d dVar2 = this.f26789a;
        if (dVar2 != null) {
            dVar2.mo453a(this);
        }
        if (this.f26790b) {
            this.f26792d.mo453a(this);
            return;
        }
        DependencyNode fVar2 = null;
        int i = 0;
        for (DependencyNode fVar3 : this.f26800l) {
            if (!(fVar3 instanceof DimensionDependency)) {
                i++;
                fVar2 = fVar3;
            }
        }
        if (fVar2 != null && i == 1 && fVar2.f26798j) {
            DimensionDependency gVar = this.f26797i;
            if (gVar != null) {
                if (gVar.f26798j) {
                    this.f26794f = this.f26796h * gVar.f26795g;
                } else {
                    return;
                }
            }
            mo461c(fVar2.f26795g + this.f26794f);
        }
        AbstractC7116d dVar3 = this.f26789a;
        if (dVar3 != null) {
            dVar3.mo453a(this);
        }
    }

    /* renamed from: b */
    public void m462b() {
        this.f26800l.clear();
        this.f26799k.clear();
        this.f26798j = false;
        this.f26795g = 0;
        this.f26791c = false;
        this.f26790b = false;
    }

    /* renamed from: c */
    public void mo461c(int i) {
        if (!this.f26798j) {
            this.f26798j = true;
            this.f26795g = i;
            for (AbstractC7116d dVar : this.f26799k) {
                dVar.mo453a(dVar);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26792d.f26818b.f25688f0);
        sb.append(":");
        sb.append(this.f26793e);
        sb.append("(");
        sb.append(this.f26798j ? Integer.valueOf(this.f26795g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f26800l.size());
        sb.append(":d=");
        sb.append(this.f26799k.size());
        sb.append(">");
        return sb.toString();
    }
}
