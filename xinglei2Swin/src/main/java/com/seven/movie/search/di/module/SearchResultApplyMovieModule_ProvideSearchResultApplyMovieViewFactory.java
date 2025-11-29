package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory implements Factory<View> {
    private final SearchResultApplyMovieModule module;

    public SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        this.module = searchResultApplyMovieModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return proxyProvideSearchResultApplyMovieView(searchResultApplyMovieModule);
    }

    public static SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory create(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return new SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory(searchResultApplyMovieModule);
    }

    public static View proxyProvideSearchResultApplyMovieView(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return (View) Preconditions.checkNotNull(searchResultApplyMovieModule.provideSearchResultApplyMovieView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
