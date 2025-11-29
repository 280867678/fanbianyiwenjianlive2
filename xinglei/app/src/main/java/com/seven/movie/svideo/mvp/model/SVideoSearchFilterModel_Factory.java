package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoSearchFilterModel_Factory implements Factory<SVideoSearchFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SVideoSearchFilterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SVideoSearchFilterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SVideoSearchFilterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SVideoSearchFilterModel sVideoSearchFilterModel = new SVideoSearchFilterModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(sVideoSearchFilterModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(sVideoSearchFilterModel, provider3.get());
        return sVideoSearchFilterModel;
    }

    public static SVideoSearchFilterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SVideoSearchFilterModel_Factory(provider, provider2, provider3);
    }

    public static SVideoSearchFilterModel newSVideoSearchFilterModel(IRepositoryManager iRepositoryManager) {
        return new SVideoSearchFilterModel(iRepositoryManager);
    }
}
