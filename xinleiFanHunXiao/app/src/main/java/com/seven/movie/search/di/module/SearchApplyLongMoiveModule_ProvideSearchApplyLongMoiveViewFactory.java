package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory implements Factory<SearchApplyLongMoiveContract.View> {
    private final SearchApplyLongMoiveModule module;

    public SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        this.module = searchApplyLongMoiveModule;
    }

    @Override // javax.inject.Provider
    public SearchApplyLongMoiveContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchApplyLongMoiveContract.View provideInstance(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return proxyProvideSearchApplyLongMoiveView(searchApplyLongMoiveModule);
    }

    public static SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory create(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return new SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory(searchApplyLongMoiveModule);
    }

    public static SearchApplyLongMoiveContract.View proxyProvideSearchApplyLongMoiveView(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return (SearchApplyLongMoiveContract.View) Preconditions.checkNotNull(searchApplyLongMoiveModule.provideSearchApplyLongMoiveView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
