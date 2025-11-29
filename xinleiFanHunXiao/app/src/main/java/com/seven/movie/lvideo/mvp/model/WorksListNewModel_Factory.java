package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class WorksListNewModel_Factory implements Factory<WorksListNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WorksListNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public WorksListNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WorksListNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        WorksListNewModel worksListNewModel = new WorksListNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(worksListNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(worksListNewModel, provider3.get());
        return worksListNewModel;
    }

    public static WorksListNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WorksListNewModel_Factory(provider, provider2, provider3);
    }

    public static WorksListNewModel newWorksListNewModel(IRepositoryManager iRepositoryManager) {
        return new WorksListNewModel(iRepositoryManager);
    }
}
