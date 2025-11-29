package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory implements Factory<CommunityApplyMovieEditContract.Model> {
    private final Provider<CommunityApplyMovieEditModel> modelProvider;
    private final CommunityApplyMovieEditModule module;

    public CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory(CommunityApplyMovieEditModule communityApplyMovieEditModule, Provider<CommunityApplyMovieEditModel> provider) {
        this.module = communityApplyMovieEditModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityApplyMovieEditContract.Model provideInstance(CommunityApplyMovieEditModule communityApplyMovieEditModule, Provider<CommunityApplyMovieEditModel> provider) {
        return proxyProvideCommunityApplyMovieEditModel(communityApplyMovieEditModule, provider.get());
    }

    public static CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory create(CommunityApplyMovieEditModule communityApplyMovieEditModule, Provider<CommunityApplyMovieEditModel> provider) {
        return new CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditModelFactory(communityApplyMovieEditModule, provider);
    }

    public static CommunityApplyMovieEditContract.Model proxyProvideCommunityApplyMovieEditModel(CommunityApplyMovieEditModule communityApplyMovieEditModule, CommunityApplyMovieEditModel communityApplyMovieEditModel) {
        return (CommunityApplyMovieEditContract.Model) Preconditions.checkNotNull(communityApplyMovieEditModule.provideCommunityApplyMovieEditModel(communityApplyMovieEditModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
