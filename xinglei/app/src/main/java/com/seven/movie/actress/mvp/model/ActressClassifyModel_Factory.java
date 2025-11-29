package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressClassifyModel_Factory implements Factory<ActressClassifyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ActressClassifyModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ActressClassifyModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ActressClassifyModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ActressClassifyModel actressClassifyModel = new ActressClassifyModel(provider.get());
        ActressClassifyModel_MembersInjector.injectMGson(actressClassifyModel, provider2.get());
        ActressClassifyModel_MembersInjector.injectMApplication(actressClassifyModel, provider3.get());
        return actressClassifyModel;
    }

    public static ActressClassifyModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ActressClassifyModel_Factory(provider, provider2, provider3);
    }

    public static ActressClassifyModel newActressClassifyModel(IRepositoryManager iRepositoryManager) {
        return new ActressClassifyModel(iRepositoryManager);
    }
}
