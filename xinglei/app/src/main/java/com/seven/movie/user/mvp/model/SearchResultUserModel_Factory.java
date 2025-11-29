package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SearchResultUserModel_Factory implements Factory<SearchResultUserModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchResultUserModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchResultUserModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchResultUserModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchResultUserModel searchResultUserModel = new SearchResultUserModel(provider.get());
        SearchResultUserModel_MembersInjector.injectMGson(searchResultUserModel, provider2.get());
        SearchResultUserModel_MembersInjector.injectMApplication(searchResultUserModel, provider3.get());
        return searchResultUserModel;
    }

    public static SearchResultUserModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchResultUserModel_Factory(provider, provider2, provider3);
    }

    public static SearchResultUserModel newSearchResultUserModel(IRepositoryManager iRepositoryManager) {
        return new SearchResultUserModel(iRepositoryManager);
    }
}
