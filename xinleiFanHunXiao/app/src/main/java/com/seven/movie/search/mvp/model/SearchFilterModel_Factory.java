package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchFilterModel_Factory implements Factory<SearchFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchFilterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchFilterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchFilterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchFilterModel searchFilterModel = new SearchFilterModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(searchFilterModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchFilterModel, provider3.get());
        return searchFilterModel;
    }

    public static SearchFilterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchFilterModel_Factory(provider, provider2, provider3);
    }

    public static SearchFilterModel newSearchFilterModel(IRepositoryManager iRepositoryManager) {
        return new SearchFilterModel(iRepositoryManager);
    }
}
