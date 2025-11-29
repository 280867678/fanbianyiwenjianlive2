package d.b.a.u.l;

import d.b.a.q.a;
import d.b.a.u.l.j;

/* compiled from: ViewPropertyAnimationFactory.java */
/* loaded from: classes.dex */
public class i<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final j.a f7245a;

    /* renamed from: b  reason: collision with root package name */
    private j<R> f7246b;

    public i(j.a aVar) {
        this.f7245a = aVar;
    }

    @Override // d.b.a.u.l.g
    public f<R> a(a aVar, boolean z) {
        if (aVar == a.MEMORY_CACHE || !z) {
            return e.a();
        }
        if (this.f7246b == null) {
            this.f7246b = new j<>(this.f7245a);
        }
        return this.f7246b;
    }
}
