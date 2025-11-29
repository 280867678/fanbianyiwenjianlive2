package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterHorizontalModel_Factory implements Factory<GameCenterHorizontalModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterHorizontalModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterHorizontalModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterHorizontalModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterHorizontalModel gameCenterHorizontalModel = new GameCenterHorizontalModel(provider.get());
        GameCenterHorizontalModel_MembersInjector.injectMGson(gameCenterHorizontalModel, provider2.get());
        GameCenterHorizontalModel_MembersInjector.injectMApplication(gameCenterHorizontalModel, provider3.get());
        return gameCenterHorizontalModel;
    }

    public static GameCenterHorizontalModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterHorizontalModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterHorizontalModel newGameCenterHorizontalModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterHorizontalModel(iRepositoryManager);
    }
}
