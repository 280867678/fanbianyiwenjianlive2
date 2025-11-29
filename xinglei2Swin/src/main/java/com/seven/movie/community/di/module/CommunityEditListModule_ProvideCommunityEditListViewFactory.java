package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.CommunityEditListContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class CommunityEditListModule_ProvideCommunityEditListViewFactory implements Factory<CommunityEditListContract$View> {
    private final CommunityEditListModule module;

    public CommunityEditListModule_ProvideCommunityEditListViewFactory(CommunityEditListModule communityEditListModule) {
        this.module = communityEditListModule;
    }

    public CommunityEditListContract$View get() {
        return provideInstance(this.module);
    }

    public static CommunityEditListContract$View provideInstance(CommunityEditListModule communityEditListModule) {
        return proxyProvideCommunityEditListView(communityEditListModule);
    }

    public static CommunityEditListModule_ProvideCommunityEditListViewFactory create(CommunityEditListModule communityEditListModule) {
        return new CommunityEditListModule_ProvideCommunityEditListViewFactory(communityEditListModule);
    }

    public static CommunityEditListContract$View proxyProvideCommunityEditListView(CommunityEditListModule communityEditListModule) {
        return (CommunityEditListContract$View) Preconditions.checkNotNull(communityEditListModule.provideCommunityEditListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
