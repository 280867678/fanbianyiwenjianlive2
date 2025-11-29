package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchCommitQContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.search.di.module.SearchCommitQModule_ProvideSearchCommitQViewFactory */
/* loaded from: classes3.dex */
public final class SearchCommitQModule_ProvideSearchCommitQViewFactory implements Factory<SearchCommitQContract.View> {
    private final SearchCommitQModule module;

    public SearchCommitQModule_ProvideSearchCommitQViewFactory(SearchCommitQModule searchCommitQModule) {
        this.module = searchCommitQModule;
    }

    @Override // javax.inject.Provider
    public SearchCommitQContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchCommitQContract.View provideInstance(SearchCommitQModule searchCommitQModule) {
        return proxyProvideSearchCommitQView(searchCommitQModule);
    }

    public static SearchCommitQModule_ProvideSearchCommitQViewFactory create(SearchCommitQModule searchCommitQModule) {
        return new SearchCommitQModule_ProvideSearchCommitQViewFactory(searchCommitQModule);
    }

    public static SearchCommitQContract.View proxyProvideSearchCommitQView(SearchCommitQModule searchCommitQModule) {
        return (SearchCommitQContract.View) Preconditions.checkNotNull(searchCommitQModule.provideSearchCommitQView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
