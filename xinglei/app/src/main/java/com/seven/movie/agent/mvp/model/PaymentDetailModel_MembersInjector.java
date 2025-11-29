package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PaymentDetailModel_MembersInjector implements MembersInjector<PaymentDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PaymentDetailModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PaymentDetailModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PaymentDetailModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PaymentDetailModel paymentDetailModel) {
        HBaseModel_MembersInjector.injectMGson(paymentDetailModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(paymentDetailModel, this.mApplicationProvider.get());
    }
}
