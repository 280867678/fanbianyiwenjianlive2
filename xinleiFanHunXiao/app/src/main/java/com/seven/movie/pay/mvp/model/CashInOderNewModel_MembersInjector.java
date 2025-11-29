package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class CashInOderNewModel_MembersInjector implements MembersInjector<CashInOderNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CashInOderNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CashInOderNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CashInOderNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CashInOderNewModel cashInOderNewModel) {
        HBaseModel_MembersInjector.injectMGson(cashInOderNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(cashInOderNewModel, this.mApplicationProvider.get());
    }
}
