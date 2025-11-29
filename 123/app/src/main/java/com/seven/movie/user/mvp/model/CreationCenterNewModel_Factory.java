package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreationCenterNewModel_Factory implements Factory<CreationCenterNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CreationCenterNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CreationCenterNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CreationCenterNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CreationCenterNewModel creationCenterNewModel = new CreationCenterNewModel(provider.get());
        CreationCenterNewModel_MembersInjector.injectMGson(creationCenterNewModel, provider2.get());
        CreationCenterNewModel_MembersInjector.injectMApplication(creationCenterNewModel, provider3.get());
        return creationCenterNewModel;
    }

    public static CreationCenterNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CreationCenterNewModel_Factory(provider, provider2, provider3);
    }

    public static CreationCenterNewModel newCreationCenterNewModel(IRepositoryManager iRepositoryManager) {
        return new CreationCenterNewModel(iRepositoryManager);
    }
}
