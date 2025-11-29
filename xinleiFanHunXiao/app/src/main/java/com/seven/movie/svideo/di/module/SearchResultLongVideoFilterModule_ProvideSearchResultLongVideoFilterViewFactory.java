package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterViewFactory implements Factory<SearchResultLongVideoFilterContract.View> {
    private final SearchResultLongVideoFilterModule module;

    public SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterViewFactory(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        this.module = searchResultLongVideoFilterModule;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoFilterContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultLongVideoFilterContract.View provideInstance(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        return proxyProvideSearchResultLongVideoFilterView(searchResultLongVideoFilterModule);
    }

    public static SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterViewFactory create(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        return new SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterViewFactory(searchResultLongVideoFilterModule);
    }

    public static SearchResultLongVideoFilterContract.View proxyProvideSearchResultLongVideoFilterView(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        return (SearchResultLongVideoFilterContract.View) Preconditions.checkNotNull(searchResultLongVideoFilterModule.provideSearchResultLongVideoFilterView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
