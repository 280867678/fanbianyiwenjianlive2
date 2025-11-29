package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CommunityEditListModel_Factory implements Factory<CommunityEditListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityEditListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CommunityEditListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityEditListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityEditListModel communityEditListModel = new CommunityEditListModel((IRepositoryManager) provider.get());
        CommunityEditListModel_MembersInjector.injectMGson(communityEditListModel, (Gson) provider2.get());
        CommunityEditListModel_MembersInjector.injectMApplication(communityEditListModel, (Application) provider3.get());
        return communityEditListModel;
    }

    public static CommunityEditListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityEditListModel_Factory(provider, provider2, provider3);
    }

    public static CommunityEditListModel newCommunityEditListModel(IRepositoryManager iRepositoryManager) {
        return new CommunityEditListModel(iRepositoryManager);
    }
}
