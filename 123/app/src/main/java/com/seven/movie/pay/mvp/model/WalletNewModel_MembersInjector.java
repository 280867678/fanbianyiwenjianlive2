package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class WalletNewModel_MembersInjector implements MembersInjector<WalletNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WalletNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WalletNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WalletNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WalletNewModel walletNewModel) {
        HBaseModel_MembersInjector.injectMGson(walletNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(walletNewModel, this.mApplicationProvider.get());
    }
}
