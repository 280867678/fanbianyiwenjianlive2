package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoInfoListModel_Factory implements Factory<LVideoInfoListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVideoInfoListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LVideoInfoListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVideoInfoListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LVideoInfoListModel lVideoInfoListModel = new LVideoInfoListModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(lVideoInfoListModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoInfoListModel, provider3.get());
        return lVideoInfoListModel;
    }

    public static LVideoInfoListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVideoInfoListModel_Factory(provider, provider2, provider3);
    }

    public static LVideoInfoListModel newLVideoInfoListModel(IRepositoryManager iRepositoryManager) {
        return new LVideoInfoListModel(iRepositoryManager);
    }
}
