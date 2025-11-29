package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchMcnResultModel_Factory implements Factory<SearchMcnResultModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchMcnResultModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchMcnResultModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchMcnResultModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchMcnResultModel searchMcnResultModel = new SearchMcnResultModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(searchMcnResultModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchMcnResultModel, provider3.get());
        SearchMcnResultModel_MembersInjector.injectMGson(searchMcnResultModel, provider2.get());
        SearchMcnResultModel_MembersInjector.injectMApplication(searchMcnResultModel, provider3.get());
        return searchMcnResultModel;
    }

    public static SearchMcnResultModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchMcnResultModel_Factory(provider, provider2, provider3);
    }

    public static SearchMcnResultModel newSearchMcnResultModel(IRepositoryManager iRepositoryManager) {
        return new SearchMcnResultModel(iRepositoryManager);
    }
}
