package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityEditModel_Factory implements Factory<CommunityEditModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityEditModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityEditModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityEditModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityEditModel communityEditModel = new CommunityEditModel(provider.get());
        CommunityEditModel_MembersInjector.injectMGson(communityEditModel, provider2.get());
        CommunityEditModel_MembersInjector.injectMApplication(communityEditModel, provider3.get());
        return communityEditModel;
    }

    public static CommunityEditModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityEditModel_Factory(provider, provider2, provider3);
    }

    public static CommunityEditModel newCommunityEditModel(IRepositoryManager iRepositoryManager) {
        return new CommunityEditModel(iRepositoryManager);
    }
}
