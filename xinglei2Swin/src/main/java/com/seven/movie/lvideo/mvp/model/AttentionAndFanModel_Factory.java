package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AttentionAndFanModel_Factory implements Factory<AttentionAndFanModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AttentionAndFanModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public AttentionAndFanModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AttentionAndFanModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel attentionAndFanModel = new AttentionAndFanModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(attentionAndFanModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(attentionAndFanModel, (Application) provider3.get());
        return attentionAndFanModel;
    }

    public static AttentionAndFanModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AttentionAndFanModel_Factory(provider, provider2, provider3);
    }

    public static AttentionAndFanModel newAttentionAndFanModel(IRepositoryManager iRepositoryManager) {
        return new AttentionAndFanModel(iRepositoryManager);
    }
}
