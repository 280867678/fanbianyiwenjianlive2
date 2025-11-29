package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class VipPayModel_Factory implements Factory<VipPayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VipPayModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public VipPayModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VipPayModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel vipPayModel = new VipPayModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(vipPayModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(vipPayModel, (Application) provider3.get());
        return vipPayModel;
    }

    public static VipPayModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VipPayModel_Factory(provider, provider2, provider3);
    }

    public static VipPayModel newVipPayModel(IRepositoryManager iRepositoryManager) {
        return new VipPayModel(iRepositoryManager);
    }
}
