package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LongVideoModel_Factory implements Factory<LongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LongVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LongVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LongVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LongVideoModel longVideoModel = new LongVideoModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(longVideoModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(longVideoModel, provider3.get());
        return longVideoModel;
    }

    public static LongVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LongVideoModel_Factory(provider, provider2, provider3);
    }

    public static LongVideoModel newLongVideoModel(IRepositoryManager iRepositoryManager) {
        return new LongVideoModel(iRepositoryManager);
    }
}
