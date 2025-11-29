package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityDetailModel_Factory implements Factory<CommunityDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityDetailModel communityDetailModel = new CommunityDetailModel(provider.get());
        CommunityDetailModel_MembersInjector.injectMGson(communityDetailModel, provider2.get());
        CommunityDetailModel_MembersInjector.injectMApplication(communityDetailModel, provider3.get());
        return communityDetailModel;
    }

    public static CommunityDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityDetailModel_Factory(provider, provider2, provider3);
    }

    public static CommunityDetailModel newCommunityDetailModel(IRepositoryManager iRepositoryManager) {
        return new CommunityDetailModel(iRepositoryManager);
    }
}
