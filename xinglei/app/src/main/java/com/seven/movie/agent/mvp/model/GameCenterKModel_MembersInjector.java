package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterKModel_MembersInjector implements MembersInjector<GameCenterKModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterKModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterKModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterKModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterKModel gameCenterKModel) {
        injectMGson(gameCenterKModel, this.mGsonProvider.get());
        injectMApplication(gameCenterKModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(GameCenterKModel gameCenterKModel, Gson gson) {
        gameCenterKModel.mGson = gson;
    }

    public static void injectMApplication(GameCenterKModel gameCenterKModel, Application application) {
        gameCenterKModel.mApplication = application;
    }
}
