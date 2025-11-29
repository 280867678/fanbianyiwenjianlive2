package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityPreviewModel_Factory implements Factory<CommunityPreviewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityPreviewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CommunityPreviewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityPreviewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CommunityPreviewModel communityPreviewModel = new CommunityPreviewModel(provider.get());
        CommunityPreviewModel_MembersInjector.injectMGson(communityPreviewModel, provider2.get());
        CommunityPreviewModel_MembersInjector.injectMApplication(communityPreviewModel, provider3.get());
        return communityPreviewModel;
    }

    public static CommunityPreviewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityPreviewModel_Factory(provider, provider2, provider3);
    }

    public static CommunityPreviewModel newCommunityPreviewModel(IRepositoryManager iRepositoryManager) {
        return new CommunityPreviewModel(iRepositoryManager);
    }
}
