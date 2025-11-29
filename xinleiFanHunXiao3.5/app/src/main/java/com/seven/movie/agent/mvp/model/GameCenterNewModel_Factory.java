package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterNewModel_Factory implements Factory<GameCenterNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterNewModel gameCenterNewModel = new GameCenterNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(gameCenterNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterNewModel, provider3.get());
        return gameCenterNewModel;
    }

    public static GameCenterNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterNewModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterNewModel newGameCenterNewModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterNewModel(iRepositoryManager);
    }
}
