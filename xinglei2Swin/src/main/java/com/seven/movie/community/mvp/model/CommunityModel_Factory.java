package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CommunityModel_Factory implements Factory<CommunityModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CommunityModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityModel communityModel = new CommunityModel((IRepositoryManager) provider.get());
        CommunityModel_MembersInjector.injectMGson(communityModel, (Gson) provider2.get());
        CommunityModel_MembersInjector.injectMApplication(communityModel, (Application) provider3.get());
        return communityModel;
    }

    public static CommunityModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityModel_Factory(provider, provider2, provider3);
    }

    public static CommunityModel newCommunityModel(IRepositoryManager iRepositoryManager) {
        return new CommunityModel(iRepositoryManager);
    }
}
