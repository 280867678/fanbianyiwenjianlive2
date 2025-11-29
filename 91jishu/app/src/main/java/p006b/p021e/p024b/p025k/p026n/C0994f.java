package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.List;

/* renamed from: b.e.b.k.n.f */
/* loaded from: classes.dex */
public class C0994f implements AbstractC0992d {

    /* renamed from: d */
    AbstractC1008p f5357d;

    /* renamed from: f */
    int f5359f;

    /* renamed from: g */
    public int f5360g;

    /* renamed from: a */
    public AbstractC0992d f5354a = null;

    /* renamed from: b */
    public boolean f5355b = false;

    /* renamed from: c */
    public boolean f5356c = false;

    /* renamed from: e */
    EnumC0995a f5358e = EnumC0995a.UNKNOWN;

    /* renamed from: h */
    int f5361h = 1;

    /* renamed from: i */
    C0996g f5362i = null;

    /* renamed from: j */
    public boolean f5363j = false;

    /* renamed from: k */
    List<AbstractC0992d> f5364k = new ArrayList();

    /* renamed from: l */
    List<C0994f> f5365l = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.f$a */
    /* loaded from: classes.dex */
    public enum EnumC0995a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C0994f(AbstractC1008p abstractC1008p) {
        this.f5357d = abstractC1008p;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    public void mo22042a(AbstractC0992d abstractC0992d) {
        for (C0994f c0994f : this.f5365l) {
            if (!c0994f.f5363j) {
                return;
            }
        }
        this.f5356c = true;
        AbstractC0992d abstractC0992d2 = this.f5354a;
        if (abstractC0992d2 != null) {
            abstractC0992d2.mo22042a(this);
        }
        if (this.f5355b) {
            this.f5357d.mo22042a(this);
            return;
        }
        C0994f c0994f2 = null;
        int i = 0;
        for (C0994f c0994f3 : this.f5365l) {
            if (!(c0994f3 instanceof C0996g)) {
                i++;
                c0994f2 = c0994f3;
            }
        }
        if (c0994f2 != null && i == 1 && c0994f2.f5363j) {
            C0996g c0996g = this.f5362i;
            if (c0996g != null) {
                if (!c0996g.f5363j) {
                    return;
                }
                this.f5359f = this.f5361h * c0996g.f5360g;
            }
            mo22075d(c0994f2.f5360g + this.f5359f);
        }
        AbstractC0992d abstractC0992d3 = this.f5354a;
        if (abstractC0992d3 == null) {
            return;
        }
        abstractC0992d3.mo22042a(this);
    }

    /* renamed from: b */
    public void m22077b(AbstractC0992d abstractC0992d) {
        this.f5364k.add(abstractC0992d);
        if (this.f5363j) {
            abstractC0992d.mo22042a(abstractC0992d);
        }
    }

    /* renamed from: c */
    public void m22076c() {
        this.f5365l.clear();
        this.f5364k.clear();
        this.f5363j = false;
        this.f5360g = 0;
        this.f5356c = false;
        this.f5355b = false;
    }

    /* renamed from: d */
    public void mo22075d(int i) {
        if (this.f5363j) {
            return;
        }
        this.f5363j = true;
        this.f5360g = i;
        for (AbstractC0992d abstractC0992d : this.f5364k) {
            abstractC0992d.mo22042a(abstractC0992d);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5357d.f5397b.m22252u());
        sb.append(":");
        sb.append(this.f5358e);
        sb.append("(");
        sb.append(this.f5363j ? Integer.valueOf(this.f5360g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f5365l.size());
        sb.append(":d=");
        sb.append(this.f5364k.size());
        sb.append(">");
        return sb.toString();
    }
}
