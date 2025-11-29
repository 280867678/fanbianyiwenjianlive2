package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterModel_Factory implements Factory<GameCenterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterModel gameCenterModel = new GameCenterModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(gameCenterModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterModel, provider3.get());
        return gameCenterModel;
    }

    public static GameCenterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterModel newGameCenterModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterModel(iRepositoryManager);
    }
}
