package com.jess.arms.p047di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import retrofit2.Retrofit;

/* renamed from: com.jess.arms.di.module.ClientModule_ProvideRetrofitBuilderFactory */
/* loaded from: classes7.dex */
public final class ClientModule_ProvideRetrofitBuilderFactory implements Factory<Retrofit.Builder> {
    private static final ClientModule_ProvideRetrofitBuilderFactory INSTANCE = new ClientModule_ProvideRetrofitBuilderFactory();

    @Override // javax.inject.Provider
    public Retrofit.Builder get() {
        return provideInstance();
    }

    public static Retrofit.Builder provideInstance() {
        return proxyProvideRetrofitBuilder();
    }

    public static ClientModule_ProvideRetrofitBuilderFactory create() {
        return INSTANCE;
    }

    public static Retrofit.Builder proxyProvideRetrofitBuilder() {
        return (Retrofit.Builder) Preconditions.checkNotNull(ClientModule.provideRetrofitBuilder(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
