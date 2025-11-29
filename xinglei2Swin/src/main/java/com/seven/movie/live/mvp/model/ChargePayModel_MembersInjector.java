package com.seven.movie.live.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ChargePayModel_MembersInjector implements MembersInjector<ChargePayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ChargePayModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ChargePayModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ChargePayModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ChargePayModel chargePayModel) {
        HBaseModel_MembersInjector.injectMGson(chargePayModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(chargePayModel, (Application) this.mApplicationProvider.get());
    }
}
