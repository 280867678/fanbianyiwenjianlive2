package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract;
import com.seven.movie.svideo.mvp.model.SearchResultLongVideoFilterModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterModelFactory implements Factory<SearchResultLongVideoFilterContract.Model> {
    private final Provider<SearchResultLongVideoFilterModel> modelProvider;
    private final SearchResultLongVideoFilterModule module;

    public SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterModelFactory(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule, Provider<SearchResultLongVideoFilterModel> provider) {
        this.module = searchResultLongVideoFilterModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoFilterContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchResultLongVideoFilterContract.Model provideInstance(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule, Provider<SearchResultLongVideoFilterModel> provider) {
        return proxyProvideSearchResultLongVideoFilterModel(searchResultLongVideoFilterModule, provider.get());
    }

    public static SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterModelFactory create(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule, Provider<SearchResultLongVideoFilterModel> provider) {
        return new SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterModelFactory(searchResultLongVideoFilterModule, provider);
    }

    public static SearchResultLongVideoFilterContract.Model proxyProvideSearchResultLongVideoFilterModel(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule, SearchResultLongVideoFilterModel searchResultLongVideoFilterModel) {
        return (SearchResultLongVideoFilterContract.Model) Preconditions.checkNotNull(searchResultLongVideoFilterModule.provideSearchResultLongVideoFilterModel(searchResultLongVideoFilterModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
