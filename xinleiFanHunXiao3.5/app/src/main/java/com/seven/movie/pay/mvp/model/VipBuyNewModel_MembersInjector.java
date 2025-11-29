package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class VipBuyNewModel_MembersInjector implements MembersInjector<VipBuyNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VipBuyNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VipBuyNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VipBuyNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VipBuyNewModel vipBuyNewModel) {
        injectMGson(vipBuyNewModel, this.mGsonProvider.get());
        injectMApplication(vipBuyNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(VipBuyNewModel vipBuyNewModel, Gson gson) {
        vipBuyNewModel.mGson = gson;
    }

    public static void injectMApplication(VipBuyNewModel vipBuyNewModel, Application application) {
        vipBuyNewModel.mApplication = application;
    }
}
