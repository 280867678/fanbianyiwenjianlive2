package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityTagDetailModel_Factory implements Factory<CommunityTagDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityTagDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityTagDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityTagDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityTagDetailModel communityTagDetailModel = new CommunityTagDetailModel(provider.get());
        CommunityTagDetailModel_MembersInjector.injectMGson(communityTagDetailModel, provider2.get());
        CommunityTagDetailModel_MembersInjector.injectMApplication(communityTagDetailModel, provider3.get());
        return communityTagDetailModel;
    }

    public static CommunityTagDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityTagDetailModel_Factory(provider, provider2, provider3);
    }

    public static CommunityTagDetailModel newCommunityTagDetailModel(IRepositoryManager iRepositoryManager) {
        return new CommunityTagDetailModel(iRepositoryManager);
    }
}
