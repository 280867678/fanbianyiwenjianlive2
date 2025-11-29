package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ChargeRecordModel_Factory implements Factory<ChargeRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ChargeRecordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ChargeRecordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ChargeRecordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel chargeRecordModel = new ChargeRecordModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(chargeRecordModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(chargeRecordModel, (Application) provider3.get());
        return chargeRecordModel;
    }

    public static ChargeRecordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ChargeRecordModel_Factory(provider, provider2, provider3);
    }

    public static ChargeRecordModel newChargeRecordModel(IRepositoryManager iRepositoryManager) {
        return new ChargeRecordModel(iRepositoryManager);
    }
}
