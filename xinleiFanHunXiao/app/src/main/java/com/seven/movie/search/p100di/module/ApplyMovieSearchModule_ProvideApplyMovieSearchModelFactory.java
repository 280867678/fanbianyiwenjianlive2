package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract;
import com.seven.movie.search.mvp.model.ApplyMovieSearchModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.di.module.ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory */
/* loaded from: classes3.dex */
public final class ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory implements Factory<ApplyMovieSearchContract.Model> {
    private final Provider<ApplyMovieSearchModel> modelProvider;
    private final ApplyMovieSearchModule module;

    public ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory(ApplyMovieSearchModule applyMovieSearchModule, Provider<ApplyMovieSearchModel> provider) {
        this.module = applyMovieSearchModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ApplyMovieSearchContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ApplyMovieSearchContract.Model provideInstance(ApplyMovieSearchModule applyMovieSearchModule, Provider<ApplyMovieSearchModel> provider) {
        return proxyProvideApplyMovieSearchModel(applyMovieSearchModule, provider.get());
    }

    public static ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory create(ApplyMovieSearchModule applyMovieSearchModule, Provider<ApplyMovieSearchModel> provider) {
        return new ApplyMovieSearchModule_ProvideApplyMovieSearchModelFactory(applyMovieSearchModule, provider);
    }

    public static ApplyMovieSearchContract.Model proxyProvideApplyMovieSearchModel(ApplyMovieSearchModule applyMovieSearchModule, ApplyMovieSearchModel applyMovieSearchModel) {
        return (ApplyMovieSearchContract.Model) Preconditions.checkNotNull(applyMovieSearchModule.provideApplyMovieSearchModel(applyMovieSearchModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
