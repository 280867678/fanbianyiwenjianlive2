package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchMcnResultContract.Model;
import com.seven.movie.search.mvp.model.SearchMcnResultModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SearchMcnResultModule_ProvideSearchMcnResultModelFactory implements Factory<Model> {
    private final Provider<SearchMcnResultModel> modelProvider;
    private final SearchMcnResultModule module;

    public SearchMcnResultModule_ProvideSearchMcnResultModelFactory(SearchMcnResultModule searchMcnResultModule, Provider<SearchMcnResultModel> provider) {
        this.module = searchMcnResultModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(SearchMcnResultModule searchMcnResultModule, Provider<SearchMcnResultModel> provider) {
        return proxyProvideSearchMcnResultModel(searchMcnResultModule, (SearchMcnResultModel) provider.get());
    }

    public static SearchMcnResultModule_ProvideSearchMcnResultModelFactory create(SearchMcnResultModule searchMcnResultModule, Provider<SearchMcnResultModel> provider) {
        return new SearchMcnResultModule_ProvideSearchMcnResultModelFactory(searchMcnResultModule, provider);
    }

    public static Model proxyProvideSearchMcnResultModel(SearchMcnResultModule searchMcnResultModule, SearchMcnResultModel searchMcnResultModel) {
        return (Model) Preconditions.checkNotNull(searchMcnResultModule.provideSearchMcnResultModel(searchMcnResultModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
