package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class VipRightsModel_Factory implements Factory<VipRightsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VipRightsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public VipRightsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VipRightsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel vipRightsModel = new VipRightsModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(vipRightsModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(vipRightsModel, (Application) provider3.get());
        VipRightsModel_MembersInjector.injectMGson(vipRightsModel, (Gson) provider2.get());
        VipRightsModel_MembersInjector.injectMApplication(vipRightsModel, (Application) provider3.get());
        return vipRightsModel;
    }

    public static VipRightsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VipRightsModel_Factory(provider, provider2, provider3);
    }

    public static VipRightsModel newVipRightsModel(IRepositoryManager iRepositoryManager) {
        return new VipRightsModel(iRepositoryManager);
    }
}
