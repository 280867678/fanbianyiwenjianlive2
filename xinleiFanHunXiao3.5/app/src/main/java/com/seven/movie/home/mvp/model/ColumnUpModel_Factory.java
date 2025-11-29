package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class ColumnUpModel_Factory implements Factory<ColumnUpModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ColumnUpModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ColumnUpModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ColumnUpModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ColumnUpModel columnUpModel = new ColumnUpModel(provider.get());
        ColumnUpModel_MembersInjector.injectMGson(columnUpModel, provider2.get());
        ColumnUpModel_MembersInjector.injectMApplication(columnUpModel, provider3.get());
        return columnUpModel;
    }

    public static ColumnUpModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ColumnUpModel_Factory(provider, provider2, provider3);
    }

    public static ColumnUpModel newColumnUpModel(IRepositoryManager iRepositoryManager) {
        return new ColumnUpModel(iRepositoryManager);
    }
}
