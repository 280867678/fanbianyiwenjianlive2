package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import com.seven.movie.lvideo.mvp.model.SearchResultShortVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class SearchResultShortVideoModule_ProvideSearchResultShortVideoModelFactory implements Factory<SearchResultShortVideoContract.Model> {
    private final Provider<SearchResultShortVideoModel> modelProvider;
    private final SearchResultShortVideoModule module;

    public SearchResultShortVideoModule_ProvideSearchResultShortVideoModelFactory(SearchResultShortVideoModule searchResultShortVideoModule, Provider<SearchResultShortVideoModel> provider) {
        this.module = searchResultShortVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchResultShortVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchResultShortVideoContract.Model provideInstance(SearchResultShortVideoModule searchResultShortVideoModule, Provider<SearchResultShortVideoModel> provider) {
        return proxyProvideSearchResultShortVideoModel(searchResultShortVideoModule, provider.get());
    }

    public static SearchResultShortVideoModule_ProvideSearchResultShortVideoModelFactory create(SearchResultShortVideoModule searchResultShortVideoModule, Provider<SearchResultShortVideoModel> provider) {
        return new SearchResultShortVideoModule_ProvideSearchResultShortVideoModelFactory(searchResultShortVideoModule, provider);
    }

    public static SearchResultShortVideoContract.Model proxyProvideSearchResultShortVideoModel(SearchResultShortVideoModule searchResultShortVideoModule, SearchResultShortVideoModel searchResultShortVideoModel) {
        return (SearchResultShortVideoContract.Model) Preconditions.checkNotNull(searchResultShortVideoModule.provideSearchResultShortVideoModel(searchResultShortVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
