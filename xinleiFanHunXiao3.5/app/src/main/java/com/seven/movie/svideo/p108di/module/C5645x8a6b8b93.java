package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoFilterContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.svideo.di.module.SearchResultLongVideoFilterModule_ProvideSearchResultLongVideoFilterViewFactory */
/* loaded from: classes4.dex */
public final class C5645x8a6b8b93 implements Factory<SearchResultLongVideoFilterContract.View> {
    private final SearchResultLongVideoFilterModule module;

    public C5645x8a6b8b93(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        this.module = searchResultLongVideoFilterModule;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoFilterContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchResultLongVideoFilterContract.View provideInstance(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        return proxyProvideSearchResultLongVideoFilterView(searchResultLongVideoFilterModule);
    }

    public static C5645x8a6b8b93 create(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        return new C5645x8a6b8b93(searchResultLongVideoFilterModule);
    }

    public static SearchResultLongVideoFilterContract.View proxyProvideSearchResultLongVideoFilterView(SearchResultLongVideoFilterModule searchResultLongVideoFilterModule) {
        return (SearchResultLongVideoFilterContract.View) Preconditions.checkNotNull(searchResultLongVideoFilterModule.provideSearchResultLongVideoFilterView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
