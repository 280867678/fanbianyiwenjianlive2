package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory */
/* loaded from: classes11.dex */
public final class C4373xfa1242d3 implements Factory<CommunityApplyMovieDetailContract.View> {
    private final CommunityApplyMovieDetailModule module;

    public C4373xfa1242d3(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        this.module = communityApplyMovieDetailModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieDetailContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieDetailContract.View provideInstance(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        return proxyProvideCommunityApplyMovieDetailView(communityApplyMovieDetailModule);
    }

    public static C4373xfa1242d3 create(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        return new C4373xfa1242d3(communityApplyMovieDetailModule);
    }

    public static CommunityApplyMovieDetailContract.View proxyProvideCommunityApplyMovieDetailView(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
        return (CommunityApplyMovieDetailContract.View) Preconditions.checkNotNull(communityApplyMovieDetailModule.provideCommunityApplyMovieDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
