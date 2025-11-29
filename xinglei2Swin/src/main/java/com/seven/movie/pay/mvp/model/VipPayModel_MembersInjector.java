package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VipPayModel_MembersInjector implements MembersInjector<VipPayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VipPayModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VipPayModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VipPayModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VipPayModel vipPayModel) {
        HBaseModel_MembersInjector.injectMGson(vipPayModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(vipPayModel, (Application) this.mApplicationProvider.get());
    }
}
