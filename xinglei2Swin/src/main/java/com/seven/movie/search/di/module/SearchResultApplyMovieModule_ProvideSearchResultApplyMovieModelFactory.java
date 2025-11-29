package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract.Model;
import com.seven.movie.search.mvp.model.SearchResultApplyMovieModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory implements Factory<Model> {
    private final Provider<SearchResultApplyMovieModel> modelProvider;
    private final SearchResultApplyMovieModule module;

    public SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory(SearchResultApplyMovieModule searchResultApplyMovieModule, Provider<SearchResultApplyMovieModel> provider) {
        this.module = searchResultApplyMovieModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(SearchResultApplyMovieModule searchResultApplyMovieModule, Provider<SearchResultApplyMovieModel> provider) {
        return proxyProvideSearchResultApplyMovieModel(searchResultApplyMovieModule, (SearchResultApplyMovieModel) provider.get());
    }

    public static SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory create(SearchResultApplyMovieModule searchResultApplyMovieModule, Provider<SearchResultApplyMovieModel> provider) {
        return new SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory(searchResultApplyMovieModule, provider);
    }

    public static Model proxyProvideSearchResultApplyMovieModel(SearchResultApplyMovieModule searchResultApplyMovieModule, SearchResultApplyMovieModel searchResultApplyMovieModel) {
        return (Model) Preconditions.checkNotNull(searchResultApplyMovieModule.provideSearchResultApplyMovieModel(searchResultApplyMovieModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
