package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchCommitQContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SearchCommitQModule_ProvideSearchCommitQViewFactory implements Factory<View> {
    private final SearchCommitQModule module;

    public SearchCommitQModule_ProvideSearchCommitQViewFactory(SearchCommitQModule searchCommitQModule) {
        this.module = searchCommitQModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(SearchCommitQModule searchCommitQModule) {
        return proxyProvideSearchCommitQView(searchCommitQModule);
    }

    public static SearchCommitQModule_ProvideSearchCommitQViewFactory create(SearchCommitQModule searchCommitQModule) {
        return new SearchCommitQModule_ProvideSearchCommitQViewFactory(searchCommitQModule);
    }

    public static View proxyProvideSearchCommitQView(SearchCommitQModule searchCommitQModule) {
        return (View) Preconditions.checkNotNull(searchCommitQModule.provideSearchCommitQView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
