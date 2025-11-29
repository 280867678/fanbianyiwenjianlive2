package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class CashInOderModel_MembersInjector implements MembersInjector<CashInOderModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CashInOderModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CashInOderModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CashInOderModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CashInOderModel cashInOderModel) {
        injectMGson(cashInOderModel, this.mGsonProvider.get());
        injectMApplication(cashInOderModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CashInOderModel cashInOderModel, Gson gson) {
        cashInOderModel.mGson = gson;
    }

    public static void injectMApplication(CashInOderModel cashInOderModel, Application application) {
        cashInOderModel.mApplication = application;
    }
}
