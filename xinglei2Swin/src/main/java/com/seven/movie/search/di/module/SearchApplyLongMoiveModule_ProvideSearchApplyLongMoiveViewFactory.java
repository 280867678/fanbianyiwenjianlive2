package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory implements Factory<View> {
    private final SearchApplyLongMoiveModule module;

    public SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        this.module = searchApplyLongMoiveModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return proxyProvideSearchApplyLongMoiveView(searchApplyLongMoiveModule);
    }

    public static SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory create(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return new SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory(searchApplyLongMoiveModule);
    }

    public static View proxyProvideSearchApplyLongMoiveView(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return (View) Preconditions.checkNotNull(searchApplyLongMoiveModule.provideSearchApplyLongMoiveView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
