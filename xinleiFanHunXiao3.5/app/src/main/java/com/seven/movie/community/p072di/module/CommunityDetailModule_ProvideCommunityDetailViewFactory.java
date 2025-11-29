package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityDetailContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityDetailModule_ProvideCommunityDetailViewFactory */
/* loaded from: classes11.dex */
public final class CommunityDetailModule_ProvideCommunityDetailViewFactory implements Factory<CommunityDetailContract.View> {
    private final CommunityDetailModule module;

    public CommunityDetailModule_ProvideCommunityDetailViewFactory(CommunityDetailModule communityDetailModule) {
        this.module = communityDetailModule;
    }

    @Override // javax.inject.Provider
    public CommunityDetailContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityDetailContract.View provideInstance(CommunityDetailModule communityDetailModule) {
        return proxyProvideCommunityDetailView(communityDetailModule);
    }

    public static CommunityDetailModule_ProvideCommunityDetailViewFactory create(CommunityDetailModule communityDetailModule) {
        return new CommunityDetailModule_ProvideCommunityDetailViewFactory(communityDetailModule);
    }

    public static CommunityDetailContract.View proxyProvideCommunityDetailView(CommunityDetailModule communityDetailModule) {
        return (CommunityDetailContract.View) Preconditions.checkNotNull(communityDetailModule.provideCommunityDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
