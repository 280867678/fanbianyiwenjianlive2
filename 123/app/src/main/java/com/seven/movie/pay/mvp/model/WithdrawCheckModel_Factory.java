package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class WithdrawCheckModel_Factory implements Factory<WithdrawCheckModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WithdrawCheckModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public WithdrawCheckModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WithdrawCheckModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        WithdrawCheckModel withdrawCheckModel = new WithdrawCheckModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(withdrawCheckModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(withdrawCheckModel, provider3.get());
        return withdrawCheckModel;
    }

    public static WithdrawCheckModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WithdrawCheckModel_Factory(provider, provider2, provider3);
    }

    public static WithdrawCheckModel newWithdrawCheckModel(IRepositoryManager iRepositoryManager) {
        return new WithdrawCheckModel(iRepositoryManager);
    }
}
