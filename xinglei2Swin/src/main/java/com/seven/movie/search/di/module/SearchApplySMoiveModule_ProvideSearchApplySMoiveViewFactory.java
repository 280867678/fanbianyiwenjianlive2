package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory implements Factory<View> {
    private final SearchApplySMoiveModule module;

    public SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory(SearchApplySMoiveModule searchApplySMoiveModule) {
        this.module = searchApplySMoiveModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(SearchApplySMoiveModule searchApplySMoiveModule) {
        return proxyProvideSearchApplySMoiveView(searchApplySMoiveModule);
    }

    public static SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory create(SearchApplySMoiveModule searchApplySMoiveModule) {
        return new SearchApplySMoiveModule_ProvideSearchApplySMoiveViewFactory(searchApplySMoiveModule);
    }

    public static View proxyProvideSearchApplySMoiveView(SearchApplySMoiveModule searchApplySMoiveModule) {
        return (View) Preconditions.checkNotNull(searchApplySMoiveModule.provideSearchApplySMoiveView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
