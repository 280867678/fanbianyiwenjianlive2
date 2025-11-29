package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class LoufengPayModel_MembersInjector implements MembersInjector<LoufengPayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LoufengPayModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LoufengPayModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LoufengPayModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LoufengPayModel loufengPayModel) {
        injectMGson(loufengPayModel, this.mGsonProvider.get());
        injectMApplication(loufengPayModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(LoufengPayModel loufengPayModel, Gson gson) {
        loufengPayModel.mGson = gson;
    }

    public static void injectMApplication(LoufengPayModel loufengPayModel, Application application) {
        loufengPayModel.mApplication = application;
    }
}
