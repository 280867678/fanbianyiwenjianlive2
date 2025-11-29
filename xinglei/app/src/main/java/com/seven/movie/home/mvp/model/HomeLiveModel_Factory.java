package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class HomeLiveModel_Factory implements Factory<HomeLiveModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public HomeLiveModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public HomeLiveModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static HomeLiveModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HomeLiveModel homeLiveModel = new HomeLiveModel(provider.get());
        HomeLiveModel_MembersInjector.injectMGson(homeLiveModel, provider2.get());
        HomeLiveModel_MembersInjector.injectMApplication(homeLiveModel, provider3.get());
        return homeLiveModel;
    }

    public static HomeLiveModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new HomeLiveModel_Factory(provider, provider2, provider3);
    }

    public static HomeLiveModel newHomeLiveModel(IRepositoryManager iRepositoryManager) {
        return new HomeLiveModel(iRepositoryManager);
    }
}
