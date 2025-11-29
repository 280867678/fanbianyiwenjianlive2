package com.jess.arms.p047di.module;

import androidx.annotation.Nullable;
import dagger.internal.Factory;
import java.util.List;
import okhttp3.Interceptor;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideInterceptorsFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideInterceptorsFactory implements Factory<List<Interceptor>> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideInterceptorsFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    @Nullable
    public List<Interceptor> get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static List<Interceptor> provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideInterceptors(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideInterceptorsFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideInterceptorsFactory(globalConfigModule);
    }

    @Nullable
    public static List<Interceptor> proxyProvideInterceptors(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideInterceptors();
    }
}
