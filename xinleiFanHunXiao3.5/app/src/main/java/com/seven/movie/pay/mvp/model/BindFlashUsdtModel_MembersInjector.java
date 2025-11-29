package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class BindFlashUsdtModel_MembersInjector implements MembersInjector<BindFlashUsdtModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public BindFlashUsdtModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<BindFlashUsdtModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new BindFlashUsdtModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(BindFlashUsdtModel bindFlashUsdtModel) {
        HBaseModel_MembersInjector.injectMGson(bindFlashUsdtModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(bindFlashUsdtModel, this.mApplicationProvider.get());
        injectMGson(bindFlashUsdtModel, this.mGsonProvider.get());
        injectMApplication(bindFlashUsdtModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(BindFlashUsdtModel bindFlashUsdtModel, Gson gson) {
        bindFlashUsdtModel.mGson = gson;
    }

    public static void injectMApplication(BindFlashUsdtModel bindFlashUsdtModel, Application application) {
        bindFlashUsdtModel.mApplication = application;
    }
}
