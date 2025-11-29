package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LongVideoDetailPlayerModel_Factory implements Factory<LongVideoDetailPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LongVideoDetailPlayerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LongVideoDetailPlayerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LongVideoDetailPlayerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel longVideoDetailPlayerModel = new LongVideoDetailPlayerModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(longVideoDetailPlayerModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(longVideoDetailPlayerModel, (Application) provider3.get());
        return longVideoDetailPlayerModel;
    }

    public static LongVideoDetailPlayerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LongVideoDetailPlayerModel_Factory(provider, provider2, provider3);
    }

    public static LongVideoDetailPlayerModel newLongVideoDetailPlayerModel(IRepositoryManager iRepositoryManager) {
        return new LongVideoDetailPlayerModel(iRepositoryManager);
    }
}
