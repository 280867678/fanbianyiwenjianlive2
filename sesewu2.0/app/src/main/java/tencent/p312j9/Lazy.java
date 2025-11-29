package tencent.p312j9;

import tencent.p220ga.Provider;

/* renamed from: tencent.j9.a0 */
/* loaded from: classes.dex */
public class Lazy<T> implements Provider<T> {

    /* renamed from: c */
    public static final Object f11673c = new Object();

    /* renamed from: a */
    public volatile Object f11674a = f11673c;

    /* renamed from: b */
    public volatile Provider<T> f11675b;

    public Lazy(Provider<T> bVar) {
        this.f11675b = bVar;
    }

    @Override // tencent.p220ga.Provider
    public T get() {
        T t = (T) this.f11674a;
        Object obj = f11673c;
        if (t == obj) {
            synchronized (this) {
                t = this.f11674a;
                if (t == obj) {
                    t = this.f11675b.get();
                    this.f11674a = t;
                    this.f11675b = null;
                }
            }
        }
        return t;
    }
}
