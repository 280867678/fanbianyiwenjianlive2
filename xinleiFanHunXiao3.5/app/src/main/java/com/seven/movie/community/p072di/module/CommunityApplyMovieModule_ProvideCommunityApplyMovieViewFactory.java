package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory implements Factory<CommunityApplyMovieContract.View> {
    private final CommunityApplyMovieModule module;

    public CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory(CommunityApplyMovieModule communityApplyMovieModule) {
        this.module = communityApplyMovieModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieContract.View provideInstance(CommunityApplyMovieModule communityApplyMovieModule) {
        return proxyProvideCommunityApplyMovieView(communityApplyMovieModule);
    }

    public static CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory create(CommunityApplyMovieModule communityApplyMovieModule) {
        return new CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory(communityApplyMovieModule);
    }

    public static CommunityApplyMovieContract.View proxyProvideCommunityApplyMovieView(CommunityApplyMovieModule communityApplyMovieModule) {
        return (CommunityApplyMovieContract.View) Preconditions.checkNotNull(communityApplyMovieModule.provideCommunityApplyMovieView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
