package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class BasePlayerModel_Factory implements Factory<BasePlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public BasePlayerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public BasePlayerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static BasePlayerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        BasePlayerModel basePlayerModel = new BasePlayerModel(provider.get());
        BasePlayerModel_MembersInjector.injectMGson(basePlayerModel, provider2.get());
        BasePlayerModel_MembersInjector.injectMApplication(basePlayerModel, provider3.get());
        return basePlayerModel;
    }

    public static BasePlayerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new BasePlayerModel_Factory(provider, provider2, provider3);
    }

    public static BasePlayerModel newBasePlayerModel(IRepositoryManager iRepositoryManager) {
        return new BasePlayerModel(iRepositoryManager);
    }
}
