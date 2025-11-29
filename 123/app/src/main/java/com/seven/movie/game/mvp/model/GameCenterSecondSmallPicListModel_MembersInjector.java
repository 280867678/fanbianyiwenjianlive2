package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterSecondSmallPicListModel_MembersInjector implements MembersInjector<GameCenterSecondSmallPicListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterSecondSmallPicListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterSecondSmallPicListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterSecondSmallPicListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterSecondSmallPicListModel gameCenterSecondSmallPicListModel) {
        injectMGson(gameCenterSecondSmallPicListModel, this.mGsonProvider.get());
        injectMApplication(gameCenterSecondSmallPicListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(GameCenterSecondSmallPicListModel gameCenterSecondSmallPicListModel, Gson gson) {
        gameCenterSecondSmallPicListModel.mGson = gson;
    }

    public static void injectMApplication(GameCenterSecondSmallPicListModel gameCenterSecondSmallPicListModel, Application application) {
        gameCenterSecondSmallPicListModel.mApplication = application;
    }
}
