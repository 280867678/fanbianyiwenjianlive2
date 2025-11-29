package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.FushMovieContract$Model;
import com.seven.movie.community.mvp.model.FushMovieModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class FushMovieModule_ProvideFushMovieModelFactory implements Factory<FushMovieContract$Model> {
    private final Provider<FushMovieModel> modelProvider;
    private final FushMovieModule module;

    public FushMovieModule_ProvideFushMovieModelFactory(FushMovieModule fushMovieModule, Provider<FushMovieModel> provider) {
        this.module = fushMovieModule;
        this.modelProvider = provider;
    }

    public FushMovieContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FushMovieContract$Model provideInstance(FushMovieModule fushMovieModule, Provider<FushMovieModel> provider) {
        return proxyProvideFushMovieModel(fushMovieModule, (FushMovieModel) provider.get());
    }

    public static FushMovieModule_ProvideFushMovieModelFactory create(FushMovieModule fushMovieModule, Provider<FushMovieModel> provider) {
        return new FushMovieModule_ProvideFushMovieModelFactory(fushMovieModule, provider);
    }

    public static FushMovieContract$Model proxyProvideFushMovieModel(FushMovieModule fushMovieModule, FushMovieModel fushMovieModel) {
        return (FushMovieContract$Model) Preconditions.checkNotNull(fushMovieModule.provideFushMovieModel(fushMovieModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
