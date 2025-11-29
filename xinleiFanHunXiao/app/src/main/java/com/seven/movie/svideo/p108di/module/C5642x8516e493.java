package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.svideo.di.module.SearchResultLongVideoModule_ProvideSearchResultLongVideoViewFactory */
/* loaded from: classes5.dex */
public final class C5642x8516e493 implements Factory<SearchResultLongVideoContract.View> {
    private final SearchResultLongVideoModule module;

    public C5642x8516e493(SearchResultLongVideoModule searchResultLongVideoModule) {
        this.module = searchResultLongVideoModule;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultLongVideoContract.View provideInstance(SearchResultLongVideoModule searchResultLongVideoModule) {
        return proxyProvideSearchResultLongVideoView(searchResultLongVideoModule);
    }

    public static C5642x8516e493 create(SearchResultLongVideoModule searchResultLongVideoModule) {
        return new C5642x8516e493(searchResultLongVideoModule);
    }

    public static SearchResultLongVideoContract.View proxyProvideSearchResultLongVideoView(SearchResultLongVideoModule searchResultLongVideoModule) {
        return (SearchResultLongVideoContract.View) Preconditions.checkNotNull(searchResultLongVideoModule.provideSearchResultLongVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
