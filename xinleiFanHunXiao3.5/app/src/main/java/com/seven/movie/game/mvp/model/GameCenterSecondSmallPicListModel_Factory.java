package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterSecondSmallPicListModel_Factory implements Factory<GameCenterSecondSmallPicListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterSecondSmallPicListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondSmallPicListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterSecondSmallPicListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterSecondSmallPicListModel gameCenterSecondSmallPicListModel = new GameCenterSecondSmallPicListModel(provider.get());
        GameCenterSecondSmallPicListModel_MembersInjector.injectMGson(gameCenterSecondSmallPicListModel, provider2.get());
        GameCenterSecondSmallPicListModel_MembersInjector.injectMApplication(gameCenterSecondSmallPicListModel, provider3.get());
        return gameCenterSecondSmallPicListModel;
    }

    public static GameCenterSecondSmallPicListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterSecondSmallPicListModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterSecondSmallPicListModel newGameCenterSecondSmallPicListModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterSecondSmallPicListModel(iRepositoryManager);
    }
}
