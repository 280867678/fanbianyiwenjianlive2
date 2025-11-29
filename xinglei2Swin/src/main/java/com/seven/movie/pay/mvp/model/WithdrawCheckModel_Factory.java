package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class WithdrawCheckModel_Factory implements Factory<WithdrawCheckModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WithdrawCheckModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public WithdrawCheckModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WithdrawCheckModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel withdrawCheckModel = new WithdrawCheckModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(withdrawCheckModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(withdrawCheckModel, (Application) provider3.get());
        return withdrawCheckModel;
    }

    public static WithdrawCheckModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WithdrawCheckModel_Factory(provider, provider2, provider3);
    }

    public static WithdrawCheckModel newWithdrawCheckModel(IRepositoryManager iRepositoryManager) {
        return new WithdrawCheckModel(iRepositoryManager);
    }
}
