package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.CommunityContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.CommunityModule_ProvideCommunityViewFactory */
/* loaded from: classes11.dex */
public final class CommunityModule_ProvideCommunityViewFactory implements Factory<CommunityContract.View> {
    private final CommunityModule module;

    public CommunityModule_ProvideCommunityViewFactory(CommunityModule communityModule) {
        this.module = communityModule;
    }

    @Override // javax.inject.Provider
    public CommunityContract.View get() {
        return provideInstance(this.module);
    }

    public static CommunityContract.View provideInstance(CommunityModule communityModule) {
        return proxyProvideCommunityView(communityModule);
    }

    public static CommunityModule_ProvideCommunityViewFactory create(CommunityModule communityModule) {
        return new CommunityModule_ProvideCommunityViewFactory(communityModule);
    }

    public static CommunityContract.View proxyProvideCommunityView(CommunityModule communityModule) {
        return (CommunityContract.View) Preconditions.checkNotNull(communityModule.provideCommunityView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
