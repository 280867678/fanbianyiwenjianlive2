package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.FushMovieContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.FushMovieModule_ProvideFushMovieViewFactory */
/* loaded from: classes11.dex */
public final class FushMovieModule_ProvideFushMovieViewFactory implements Factory<FushMovieContract.View> {
    private final FushMovieModule module;

    public FushMovieModule_ProvideFushMovieViewFactory(FushMovieModule fushMovieModule) {
        this.module = fushMovieModule;
    }

    @Override // javax.inject.Provider
    public FushMovieContract.View get() {
        return provideInstance(this.module);
    }

    public static FushMovieContract.View provideInstance(FushMovieModule fushMovieModule) {
        return proxyProvideFushMovieView(fushMovieModule);
    }

    public static FushMovieModule_ProvideFushMovieViewFactory create(FushMovieModule fushMovieModule) {
        return new FushMovieModule_ProvideFushMovieViewFactory(fushMovieModule);
    }

    public static FushMovieContract.View proxyProvideFushMovieView(FushMovieModule fushMovieModule) {
        return (FushMovieContract.View) Preconditions.checkNotNull(fushMovieModule.provideFushMovieView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
