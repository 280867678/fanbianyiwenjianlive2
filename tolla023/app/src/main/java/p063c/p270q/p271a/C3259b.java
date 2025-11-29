package p063c.p270q.p271a;

import javax.annotation.ParametersAreNonnullByDefault;
import p063c.p270q.p271a.p273f.C3270a;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7255i;

@ParametersAreNonnullByDefault
/* renamed from: c.q.a.b */
/* loaded from: classes.dex */
public final class C3259b<T> implements AbstractC7255i<T, T> {

    /* renamed from: a */
    final AbstractC7252g<?> f13342a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3259b(AbstractC7252g<?> abstractC7252g) {
        C3270a.m15715a(abstractC7252g, "observable == null");
        this.f13342a = abstractC7252g;
    }

    @Override // p397d.p398a.AbstractC7255i
    /* renamed from: a */
    public AbstractC7254h<T> mo2568a(AbstractC7252g<T> abstractC7252g) {
        return abstractC7252g.m2590C(this.f13342a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3259b.class == obj.getClass()) {
            return this.f13342a.equals(((C3259b) obj).f13342a);
        }
        return false;
    }

    public int hashCode() {
        return this.f13342a.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.f13342a + '}';
    }
}
