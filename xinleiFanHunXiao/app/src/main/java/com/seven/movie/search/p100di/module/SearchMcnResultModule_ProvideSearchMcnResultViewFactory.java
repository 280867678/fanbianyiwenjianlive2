package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchMcnResultContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.search.di.module.SearchMcnResultModule_ProvideSearchMcnResultViewFactory */
/* loaded from: classes3.dex */
public final class SearchMcnResultModule_ProvideSearchMcnResultViewFactory implements Factory<SearchMcnResultContract.View> {
    private final SearchMcnResultModule module;

    public SearchMcnResultModule_ProvideSearchMcnResultViewFactory(SearchMcnResultModule searchMcnResultModule) {
        this.module = searchMcnResultModule;
    }

    @Override // javax.inject.Provider
    public SearchMcnResultContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchMcnResultContract.View provideInstance(SearchMcnResultModule searchMcnResultModule) {
        return proxyProvideSearchMcnResultView(searchMcnResultModule);
    }

    public static SearchMcnResultModule_ProvideSearchMcnResultViewFactory create(SearchMcnResultModule searchMcnResultModule) {
        return new SearchMcnResultModule_ProvideSearchMcnResultViewFactory(searchMcnResultModule);
    }

    public static SearchMcnResultContract.View proxyProvideSearchMcnResultView(SearchMcnResultModule searchMcnResultModule) {
        return (SearchMcnResultContract.View) Preconditions.checkNotNull(searchMcnResultModule.provideSearchMcnResultView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
