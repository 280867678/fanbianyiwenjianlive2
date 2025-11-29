package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchResultNewModel_Factory implements Factory<SearchResultNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchResultNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchResultNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchResultNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchResultNewModel searchResultNewModel = new SearchResultNewModel(provider.get());
        SearchResultNewModel_MembersInjector.injectMGson(searchResultNewModel, provider2.get());
        SearchResultNewModel_MembersInjector.injectMApplication(searchResultNewModel, provider3.get());
        return searchResultNewModel;
    }

    public static SearchResultNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchResultNewModel_Factory(provider, provider2, provider3);
    }

    public static SearchResultNewModel newSearchResultNewModel(IRepositoryManager iRepositoryManager) {
        return new SearchResultNewModel(iRepositoryManager);
    }
}
