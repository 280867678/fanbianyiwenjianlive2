package com.seven.movie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class MainModel_MembersInjector implements MembersInjector<MainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MainModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MainModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MainModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MainModel mainModel) {
        HBaseModel_MembersInjector.injectMGson(mainModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(mainModel, this.mApplicationProvider.get());
    }
}
