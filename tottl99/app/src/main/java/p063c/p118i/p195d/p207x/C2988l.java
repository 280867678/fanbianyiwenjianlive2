package p063c.p118i.p195d.p207x;

import java.util.Map;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.l */
/* loaded from: classes.dex */
public final class C2988l extends AbstractC2992p {

    /* renamed from: i */
    private final AbstractC2992p f12631i = new C2981e();

    /* renamed from: r */
    private static C2927o m14242r(C2927o c2927o) {
        String mo10146f = c2927o.mo10146f();
        if (mo10146f.charAt(0) == '0') {
            C2927o c2927o2 = new C2927o(mo10146f.substring(1), null, c2927o.mo10145e(), EnumC2913a.UPC_A);
            if (c2927o.mo10144d() != null) {
                c2927o2.mo10147g(c2927o.mo10144d());
            }
            return c2927o2;
        }
        throw C2919g.m13951a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k, p063c.p118i.p195d.AbstractC2925m
    /* renamed from: a */
    public C2927o mo10136a(C2915c c2915c, Map<EnumC2917e, ?> map) {
        return m14242r(this.f12631i.mo10136a(c2915c, map));
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p, p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        return m14242r(this.f12631i.mo10279b(i, c2939a, map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: k */
    public int mo10280k(C2939a c2939a, int[] iArr, StringBuilder sb) {
        return this.f12631i.mo10280k(c2939a, iArr, sb);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: l */
    public C2927o mo10283l(int i, C2939a c2939a, int[] iArr, Map<EnumC2917e, ?> map) {
        return m14242r(this.f12631i.mo10283l(i, c2939a, iArr, map));
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: p */
    EnumC2913a mo10281p() {
        return EnumC2913a.UPC_A;
    }
}
