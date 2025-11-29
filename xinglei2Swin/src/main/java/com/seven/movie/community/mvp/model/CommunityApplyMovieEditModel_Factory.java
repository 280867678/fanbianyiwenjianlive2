package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CommunityApplyMovieEditModel_Factory implements Factory<CommunityApplyMovieEditModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityApplyMovieEditModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CommunityApplyMovieEditModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityApplyMovieEditModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel communityApplyMovieEditModel = new CommunityApplyMovieEditModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieEditModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieEditModel, (Application) provider3.get());
        CommunityApplyMovieEditModel_MembersInjector.injectMGson(communityApplyMovieEditModel, (Gson) provider2.get());
        CommunityApplyMovieEditModel_MembersInjector.injectMApplication(communityApplyMovieEditModel, (Application) provider3.get());
        return communityApplyMovieEditModel;
    }

    public static CommunityApplyMovieEditModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityApplyMovieEditModel_Factory(provider, provider2, provider3);
    }

    public static CommunityApplyMovieEditModel newCommunityApplyMovieEditModel(IRepositoryManager iRepositoryManager) {
        return new CommunityApplyMovieEditModel(iRepositoryManager);
    }
}
