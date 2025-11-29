package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class SVipBuyModel_MembersInjector implements MembersInjector<SVipBuyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SVipBuyModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SVipBuyModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SVipBuyModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SVipBuyModel sVipBuyModel) {
        injectMGson(sVipBuyModel, this.mGsonProvider.get());
        injectMApplication(sVipBuyModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SVipBuyModel sVipBuyModel, Gson gson) {
        sVipBuyModel.mGson = gson;
    }

    public static void injectMApplication(SVipBuyModel sVipBuyModel, Application application) {
        sVipBuyModel.mApplication = application;
    }
}
