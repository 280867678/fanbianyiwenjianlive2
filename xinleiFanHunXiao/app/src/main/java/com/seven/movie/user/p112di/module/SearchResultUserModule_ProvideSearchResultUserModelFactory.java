package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SearchResultUserContract;
import com.seven.movie.user.mvp.model.SearchResultUserModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.SearchResultUserModule_ProvideSearchResultUserModelFactory */
/* loaded from: classes6.dex */
public final class SearchResultUserModule_ProvideSearchResultUserModelFactory implements Factory<SearchResultUserContract.Model> {
    private final Provider<SearchResultUserModel> modelProvider;
    private final SearchResultUserModule module;

    public SearchResultUserModule_ProvideSearchResultUserModelFactory(SearchResultUserModule searchResultUserModule, Provider<SearchResultUserModel> provider) {
        this.module = searchResultUserModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchResultUserContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchResultUserContract.Model provideInstance(SearchResultUserModule searchResultUserModule, Provider<SearchResultUserModel> provider) {
        return proxyProvideSearchResultUserModel(searchResultUserModule, provider.get());
    }

    public static SearchResultUserModule_ProvideSearchResultUserModelFactory create(SearchResultUserModule searchResultUserModule, Provider<SearchResultUserModel> provider) {
        return new SearchResultUserModule_ProvideSearchResultUserModelFactory(searchResultUserModule, provider);
    }

    public static SearchResultUserContract.Model proxyProvideSearchResultUserModel(SearchResultUserModule searchResultUserModule, SearchResultUserModel searchResultUserModel) {
        return (SearchResultUserContract.Model) Preconditions.checkNotNull(searchResultUserModule.provideSearchResultUserModel(searchResultUserModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
