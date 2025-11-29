package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CommunityApplyMovieDetailModel_Factory implements Factory<CommunityApplyMovieDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityApplyMovieDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CommunityApplyMovieDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityApplyMovieDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel communityApplyMovieDetailModel = new CommunityApplyMovieDetailModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieDetailModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieDetailModel, (Application) provider3.get());
        CommunityApplyMovieDetailModel_MembersInjector.injectMGson(communityApplyMovieDetailModel, (Gson) provider2.get());
        CommunityApplyMovieDetailModel_MembersInjector.injectMApplication(communityApplyMovieDetailModel, (Application) provider3.get());
        return communityApplyMovieDetailModel;
    }

    public static CommunityApplyMovieDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityApplyMovieDetailModel_Factory(provider, provider2, provider3);
    }

    public static CommunityApplyMovieDetailModel newCommunityApplyMovieDetailModel(IRepositoryManager iRepositoryManager) {
        return new CommunityApplyMovieDetailModel(iRepositoryManager);
    }
}
