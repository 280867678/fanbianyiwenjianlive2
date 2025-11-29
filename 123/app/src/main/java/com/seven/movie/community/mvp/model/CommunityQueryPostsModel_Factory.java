package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityQueryPostsModel_Factory implements Factory<CommunityQueryPostsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityQueryPostsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityQueryPostsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityQueryPostsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityQueryPostsModel communityQueryPostsModel = new CommunityQueryPostsModel(provider.get());
        CommunityQueryPostsModel_MembersInjector.injectMGson(communityQueryPostsModel, provider2.get());
        CommunityQueryPostsModel_MembersInjector.injectMApplication(communityQueryPostsModel, provider3.get());
        return communityQueryPostsModel;
    }

    public static CommunityQueryPostsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityQueryPostsModel_Factory(provider, provider2, provider3);
    }

    public static CommunityQueryPostsModel newCommunityQueryPostsModel(IRepositoryManager iRepositoryManager) {
        return new CommunityQueryPostsModel(iRepositoryManager);
    }
}
