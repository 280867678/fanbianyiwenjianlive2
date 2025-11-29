package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityApplyMovieEditModule_ProvideCommunityApplyMovieEditViewFactory */
/* loaded from: classes11.dex */
public final class C4377x7873f1b3 implements Factory<CommunityApplyMovieEditContract.View> {
    private final CommunityApplyMovieEditModule module;

    public C4377x7873f1b3(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        this.module = communityApplyMovieEditModule;
    }

    @Override // javax.inject.Provider
    public CommunityApplyMovieEditContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityApplyMovieEditContract.View provideInstance(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        return proxyProvideCommunityApplyMovieEditView(communityApplyMovieEditModule);
    }

    public static C4377x7873f1b3 create(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        return new C4377x7873f1b3(communityApplyMovieEditModule);
    }

    public static CommunityApplyMovieEditContract.View proxyProvideCommunityApplyMovieEditView(CommunityApplyMovieEditModule communityApplyMovieEditModule) {
        return (CommunityApplyMovieEditContract.View) Preconditions.checkNotNull(communityApplyMovieEditModule.provideCommunityApplyMovieEditView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
