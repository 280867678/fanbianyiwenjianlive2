package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActressCollectModel_Factory implements Factory<ActressCollectModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ActressCollectModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ActressCollectModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ActressCollectModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ActressCollectModel actressCollectModel = new ActressCollectModel((IRepositoryManager) provider.get());
        ActressCollectModel_MembersInjector.injectMGson(actressCollectModel, (Gson) provider2.get());
        ActressCollectModel_MembersInjector.injectMApplication(actressCollectModel, (Application) provider3.get());
        return actressCollectModel;
    }

    public static ActressCollectModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ActressCollectModel_Factory(provider, provider2, provider3);
    }

    public static ActressCollectModel newActressCollectModel(IRepositoryManager iRepositoryManager) {
        return new ActressCollectModel(iRepositoryManager);
    }
}
