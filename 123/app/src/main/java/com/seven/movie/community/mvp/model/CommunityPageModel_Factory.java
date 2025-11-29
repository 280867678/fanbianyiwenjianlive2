package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityPageModel_Factory implements Factory<CommunityPageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityPageModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityPageModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityPageModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityPageModel communityPageModel = new CommunityPageModel(provider.get());
        CommunityPageModel_MembersInjector.injectMGson(communityPageModel, provider2.get());
        CommunityPageModel_MembersInjector.injectMApplication(communityPageModel, provider3.get());
        return communityPageModel;
    }

    public static CommunityPageModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityPageModel_Factory(provider, provider2, provider3);
    }

    public static CommunityPageModel newCommunityPageModel(IRepositoryManager iRepositoryManager) {
        return new CommunityPageModel(iRepositoryManager);
    }
}
