package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityPageContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityPageModule_ProvideCommunityPageViewFactory */
/* loaded from: classes11.dex */
public final class CommunityPageModule_ProvideCommunityPageViewFactory implements Factory<CommunityPageContract.View> {
    private final CommunityPageModule module;

    public CommunityPageModule_ProvideCommunityPageViewFactory(CommunityPageModule communityPageModule) {
        this.module = communityPageModule;
    }

    @Override // javax.inject.Provider
    public CommunityPageContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityPageContract.View provideInstance(CommunityPageModule communityPageModule) {
        return proxyProvideCommunityPageView(communityPageModule);
    }

    public static CommunityPageModule_ProvideCommunityPageViewFactory create(CommunityPageModule communityPageModule) {
        return new CommunityPageModule_ProvideCommunityPageViewFactory(communityPageModule);
    }

    public static CommunityPageContract.View proxyProvideCommunityPageView(CommunityPageModule communityPageModule) {
        return (CommunityPageContract.View) Preconditions.checkNotNull(communityPageModule.provideCommunityPageView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
