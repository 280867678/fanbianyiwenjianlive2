package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory implements Factory<SearchResultLongVideoContract.View> {
    private final SearchResultLongVideoModule module;

    public SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory(SearchResultLongVideoModule searchResultLongVideoModule) {
        this.module = searchResultLongVideoModule;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultLongVideoContract.View provideInstance(SearchResultLongVideoModule searchResultLongVideoModule) {
        return proxyProvideSearchResultLongVideoView(searchResultLongVideoModule);
    }

    public static SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory create(SearchResultLongVideoModule searchResultLongVideoModule) {
        return new SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory(searchResultLongVideoModule);
    }

    public static SearchResultLongVideoContract.View proxyProvideSearchResultLongVideoView(SearchResultLongVideoModule searchResultLongVideoModule) {
        return (SearchResultLongVideoContract.View) Preconditions.checkNotNull(searchResultLongVideoModule.provideSearchResultLongVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
