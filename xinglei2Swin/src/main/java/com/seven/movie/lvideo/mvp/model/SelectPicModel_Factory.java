package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SelectPicModel_Factory implements Factory<SelectPicModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SelectPicModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SelectPicModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SelectPicModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SelectPicModel selectPicModel = new SelectPicModel((IRepositoryManager) provider.get());
        SelectPicModel_MembersInjector.injectMGson(selectPicModel, (Gson) provider2.get());
        SelectPicModel_MembersInjector.injectMApplication(selectPicModel, (Application) provider3.get());
        return selectPicModel;
    }

    public static SelectPicModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SelectPicModel_Factory(provider, provider2, provider3);
    }

    public static SelectPicModel newSelectPicModel(IRepositoryManager iRepositoryManager) {
        return new SelectPicModel(iRepositoryManager);
    }
}
