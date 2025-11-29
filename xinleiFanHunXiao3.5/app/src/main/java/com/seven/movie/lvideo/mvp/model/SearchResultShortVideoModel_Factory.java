package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class SearchResultShortVideoModel_Factory implements Factory<SearchResultShortVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchResultShortVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchResultShortVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchResultShortVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchResultShortVideoModel searchResultShortVideoModel = new SearchResultShortVideoModel(provider.get());
        SearchResultShortVideoModel_MembersInjector.injectMGson(searchResultShortVideoModel, provider2.get());
        SearchResultShortVideoModel_MembersInjector.injectMApplication(searchResultShortVideoModel, provider3.get());
        return searchResultShortVideoModel;
    }

    public static SearchResultShortVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchResultShortVideoModel_Factory(provider, provider2, provider3);
    }

    public static SearchResultShortVideoModel newSearchResultShortVideoModel(IRepositoryManager iRepositoryManager) {
        return new SearchResultShortVideoModel(iRepositoryManager);
    }
}
