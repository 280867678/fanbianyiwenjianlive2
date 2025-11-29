package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CommunityApplyMovieEditItemModel_Factory implements Factory<CommunityApplyMovieEditItemModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CommunityApplyMovieEditItemModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CommunityApplyMovieEditItemModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CommunityApplyMovieEditItemModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel communityApplyMovieEditItemModel = new CommunityApplyMovieEditItemModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieEditItemModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieEditItemModel, (Application) provider3.get());
        CommunityApplyMovieEditItemModel_MembersInjector.injectMGson(communityApplyMovieEditItemModel, (Gson) provider2.get());
        CommunityApplyMovieEditItemModel_MembersInjector.injectMApplication(communityApplyMovieEditItemModel, (Application) provider3.get());
        return communityApplyMovieEditItemModel;
    }

    public static CommunityApplyMovieEditItemModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CommunityApplyMovieEditItemModel_Factory(provider, provider2, provider3);
    }

    public static CommunityApplyMovieEditItemModel newCommunityApplyMovieEditItemModel(IRepositoryManager iRepositoryManager) {
        return new CommunityApplyMovieEditItemModel(iRepositoryManager);
    }
}
