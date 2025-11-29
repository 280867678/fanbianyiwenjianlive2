package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class VipBuyModel_MembersInjector implements MembersInjector<VipBuyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VipBuyModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VipBuyModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VipBuyModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VipBuyModel vipBuyModel) {
        HBaseModel_MembersInjector.injectMGson(vipBuyModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(vipBuyModel, this.mApplicationProvider.get());
    }
}
