package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class WalletNewModel_Factory implements Factory<WalletNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WalletNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public WalletNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WalletNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel walletNewModel = new WalletNewModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(walletNewModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(walletNewModel, (Application) provider3.get());
        return walletNewModel;
    }

    public static WalletNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WalletNewModel_Factory(provider, provider2, provider3);
    }

    public static WalletNewModel newWalletNewModel(IRepositoryManager iRepositoryManager) {
        return new WalletNewModel(iRepositoryManager);
    }
}
