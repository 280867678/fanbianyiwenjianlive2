package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HPlayerModel_Factory implements Factory<HPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public HPlayerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public HPlayerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static HPlayerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel hPlayerModel = new HPlayerModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(hPlayerModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(hPlayerModel, (Application) provider3.get());
        return hPlayerModel;
    }

    public static HPlayerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new HPlayerModel_Factory(provider, provider2, provider3);
    }

    public static HPlayerModel newHPlayerModel(IRepositoryManager iRepositoryManager) {
        return new HPlayerModel(iRepositoryManager);
    }
}
