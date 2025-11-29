package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterSecondListModel_MembersInjector implements MembersInjector<GameCenterSecondListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterSecondListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterSecondListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterSecondListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterSecondListModel gameCenterSecondListModel) {
        injectMGson(gameCenterSecondListModel, this.mGsonProvider.get());
        injectMApplication(gameCenterSecondListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(GameCenterSecondListModel gameCenterSecondListModel, Gson gson) {
        gameCenterSecondListModel.mGson = gson;
    }

    public static void injectMApplication(GameCenterSecondListModel gameCenterSecondListModel, Application application) {
        gameCenterSecondListModel.mApplication = application;
    }
}
