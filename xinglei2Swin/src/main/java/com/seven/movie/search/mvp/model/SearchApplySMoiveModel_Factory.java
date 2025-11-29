package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchApplySMoiveModel_Factory implements Factory<SearchApplySMoiveModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchApplySMoiveModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchApplySMoiveModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchApplySMoiveModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchApplySMoiveModel = new SearchApplySMoiveModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchApplySMoiveModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchApplySMoiveModel, (Application) provider3.get());
        SearchApplySMoiveModel_MembersInjector.injectMGson(searchApplySMoiveModel, (Gson) provider2.get());
        SearchApplySMoiveModel_MembersInjector.injectMApplication(searchApplySMoiveModel, (Application) provider3.get());
        return searchApplySMoiveModel;
    }

    public static SearchApplySMoiveModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchApplySMoiveModel_Factory(provider, provider2, provider3);
    }

    public static SearchApplySMoiveModel newSearchApplySMoiveModel(IRepositoryManager iRepositoryManager) {
        return new SearchApplySMoiveModel(iRepositoryManager);
    }
}
