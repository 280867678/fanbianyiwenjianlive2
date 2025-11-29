package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes14.dex */
public final class SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory implements Factory<SearchResultShortVideoContract.View> {
    private final SearchResultShortVideoModule module;

    public SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory(SearchResultShortVideoModule searchResultShortVideoModule) {
        this.module = searchResultShortVideoModule;
    }

    @Override // javax.inject.Provider
    public SearchResultShortVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultShortVideoContract.View provideInstance(SearchResultShortVideoModule searchResultShortVideoModule) {
        return proxyProvideSearchResultShortVideoView(searchResultShortVideoModule);
    }

    public static SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory create(SearchResultShortVideoModule searchResultShortVideoModule) {
        return new SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory(searchResultShortVideoModule);
    }

    public static SearchResultShortVideoContract.View proxyProvideSearchResultShortVideoView(SearchResultShortVideoModule searchResultShortVideoModule) {
        return (SearchResultShortVideoContract.View) Preconditions.checkNotNull(searchResultShortVideoModule.provideSearchResultShortVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
