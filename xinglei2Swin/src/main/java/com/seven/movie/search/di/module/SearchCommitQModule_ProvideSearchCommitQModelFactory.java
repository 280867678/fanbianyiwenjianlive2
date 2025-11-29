package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchCommitQContract.Model;
import com.seven.movie.search.mvp.model.SearchCommitQModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SearchCommitQModule_ProvideSearchCommitQModelFactory implements Factory<Model> {
    private final Provider<SearchCommitQModel> modelProvider;
    private final SearchCommitQModule module;

    public SearchCommitQModule_ProvideSearchCommitQModelFactory(SearchCommitQModule searchCommitQModule, Provider<SearchCommitQModel> provider) {
        this.module = searchCommitQModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(SearchCommitQModule searchCommitQModule, Provider<SearchCommitQModel> provider) {
        return proxyProvideSearchCommitQModel(searchCommitQModule, (SearchCommitQModel) provider.get());
    }

    public static SearchCommitQModule_ProvideSearchCommitQModelFactory create(SearchCommitQModule searchCommitQModule, Provider<SearchCommitQModel> provider) {
        return new SearchCommitQModule_ProvideSearchCommitQModelFactory(searchCommitQModule, provider);
    }

    public static Model proxyProvideSearchCommitQModel(SearchCommitQModule searchCommitQModule, SearchCommitQModel searchCommitQModel) {
        return (Model) Preconditions.checkNotNull(searchCommitQModule.provideSearchCommitQModel(searchCommitQModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
