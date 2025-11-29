package com.jess.arms.p047di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.OkHttpClient;

/* renamed from: com.jess.arms.di.module.ClientModule_ProvideClientBuilderFactory */
/* loaded from: classes7.dex */
public final class ClientModule_ProvideClientBuilderFactory implements Factory<OkHttpClient.Builder> {
    private static final ClientModule_ProvideClientBuilderFactory INSTANCE = new ClientModule_ProvideClientBuilderFactory();

    @Override // javax.inject.Provider
    public OkHttpClient.Builder get() {
        return provideInstance();
    }

    public static OkHttpClient.Builder provideInstance() {
        return proxyProvideClientBuilder();
    }

    public static ClientModule_ProvideClientBuilderFactory create() {
        return INSTANCE;
    }

    public static OkHttpClient.Builder proxyProvideClientBuilder() {
        return (OkHttpClient.Builder) Preconditions.checkNotNull(ClientModule.provideClientBuilder(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
