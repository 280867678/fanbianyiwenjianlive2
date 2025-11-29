package dagger.internal;

import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class SingleCheck<T> implements Provider<T> {

    /* renamed from: a */
    public static final Object f35116a = new Object();

    /* renamed from: b */
    public volatile Provider<T> f35117b;

    /* renamed from: c */
    public volatile Object f35118c;

    @Override // javax.inject.Provider
    public T get() {
        T t = (T) this.f35118c;
        if (t != f35116a) {
            return t;
        }
        Provider<T> provider = this.f35117b;
        if (provider == null) {
            return (T) this.f35118c;
        }
        T t2 = provider.get();
        this.f35118c = t2;
        this.f35117b = null;
        return t2;
    }
}
