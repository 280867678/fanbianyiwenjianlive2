package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract;
import com.seven.movie.search.mvp.model.SearchApplySMoiveModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.di.module.SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory */
/* loaded from: classes3.dex */
public final class SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory implements Factory<SearchApplySMoiveContract.Model> {
    private final Provider<SearchApplySMoiveModel> modelProvider;
    private final SearchApplySMoiveModule module;

    public SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory(SearchApplySMoiveModule searchApplySMoiveModule, Provider<SearchApplySMoiveModel> provider) {
        this.module = searchApplySMoiveModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchApplySMoiveContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchApplySMoiveContract.Model provideInstance(SearchApplySMoiveModule searchApplySMoiveModule, Provider<SearchApplySMoiveModel> provider) {
        return proxyProvideSearchApplySMoiveModel(searchApplySMoiveModule, provider.get());
    }

    public static SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory create(SearchApplySMoiveModule searchApplySMoiveModule, Provider<SearchApplySMoiveModel> provider) {
        return new SearchApplySMoiveModule_ProvideSearchApplySMoiveModelFactory(searchApplySMoiveModule, provider);
    }

    public static SearchApplySMoiveContract.Model proxyProvideSearchApplySMoiveModel(SearchApplySMoiveModule searchApplySMoiveModule, SearchApplySMoiveModel searchApplySMoiveModel) {
        return (SearchApplySMoiveContract.Model) Preconditions.checkNotNull(searchApplySMoiveModule.provideSearchApplySMoiveModel(searchApplySMoiveModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
