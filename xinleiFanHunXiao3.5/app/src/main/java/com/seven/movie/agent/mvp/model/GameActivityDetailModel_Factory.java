package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameActivityDetailModel_Factory implements Factory<GameActivityDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GameActivityDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GameActivityDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GameActivityDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GameActivityDetailModel gameActivityDetailModel = new GameActivityDetailModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(gameActivityDetailModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(gameActivityDetailModel, provider3.get());
        GameActivityDetailModel_MembersInjector.injectMGson(gameActivityDetailModel, provider2.get());
        GameActivityDetailModel_MembersInjector.injectMApplication(gameActivityDetailModel, provider3.get());
        return gameActivityDetailModel;
    }

    public static GameActivityDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GameActivityDetailModel_Factory(provider, provider2, provider3);
    }

    public static GameActivityDetailModel newGameActivityDetailModel(IRepositoryManager iRepositoryManager) {
        return new GameActivityDetailModel(iRepositoryManager);
    }
}
