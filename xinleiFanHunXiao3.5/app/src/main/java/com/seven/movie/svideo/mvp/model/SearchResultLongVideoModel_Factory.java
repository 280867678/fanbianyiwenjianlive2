package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class SearchResultLongVideoModel_Factory implements Factory<SearchResultLongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchResultLongVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchResultLongVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchResultLongVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchResultLongVideoModel searchResultLongVideoModel = new SearchResultLongVideoModel(provider.get());
        SearchResultLongVideoModel_MembersInjector.injectMGson(searchResultLongVideoModel, provider2.get());
        SearchResultLongVideoModel_MembersInjector.injectMApplication(searchResultLongVideoModel, provider3.get());
        return searchResultLongVideoModel;
    }

    public static SearchResultLongVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchResultLongVideoModel_Factory(provider, provider2, provider3);
    }

    public static SearchResultLongVideoModel newSearchResultLongVideoModel(IRepositoryManager iRepositoryManager) {
        return new SearchResultLongVideoModel(iRepositoryManager);
    }
}
