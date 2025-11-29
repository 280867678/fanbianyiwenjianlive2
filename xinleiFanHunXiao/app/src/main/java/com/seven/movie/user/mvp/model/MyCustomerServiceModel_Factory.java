package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MyCustomerServiceModel_Factory implements Factory<MyCustomerServiceModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyCustomerServiceModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MyCustomerServiceModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyCustomerServiceModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MyCustomerServiceModel myCustomerServiceModel = new MyCustomerServiceModel(provider.get());
        MyCustomerServiceModel_MembersInjector.injectMGson(myCustomerServiceModel, provider2.get());
        MyCustomerServiceModel_MembersInjector.injectMApplication(myCustomerServiceModel, provider3.get());
        return myCustomerServiceModel;
    }

    public static MyCustomerServiceModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyCustomerServiceModel_Factory(provider, provider2, provider3);
    }

    public static MyCustomerServiceModel newMyCustomerServiceModel(IRepositoryManager iRepositoryManager) {
        return new MyCustomerServiceModel(iRepositoryManager);
    }
}
