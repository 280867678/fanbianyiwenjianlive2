package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityTagPageModel_Factory implements Factory<CommunityTagPageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityTagPageModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityTagPageModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityTagPageModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityTagPageModel communityTagPageModel = new CommunityTagPageModel(provider.get());
        CommunityTagPageModel_MembersInjector.injectMGson(communityTagPageModel, provider2.get());
        CommunityTagPageModel_MembersInjector.injectMApplication(communityTagPageModel, provider3.get());
        return communityTagPageModel;
    }

    public static CommunityTagPageModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityTagPageModel_Factory(provider, provider2, provider3);
    }

    public static CommunityTagPageModel newCommunityTagPageModel(IRepositoryManager iRepositoryManager) {
        return new CommunityTagPageModel(iRepositoryManager);
    }
}
