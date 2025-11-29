package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVHotTopModel_Factory implements Factory<LVHotTopModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVHotTopModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LVHotTopModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVHotTopModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LVHotTopModel lVHotTopModel = new LVHotTopModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(lVHotTopModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVHotTopModel, provider3.get());
        return lVHotTopModel;
    }

    public static LVHotTopModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVHotTopModel_Factory(provider, provider2, provider3);
    }

    public static LVHotTopModel newLVHotTopModel(IRepositoryManager iRepositoryManager) {
        return new LVHotTopModel(iRepositoryManager);
    }
}
