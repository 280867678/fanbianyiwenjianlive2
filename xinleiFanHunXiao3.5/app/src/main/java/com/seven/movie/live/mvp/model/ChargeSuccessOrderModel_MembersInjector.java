package com.seven.movie.live.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes13.dex */
public final class ChargeSuccessOrderModel_MembersInjector implements MembersInjector<ChargeSuccessOrderModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ChargeSuccessOrderModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ChargeSuccessOrderModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ChargeSuccessOrderModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ChargeSuccessOrderModel chargeSuccessOrderModel) {
        HBaseModel_MembersInjector.injectMGson(chargeSuccessOrderModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(chargeSuccessOrderModel, this.mApplicationProvider.get());
    }
}
