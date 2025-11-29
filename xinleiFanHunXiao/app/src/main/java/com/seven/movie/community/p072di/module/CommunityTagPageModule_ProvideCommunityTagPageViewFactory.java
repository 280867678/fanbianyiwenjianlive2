package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityTagPageContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityTagPageModule_ProvideCommunityTagPageViewFactory */
/* loaded from: classes11.dex */
public final class CommunityTagPageModule_ProvideCommunityTagPageViewFactory implements Factory<CommunityTagPageContract.View> {
    private final CommunityTagPageModule module;

    public CommunityTagPageModule_ProvideCommunityTagPageViewFactory(CommunityTagPageModule communityTagPageModule) {
        this.module = communityTagPageModule;
    }

    @Override // javax.inject.Provider
    public CommunityTagPageContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityTagPageContract.View provideInstance(CommunityTagPageModule communityTagPageModule) {
        return proxyProvideCommunityTagPageView(communityTagPageModule);
    }

    public static CommunityTagPageModule_ProvideCommunityTagPageViewFactory create(CommunityTagPageModule communityTagPageModule) {
        return new CommunityTagPageModule_ProvideCommunityTagPageViewFactory(communityTagPageModule);
    }

    public static CommunityTagPageContract.View proxyProvideCommunityTagPageView(CommunityTagPageModule communityTagPageModule) {
        return (CommunityTagPageContract.View) Preconditions.checkNotNull(communityTagPageModule.provideCommunityTagPageView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
