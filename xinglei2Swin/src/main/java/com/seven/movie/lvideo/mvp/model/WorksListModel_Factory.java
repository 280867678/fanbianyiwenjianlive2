package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class WorksListModel_Factory implements Factory<WorksListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WorksListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public WorksListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WorksListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel worksListModel = new WorksListModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(worksListModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(worksListModel, (Application) provider3.get());
        return worksListModel;
    }

    public static WorksListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WorksListModel_Factory(provider, provider2, provider3);
    }

    public static WorksListModel newWorksListModel(IRepositoryManager iRepositoryManager) {
        return new WorksListModel(iRepositoryManager);
    }
}
