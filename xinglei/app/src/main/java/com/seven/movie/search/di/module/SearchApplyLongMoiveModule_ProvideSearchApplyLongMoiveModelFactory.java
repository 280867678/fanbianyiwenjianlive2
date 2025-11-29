package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract;
import com.seven.movie.search.mvp.model.SearchApplyLongMoiveModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory implements Factory<SearchApplyLongMoiveContract.Model> {
    private final Provider<SearchApplyLongMoiveModel> modelProvider;
    private final SearchApplyLongMoiveModule module;

    public SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory(SearchApplyLongMoiveModule searchApplyLongMoiveModule, Provider<SearchApplyLongMoiveModel> provider) {
        this.module = searchApplyLongMoiveModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchApplyLongMoiveContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchApplyLongMoiveContract.Model provideInstance(SearchApplyLongMoiveModule searchApplyLongMoiveModule, Provider<SearchApplyLongMoiveModel> provider) {
        return proxyProvideSearchApplyLongMoiveModel(searchApplyLongMoiveModule, provider.get());
    }

    public static SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory create(SearchApplyLongMoiveModule searchApplyLongMoiveModule, Provider<SearchApplyLongMoiveModel> provider) {
        return new SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory(searchApplyLongMoiveModule, provider);
    }

    public static SearchApplyLongMoiveContract.Model proxyProvideSearchApplyLongMoiveModel(SearchApplyLongMoiveModule searchApplyLongMoiveModule, SearchApplyLongMoiveModel searchApplyLongMoiveModel) {
        return (SearchApplyLongMoiveContract.Model) Preconditions.checkNotNull(searchApplyLongMoiveModule.provideSearchApplyLongMoiveModel(searchApplyLongMoiveModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
