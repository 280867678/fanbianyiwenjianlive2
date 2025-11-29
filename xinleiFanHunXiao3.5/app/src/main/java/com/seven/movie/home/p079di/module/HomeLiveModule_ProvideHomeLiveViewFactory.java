package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.HomeLiveContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.home.di.module.HomeLiveModule_ProvideHomeLiveViewFactory */
/* loaded from: classes12.dex */
public final class HomeLiveModule_ProvideHomeLiveViewFactory implements Factory<HomeLiveContract.View> {
    private final HomeLiveModule module;

    public HomeLiveModule_ProvideHomeLiveViewFactory(HomeLiveModule homeLiveModule) {
        this.module = homeLiveModule;
    }

    @Override // javax.inject.Provider
    public HomeLiveContract.View get() {
        return provideInstance(this.module);
    }

    public static HomeLiveContract.View provideInstance(HomeLiveModule homeLiveModule) {
        return proxyProvideHomeLiveView(homeLiveModule);
    }

    public static HomeLiveModule_ProvideHomeLiveViewFactory create(HomeLiveModule homeLiveModule) {
        return new HomeLiveModule_ProvideHomeLiveViewFactory(homeLiveModule);
    }

    public static HomeLiveContract.View proxyProvideHomeLiveView(HomeLiveModule homeLiveModule) {
        return (HomeLiveContract.View) Preconditions.checkNotNull(homeLiveModule.provideHomeLiveView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
