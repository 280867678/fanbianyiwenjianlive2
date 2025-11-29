package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory implements Factory<CommunityApplyMovieEditContract.View> {
    private final CommunityApplyMovieEditModule module;

    public CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        this.module = communityApplyMovieEditModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieEditContract.View provideInstance(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        return proxyProvideCommunityApplyMovieEditView(communityApplyMovieEditModule);
    }

    public static CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory create(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        return new CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory(communityApplyMovieEditModule);
    }

    public static CommunityApplyMovieEditContract.View proxyProvideCommunityApplyMovieEditView(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        return (CommunityApplyMovieEditContract.View) Preconditions.checkNotNull(communityApplyMovieEditModule.provideCommunityApplyMovieEditView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
