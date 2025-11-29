package d;

import d.j.a.a;
import d.j.b.d;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class c<T> implements a<T>, Serializable {

    /* renamed from: b  reason: collision with root package name */
    public a<? extends T> f2881b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Object f2882c = d.f2884a;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2883d = this;

    public c(a aVar, Object obj, int i) {
        int i2 = i & 2;
        d.d(aVar, "initializer");
        this.f2881b = aVar;
    }

    @Override // d.a
    public T getValue() {
        T t;
        T t2 = (T) this.f2882c;
        d dVar = d.f2884a;
        if (t2 != dVar) {
            return t2;
        }
        synchronized (this.f2883d) {
            t = (T) this.f2882c;
            if (t == dVar) {
                a<? extends T> aVar = this.f2881b;
                d.b(aVar);
                t = (T) aVar.b();
                this.f2882c = t;
                this.f2881b = null;
            }
        }
        return t;
    }

    public String toString() {
        return this.f2882c != d.f2884a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
