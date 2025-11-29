package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class MostPlayModel_Factory implements Factory<MostPlayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MostPlayModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MostPlayModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MostPlayModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MostPlayModel mostPlayModel = new MostPlayModel(provider.get());
        MostPlayModel_MembersInjector.injectMGson(mostPlayModel, provider2.get());
        MostPlayModel_MembersInjector.injectMApplication(mostPlayModel, provider3.get());
        return mostPlayModel;
    }

    public static MostPlayModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MostPlayModel_Factory(provider, provider2, provider3);
    }

    public static MostPlayModel newMostPlayModel(IRepositoryManager iRepositoryManager) {
        return new MostPlayModel(iRepositoryManager);
    }
}
