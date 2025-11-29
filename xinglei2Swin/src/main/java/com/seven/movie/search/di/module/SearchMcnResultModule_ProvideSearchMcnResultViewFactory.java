package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchMcnResultContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SearchMcnResultModule_ProvideSearchMcnResultViewFactory implements Factory<View> {
    private final SearchMcnResultModule module;

    public SearchMcnResultModule_ProvideSearchMcnResultViewFactory(SearchMcnResultModule searchMcnResultModule) {
        this.module = searchMcnResultModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(SearchMcnResultModule searchMcnResultModule) {
        return proxyProvideSearchMcnResultView(searchMcnResultModule);
    }

    public static SearchMcnResultModule_ProvideSearchMcnResultViewFactory create(SearchMcnResultModule searchMcnResultModule) {
        return new SearchMcnResultModule_ProvideSearchMcnResultViewFactory(searchMcnResultModule);
    }

    public static View proxyProvideSearchMcnResultView(SearchMcnResultModule searchMcnResultModule) {
        return (View) Preconditions.checkNotNull(searchMcnResultModule.provideSearchMcnResultView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
