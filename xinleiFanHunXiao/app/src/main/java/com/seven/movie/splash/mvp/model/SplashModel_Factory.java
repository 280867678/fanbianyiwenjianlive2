package com.seven.movie.splash.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SplashModel_Factory implements Factory<SplashModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SplashModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SplashModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SplashModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SplashModel splashModel = new SplashModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(splashModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(splashModel, provider3.get());
        return splashModel;
    }

    public static SplashModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SplashModel_Factory(provider, provider2, provider3);
    }

    public static SplashModel newSplashModel(IRepositoryManager iRepositoryManager) {
        return new SplashModel(iRepositoryManager);
    }
}
