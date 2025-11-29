package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoInfoModel_Factory implements Factory<LVideoInfoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVideoInfoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LVideoInfoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVideoInfoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LVideoInfoModel lVideoInfoModel = new LVideoInfoModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(lVideoInfoModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoInfoModel, provider3.get());
        return lVideoInfoModel;
    }

    public static LVideoInfoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVideoInfoModel_Factory(provider, provider2, provider3);
    }

    public static LVideoInfoModel newLVideoInfoModel(IRepositoryManager iRepositoryManager) {
        return new LVideoInfoModel(iRepositoryManager);
    }
}
