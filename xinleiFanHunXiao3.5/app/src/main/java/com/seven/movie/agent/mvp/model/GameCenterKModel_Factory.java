package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterKModel_Factory implements Factory<GameCenterKModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterKModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterKModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterKModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterKModel gameCenterKModel = new GameCenterKModel(provider.get());
        GameCenterKModel_MembersInjector.injectMGson(gameCenterKModel, provider2.get());
        GameCenterKModel_MembersInjector.injectMApplication(gameCenterKModel, provider3.get());
        return gameCenterKModel;
    }

    public static GameCenterKModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterKModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterKModel newGameCenterKModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterKModel(iRepositoryManager);
    }
}
