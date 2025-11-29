package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class HomeModel_MembersInjector implements MembersInjector<HomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HomeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HomeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HomeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HomeModel homeModel) {
        HBaseModel_MembersInjector.injectMGson(homeModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(homeModel, this.mApplicationProvider.get());
    }
}
