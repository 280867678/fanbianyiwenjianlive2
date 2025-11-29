package p063c.p266p.p267a;

import javax.annotation.ParametersAreNonnullByDefault;
import p063c.p266p.p267a.p269f.C3241a;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6913i;

@ParametersAreNonnullByDefault
/* renamed from: c.p.a.b */
/* loaded from: classes.dex */
public final class C3230b<T> implements AbstractC6913i<T, T> {

    /* renamed from: a */
    final AbstractC6910g<?> f13287a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3230b(AbstractC6910g<?> abstractC6910g) {
        C3241a.m14728a(abstractC6910g, "observable == null");
        this.f13287a = abstractC6910g;
    }

    @Override // p392d.p393a.AbstractC6913i
    /* renamed from: a */
    public AbstractC6912h<T> mo2439a(AbstractC6910g<T> abstractC6910g) {
        return abstractC6910g.m2461C(this.f13287a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3230b.class == obj.getClass()) {
            return this.f13287a.equals(((C3230b) obj).f13287a);
        }
        return false;
    }

    public int hashCode() {
        return this.f13287a.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.f13287a + '}';
    }
}
