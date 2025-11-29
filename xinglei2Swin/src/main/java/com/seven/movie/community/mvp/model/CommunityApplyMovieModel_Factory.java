package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CommunityApplyMovieModel_Factory implements Factory<CommunityApplyMovieModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityApplyMovieModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CommunityApplyMovieModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityApplyMovieModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel communityApplyMovieModel = new CommunityApplyMovieModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieModel, (Application) provider3.get());
        CommunityApplyMovieModel_MembersInjector.injectMGson(communityApplyMovieModel, (Gson) provider2.get());
        CommunityApplyMovieModel_MembersInjector.injectMApplication(communityApplyMovieModel, (Application) provider3.get());
        return communityApplyMovieModel;
    }

    public static CommunityApplyMovieModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityApplyMovieModel_Factory(provider, provider2, provider3);
    }

    public static CommunityApplyMovieModel newCommunityApplyMovieModel(IRepositoryManager iRepositoryManager) {
        return new CommunityApplyMovieModel(iRepositoryManager);
    }
}
