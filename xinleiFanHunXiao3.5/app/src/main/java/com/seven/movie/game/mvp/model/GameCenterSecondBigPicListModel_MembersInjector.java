package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterSecondBigPicListModel_MembersInjector implements MembersInjector<GameCenterSecondBigPicListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterSecondBigPicListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterSecondBigPicListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterSecondBigPicListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterSecondBigPicListModel gameCenterSecondBigPicListModel) {
        injectMGson(gameCenterSecondBigPicListModel, this.mGsonProvider.get());
        injectMApplication(gameCenterSecondBigPicListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(GameCenterSecondBigPicListModel gameCenterSecondBigPicListModel, Gson gson) {
        gameCenterSecondBigPicListModel.mGson = gson;
    }

    public static void injectMApplication(GameCenterSecondBigPicListModel gameCenterSecondBigPicListModel, Application application) {
        gameCenterSecondBigPicListModel.mApplication = application;
    }
}
