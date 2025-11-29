package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LevelCenterModel_MembersInjector implements MembersInjector<LevelCenterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LevelCenterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LevelCenterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LevelCenterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LevelCenterModel levelCenterModel) {
        injectMGson(levelCenterModel, this.mGsonProvider.get());
        injectMApplication(levelCenterModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(LevelCenterModel levelCenterModel, Gson gson) {
        levelCenterModel.mGson = gson;
    }

    public static void injectMApplication(LevelCenterModel levelCenterModel, Application application) {
        levelCenterModel.mApplication = application;
    }
}
