package dagger.internal;

import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class DelegateFactory<T> implements Factory<T> {

    /* renamed from: a */
    public Provider<T> f35103a;

    @Override // javax.inject.Provider
    public T get() {
        Provider<T> provider = this.f35103a;
        if (provider != null) {
            return provider.get();
        }
        throw new IllegalStateException();
    }
}
