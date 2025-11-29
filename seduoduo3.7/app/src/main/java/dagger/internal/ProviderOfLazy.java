package dagger.internal;

import dagger.Lazy;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class ProviderOfLazy<T> implements Provider<Lazy<T>> {

    /* renamed from: a */
    public final Provider<T> f35112a;

    @Override // javax.inject.Provider
    public Lazy<T> get() {
        return DoubleCheck.m6130a(this.f35112a);
    }
}
