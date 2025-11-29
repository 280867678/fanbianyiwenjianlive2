package dagger.internal;

import dagger.Lazy;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class DoubleCheck<T> implements Provider<T>, Lazy<T> {

    /* renamed from: a */
    public static final Object f35104a = new Object();

    /* renamed from: b */
    public volatile Provider<T> f35105b;

    /* renamed from: c */
    public volatile Object f35106c = f35104a;

    public DoubleCheck(Provider<T> provider) {
        this.f35105b = provider;
    }

    /* renamed from: a */
    public static Object m6131a(Object obj, Object obj2) {
        if (!(obj != f35104a && !(obj instanceof MemoizedSentinel)) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    /* renamed from: b */
    public static <P extends Provider<T>, T> Provider<T> m6129b(P p) {
        Preconditions.m6127a(p);
        return p instanceof DoubleCheck ? p : new DoubleCheck(p);
    }

    @Override // javax.inject.Provider
    public T get() {
        T t = (T) this.f35106c;
        if (t == f35104a) {
            synchronized (this) {
                t = this.f35106c;
                if (t == f35104a) {
                    t = this.f35105b.get();
                    m6131a(this.f35106c, t);
                    this.f35106c = t;
                    this.f35105b = null;
                }
            }
        }
        return t;
    }

    /* renamed from: a */
    public static <P extends Provider<T>, T> Lazy<T> m6130a(P p) {
        if (p instanceof Lazy) {
            return (Lazy) p;
        }
        Preconditions.m6127a(p);
        return new DoubleCheck(p);
    }
}
