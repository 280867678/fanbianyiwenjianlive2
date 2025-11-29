package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory implements Factory<SearchResultApplyMovieContract.View> {
    private final SearchResultApplyMovieModule module;

    public SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        this.module = searchResultApplyMovieModule;
    }

    @Override // javax.inject.Provider
    public SearchResultApplyMovieContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultApplyMovieContract.View provideInstance(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return proxyProvideSearchResultApplyMovieView(searchResultApplyMovieModule);
    }

    public static SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory create(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return new SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory(searchResultApplyMovieModule);
    }

    public static SearchResultApplyMovieContract.View proxyProvideSearchResultApplyMovieView(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return (SearchResultApplyMovieContract.View) Preconditions.checkNotNull(searchResultApplyMovieModule.provideSearchResultApplyMovieView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
