package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityHomeModel_Factory implements Factory<CommunityHomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityHomeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityHomeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityHomeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityHomeModel communityHomeModel = new CommunityHomeModel(provider.get());
        CommunityHomeModel_MembersInjector.injectMGson(communityHomeModel, provider2.get());
        CommunityHomeModel_MembersInjector.injectMApplication(communityHomeModel, provider3.get());
        return communityHomeModel;
    }

    public static CommunityHomeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityHomeModel_Factory(provider, provider2, provider3);
    }

    public static CommunityHomeModel newCommunityHomeModel(IRepositoryManager iRepositoryManager) {
        return new CommunityHomeModel(iRepositoryManager);
    }
}
