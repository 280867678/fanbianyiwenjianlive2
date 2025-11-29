package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class BasePlayerModel_MembersInjector implements MembersInjector<BasePlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public BasePlayerModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<BasePlayerModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new BasePlayerModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(BasePlayerModel basePlayerModel) {
        injectMGson(basePlayerModel, this.mGsonProvider.get());
        injectMApplication(basePlayerModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(BasePlayerModel basePlayerModel, Gson gson) {
        basePlayerModel.mGson = gson;
    }

    public static void injectMApplication(BasePlayerModel basePlayerModel, Application application) {
        basePlayerModel.mApplication = application;
    }
}
