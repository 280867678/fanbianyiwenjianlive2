package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MyLikeLVideoModel_Factory implements Factory<MyLikeLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyLikeLVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public MyLikeLVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyLikeLVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel myLikeLVideoModel = new MyLikeLVideoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(myLikeLVideoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(myLikeLVideoModel, (Application) provider3.get());
        return myLikeLVideoModel;
    }

    public static MyLikeLVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyLikeLVideoModel_Factory(provider, provider2, provider3);
    }

    public static MyLikeLVideoModel newMyLikeLVideoModel(IRepositoryManager iRepositoryManager) {
        return new MyLikeLVideoModel(iRepositoryManager);
    }
}
