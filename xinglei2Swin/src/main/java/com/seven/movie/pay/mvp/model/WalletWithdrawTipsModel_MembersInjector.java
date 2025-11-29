package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WalletWithdrawTipsModel_MembersInjector implements MembersInjector<WalletWithdrawTipsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WalletWithdrawTipsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WalletWithdrawTipsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WalletWithdrawTipsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WalletWithdrawTipsModel walletWithdrawTipsModel) {
        HBaseModel_MembersInjector.injectMGson(walletWithdrawTipsModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(walletWithdrawTipsModel, (Application) this.mApplicationProvider.get());
        injectMGson(walletWithdrawTipsModel, (Gson) this.mGsonProvider.get());
        injectMApplication(walletWithdrawTipsModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(WalletWithdrawTipsModel walletWithdrawTipsModel, Gson gson) {
        walletWithdrawTipsModel.mGson = gson;
    }

    public static void injectMApplication(WalletWithdrawTipsModel walletWithdrawTipsModel, Application application) {
        walletWithdrawTipsModel.mApplication = application;
    }
}
