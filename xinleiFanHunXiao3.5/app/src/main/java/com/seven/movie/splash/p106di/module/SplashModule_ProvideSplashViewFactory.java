package com.seven.movie.splash.p106di.module;

import com.seven.movie.splash.mvp.contract.SplashContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.splash.di.module.SplashModule_ProvideSplashViewFactory */
/* loaded from: classes4.dex */
public final class SplashModule_ProvideSplashViewFactory implements Factory<SplashContract.View> {
    private final SplashModule module;

    public SplashModule_ProvideSplashViewFactory(SplashModule splashModule) {
        this.module = splashModule;
    }

    @Override // javax.inject.Provider
    public SplashContract.View get() {
        return provideInstance(this.module);
    }

    public static SplashContract.View provideInstance(SplashModule splashModule) {
        return proxyProvideSplashView(splashModule);
    }

    public static SplashModule_ProvideSplashViewFactory create(SplashModule splashModule) {
        return new SplashModule_ProvideSplashViewFactory(splashModule);
    }

    public static SplashContract.View proxyProvideSplashView(SplashModule splashModule) {
        return (SplashContract.View) Preconditions.checkNotNull(splashModule.provideSplashView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
