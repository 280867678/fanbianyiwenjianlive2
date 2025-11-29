package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class OnlineRechargeModel_MembersInjector implements MembersInjector<OnlineRechargeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public OnlineRechargeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<OnlineRechargeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new OnlineRechargeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(OnlineRechargeModel onlineRechargeModel) {
        injectMGson(onlineRechargeModel, this.mGsonProvider.get());
        injectMApplication(onlineRechargeModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(OnlineRechargeModel onlineRechargeModel, Gson gson) {
        onlineRechargeModel.mGson = gson;
    }

    public static void injectMApplication(OnlineRechargeModel onlineRechargeModel, Application application) {
        onlineRechargeModel.mApplication = application;
    }
}
