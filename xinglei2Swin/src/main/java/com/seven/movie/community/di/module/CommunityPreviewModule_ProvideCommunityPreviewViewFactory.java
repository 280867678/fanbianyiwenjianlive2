package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityPreviewContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class CommunityPreviewModule_ProvideCommunityPreviewViewFactory implements Factory<CommunityPreviewContract$View> {
    private final CommunityPreviewModule module;

    public CommunityPreviewModule_ProvideCommunityPreviewViewFactory(CommunityPreviewModule communityPreviewModule) {
        this.module = communityPreviewModule;
    }

    public CommunityPreviewContract$View get() {
        return provideInstance(this.module);
    }

    public static CommunityPreviewContract$View provideInstance(CommunityPreviewModule communityPreviewModule) {
        return proxyProvideCommunityPreviewView(communityPreviewModule);
    }

    public static CommunityPreviewModule_ProvideCommunityPreviewViewFactory create(CommunityPreviewModule communityPreviewModule) {
        return new CommunityPreviewModule_ProvideCommunityPreviewViewFactory(communityPreviewModule);
    }

    public static CommunityPreviewContract$View proxyProvideCommunityPreviewView(CommunityPreviewModule communityPreviewModule) {
        return (CommunityPreviewContract$View) Preconditions.checkNotNull(communityPreviewModule.provideCommunityPreviewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
