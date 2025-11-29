package com.jess.arms.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import retrofit2.Retrofit.Builder;

public final class ClientModule_ProvideRetrofitBuilderFactory implements Factory<Builder> {
    private static final ClientModule_ProvideRetrofitBuilderFactory INSTANCE = new ClientModule_ProvideRetrofitBuilderFactory();

    public Builder get() {
        return provideInstance();
    }

    public static Builder provideInstance() {
        return proxyProvideRetrofitBuilder();
    }

    public static ClientModule_ProvideRetrofitBuilderFactory create() {
        return INSTANCE;
    }

    public static Builder proxyProvideRetrofitBuilder() {
        return (Builder) Preconditions.checkNotNull(ClientModule.provideRetrofitBuilder(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
