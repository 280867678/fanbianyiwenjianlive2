package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class VipBuyNewModel_Factory implements Factory<VipBuyNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VipBuyNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public VipBuyNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VipBuyNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        VipBuyNewModel vipBuyNewModel = new VipBuyNewModel((IRepositoryManager) provider.get());
        VipBuyNewModel_MembersInjector.injectMGson(vipBuyNewModel, (Gson) provider2.get());
        VipBuyNewModel_MembersInjector.injectMApplication(vipBuyNewModel, (Application) provider3.get());
        return vipBuyNewModel;
    }

    public static VipBuyNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VipBuyNewModel_Factory(provider, provider2, provider3);
    }

    public static VipBuyNewModel newVipBuyNewModel(IRepositoryManager iRepositoryManager) {
        return new VipBuyNewModel(iRepositoryManager);
    }
}
