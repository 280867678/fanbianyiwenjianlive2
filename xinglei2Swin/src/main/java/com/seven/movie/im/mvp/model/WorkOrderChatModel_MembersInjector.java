package com.seven.movie.im.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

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
        HBaseModel_MembersInjector.injectMGson(workOrderChatModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(workOrderChatModel, (Application) this.mApplicationProvider.get());
        injectMGson(workOrderChatModel, (Gson) this.mGsonProvider.get());
        injectMApplication(workOrderChatModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(WorkOrderChatModel workOrderChatModel, Gson gson) {
        workOrderChatModel.mGson = gson;
    }

    public static void injectMApplication(WorkOrderChatModel workOrderChatModel, Application application) {
        workOrderChatModel.mApplication = application;
    }
}
