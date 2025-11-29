package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreatorMostModel_Factory implements Factory<CreatorMostModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CreatorMostModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CreatorMostModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CreatorMostModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CreatorMostModel creatorMostModel = new CreatorMostModel(provider.get());
        CreatorMostModel_MembersInjector.injectMGson(creatorMostModel, provider2.get());
        CreatorMostModel_MembersInjector.injectMApplication(creatorMostModel, provider3.get());
        return creatorMostModel;
    }

    public static CreatorMostModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CreatorMostModel_Factory(provider, provider2, provider3);
    }

    public static CreatorMostModel newCreatorMostModel(IRepositoryManager iRepositoryManager) {
        return new CreatorMostModel(iRepositoryManager);
    }
}
