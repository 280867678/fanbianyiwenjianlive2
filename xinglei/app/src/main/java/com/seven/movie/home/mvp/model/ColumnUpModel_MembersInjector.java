package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class ColumnUpModel_MembersInjector implements MembersInjector<ColumnUpModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ColumnUpModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ColumnUpModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ColumnUpModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ColumnUpModel columnUpModel) {
        injectMGson(columnUpModel, this.mGsonProvider.get());
        injectMApplication(columnUpModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ColumnUpModel columnUpModel, Gson gson) {
        columnUpModel.mGson = gson;
    }

    public static void injectMApplication(ColumnUpModel columnUpModel, Application application) {
        columnUpModel.mApplication = application;
    }
}
