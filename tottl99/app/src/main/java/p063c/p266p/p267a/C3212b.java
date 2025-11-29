package p063c.p266p.p267a;

import javax.annotation.ParametersAreNonnullByDefault;
import p063c.p266p.p267a.p269f.C3223a;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6886i;

@ParametersAreNonnullByDefault
/* renamed from: c.p.a.b */
/* loaded from: classes.dex */
public final class C3212b<T> implements AbstractC6886i<T, T> {

    /* renamed from: a */
    final AbstractC6883g<?> f13281a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3212b(AbstractC6883g<?> abstractC6883g) {
        C3223a.m15060a(abstractC6883g, "observable == null");
        this.f13281a = abstractC6883g;
    }

    @Override // p393d.p394a.AbstractC6886i
    /* renamed from: a */
    public AbstractC6885h<T> mo6762a(AbstractC6883g<T> abstractC6883g) {
        return abstractC6883g.mo24596C(this.f13281a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3212b.class == obj.getClass()) {
            return this.f13281a.equals(((C3212b) obj).f13281a);
        }
        return false;
    }

    public int hashCode() {
        return this.f13281a.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.f13281a + '}';
    }
}
