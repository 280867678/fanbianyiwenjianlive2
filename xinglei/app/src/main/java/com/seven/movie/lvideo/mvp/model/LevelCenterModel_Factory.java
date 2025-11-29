package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LevelCenterModel_Factory implements Factory<LevelCenterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LevelCenterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LevelCenterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LevelCenterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LevelCenterModel levelCenterModel = new LevelCenterModel(provider.get());
        LevelCenterModel_MembersInjector.injectMGson(levelCenterModel, provider2.get());
        LevelCenterModel_MembersInjector.injectMApplication(levelCenterModel, provider3.get());
        return levelCenterModel;
    }

    public static LevelCenterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LevelCenterModel_Factory(provider, provider2, provider3);
    }

    public static LevelCenterModel newLevelCenterModel(IRepositoryManager iRepositoryManager) {
        return new LevelCenterModel(iRepositoryManager);
    }
}
