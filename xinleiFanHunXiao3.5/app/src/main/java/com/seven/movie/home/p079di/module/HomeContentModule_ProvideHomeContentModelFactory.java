package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.HomeContentContract;
import com.seven.movie.home.mvp.model.HomeContentModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.di.module.HomeContentModule_ProvideHomeContentModelFactory */
/* loaded from: classes12.dex */
public final class HomeContentModule_ProvideHomeContentModelFactory implements Factory<HomeContentContract.Model> {
    private final Provider<HomeContentModel> modelProvider;
    private final HomeContentModule module;

    public HomeContentModule_ProvideHomeContentModelFactory(HomeContentModule homeContentModule, Provider<HomeContentModel> provider) {
        this.module = homeContentModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public HomeContentContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static HomeContentContract.Model provideInstance(HomeContentModule homeContentModule, Provider<HomeContentModel> provider) {
        return proxyProvideHomeContentModel(homeContentModule, provider.get());
    }

    public static HomeContentModule_ProvideHomeContentModelFactory create(HomeContentModule homeContentModule, Provider<HomeContentModel> provider) {
        return new HomeContentModule_ProvideHomeContentModelFactory(homeContentModule, provider);
    }

    public static HomeContentContract.Model proxyProvideHomeContentModel(HomeContentModule homeContentModule, HomeContentModel homeContentModel) {
        return (HomeContentContract.Model) Preconditions.checkNotNull(homeContentModule.provideHomeContentModel(homeContentModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
