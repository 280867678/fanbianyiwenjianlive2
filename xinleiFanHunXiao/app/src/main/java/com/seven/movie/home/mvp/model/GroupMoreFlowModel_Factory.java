package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GroupMoreFlowModel_Factory implements Factory<GroupMoreFlowModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GroupMoreFlowModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GroupMoreFlowModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GroupMoreFlowModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GroupMoreFlowModel groupMoreFlowModel = new GroupMoreFlowModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(groupMoreFlowModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(groupMoreFlowModel, provider3.get());
        return groupMoreFlowModel;
    }

    public static GroupMoreFlowModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GroupMoreFlowModel_Factory(provider, provider2, provider3);
    }

    public static GroupMoreFlowModel newGroupMoreFlowModel(IRepositoryManager iRepositoryManager) {
        return new GroupMoreFlowModel(iRepositoryManager);
    }
}
