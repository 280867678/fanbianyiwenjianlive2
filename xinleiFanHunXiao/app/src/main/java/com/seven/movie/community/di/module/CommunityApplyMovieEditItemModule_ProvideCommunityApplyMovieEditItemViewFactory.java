package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory implements Factory<CommunityApplyMovieEditItemContract.View> {
    private final CommunityApplyMovieEditItemModule module;

    public CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        this.module = communityApplyMovieEditItemModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditItemContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieEditItemContract.View provideInstance(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        return proxyProvideCommunityApplyMovieEditItemView(communityApplyMovieEditItemModule);
    }

    public static CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory create(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        return new CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory(communityApplyMovieEditItemModule);
    }

    public static CommunityApplyMovieEditItemContract.View proxyProvideCommunityApplyMovieEditItemView(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        return (CommunityApplyMovieEditItemContract.View) Preconditions.checkNotNull(communityApplyMovieEditItemModule.provideCommunityApplyMovieEditItemView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
