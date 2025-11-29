package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract.Model;
import com.seven.movie.search.mvp.model.SearchApplySMoiveModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory implements Factory<Model> {
    private final Provider<SearchApplySMoiveModel> modelProvider;
    private final SearchApplySMoiveModule module;

    public SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory(SearchApplySMoiveModule searchApplySMoiveModule, Provider<SearchApplySMoiveModel> provider) {
        this.module = searchApplySMoiveModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(SearchApplySMoiveModule searchApplySMoiveModule, Provider<SearchApplySMoiveModel> provider) {
        return proxyProvideSearchApplySMoiveModel(searchApplySMoiveModule, (SearchApplySMoiveModel) provider.get());
    }

    public static SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory create(SearchApplySMoiveModule searchApplySMoiveModule, Provider<SearchApplySMoiveModel> provider) {
        return new SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory(searchApplySMoiveModule, provider);
    }

    public static Model proxyProvideSearchApplySMoiveModel(SearchApplySMoiveModule searchApplySMoiveModule, SearchApplySMoiveModel searchApplySMoiveModel) {
        return (Model) Preconditions.checkNotNull(searchApplySMoiveModule.provideSearchApplySMoiveModel(searchApplySMoiveModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
