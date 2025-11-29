package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class DetailPlayerModel_Factory implements Factory<DetailPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public DetailPlayerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public DetailPlayerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static DetailPlayerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        DetailPlayerModel detailPlayerModel = new DetailPlayerModel(provider.get());
        DetailPlayerModel_MembersInjector.injectMGson(detailPlayerModel, provider2.get());
        DetailPlayerModel_MembersInjector.injectMApplication(detailPlayerModel, provider3.get());
        return detailPlayerModel;
    }

    public static DetailPlayerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new DetailPlayerModel_Factory(provider, provider2, provider3);
    }

    public static DetailPlayerModel newDetailPlayerModel(IRepositoryManager iRepositoryManager) {
        return new DetailPlayerModel(iRepositoryManager);
    }
}
