package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class MyPurchaseModel_Factory implements Factory<MyPurchaseModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyPurchaseModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MyPurchaseModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyPurchaseModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MyPurchaseModel myPurchaseModel = new MyPurchaseModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(myPurchaseModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(myPurchaseModel, provider3.get());
        return myPurchaseModel;
    }

    public static MyPurchaseModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyPurchaseModel_Factory(provider, provider2, provider3);
    }

    public static MyPurchaseModel newMyPurchaseModel(IRepositoryManager iRepositoryManager) {
        return new MyPurchaseModel(iRepositoryManager);
    }
}
