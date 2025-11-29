package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchCommitQModel_Factory implements Factory<SearchCommitQModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchCommitQModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchCommitQModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchCommitQModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchCommitQModel = new SearchCommitQModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchCommitQModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchCommitQModel, (Application) provider3.get());
        SearchCommitQModel_MembersInjector.injectMGson(searchCommitQModel, (Gson) provider2.get());
        SearchCommitQModel_MembersInjector.injectMApplication(searchCommitQModel, (Application) provider3.get());
        return searchCommitQModel;
    }

    public static SearchCommitQModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchCommitQModel_Factory(provider, provider2, provider3);
    }

    public static SearchCommitQModel newSearchCommitQModel(IRepositoryManager iRepositoryManager) {
        return new SearchCommitQModel(iRepositoryManager);
    }
}
