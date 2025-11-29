package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MypromotionModel_Factory implements Factory<MypromotionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MypromotionModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MypromotionModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MypromotionModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MypromotionModel mypromotionModel = new MypromotionModel(provider.get());
        MypromotionModel_MembersInjector.injectMGson(mypromotionModel, provider2.get());
        MypromotionModel_MembersInjector.injectMApplication(mypromotionModel, provider3.get());
        return mypromotionModel;
    }

    public static MypromotionModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MypromotionModel_Factory(provider, provider2, provider3);
    }

    public static MypromotionModel newMypromotionModel(IRepositoryManager iRepositoryManager) {
        return new MypromotionModel(iRepositoryManager);
    }
}
