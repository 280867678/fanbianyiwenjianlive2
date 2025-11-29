package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract.Model;
import com.seven.movie.search.mvp.model.SearchApplyLongMoiveModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory implements Factory<Model> {
    private final Provider<SearchApplyLongMoiveModel> modelProvider;
    private final SearchApplyLongMoiveModule module;

    public SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory(SearchApplyLongMoiveModule searchApplyLongMoiveModule, Provider<SearchApplyLongMoiveModel> provider) {
        this.module = searchApplyLongMoiveModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(SearchApplyLongMoiveModule searchApplyLongMoiveModule, Provider<SearchApplyLongMoiveModel> provider) {
        return proxyProvideSearchApplyLongMoiveModel(searchApplyLongMoiveModule, (SearchApplyLongMoiveModel) provider.get());
    }

    public static SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory create(SearchApplyLongMoiveModule searchApplyLongMoiveModule, Provider<SearchApplyLongMoiveModel> provider) {
        return new SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveModelFactory(searchApplyLongMoiveModule, provider);
    }

    public static Model proxyProvideSearchApplyLongMoiveModel(SearchApplyLongMoiveModule searchApplyLongMoiveModule, SearchApplyLongMoiveModel searchApplyLongMoiveModel) {
        return (Model) Preconditions.checkNotNull(searchApplyLongMoiveModule.provideSearchApplyLongMoiveModel(searchApplyLongMoiveModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
