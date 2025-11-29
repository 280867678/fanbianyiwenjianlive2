package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class PostCommunityModel_Factory implements Factory<PostCommunityModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PostCommunityModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PostCommunityModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PostCommunityModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PostCommunityModel postCommunityModel = new PostCommunityModel(provider.get());
        PostCommunityModel_MembersInjector.injectMGson(postCommunityModel, provider2.get());
        PostCommunityModel_MembersInjector.injectMApplication(postCommunityModel, provider3.get());
        return postCommunityModel;
    }

    public static PostCommunityModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PostCommunityModel_Factory(provider, provider2, provider3);
    }

    public static PostCommunityModel newPostCommunityModel(IRepositoryManager iRepositoryManager) {
        return new PostCommunityModel(iRepositoryManager);
    }
}
