package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchCommitQContract;
import com.seven.movie.search.mvp.model.SearchCommitQModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.di.module.SearchCommitQModule_ProvideSearchCommitQModelFactory */
/* loaded from: classes3.dex */
public final class SearchCommitQModule_ProvideSearchCommitQModelFactory implements Factory<SearchCommitQContract.Model> {
    private final Provider<SearchCommitQModel> modelProvider;
    private final SearchCommitQModule module;

    public SearchCommitQModule_ProvideSearchCommitQModelFactory(SearchCommitQModule searchCommitQModule, Provider<SearchCommitQModel> provider) {
        this.module = searchCommitQModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchCommitQContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchCommitQContract.Model provideInstance(SearchCommitQModule searchCommitQModule, Provider<SearchCommitQModel> provider) {
        return proxyProvideSearchCommitQModel(searchCommitQModule, provider.get());
    }

    public static SearchCommitQModule_ProvideSearchCommitQModelFactory create(SearchCommitQModule searchCommitQModule, Provider<SearchCommitQModel> provider) {
        return new SearchCommitQModule_ProvideSearchCommitQModelFactory(searchCommitQModule, provider);
    }

    public static SearchCommitQContract.Model proxyProvideSearchCommitQModel(SearchCommitQModule searchCommitQModule, SearchCommitQModel searchCommitQModel) {
        return (SearchCommitQContract.Model) Preconditions.checkNotNull(searchCommitQModule.provideSearchCommitQModel(searchCommitQModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
