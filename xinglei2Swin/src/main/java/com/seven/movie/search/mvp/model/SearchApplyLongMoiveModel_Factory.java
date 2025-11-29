package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchApplyLongMoiveModel_Factory implements Factory<SearchApplyLongMoiveModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchApplyLongMoiveModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchApplyLongMoiveModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchApplyLongMoiveModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchApplyLongMoiveModel = new SearchApplyLongMoiveModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchApplyLongMoiveModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchApplyLongMoiveModel, (Application) provider3.get());
        SearchApplyLongMoiveModel_MembersInjector.injectMGson(searchApplyLongMoiveModel, (Gson) provider2.get());
        SearchApplyLongMoiveModel_MembersInjector.injectMApplication(searchApplyLongMoiveModel, (Application) provider3.get());
        return searchApplyLongMoiveModel;
    }

    public static SearchApplyLongMoiveModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchApplyLongMoiveModel_Factory(provider, provider2, provider3);
    }

    public static SearchApplyLongMoiveModel newSearchApplyLongMoiveModel(IRepositoryManager iRepositoryManager) {
        return new SearchApplyLongMoiveModel(iRepositoryManager);
    }
}
