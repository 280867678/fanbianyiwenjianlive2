package com.jess.arms.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.OkHttpClient.Builder;

public final class ClientModule_ProvideClientBuilderFactory implements Factory<Builder> {
    private static final ClientModule_ProvideClientBuilderFactory INSTANCE = new ClientModule_ProvideClientBuilderFactory();

    public Builder get() {
        return provideInstance();
    }

    public static Builder provideInstance() {
        return proxyProvideClientBuilder();
    }

    public static ClientModule_ProvideClientBuilderFactory create() {
        return INSTANCE;
    }

    public static Builder proxyProvideClientBuilder() {
        return (Builder) Preconditions.checkNotNull(ClientModule.provideClientBuilder(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
