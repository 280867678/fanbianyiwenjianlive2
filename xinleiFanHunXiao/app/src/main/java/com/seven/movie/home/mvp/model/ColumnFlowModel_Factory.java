package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class ColumnFlowModel_Factory implements Factory<ColumnFlowModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ColumnFlowModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ColumnFlowModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ColumnFlowModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ColumnFlowModel columnFlowModel = new ColumnFlowModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(columnFlowModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(columnFlowModel, provider3.get());
        return columnFlowModel;
    }

    public static ColumnFlowModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ColumnFlowModel_Factory(provider, provider2, provider3);
    }

    public static ColumnFlowModel newColumnFlowModel(IRepositoryManager iRepositoryManager) {
        return new ColumnFlowModel(iRepositoryManager);
    }
}
