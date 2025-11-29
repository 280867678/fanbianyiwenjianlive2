package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MyLVideoWorksModel_Factory implements Factory<MyLVideoWorksModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyLVideoWorksModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public MyLVideoWorksModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyLVideoWorksModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel myLVideoWorksModel = new MyLVideoWorksModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(myLVideoWorksModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(myLVideoWorksModel, (Application) provider3.get());
        return myLVideoWorksModel;
    }

    public static MyLVideoWorksModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyLVideoWorksModel_Factory(provider, provider2, provider3);
    }

    public static MyLVideoWorksModel newMyLVideoWorksModel(IRepositoryManager iRepositoryManager) {
        return new MyLVideoWorksModel(iRepositoryManager);
    }
}
