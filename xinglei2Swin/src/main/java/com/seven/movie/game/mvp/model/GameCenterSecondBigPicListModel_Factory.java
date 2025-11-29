package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class GameCenterSecondBigPicListModel_Factory implements Factory<GameCenterSecondBigPicListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterSecondBigPicListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public GameCenterSecondBigPicListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterSecondBigPicListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterSecondBigPicListModel gameCenterSecondBigPicListModel = new GameCenterSecondBigPicListModel((IRepositoryManager) provider.get());
        GameCenterSecondBigPicListModel_MembersInjector.injectMGson(gameCenterSecondBigPicListModel, (Gson) provider2.get());
        GameCenterSecondBigPicListModel_MembersInjector.injectMApplication(gameCenterSecondBigPicListModel, (Application) provider3.get());
        return gameCenterSecondBigPicListModel;
    }

    public static GameCenterSecondBigPicListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterSecondBigPicListModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterSecondBigPicListModel newGameCenterSecondBigPicListModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterSecondBigPicListModel(iRepositoryManager);
    }
}
