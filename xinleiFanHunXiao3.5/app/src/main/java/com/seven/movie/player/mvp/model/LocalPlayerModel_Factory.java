package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class LocalPlayerModel_Factory implements Factory<LocalPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LocalPlayerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LocalPlayerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LocalPlayerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LocalPlayerModel localPlayerModel = new LocalPlayerModel(provider.get());
        LocalPlayerModel_MembersInjector.injectMGson(localPlayerModel, provider2.get());
        LocalPlayerModel_MembersInjector.injectMApplication(localPlayerModel, provider3.get());
        return localPlayerModel;
    }

    public static LocalPlayerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LocalPlayerModel_Factory(provider, provider2, provider3);
    }

    public static LocalPlayerModel newLocalPlayerModel(IRepositoryManager iRepositoryManager) {
        return new LocalPlayerModel(iRepositoryManager);
    }
}
