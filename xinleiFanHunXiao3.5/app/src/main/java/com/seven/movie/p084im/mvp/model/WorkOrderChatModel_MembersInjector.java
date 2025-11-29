package com.seven.movie.p084im.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.mvp.model.WorkOrderChatModel_MembersInjector */
/* loaded from: classes13.dex */
public final class WorkOrderChatModel_MembersInjector implements MembersInjector<WorkOrderChatModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WorkOrderChatModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WorkOrderChatModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WorkOrderChatModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WorkOrderChatModel workOrderChatModel) {
        HBaseModel_MembersInjector.injectMGson(workOrderChatModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(workOrderChatModel, this.mApplicationProvider.get());
        injectMGson(workOrderChatModel, this.mGsonProvider.get());
        injectMApplication(workOrderChatModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(WorkOrderChatModel workOrderChatModel, Gson gson) {
        workOrderChatModel.mGson = gson;
    }

    public static void injectMApplication(WorkOrderChatModel workOrderChatModel, Application application) {
        workOrderChatModel.mApplication = application;
    }
}
