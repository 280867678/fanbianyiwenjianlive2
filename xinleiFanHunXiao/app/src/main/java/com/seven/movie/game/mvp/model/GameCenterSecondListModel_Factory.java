package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterSecondListModel_Factory implements Factory<GameCenterSecondListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterSecondListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterSecondListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterSecondListModel gameCenterSecondListModel = new GameCenterSecondListModel(provider.get());
        GameCenterSecondListModel_MembersInjector.injectMGson(gameCenterSecondListModel, provider2.get());
        GameCenterSecondListModel_MembersInjector.injectMApplication(gameCenterSecondListModel, provider3.get());
        return gameCenterSecondListModel;
    }

    public static GameCenterSecondListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterSecondListModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterSecondListModel newGameCenterSecondListModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterSecondListModel(iRepositoryManager);
    }
}
