package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterListModel_Factory implements Factory<GameCenterListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameCenterListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameCenterListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameCenterListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameCenterListModel gameCenterListModel = new GameCenterListModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(gameCenterListModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterListModel, provider3.get());
        return gameCenterListModel;
    }

    public static GameCenterListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameCenterListModel_Factory(provider, provider2, provider3);
    }

    public static GameCenterListModel newGameCenterListModel(IRepositoryManager iRepositoryManager) {
        return new GameCenterListModel(iRepositoryManager);
    }
}
