package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ReportModel_Factory implements Factory<ReportModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ReportModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ReportModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ReportModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel reportModel = new ReportModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(reportModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(reportModel, (Application) provider3.get());
        return reportModel;
    }

    public static ReportModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ReportModel_Factory(provider, provider2, provider3);
    }

    public static ReportModel newReportModel(IRepositoryManager iRepositoryManager) {
        return new ReportModel(iRepositoryManager);
    }
}
