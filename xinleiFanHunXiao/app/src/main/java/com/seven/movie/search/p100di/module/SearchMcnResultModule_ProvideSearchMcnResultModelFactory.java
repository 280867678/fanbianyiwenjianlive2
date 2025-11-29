package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchMcnResultContract;
import com.seven.movie.search.mvp.model.SearchMcnResultModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.di.module.SearchMcnResultModule_ProvideSearchMcnResultModelFactory */
/* loaded from: classes3.dex */
public final class SearchMcnResultModule_ProvideSearchMcnResultModelFactory implements Factory<SearchMcnResultContract.Model> {
    private final Provider<SearchMcnResultModel> modelProvider;
    private final SearchMcnResultModule module;

    public SearchMcnResultModule_ProvideSearchMcnResultModelFactory(SearchMcnResultModule searchMcnResultModule, Provider<SearchMcnResultModel> provider) {
        this.module = searchMcnResultModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchMcnResultContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchMcnResultContract.Model provideInstance(SearchMcnResultModule searchMcnResultModule, Provider<SearchMcnResultModel> provider) {
        return proxyProvideSearchMcnResultModel(searchMcnResultModule, provider.get());
    }

    public static SearchMcnResultModule_ProvideSearchMcnResultModelFactory create(SearchMcnResultModule searchMcnResultModule, Provider<SearchMcnResultModel> provider) {
        return new SearchMcnResultModule_ProvideSearchMcnResultModelFactory(searchMcnResultModule, provider);
    }

    public static SearchMcnResultContract.Model proxyProvideSearchMcnResultModel(SearchMcnResultModule searchMcnResultModule, SearchMcnResultModel searchMcnResultModel) {
        return (SearchMcnResultContract.Model) Preconditions.checkNotNull(searchMcnResultModule.provideSearchMcnResultModel(searchMcnResultModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
