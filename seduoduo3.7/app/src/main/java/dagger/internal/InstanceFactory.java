package dagger.internal;

import dagger.Lazy;

/* loaded from: classes2.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* renamed from: a */
    public static final InstanceFactory<Object> f35107a = new InstanceFactory<>(null);

    /* renamed from: b */
    public final T f35108b;

    public InstanceFactory(T t) {
        this.f35108b = t;
    }

    /* renamed from: a */
    public static <T> Factory<T> m6128a(T t) {
        Preconditions.m6125a(t, "instance cannot be null");
        return new InstanceFactory(t);
    }

    @Override // javax.inject.Provider
    public T get() {
        return this.f35108b;
    }
}
