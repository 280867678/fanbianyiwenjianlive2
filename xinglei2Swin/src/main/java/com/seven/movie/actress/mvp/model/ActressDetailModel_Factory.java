package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActressDetailModel_Factory implements Factory<ActressDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ActressDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ActressDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ActressDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel actressDetailModel = new ActressDetailModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(actressDetailModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(actressDetailModel, (Application) provider3.get());
        return actressDetailModel;
    }

    public static ActressDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ActressDetailModel_Factory(provider, provider2, provider3);
    }

    public static ActressDetailModel newActressDetailModel(IRepositoryManager iRepositoryManager) {
        return new ActressDetailModel(iRepositoryManager);
    }
}
