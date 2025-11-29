package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterNewMainModel_Factory implements Factory<GameCenterNewMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterNewMainModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterNewMainModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterNewMainModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterNewMainModel gameCenterNewMainModel = new GameCenterNewMainModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(gameCenterNewMainModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterNewMainModel, provider3.get());
        return gameCenterNewMainModel;
    }

    public static GameCenterNewMainModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterNewMainModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterNewMainModel newGameCenterNewMainModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterNewMainModel(iRepositoryManager);
    }
}
