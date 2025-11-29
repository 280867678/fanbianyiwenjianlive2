package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SearchResultUserContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.SearchResultUserModule_ProvideSearchResultUserViewFactory */
/* loaded from: classes6.dex */
public final class SearchResultUserModule_ProvideSearchResultUserViewFactory implements Factory<SearchResultUserContract.View> {
    private final SearchResultUserModule module;

    public SearchResultUserModule_ProvideSearchResultUserViewFactory(SearchResultUserModule searchResultUserModule) {
        this.module = searchResultUserModule;
    }

    @Override // javax.inject.Provider
    public SearchResultUserContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultUserContract.View provideInstance(SearchResultUserModule searchResultUserModule) {
        return proxyProvideSearchResultUserView(searchResultUserModule);
    }

    public static SearchResultUserModule_ProvideSearchResultUserViewFactory create(SearchResultUserModule searchResultUserModule) {
        return new SearchResultUserModule_ProvideSearchResultUserViewFactory(searchResultUserModule);
    }

    public static SearchResultUserContract.View proxyProvideSearchResultUserView(SearchResultUserModule searchResultUserModule) {
        return (SearchResultUserContract.View) Preconditions.checkNotNull(searchResultUserModule.provideSearchResultUserView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
