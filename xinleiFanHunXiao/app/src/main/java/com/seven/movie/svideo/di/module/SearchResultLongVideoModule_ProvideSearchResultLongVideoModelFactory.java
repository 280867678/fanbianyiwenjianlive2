package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoContract;
import com.seven.movie.svideo.mvp.model.SearchResultLongVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoModule_ProvideSearchResultLongVideoModelFactory implements Factory<SearchResultLongVideoContract.Model> {
    private final Provider<SearchResultLongVideoModel> modelProvider;
    private final SearchResultLongVideoModule module;

    public SearchResultLongVideoModule_ProvideSearchResultLongVideoModelFactory(SearchResultLongVideoModule searchResultLongVideoModule, Provider<SearchResultLongVideoModel> provider) {
        this.module = searchResultLongVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchResultLongVideoContract.Model provideInstance(SearchResultLongVideoModule searchResultLongVideoModule, Provider<SearchResultLongVideoModel> provider) {
        return proxyProvideSearchResultLongVideoModel(searchResultLongVideoModule, provider.get());
    }

    public static SearchResultLongVideoModule_ProvideSearchResultLongVideoModelFactory create(SearchResultLongVideoModule searchResultLongVideoModule, Provider<SearchResultLongVideoModel> provider) {
        return new SearchResultLongVideoModule_ProvideSearchResultLongVideoModelFactory(searchResultLongVideoModule, provider);
    }

    public static SearchResultLongVideoContract.Model proxyProvideSearchResultLongVideoModel(SearchResultLongVideoModule searchResultLongVideoModule, SearchResultLongVideoModel searchResultLongVideoModel) {
        return (SearchResultLongVideoContract.Model) Preconditions.checkNotNull(searchResultLongVideoModule.provideSearchResultLongVideoModel(searchResultLongVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
