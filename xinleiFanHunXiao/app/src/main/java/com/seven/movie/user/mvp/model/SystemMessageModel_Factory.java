package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SystemMessageModel_Factory implements Factory<SystemMessageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SystemMessageModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SystemMessageModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SystemMessageModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SystemMessageModel systemMessageModel = new SystemMessageModel(provider.get());
        SystemMessageModel_MembersInjector.injectMGson(systemMessageModel, provider2.get());
        SystemMessageModel_MembersInjector.injectMApplication(systemMessageModel, provider3.get());
        return systemMessageModel;
    }

    public static SystemMessageModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SystemMessageModel_Factory(provider, provider2, provider3);
    }

    public static SystemMessageModel newSystemMessageModel(IRepositoryManager iRepositoryManager) {
        return new SystemMessageModel(iRepositoryManager);
    }
}
