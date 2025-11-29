package com.seven.movie.live.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ChargeSuccessOrderModel_Factory implements Factory<ChargeSuccessOrderModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ChargeSuccessOrderModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ChargeSuccessOrderModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ChargeSuccessOrderModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel chargeSuccessOrderModel = new ChargeSuccessOrderModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(chargeSuccessOrderModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(chargeSuccessOrderModel, (Application) provider3.get());
        return chargeSuccessOrderModel;
    }

    public static ChargeSuccessOrderModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ChargeSuccessOrderModel_Factory(provider, provider2, provider3);
    }

    public static ChargeSuccessOrderModel newChargeSuccessOrderModel(IRepositoryManager iRepositoryManager) {
        return new ChargeSuccessOrderModel(iRepositoryManager);
    }
}
