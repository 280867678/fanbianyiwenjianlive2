package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VipRightsModel_MembersInjector implements MembersInjector<VipRightsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VipRightsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VipRightsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VipRightsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VipRightsModel vipRightsModel) {
        HBaseModel_MembersInjector.injectMGson(vipRightsModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(vipRightsModel, (Application) this.mApplicationProvider.get());
        injectMGson(vipRightsModel, (Gson) this.mGsonProvider.get());
        injectMApplication(vipRightsModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(VipRightsModel vipRightsModel, Gson gson) {
        vipRightsModel.mGson = gson;
    }

    public static void injectMApplication(VipRightsModel vipRightsModel, Application application) {
        vipRightsModel.mApplication = application;
    }
}
