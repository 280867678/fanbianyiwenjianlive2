package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class ColumnModel_Factory implements Factory<ColumnModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ColumnModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ColumnModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ColumnModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ColumnModel columnModel = new ColumnModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(columnModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(columnModel, provider3.get());
        return columnModel;
    }

    public static ColumnModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ColumnModel_Factory(provider, provider2, provider3);
    }

    public static ColumnModel newColumnModel(IRepositoryManager iRepositoryManager) {
        return new ColumnModel(iRepositoryManager);
    }
}
