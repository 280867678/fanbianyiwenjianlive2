package com.jess.arms.p047di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.HttpUrl;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideBaseUrlFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideBaseUrlFactory implements Factory<HttpUrl> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideBaseUrlFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    public HttpUrl get() {
        return provideInstance(this.module);
    }

    public static HttpUrl provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideBaseUrl(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideBaseUrlFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideBaseUrlFactory(globalConfigModule);
    }

    public static HttpUrl proxyProvideBaseUrl(GlobalConfigModule globalConfigModule) {
        return (HttpUrl) Preconditions.checkNotNull(globalConfigModule.provideBaseUrl(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
