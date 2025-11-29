package androidx.constraintlayout.solver.widgets.m;

import java.util.ArrayList;
import java.util.List;

/* compiled from: DependencyNode.java */
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: d  reason: collision with root package name */
    p f526d;
    int f;
    public int g;

    /* renamed from: a  reason: collision with root package name */
    public d f523a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f524b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f525c = false;
    a e = a.UNKNOWN;
    int h = 1;
    g i = null;
    public boolean j = false;
    List<d> k = new ArrayList();
    List<f> l = new ArrayList();

    /* compiled from: DependencyNode.java */
    /* loaded from: classes.dex */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f526d = pVar;
    }

    public void a(int i) {
        if (!this.j) {
            this.j = true;
            this.g = i;
            for (d dVar : this.k) {
                dVar.a(dVar);
            }
        }
    }

    public void b(d dVar) {
        this.k.add(dVar);
        if (this.j) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f526d.f547b.k());
        sb.append(":");
        sb.append(this.e);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }

    public String b() {
        String str;
        String k = this.f526d.f547b.k();
        a aVar = this.e;
        if (aVar == a.LEFT || aVar == a.RIGHT) {
            str = k + "_HORIZONTAL";
        } else {
            str = k + "_VERTICAL";
        }
        return str + ":" + this.e.name();
    }

    @Override // androidx.constraintlayout.solver.widgets.m.d
    public void a(d dVar) {
        for (f fVar : this.l) {
            if (!fVar.j) {
                return;
            }
        }
        this.f525c = true;
        d dVar2 = this.f523a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f524b) {
            this.f526d.a(this);
            return;
        }
        f fVar2 = null;
        int i = 0;
        for (f fVar3 : this.l) {
            if (!(fVar3 instanceof g)) {
                i++;
                fVar2 = fVar3;
            }
        }
        if (fVar2 != null && i == 1 && fVar2.j) {
            g gVar = this.i;
            if (gVar != null) {
                if (gVar.j) {
                    this.f = this.h * gVar.g;
                } else {
                    return;
                }
            }
            a(fVar2.g + this.f);
        }
        d dVar3 = this.f523a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void a() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.f525c = false;
        this.f524b = false;
    }
}
