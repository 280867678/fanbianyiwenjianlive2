package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory implements Factory<CommunityTagDetailContract$View> {
    private final CommunityTagDetailModule module;

    public CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory(CommunityTagDetailModule communityTagDetailModule) {
        this.module = communityTagDetailModule;
    }

    public CommunityTagDetailContract$View get() {
        return provideInstance(this.module);
    }

    public static CommunityTagDetailContract$View provideInstance(CommunityTagDetailModule communityTagDetailModule) {
        return proxyProvideCommunityTagDetailView(communityTagDetailModule);
    }

    public static CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory create(CommunityTagDetailModule communityTagDetailModule) {
        return new CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory(communityTagDetailModule);
    }

    public static CommunityTagDetailContract$View proxyProvideCommunityTagDetailView(CommunityTagDetailModule communityTagDetailModule) {
        return (CommunityTagDetailContract$View) Preconditions.checkNotNull(communityTagDetailModule.provideCommunityTagDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
