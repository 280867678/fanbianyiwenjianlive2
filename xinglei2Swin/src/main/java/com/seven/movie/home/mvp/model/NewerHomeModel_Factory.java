package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class NewerHomeModel_Factory implements Factory<NewerHomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public NewerHomeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public NewerHomeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static NewerHomeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel newerHomeModel = new NewerHomeModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(newerHomeModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(newerHomeModel, (Application) provider3.get());
        return newerHomeModel;
    }

    public static NewerHomeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new NewerHomeModel_Factory(provider, provider2, provider3);
    }

    public static NewerHomeModel newNewerHomeModel(IRepositoryManager iRepositoryManager) {
        return new NewerHomeModel(iRepositoryManager);
    }
}
