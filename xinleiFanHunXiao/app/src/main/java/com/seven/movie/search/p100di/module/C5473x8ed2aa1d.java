package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchResultApplyMovieContract;
import com.seven.movie.search.mvp.model.SearchResultApplyMovieModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.di.module.SearchResultApplyMovieModule_ProvideSearchResultApplyMovieModelFactory */
/* loaded from: classes3.dex */
public final class C5473x8ed2aa1d implements Factory<SearchResultApplyMovieContract.Model> {
    private final Provider<SearchResultApplyMovieModel> modelProvider;
    private final SearchResultApplyMovieModule module;

    public C5473x8ed2aa1d(SearchResultApplyMovieModule searchResultApplyMovieModule, Provider<SearchResultApplyMovieModel> provider) {
        this.module = searchResultApplyMovieModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchResultApplyMovieContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchResultApplyMovieContract.Model provideInstance(SearchResultApplyMovieModule searchResultApplyMovieModule, Provider<SearchResultApplyMovieModel> provider) {
        return proxyProvideSearchResultApplyMovieModel(searchResultApplyMovieModule, provider.get());
    }

    public static C5473x8ed2aa1d create(SearchResultApplyMovieModule searchResultApplyMovieModule, Provider<SearchResultApplyMovieModel> provider) {
        return new C5473x8ed2aa1d(searchResultApplyMovieModule, provider);
    }

    public static SearchResultApplyMovieContract.Model proxyProvideSearchResultApplyMovieModel(SearchResultApplyMovieModule searchResultApplyMovieModule, SearchResultApplyMovieModel searchResultApplyMovieModel) {
        return (SearchResultApplyMovieContract.Model) Preconditions.checkNotNull(searchResultApplyMovieModule.provideSearchResultApplyMovieModel(searchResultApplyMovieModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
