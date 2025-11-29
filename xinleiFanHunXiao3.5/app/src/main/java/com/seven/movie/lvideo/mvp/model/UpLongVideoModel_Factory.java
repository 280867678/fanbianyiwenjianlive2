package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UpLongVideoModel_Factory implements Factory<UpLongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UpLongVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UpLongVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UpLongVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UpLongVideoModel upLongVideoModel = new UpLongVideoModel(provider.get());
        UpLongVideoModel_MembersInjector.injectMGson(upLongVideoModel, provider2.get());
        UpLongVideoModel_MembersInjector.injectMApplication(upLongVideoModel, provider3.get());
        return upLongVideoModel;
    }

    public static UpLongVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UpLongVideoModel_Factory(provider, provider2, provider3);
    }

    public static UpLongVideoModel newUpLongVideoModel(IRepositoryManager iRepositoryManager) {
        return new UpLongVideoModel(iRepositoryManager);
    }
}
