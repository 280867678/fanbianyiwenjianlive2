package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class GameCenterHorizontalModel_MembersInjector implements MembersInjector<GameCenterHorizontalModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterHorizontalModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterHorizontalModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterHorizontalModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterHorizontalModel gameCenterHorizontalModel) {
        injectMGson(gameCenterHorizontalModel, (Gson) this.mGsonProvider.get());
        injectMApplication(gameCenterHorizontalModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(GameCenterHorizontalModel gameCenterHorizontalModel, Gson gson) {
        gameCenterHorizontalModel.mGson = gson;
    }

    public static void injectMApplication(GameCenterHorizontalModel gameCenterHorizontalModel, Application application) {
        gameCenterHorizontalModel.mApplication = application;
    }
}
