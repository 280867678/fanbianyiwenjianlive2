package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreationCenterModel_Factory implements Factory<CreationCenterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CreationCenterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CreationCenterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CreationCenterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CreationCenterModel creationCenterModel = new CreationCenterModel(provider.get());
        CreationCenterModel_MembersInjector.injectMGson(creationCenterModel, provider2.get());
        CreationCenterModel_MembersInjector.injectMApplication(creationCenterModel, provider3.get());
        return creationCenterModel;
    }

    public static CreationCenterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CreationCenterModel_Factory(provider, provider2, provider3);
    }

    public static CreationCenterModel newCreationCenterModel(IRepositoryManager iRepositoryManager) {
        return new CreationCenterModel(iRepositoryManager);
    }
}
