package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class WalletWithdrawTipsModel_Factory implements Factory<WalletWithdrawTipsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WalletWithdrawTipsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public WalletWithdrawTipsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WalletWithdrawTipsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel walletWithdrawTipsModel = new WalletWithdrawTipsModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(walletWithdrawTipsModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(walletWithdrawTipsModel, (Application) provider3.get());
        WalletWithdrawTipsModel_MembersInjector.injectMGson(walletWithdrawTipsModel, (Gson) provider2.get());
        WalletWithdrawTipsModel_MembersInjector.injectMApplication(walletWithdrawTipsModel, (Application) provider3.get());
        return walletWithdrawTipsModel;
    }

    public static WalletWithdrawTipsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WalletWithdrawTipsModel_Factory(provider, provider2, provider3);
    }

    public static WalletWithdrawTipsModel newWalletWithdrawTipsModel(IRepositoryManager iRepositoryManager) {
        return new WalletWithdrawTipsModel(iRepositoryManager);
    }
}
