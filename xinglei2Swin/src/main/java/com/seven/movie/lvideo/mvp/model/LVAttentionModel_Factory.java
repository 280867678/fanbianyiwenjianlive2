package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVAttentionModel_Factory implements Factory<LVAttentionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVAttentionModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVAttentionModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVAttentionModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVAttentionModel = new LVAttentionModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVAttentionModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVAttentionModel, (Application) provider3.get());
        return lVAttentionModel;
    }

    public static LVAttentionModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVAttentionModel_Factory(provider, provider2, provider3);
    }

    public static LVAttentionModel newLVAttentionModel(IRepositoryManager iRepositoryManager) {
        return new LVAttentionModel(iRepositoryManager);
    }
}
