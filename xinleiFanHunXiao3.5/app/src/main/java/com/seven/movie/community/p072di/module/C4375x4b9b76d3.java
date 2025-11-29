package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory */
/* loaded from: classes11.dex */
public final class C4375x4b9b76d3 implements Factory<CommunityApplyMovieEditItemContract.View> {
    private final CommunityApplyMovieEditItemModule module;

    public C4375x4b9b76d3(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        this.module = communityApplyMovieEditItemModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditItemContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieEditItemContract.View provideInstance(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        return proxyProvideCommunityApplyMovieEditItemView(communityApplyMovieEditItemModule);
    }

    public static C4375x4b9b76d3 create(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        return new C4375x4b9b76d3(communityApplyMovieEditItemModule);
    }

    public static CommunityApplyMovieEditItemContract.View proxyProvideCommunityApplyMovieEditItemView(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
        return (CommunityApplyMovieEditItemContract.View) Preconditions.checkNotNull(communityApplyMovieEditItemModule.provideCommunityApplyMovieEditItemView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
