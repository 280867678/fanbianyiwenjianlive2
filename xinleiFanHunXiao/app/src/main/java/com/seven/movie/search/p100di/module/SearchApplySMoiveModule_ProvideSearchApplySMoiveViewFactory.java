package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.search.di.module.SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory */
/* loaded from: classes3.dex */
public final class SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory implements Factory<SearchApplySMoiveContract.View> {
    private final SearchApplySMoiveModule module;

    public SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory(SearchApplySMoiveModule searchApplySMoiveModule) {
        this.module = searchApplySMoiveModule;
    }

    @Override // javax.inject.Provider
    public SearchApplySMoiveContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchApplySMoiveContract.View provideInstance(SearchApplySMoiveModule searchApplySMoiveModule) {
        return proxyProvideSearchApplySMoiveView(searchApplySMoiveModule);
    }

    public static SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory create(SearchApplySMoiveModule searchApplySMoiveModule) {
        return new SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory(searchApplySMoiveModule);
    }

    public static SearchApplySMoiveContract.View proxyProvideSearchApplySMoiveView(SearchApplySMoiveModule searchApplySMoiveModule) {
        return (SearchApplySMoiveContract.View) Preconditions.checkNotNull(searchApplySMoiveModule.provideSearchApplySMoiveView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
