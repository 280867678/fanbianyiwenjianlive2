package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class WalletTutorialsModel_Factory implements Factory<WalletTutorialsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public WalletTutorialsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public WalletTutorialsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static WalletTutorialsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel walletTutorialsModel = new WalletTutorialsModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(walletTutorialsModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(walletTutorialsModel, (Application) provider3.get());
        WalletTutorialsModel_MembersInjector.injectMGson(walletTutorialsModel, (Gson) provider2.get());
        WalletTutorialsModel_MembersInjector.injectMApplication(walletTutorialsModel, (Application) provider3.get());
        return walletTutorialsModel;
    }

    public static WalletTutorialsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new WalletTutorialsModel_Factory(provider, provider2, provider3);
    }

    public static WalletTutorialsModel newWalletTutorialsModel(IRepositoryManager iRepositoryManager) {
        return new WalletTutorialsModel(iRepositoryManager);
    }
}
