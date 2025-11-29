package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes5.dex */
public final class SVideoSearchResultModule_ProvideSVideoSearchResultViewFactory implements Factory<SVideoSearchResultContract.View> {
    private final SVideoSearchResultModule module;

    public SVideoSearchResultModule_ProvideSVideoSearchResultViewFactory(SVideoSearchResultModule sVideoSearchResultModule) {
        this.module = sVideoSearchResultModule;
    }

    @Override // javax.inject.Provider
    public SVideoSearchResultContract.View get() {
        return provideInstance(this.module);
    }

    public static SVideoSearchResultContract.View provideInstance(SVideoSearchResultModule sVideoSearchResultModule) {
        return proxyProvideSVideoSearchResultView(sVideoSearchResultModule);
    }

    public static SVideoSearchResultModule_ProvideSVideoSearchResultViewFactory create(SVideoSearchResultModule sVideoSearchResultModule) {
        return new SVideoSearchResultModule_ProvideSVideoSearchResultViewFactory(sVideoSearchResultModule);
    }

    public static SVideoSearchResultContract.View proxyProvideSVideoSearchResultView(SVideoSearchResultModule sVideoSearchResultModule) {
        return (SVideoSearchResultContract.View) Preconditions.checkNotNull(sVideoSearchResultModule.provideSVideoSearchResultView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
