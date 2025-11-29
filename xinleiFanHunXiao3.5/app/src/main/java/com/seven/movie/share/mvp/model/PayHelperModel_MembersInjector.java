package com.seven.movie.share.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class PayHelperModel_MembersInjector implements MembersInjector<PayHelperModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PayHelperModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PayHelperModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PayHelperModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PayHelperModel payHelperModel) {
        HBaseModel_MembersInjector.injectMGson(payHelperModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(payHelperModel, this.mApplicationProvider.get());
        injectMGson(payHelperModel, this.mGsonProvider.get());
        injectMApplication(payHelperModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PayHelperModel payHelperModel, Gson gson) {
        payHelperModel.mGson = gson;
    }

    public static void injectMApplication(PayHelperModel payHelperModel, Application application) {
        payHelperModel.mApplication = application;
    }
}
