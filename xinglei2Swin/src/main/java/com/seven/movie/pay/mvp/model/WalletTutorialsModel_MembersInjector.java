package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WalletTutorialsModel_MembersInjector implements MembersInjector<WalletTutorialsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WalletTutorialsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WalletTutorialsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WalletTutorialsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WalletTutorialsModel walletTutorialsModel) {
        HBaseModel_MembersInjector.injectMGson(walletTutorialsModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(walletTutorialsModel, (Application) this.mApplicationProvider.get());
        injectMGson(walletTutorialsModel, (Gson) this.mGsonProvider.get());
        injectMApplication(walletTutorialsModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(WalletTutorialsModel walletTutorialsModel, Gson gson) {
        walletTutorialsModel.mGson = gson;
    }

    public static void injectMApplication(WalletTutorialsModel walletTutorialsModel, Application application) {
        walletTutorialsModel.mApplication = application;
    }
}
