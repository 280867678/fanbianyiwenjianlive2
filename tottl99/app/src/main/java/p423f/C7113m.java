package p423f;

import java.io.Serializable;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.m */
/* loaded from: classes2.dex */
public final class C7113m<T> implements AbstractC7103e<T>, Serializable {

    /* renamed from: a */
    private AbstractC7198a<? extends T> f26287a;

    /* renamed from: b */
    private volatile Object f26288b;

    /* renamed from: c */
    private final Object f26289c;

    public C7113m(AbstractC7198a<? extends T> abstractC7198a, Object obj) {
        C7234l.m30617e(abstractC7198a, "initializer");
        this.f26287a = abstractC7198a;
        this.f26288b = C7116p.f26293a;
        this.f26289c = obj == null ? this : obj;
    }

    public /* synthetic */ C7113m(AbstractC7198a abstractC7198a, Object obj, int i, C7229g c7229g) {
        this(abstractC7198a, (i & 2) != 0 ? null : obj);
    }

    /* renamed from: a */
    public boolean mo24831a() {
        return this.f26288b != C7116p.f26293a;
    }

    @Override // p423f.AbstractC7103e
    public T getValue() {
        T t;
        T t2 = (T) this.f26288b;
        C7116p c7116p = C7116p.f26293a;
        if (t2 != c7116p) {
            return t2;
        }
        synchronized (this.f26289c) {
            t = (T) this.f26288b;
            if (t == c7116p) {
                AbstractC7198a<? extends T> abstractC7198a = this.f26287a;
                C7234l.m30615c(abstractC7198a);
                t = abstractC7198a.mo21221b();
                this.f26288b = t;
                this.f26287a = null;
            }
        }
        return t;
    }

    public String toString() {
        return mo24831a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
