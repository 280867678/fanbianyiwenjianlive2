package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SelectPayModel_MembersInjector implements MembersInjector<SelectPayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SelectPayModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SelectPayModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SelectPayModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SelectPayModel selectPayModel) {
        HBaseModel_MembersInjector.injectMGson(selectPayModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(selectPayModel, (Application) this.mApplicationProvider.get());
    }
}
