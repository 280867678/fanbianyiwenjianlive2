package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BindUsdtModel_MembersInjector implements MembersInjector<BindUsdtModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public BindUsdtModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<BindUsdtModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new BindUsdtModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(BindUsdtModel bindUsdtModel) {
        HBaseModel_MembersInjector.injectMGson(bindUsdtModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(bindUsdtModel, (Application) this.mApplicationProvider.get());
        injectMGson(bindUsdtModel, (Gson) this.mGsonProvider.get());
        injectMApplication(bindUsdtModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(BindUsdtModel bindUsdtModel, Gson gson) {
        bindUsdtModel.mGson = gson;
    }

    public static void injectMApplication(BindUsdtModel bindUsdtModel, Application application) {
        bindUsdtModel.mApplication = application;
    }
}
