package com.seven.movie.p084im.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.mvp.model.WorkOrderChatModel_Factory */
/* loaded from: classes13.dex */
public final class WorkOrderChatModel_Factory implements Factory<WorkOrderChatModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WorkOrderChatModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public WorkOrderChatModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WorkOrderChatModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        WorkOrderChatModel workOrderChatModel = new WorkOrderChatModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(workOrderChatModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(workOrderChatModel, provider3.get());
        WorkOrderChatModel_MembersInjector.injectMGson(workOrderChatModel, provider2.get());
        WorkOrderChatModel_MembersInjector.injectMApplication(workOrderChatModel, provider3.get());
        return workOrderChatModel;
    }

    public static WorkOrderChatModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WorkOrderChatModel_Factory(provider, provider2, provider3);
    }

    public static WorkOrderChatModel newWorkOrderChatModel(IRepositoryManager iRepositoryManager) {
        return new WorkOrderChatModel(iRepositoryManager);
    }
}
