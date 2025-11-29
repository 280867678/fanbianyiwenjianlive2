package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WithdrawCheckModel_MembersInjector implements MembersInjector<WithdrawCheckModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public WithdrawCheckModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<WithdrawCheckModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new WithdrawCheckModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(WithdrawCheckModel withdrawCheckModel) {
        HBaseModel_MembersInjector.injectMGson(withdrawCheckModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(withdrawCheckModel, (Application) this.mApplicationProvider.get());
    }
}
