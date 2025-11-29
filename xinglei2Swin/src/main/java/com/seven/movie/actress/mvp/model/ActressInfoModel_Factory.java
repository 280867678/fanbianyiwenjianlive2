package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActressInfoModel_Factory implements Factory<ActressInfoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ActressInfoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ActressInfoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ActressInfoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ActressInfoModel actressInfoModel = new ActressInfoModel((IRepositoryManager) provider.get());
        ActressInfoModel_MembersInjector.injectMGson(actressInfoModel, (Gson) provider2.get());
        ActressInfoModel_MembersInjector.injectMApplication(actressInfoModel, (Application) provider3.get());
        return actressInfoModel;
    }

    public static ActressInfoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ActressInfoModel_Factory(provider, provider2, provider3);
    }

    public static ActressInfoModel newActressInfoModel(IRepositoryManager iRepositoryManager) {
        return new ActressInfoModel(iRepositoryManager);
    }
}
