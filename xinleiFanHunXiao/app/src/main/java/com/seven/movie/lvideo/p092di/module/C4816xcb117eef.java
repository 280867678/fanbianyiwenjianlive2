package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.SearchResultShortVideoModule_ProvideSearchResultShortVideoViewFactory */
/* loaded from: classes14.dex */
public final class C4816xcb117eef implements Factory<SearchResultShortVideoContract.View> {
    private final SearchResultShortVideoModule module;

    public C4816xcb117eef(SearchResultShortVideoModule searchResultShortVideoModule) {
        this.module = searchResultShortVideoModule;
    }

    @Override // javax.inject.Provider
    public SearchResultShortVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultShortVideoContract.View provideInstance(SearchResultShortVideoModule searchResultShortVideoModule) {
        return proxyProvideSearchResultShortVideoView(searchResultShortVideoModule);
    }

    public static C4816xcb117eef create(SearchResultShortVideoModule searchResultShortVideoModule) {
        return new C4816xcb117eef(searchResultShortVideoModule);
    }

    public static SearchResultShortVideoContract.View proxyProvideSearchResultShortVideoView(SearchResultShortVideoModule searchResultShortVideoModule) {
        return (SearchResultShortVideoContract.View) Preconditions.checkNotNull(searchResultShortVideoModule.provideSearchResultShortVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
