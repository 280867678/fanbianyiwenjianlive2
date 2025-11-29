package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$Model;
import com.seven.movie.community.mvp.model.CommunityApplyMovieDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory implements Factory<CommunityApplyMovieDetailContract$Model> {
    private final Provider<CommunityApplyMovieDetailModel> modelProvider;
    private final CommunityApplyMovieDetailModule module;

    public CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, Provider<CommunityApplyMovieDetailModel> provider) {
        this.module = communityApplyMovieDetailModule;
        this.modelProvider = provider;
    }

    public CommunityApplyMovieDetailContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CommunityApplyMovieDetailContract$Model provideInstance(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, Provider<CommunityApplyMovieDetailModel> provider) {
        return proxyProvideCommunityApplyMovieDetailModel(communityApplyMovieDetailModule, (CommunityApplyMovieDetailModel) provider.get());
    }

    public static CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory create(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, Provider<CommunityApplyMovieDetailModel> provider) {
        return new CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory(communityApplyMovieDetailModule, provider);
    }

    public static CommunityApplyMovieDetailContract$Model proxyProvideCommunityApplyMovieDetailModel(CommunityApplyMovieDetailModule communityApplyMovieDetailModule, CommunityApplyMovieDetailModel communityApplyMovieDetailModel) {
        return (CommunityApplyMovieDetailContract$Model) Preconditions.checkNotNull(communityApplyMovieDetailModule.provideCommunityApplyMovieDetailModel(communityApplyMovieDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
