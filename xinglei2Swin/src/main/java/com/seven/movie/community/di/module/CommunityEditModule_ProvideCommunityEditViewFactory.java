package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityEditContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class CommunityEditModule_ProvideCommunityEditViewFactory implements Factory<CommunityEditContract$View> {
    private final CommunityEditModule module;

    public CommunityEditModule_ProvideCommunityEditViewFactory(CommunityEditModule communityEditModule) {
        this.module = communityEditModule;
    }

    public CommunityEditContract$View get() {
        return provideInstance(this.module);
    }

    public static CommunityEditContract$View provideInstance(CommunityEditModule communityEditModule) {
        return proxyProvideCommunityEditView(communityEditModule);
    }

    public static CommunityEditModule_ProvideCommunityEditViewFactory create(CommunityEditModule communityEditModule) {
        return new CommunityEditModule_ProvideCommunityEditViewFactory(communityEditModule);
    }

    public static CommunityEditContract$View proxyProvideCommunityEditView(CommunityEditModule communityEditModule) {
        return (CommunityEditContract$View) Preconditions.checkNotNull(communityEditModule.provideCommunityEditView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
