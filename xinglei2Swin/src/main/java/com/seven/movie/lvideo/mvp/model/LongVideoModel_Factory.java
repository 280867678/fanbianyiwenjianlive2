package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LongVideoModel_Factory implements Factory<LongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LongVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LongVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LongVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel longVideoModel = new LongVideoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(longVideoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(longVideoModel, (Application) provider3.get());
        return longVideoModel;
    }

    public static LongVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LongVideoModel_Factory(provider, provider2, provider3);
    }

    public static LongVideoModel newLongVideoModel(IRepositoryManager iRepositoryManager) {
        return new LongVideoModel(iRepositoryManager);
    }
}
