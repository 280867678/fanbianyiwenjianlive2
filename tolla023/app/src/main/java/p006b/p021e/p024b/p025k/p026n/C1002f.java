package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.List;

/* renamed from: b.e.b.k.n.f */
/* loaded from: classes.dex */
public class C1002f implements AbstractC1000d {

    /* renamed from: d */
    AbstractC1016p f5342d;

    /* renamed from: f */
    int f5344f;

    /* renamed from: g */
    public int f5345g;

    /* renamed from: a */
    public AbstractC1000d f5339a = null;

    /* renamed from: b */
    public boolean f5340b = false;

    /* renamed from: c */
    public boolean f5341c = false;

    /* renamed from: e */
    EnumC1003a f5343e = EnumC1003a.UNKNOWN;

    /* renamed from: h */
    int f5346h = 1;

    /* renamed from: i */
    C1004g f5347i = null;

    /* renamed from: j */
    public boolean f5348j = false;

    /* renamed from: k */
    List<AbstractC1000d> f5349k = new ArrayList();

    /* renamed from: l */
    List<C1002f> f5350l = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.f$a */
    /* loaded from: classes.dex */
    public enum EnumC1003a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C1002f(AbstractC1016p abstractC1016p) {
        this.f5342d = abstractC1016p;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    public void mo23087a(AbstractC1000d abstractC1000d) {
        for (C1002f c1002f : this.f5350l) {
            if (!c1002f.f5348j) {
                return;
            }
        }
        this.f5341c = true;
        AbstractC1000d abstractC1000d2 = this.f5339a;
        if (abstractC1000d2 != null) {
            abstractC1000d2.mo23087a(this);
        }
        if (this.f5340b) {
            this.f5342d.mo23087a(this);
            return;
        }
        C1002f c1002f2 = null;
        int i = 0;
        for (C1002f c1002f3 : this.f5350l) {
            if (!(c1002f3 instanceof C1004g)) {
                i++;
                c1002f2 = c1002f3;
            }
        }
        if (c1002f2 != null && i == 1 && c1002f2.f5348j) {
            C1004g c1004g = this.f5347i;
            if (c1004g != null) {
                if (!c1004g.f5348j) {
                    return;
                }
                this.f5344f = this.f5346h * c1004g.f5345g;
            }
            mo23120d(c1002f2.f5345g + this.f5344f);
        }
        AbstractC1000d abstractC1000d3 = this.f5339a;
        if (abstractC1000d3 == null) {
            return;
        }
        abstractC1000d3.mo23087a(this);
    }

    /* renamed from: b */
    public void m23122b(AbstractC1000d abstractC1000d) {
        this.f5349k.add(abstractC1000d);
        if (this.f5348j) {
            abstractC1000d.mo23087a(abstractC1000d);
        }
    }

    /* renamed from: c */
    public void m23121c() {
        this.f5350l.clear();
        this.f5349k.clear();
        this.f5348j = false;
        this.f5345g = 0;
        this.f5341c = false;
        this.f5340b = false;
    }

    /* renamed from: d */
    public void mo23120d(int i) {
        if (this.f5348j) {
            return;
        }
        this.f5348j = true;
        this.f5345g = i;
        for (AbstractC1000d abstractC1000d : this.f5349k) {
            abstractC1000d.mo23087a(abstractC1000d);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5342d.f5382b.m23297u());
        sb.append(":");
        sb.append(this.f5343e);
        sb.append("(");
        sb.append(this.f5348j ? Integer.valueOf(this.f5345g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f5350l.size());
        sb.append(":d=");
        sb.append(this.f5349k.size());
        sb.append(">");
        return sb.toString();
    }
}
