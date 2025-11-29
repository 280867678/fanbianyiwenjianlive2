package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoFilterModel_Factory implements Factory<SearchResultLongVideoFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchResultLongVideoFilterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoFilterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchResultLongVideoFilterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchResultLongVideoFilterModel searchResultLongVideoFilterModel = new SearchResultLongVideoFilterModel(provider.get());
        SearchResultLongVideoFilterModel_MembersInjector.injectMGson(searchResultLongVideoFilterModel, provider2.get());
        SearchResultLongVideoFilterModel_MembersInjector.injectMApplication(searchResultLongVideoFilterModel, provider3.get());
        return searchResultLongVideoFilterModel;
    }

    public static SearchResultLongVideoFilterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchResultLongVideoFilterModel_Factory(provider, provider2, provider3);
    }

    public static SearchResultLongVideoFilterModel newSearchResultLongVideoFilterModel(IRepositoryManager iRepositoryManager) {
        return new SearchResultLongVideoFilterModel(iRepositoryManager);
    }
}
