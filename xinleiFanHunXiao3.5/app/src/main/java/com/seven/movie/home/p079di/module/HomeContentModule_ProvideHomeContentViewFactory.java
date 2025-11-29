package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.HomeContentContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.home.di.module.HomeContentModule_ProvideHomeContentViewFactory */
/* loaded from: classes12.dex */
public final class HomeContentModule_ProvideHomeContentViewFactory implements Factory<HomeContentContract.View> {
    private final HomeContentModule module;

    public HomeContentModule_ProvideHomeContentViewFactory(HomeContentModule homeContentModule) {
        this.module = homeContentModule;
    }

    @Override // javax.inject.Provider
    public HomeContentContract.View get() {
        return provideInstance(this.module);
    }

    public static HomeContentContract.View provideInstance(HomeContentModule homeContentModule) {
        return proxyProvideHomeContentView(homeContentModule);
    }

    public static HomeContentModule_ProvideHomeContentViewFactory create(HomeContentModule homeContentModule) {
        return new HomeContentModule_ProvideHomeContentViewFactory(homeContentModule);
    }

    public static HomeContentContract.View proxyProvideHomeContentView(HomeContentModule homeContentModule) {
        return (HomeContentContract.View) Preconditions.checkNotNull(homeContentModule.provideHomeContentView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
