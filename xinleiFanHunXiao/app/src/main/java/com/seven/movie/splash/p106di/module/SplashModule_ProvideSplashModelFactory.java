package com.seven.movie.splash.p106di.module;

import com.seven.movie.splash.mvp.contract.SplashContract;
import com.seven.movie.splash.mvp.model.SplashModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.splash.di.module.SplashModule_ProvideSplashModelFactory */
/* loaded from: classes5.dex */
public final class SplashModule_ProvideSplashModelFactory implements Factory<SplashContract.Model> {
    private final Provider<SplashModel> modelProvider;
    private final SplashModule module;

    public SplashModule_ProvideSplashModelFactory(SplashModule splashModule, Provider<SplashModel> provider) {
        this.module = splashModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SplashContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SplashContract.Model provideInstance(SplashModule splashModule, Provider<SplashModel> provider) {
        return proxyProvideSplashModel(splashModule, provider.get());
    }

    public static SplashModule_ProvideSplashModelFactory create(SplashModule splashModule, Provider<SplashModel> provider) {
        return new SplashModule_ProvideSplashModelFactory(splashModule, provider);
    }

    public static SplashContract.Model proxyProvideSplashModel(SplashModule splashModule, SplashModel splashModel) {
        return (SplashContract.Model) Preconditions.checkNotNull(splashModule.provideSplashModel(splashModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
