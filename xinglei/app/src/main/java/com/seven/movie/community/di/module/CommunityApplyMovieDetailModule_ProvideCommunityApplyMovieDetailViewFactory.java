package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory implements Factory<CommunityApplyMovieDetailContract.View> {
    private final CommunityApplyMovieDetailModule module;

    public CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        this.module = communityApplyMovieDetailModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieDetailContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieDetailContract.View provideInstance(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        return proxyProvideCommunityApplyMovieDetailView(communityApplyMovieDetailModule);
    }

    public static CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory create(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        return new CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory(communityApplyMovieDetailModule);
    }

    public static CommunityApplyMovieDetailContract.View proxyProvideCommunityApplyMovieDetailView(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        return (CommunityApplyMovieDetailContract.View) Preconditions.checkNotNull(communityApplyMovieDetailModule.provideCommunityApplyMovieDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
