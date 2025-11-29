package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.search.di.module.SearchResultApplyMovieModule_ProvideSearchResultApplyMovieViewFactory */
/* loaded from: classes3.dex */
public final class C5474xcd94aea9 implements Factory<SearchResultApplyMovieContract.View> {
    private final SearchResultApplyMovieModule module;

    public C5474xcd94aea9(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        this.module = searchResultApplyMovieModule;
    }

    @Override // javax.inject.Provider
    public SearchResultApplyMovieContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultApplyMovieContract.View provideInstance(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return proxyProvideSearchResultApplyMovieView(searchResultApplyMovieModule);
    }

    public static C5474xcd94aea9 create(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return new C5474xcd94aea9(searchResultApplyMovieModule);
    }

    public static SearchResultApplyMovieContract.View proxyProvideSearchResultApplyMovieView(SearchResultApplyMovieModule searchResultApplyMovieModule) {
        return (SearchResultApplyMovieContract.View) Preconditions.checkNotNull(searchResultApplyMovieModule.provideSearchResultApplyMovieView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
