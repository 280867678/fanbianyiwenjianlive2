package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreatorMostListModel_Factory implements Factory<CreatorMostListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CreatorMostListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CreatorMostListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CreatorMostListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CreatorMostListModel creatorMostListModel = new CreatorMostListModel(provider.get());
        CreatorMostListModel_MembersInjector.injectMGson(creatorMostListModel, provider2.get());
        CreatorMostListModel_MembersInjector.injectMApplication(creatorMostListModel, provider3.get());
        return creatorMostListModel;
    }

    public static CreatorMostListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CreatorMostListModel_Factory(provider, provider2, provider3);
    }

    public static CreatorMostListModel newCreatorMostListModel(IRepositoryManager iRepositoryManager) {
        return new CreatorMostListModel(iRepositoryManager);
    }
}
