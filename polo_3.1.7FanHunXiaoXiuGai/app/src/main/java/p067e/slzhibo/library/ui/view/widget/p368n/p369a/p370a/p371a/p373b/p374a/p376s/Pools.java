package p067e.slzhibo.library.ui.view.widget.p368n.p369a.p370a.p371a.p373b.p374a.p376s;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.s.e */
/* loaded from: classes2.dex */
public class Pools {
    /* renamed from: a */
    public static <T extends Poolable<T>> Pool<T> m2288a(PoolableManager<T> dVar, int i) {
        return new FinitePool(dVar, i);
    }
}
