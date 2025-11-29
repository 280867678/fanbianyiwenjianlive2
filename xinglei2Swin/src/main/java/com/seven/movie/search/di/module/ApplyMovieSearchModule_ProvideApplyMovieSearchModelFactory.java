package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.Model;
import com.seven.movie.search.mvp.model.ApplyMovieSearchModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory implements Factory<Model> {
    private final Provider<ApplyMovieSearchModel> modelProvider;
    private final ApplyMovieSearchModule module;

    public ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory(ApplyMovieSearchModule applyMovieSearchModule, Provider<ApplyMovieSearchModel> provider) {
        this.module = applyMovieSearchModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(ApplyMovieSearchModule applyMovieSearchModule, Provider<ApplyMovieSearchModel> provider) {
        return proxyProvideApplyMovieSearchModel(applyMovieSearchModule, (ApplyMovieSearchModel) provider.get());
    }

    public static ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory create(ApplyMovieSearchModule applyMovieSearchModule, Provider<ApplyMovieSearchModel> provider) {
        return new ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory(applyMovieSearchModule, provider);
    }

    public static Model proxyProvideApplyMovieSearchModel(ApplyMovieSearchModule applyMovieSearchModule, ApplyMovieSearchModel applyMovieSearchModel) {
        return (Model) Preconditions.checkNotNull(applyMovieSearchModule.provideApplyMovieSearchModel(applyMovieSearchModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
