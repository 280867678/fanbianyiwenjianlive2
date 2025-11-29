package dagger.internal;

import javax.inject.Provider;

public final class SingleCheck<T> implements Provider<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance = UNINITIALIZED;
    private volatile Provider<T> provider;

    private SingleCheck(Provider<T> provider) {
        this.provider = provider;
    }

    public T get() {
        T t = this.instance;
        if (t != UNINITIALIZED) {
            return t;
        }
        Provider provider = this.provider;
        if (provider == null) {
            return this.instance;
        }
        t = provider.get();
        this.instance = t;
        this.provider = null;
        return t;
    }

    public static <P extends Provider<T>, T> Provider<T> provider(P p) {
        if (!(p instanceof SingleCheck)) {
            if (!(p instanceof DoubleCheck)) {
                return new SingleCheck((Provider) Preconditions.checkNotNull(p));
            }
        }
        return p;
    }
}
