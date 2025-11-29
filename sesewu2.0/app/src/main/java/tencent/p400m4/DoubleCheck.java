package tencent.p400m4;

import tencent.p369l4.AbstractC3032a;
import tencent.p424ms.AbstractC3317a;

/* renamed from: tencent.m4.a */
/* loaded from: classes.dex */
public final class DoubleCheck<T> implements AbstractC3317a<T>, AbstractC3032a<T> {

    /* renamed from: c */
    public static final Object f13648c = new Object();

    /* renamed from: a */
    public volatile AbstractC3317a<T> f13649a;

    /* renamed from: b */
    public volatile Object f13650b = f13648c;

    public DoubleCheck(AbstractC3317a<T> aVar) {
        this.f13649a = aVar;
    }

    /* renamed from: a */
    public static Object m7070a(Object obj, Object obj2) {
        if (!(obj != f13648c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // tencent.p424ms.AbstractC3317a, tencent.p369l4.AbstractC3032a
    public T get() {
        T t = (T) this.f13650b;
        Object obj = f13648c;
        if (t == obj) {
            synchronized (this) {
                t = this.f13650b;
                if (t == obj) {
                    t = this.f13649a.get();
                    m7070a(this.f13650b, t);
                    this.f13650b = t;
                    this.f13649a = null;
                }
            }
        }
        return t;
    }
}
