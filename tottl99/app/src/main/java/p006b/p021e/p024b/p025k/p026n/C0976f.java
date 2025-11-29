package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.List;

/* renamed from: b.e.b.k.n.f */
/* loaded from: classes.dex */
public class C0976f implements AbstractC0974d {

    /* renamed from: d */
    AbstractC0990p f5351d;

    /* renamed from: f */
    int f5353f;

    /* renamed from: g */
    public int f5354g;

    /* renamed from: a */
    public AbstractC0974d f5348a = null;

    /* renamed from: b */
    public boolean f5349b = false;

    /* renamed from: c */
    public boolean f5350c = false;

    /* renamed from: e */
    EnumC0977a f5352e = EnumC0977a.UNKNOWN;

    /* renamed from: h */
    int f5355h = 1;

    /* renamed from: i */
    C0978g f5356i = null;

    /* renamed from: j */
    public boolean f5357j = false;

    /* renamed from: k */
    List<AbstractC0974d> f5358k = new ArrayList();

    /* renamed from: l */
    List<C0976f> f5359l = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.f$a */
    /* loaded from: classes.dex */
    public enum EnumC0977a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C0976f(AbstractC0990p abstractC0990p) {
        this.f5351d = abstractC0990p;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC0974d
    /* renamed from: a */
    public void mo5767a(AbstractC0974d abstractC0974d) {
        for (C0976f c0976f : this.f5359l) {
            if (!c0976f.f5357j) {
                return;
            }
        }
        this.f5350c = true;
        AbstractC0974d abstractC0974d2 = this.f5348a;
        if (abstractC0974d2 != null) {
            abstractC0974d2.mo5767a(this);
        }
        if (this.f5349b) {
            this.f5351d.mo5767a(this);
            return;
        }
        C0976f c0976f2 = null;
        int i = 0;
        for (C0976f c0976f3 : this.f5359l) {
            if (!(c0976f3 instanceof C0978g)) {
                i++;
                c0976f2 = c0976f3;
            }
        }
        if (c0976f2 != null && i == 1 && c0976f2.f5357j) {
            C0978g c0978g = this.f5356i;
            if (c0978g != null) {
                if (!c0978g.f5357j) {
                    return;
                }
                this.f5353f = this.f5355h * c0978g.f5354g;
            }
            mo5785d(c0976f2.f5354g + this.f5353f);
        }
        AbstractC0974d abstractC0974d3 = this.f5348a;
        if (abstractC0974d3 == null) {
            return;
        }
        abstractC0974d3.mo5767a(this);
    }

    /* renamed from: b */
    public void mo5783b(AbstractC0974d abstractC0974d) {
        this.f5358k.add(abstractC0974d);
        if (this.f5357j) {
            abstractC0974d.mo5767a(abstractC0974d);
        }
    }

    /* renamed from: c */
    public void mo5784c() {
        this.f5359l.clear();
        this.f5358k.clear();
        this.f5357j = false;
        this.f5354g = 0;
        this.f5350c = false;
        this.f5349b = false;
    }

    /* renamed from: d */
    public void mo5785d(int i) {
        if (this.f5357j) {
            return;
        }
        this.f5357j = true;
        this.f5354g = i;
        for (AbstractC0974d abstractC0974d : this.f5358k) {
            abstractC0974d.mo5767a(abstractC0974d);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5351d.f5391b.mo5660u());
        sb.append(":");
        sb.append(this.f5352e);
        sb.append("(");
        sb.append(this.f5357j ? Integer.valueOf(this.f5354g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f5359l.size());
        sb.append(":d=");
        sb.append(this.f5358k.size());
        sb.append(">");
        return sb.toString();
    }
}
